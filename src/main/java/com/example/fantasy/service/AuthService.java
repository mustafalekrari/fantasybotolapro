package com.example.fantasy.service;

import com.example.fantasy.model.User;
import com.example.fantasy.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {
    private UserRepository userRepository;

    public AuthService() {
        this.userRepository = new UserRepository();
    }

    public User register(String email, String pseudo, String password) throws Exception {
        if (email == null || email.isEmpty() || !email.contains("@")) {
            throw new Exception("Email invalide");
        }
        if (pseudo == null || pseudo.length() < 3) {
            throw new Exception("Pseudo doit avoir au moins 3 caractères");
        }
        if (password == null || password.length() < 6) {
            throw new Exception("Mot de passe doit avoir au moins 6 caractères");
        }

        if (userRepository.findByEmail(email) != null) {
            throw new Exception("Email déjà utilisé");
        }
        if (userRepository.findByPseudo(pseudo) != null) {
            throw new Exception("Pseudo déjà utilisé");
        }

        String passwordHash = BCrypt.hashpw(password, BCrypt.gensalt());
        User user = new User(email, pseudo, passwordHash);
        userRepository.save(user);
        return user;
    }

    public User login(String email, String password) throws Exception {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new Exception("Utilisateur non trouvé");
        }
        if (!user.isActif()) {
            throw new Exception("Compte désactivé");
        }
        if (!BCrypt.checkpw(password, user.getPasswordHash())) {
            throw new Exception("Mot de passe incorrect");
        }
        return user;
    }

    public void updateProfile(String userId, String pseudo, String photo) throws Exception {
        User user = userRepository.findById(userId);
        if (user == null) {
            throw new Exception("Utilisateur non trouvé");
        }
        if (pseudo != null && !pseudo.isEmpty()) {
            User existing = userRepository.findByPseudo(pseudo);
            if (existing != null && !existing.getId().equals(userId)) {
                throw new Exception("Pseudo déjà utilisé");
            }
            user.setPseudo(pseudo);
        }
        if (photo != null && !photo.isEmpty()) {
            user.setPhoto(photo);
        }
        userRepository.save(user);
    }

    public void resetPassword(String email, String newPassword) throws Exception {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new Exception("Utilisateur non trouvé");
        }
        if (newPassword == null || newPassword.length() < 6) {
            throw new Exception("Mot de passe doit avoir au moins 6 caractères");
        }
        String passwordHash = BCrypt.hashpw(newPassword, BCrypt.gensalt());
        user.setPasswordHash(passwordHash);
        userRepository.save(user);
    }

    public User getUserById(String userId) {
        return userRepository.findById(userId);
    }
}
