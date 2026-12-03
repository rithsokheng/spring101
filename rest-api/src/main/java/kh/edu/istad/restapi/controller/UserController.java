package kh.edu.istad.restapi.controller;

import jakarta.validation.Valid;
import kh.edu.istad.restapi.dto.UpdateUserRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.model.CreateUserRequest;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id){
        userService.deleteById(id);
    }

    @PutMapping("/{id}")
    public UserResponse updateById(
            @PathVariable UUID id,
            @RequestBody @Valid UpdateUserRequest updateUserRequest){
        return userService.updateById(id, updateUserRequest);
    }

    @PostMapping
    public UserResponse createNewUser (
            @RequestBody @Valid CreateUserRequest createUserRequest){
        return userService.createNew(createUserRequest);
    }

    @GetMapping()
    public List<UserResponse> getAll(){
        return userService.getAll();

    }

    @GetMapping("/paging")
    public Page<UserResponse> getAllWithPaging(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize
    ) {
        return userService.getAllWithPaging(page, pageSize);
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable UUID id){
        return userService.getById(id);
    }

}
