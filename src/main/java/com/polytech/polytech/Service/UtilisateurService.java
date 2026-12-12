package com.polytech.polytech.Service;

import com.polytech.polytech.dto.UtilisateurDTO;
import com.polytech.polytech.entity.utilisateur;
import com.polytech.polytech.mapper.UtilisateurMapper;
import com.polytech.polytech.repository.UtilisateurRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.polytech.polytech.dto.CreateUtilisateurDTO;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
@Transactional
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;
    private final PasswordEncoder passwordEncoder;

    public UtilisateurService(
            UtilisateurRepository utilisateurRepository,
            UtilisateurMapper utilisateurMapper,
            PasswordEncoder passwordEncoder) {

        this.utilisateurRepository = utilisateurRepository;
        this.utilisateurMapper = utilisateurMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<UtilisateurDTO> getAllUtilisateurs() {
        return utilisateurRepository.findAll()
                .stream()
                .map(utilisateurMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public UtilisateurDTO getUtilisateurById(Long id) {
        utilisateur entity = getById(id);
        return utilisateurMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public utilisateur getById(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> utilisateurNotFound(id));
    }

    public UtilisateurDTO createUtilisateur(UtilisateurDTO dto) {

        validateUtilisateurData(dto);
        checkUsernameAvailable(dto.username(), null);
        checkMailAvailable(dto.mail(), null);

        utilisateur entity = utilisateurMapper.toEntity(dto);
        entity.setId(null); // force la création d'un nouvel enregistrement

        utilisateur saved = utilisateurRepository.save(entity);
        return utilisateurMapper.toDto(saved);
    }


    public UtilisateurDTO createUtilisateur(CreateUtilisateurDTO dto) {
        if (dto == null || dto.password() == null
                || dto.password().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Le mot de passe est obligatoire"
            );
        }

        UtilisateurDTO utilisateurDTO = new UtilisateurDTO(
                null,
                dto.nom(),
                dto.prenom(),
                dto.mail(),
                dto.username()
        );

        validateUtilisateurData(utilisateurDTO);
        checkUsernameAvailable(dto.username(), null);
        checkMailAvailable(dto.mail(), null);

        utilisateur entity = utilisateurMapper.toEntity(utilisateurDTO);

        entity.setPassword(passwordEncoder.encode(dto.password()));

        utilisateur saved = utilisateurRepository.save(entity);

        return utilisateurMapper.toDto(saved);
    }


    public UtilisateurDTO updateUtilisateur(Long id, UtilisateurDTO dto) {

        validateUtilisateurData(dto);
        utilisateur existing = getById(id);

        checkUsernameAvailable(dto.username(), id);
        checkMailAvailable(dto.mail(), id);

        existing.setNom(dto.nom());
        existing.setPrenom(dto.prenom());
        existing.setMail(dto.mail());
        existing.setUsername(dto.username());

        utilisateur updated = utilisateurRepository.save(existing);
        return utilisateurMapper.toDto(updated);
    }

    public void deleteUtilisateur(Long id) {
        if (!utilisateurRepository.existsById(id)) {
            throw utilisateurNotFound(id);
        }
        utilisateurRepository.deleteById(id);
    }

    private void validateUtilisateurData(UtilisateurDTO dto) {
        if (dto == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Les données de l'utilisateur sont obligatoires"
            );
        }

        if (dto.nom() == null || dto.nom().isBlank()
                || dto.prenom() == null || dto.prenom().isBlank()
                || dto.username() == null || dto.username().isBlank()
                || dto.mail() == null || dto.mail().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Tous les champs obligatoires doivent être renseignés"
            );
        }

        if (!dto.mail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "L'adresse e-mail n'est pas valide"
            );
        }
    }


    /**
     * Vérifie que le nom d'utilisateur n'appartient pas à personne d'autre.
     */
    private void checkUsernameAvailable(String username, Long currentId) {
        utilisateurRepository.findByUsername(username)
                .filter(other -> !other.getId().equals(currentId))
                .ifPresent(other -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT, "Ce nom d'utilisateur est déjà pris");
                });
    }

    /**
     * Vérifie que l'adresse e-mail n'appartient pas à personne d'autre
     */
    private void checkMailAvailable(String mail, Long currentId) {
        utilisateurRepository.findByMail(mail)
                .filter(other -> !other.getId().equals(currentId))
                .ifPresent(other -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT, "Cette adresse e-mail est déjà utilisée");
                });
    }

    private ResponseStatusException utilisateurNotFound(Long id) {
        return new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Utilisateur introuvable avec l'id : " + id);
    }
}