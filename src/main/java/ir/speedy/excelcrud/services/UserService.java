package ir.speedy.excelcrud.services;

import ir.speedy.excelcrud.dtos.InsertUserDto;
import ir.speedy.excelcrud.models.User;
import ir.speedy.excelcrud.repositories.UserRepository;
import ir.speedy.excelcrud.utils.ExcelHelper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class UserService {
    UserRepository userRepository;
    private static final String FILE_PATH = "users.xlsx";
    private ExcelHelper excelHelper;

    public UserService(UserRepository userRepository, ExcelHelper excelHelper) {
        this.excelHelper = excelHelper;
        this.userRepository = userRepository;
    }

    public void insertUser(InsertUserDto enteredUser) throws IOException {
        User user = new User();
        if (userRepository.existsById(enteredUser.getId())){
            throw new IllegalArgumentException("User with id " + enteredUser.getId() + " already exists");
        }
        user.setId(enteredUser.getId());
        user.setName(enteredUser.getName());
        user.setLastName(enteredUser.getLastName());
        user.setBirthDate(enteredUser.getBirthDate());
        userRepository.save(user);

        List<User> users = userRepository.findAll();
        excelHelper.writeExcelToDisk(FILE_PATH,users);
    }

    public void createExcelFile(HttpServletResponse response) throws IOException {
        List<User> userList = userRepository.findAll();
        excelHelper.writeExcelToResponse(userList,response);
    }

    public List<User> readExcelFile() throws IOException {
        return excelHelper.readExcel(FILE_PATH);
    }

    public void updateUser(String  id, User updatedUser) throws IOException {
        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
        if (updatedUser.getName() != null)
            user.setName(updatedUser.getName());
        if (updatedUser.getLastName() != null)
            user.setLastName(updatedUser.getLastName());
        if (updatedUser.getBirthDate() != null)
            user.setBirthDate(updatedUser.getBirthDate());
        userRepository.save(user);

        excelHelper.updateExcel(FILE_PATH, id, user);
    }

    public void deleteUserById(String id) throws IOException {
        userRepository.deleteById(id);
        excelHelper.deleteExcelRow(FILE_PATH, id);
    }

    public User getUserById(String id) {
        return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
    }
}
