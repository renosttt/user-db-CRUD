package ie.renosttt.userDbCRUD.infrastructure.repository;
import java.util.Optional;

// JpaRepository provides built-in CRUD (Create, Read, Update, Delete) operations
// and many helpful methods for working with database entities.
import org.springframework.data.jpa.repository.JpaRepository;

// Importing the User entity class that this repository will manage.
import ie.renosttt.userDbCRUD.infrastructure.entities.User;

import jakarta.transaction.Transactional;

/**
 * UserRepository is an interface that acts as the Data Access Layer for User entities.
 * It extends JpaRepository, which means Spring Data JPA will automatically generate
 * all standard database operations (CRUD) without writing implementation code.
 */
public interface UserRepository extends JpaRepository<User, Integer> {
    // The first generic parameter <User> specifies the entity type.
    // The second <Integer> specifies the primary key type of the User entity.

    // No need to write methods for basic operations like save(), findById(), findAll(), delete(), etc.
    // Spring Data JPA provides them automatically.


    // Custom query method to find a user by email.
    // Returns an Optional<User> which may be empty if no user is found.
    Optional<User> findByEmail(String email);

    // Custom query method to delete a user by email.
    // @Transactional ensures the delete runs inside a transaction, so changes are committed safely. 
    // Either all steps succeed or any step fails restoring the databse to its previous state.
    // If the delete fails (constraint violation, DB error), the transaction is rolled back, and no partial changes remain.
    @Transactional 
    void deleteByEmail(String email);

}