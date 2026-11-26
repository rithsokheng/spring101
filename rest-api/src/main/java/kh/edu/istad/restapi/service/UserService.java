package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.model.CreateUserRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    Page<UserResponse> getAllWithPaging(int page, int pageSize);

    // LOGIC
    List<UserResponse> getAll();

    User getById(UUID id);

    User create(CreateUserRequest request);

    void delete(UUID id);

}
