package ie.renosttt.userDbCRUD.controller;


// ResponseEntity is used to return HTTP responses with status codes and (optionally) a body.
import org.springframework.http.ResponseEntity;

// Provides annotations like @RestController, @RequestMapping, @PostMapping, etc.
import org.springframework.web.bind.annotation.*;

// Importing the service layer that contains business logic for User operations.
import ie.renosttt.userDbCRUD.business.UserService;

// Importing the User entity, which represents the database table.
import ie.renosttt.userDbCRUD.infrastructure.entities.User;

// Lombok annotation that generates a constructor for all final fields (used for dependency injection).
import lombok.RequiredArgsConstructor;

// Marks this class as a REST controller (returns JSON/XML responses instead of views).
@RestController
// Base URL for all endpoints in this controller will start with "/user".
@RequestMapping("/user")
// Generates a constructor for 'userService' (final field) so Spring can inject it automatically.
@RequiredArgsConstructor
public class UserController {
    
    // Reference to the UserService (business logic layer).
    private final UserService userService;


    // Handles HTTP POST requests to "/user".
    // Expects a User object in the request body (JSON) and saves it.
    @PostMapping
    public ResponseEntity<Void> saveUser(@RequestBody User user){
        // mais adequeado user um DTO

        userService.saveUser(user);
        return ResponseEntity.ok().build(); // Returns HTTP 200 OK with no content
    }

    // Handles HTTP GET requests to "/user".
    // Expects an "email" query parameter (?email=value).
    // Returns the User object associated with the given email.
    @GetMapping
    public ResponseEntity<User> findByEmail(@RequestParam String email){
        return ResponseEntity.ok(userService.findUserByEmail(email));
    }
    
    // Handles HTTP DELETE requests to "/user".
    // Expects an "email" query parameter (?email=value).
    // Deletes the user associated with that email.
    @DeleteMapping
    public ResponseEntity<Void> deleteByEmail(@RequestParam String email){
        userService.deleteByEmail(email);
        return ResponseEntity.ok().build();
    }


    // Handles HTTP PUT requests to "/user".
    // Expects an "id" query parameter and a User object in the request body.
    // Updates the user with the given id using the new values.
    @PutMapping
    public ResponseEntity<Void> updateUserById(@RequestParam Integer id,
                                               @RequestBody User user){
        userService.updateUserById(id, user);
        return ResponseEntity.ok().build();
    
    }
    
}

