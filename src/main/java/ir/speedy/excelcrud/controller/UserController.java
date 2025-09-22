package ir.speedy.excelcrud.controller;

import ir.speedy.excelcrud.dtos.InsertUserDto;
import ir.speedy.excelcrud.models.User;
import ir.speedy.excelcrud.repositories.UserRepository;
import ir.speedy.excelcrud.services.UserService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class UserController {
    private final UserRepository userRepository;
    UserService userService;
    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @PostMapping("/insert")
    public ResponseEntity<String> insertUser(@Valid @RequestBody InsertUserDto user) throws IOException {
        userService.insertUser(user);
        return ResponseEntity.status(HttpStatus.OK).body("User with id:"+user.getId() +" inserted successfully");
    }

    @GetMapping("/excel")
    public void generateExcelFile(HttpServletResponse response) throws IOException {
        response.setContentType("application/octet-stream");
        String headerKey = "Content-Disposition";
        String headerValue= "attachment; filename=users.xlsx";
        response.setHeader(headerKey, headerValue);
        userService.createExcelFile(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable String id) throws IOException {
        userService.deleteUserById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("User with id:"+id +" deleted successfully");
    }

    @PutMapping("/Update/{id}")
    public ResponseEntity<String> updateUser(@PathVariable String id,@RequestBody User user) throws IOException {
        userService.updateUser(id, user);
        return ResponseEntity.status(HttpStatus.OK).body("User with id:"+id +" updated successfully");
    }

    @GetMapping("/showAll")
    public ResponseEntity<List<User>> getAllUsers() throws IOException {
        return ResponseEntity.status(HttpStatus.OK).body(userService.readExcelFile());
    }

    @GetMapping("/gett")
    public ResponseEntity<List<User>> getUsers() {
        return ResponseEntity.status(HttpStatus.OK).body(userRepository.findAll());
    }
}
