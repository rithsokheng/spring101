package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UpdateUserRequest;
import kh.edu.istad.restapi.model.CreateUserRequest;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // create new user
    UserResponse createNew(CreateUserRequest request);

    UserResponse updateById(UUID id, UpdateUserRequest request);

    Page<UserResponse> getAllWithPaging(int page, int pageSize);

    // LOGIC
    List<UserResponse> getAll();

    User getById(UUID id);

    void deleteById(UUID id);

}
