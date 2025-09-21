package ie.renosttt.userDbCRUD.business;

import org.springframework.stereotype.Service;

// Importing the User entity (represents the database table).
import ie.renosttt.userDbCRUD.infrastructure.entities.User;

// Importing the UserRepository, which handles database operations.
import ie.renosttt.userDbCRUD.infrastructure.repository.UserRepository;

@Service
public class UserService {

    // Reference to the UserRepository (Data Access Layer).
    // Declared as 'final' to emphasize it should not change once initialized.
    private final UserRepository repository;

    // Constructor injection: Spring automatically provides (injects) 
    // an instance of UserRepository when creating UserService.
    public UserService(UserRepository repository){
        this.repository = repository;
    }

    // Business method to save a user in the database.
    // Uses repository.saveAndFlush() to persist and immediately flush changes to datebase
    public void saveUser(User user){
        repository.saveAndFlush(user);
    }

    // Finds a user by email.
    // If no user is found, throws a RuntimeException.
    public User findUserByEmail(String email){

        return repository.findByEmail(email).orElseThrow(
            () -> new RuntimeException("Email not found.")
        );
    }

    // Deletes a user by email.
    public void deleteByEmail(String email){
        repository.deleteByEmail(email);
    }

    // Updates an existing user by their ID.
    // If user ID does not exist, throws a RuntimeException.
    // Builds a new User object using existing values if no new values are provided.
    public void updateUserById(Integer id, User user){
        // Retrieve user from database or throw exception if not found
        User userEntity = repository.findById(id).orElseThrow(() -> 
            new RuntimeException("User not found"));

        // Build a new User object with updated fields, keeping old values if null
        User updatedUser = User.builder()
            .email(user.getEmail() != null ? user.getEmail() : userEntity.getEmail())
            .name(user.getName() != null ? user.getName() : userEntity.getName())
            .id(userEntity.getId()) // Id remains unchanged
            .build();

        // Save updated user to database
        repository.saveAndFlush(updatedUser);
    }
    
    
}
