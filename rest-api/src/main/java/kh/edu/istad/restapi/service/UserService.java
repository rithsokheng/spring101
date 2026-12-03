package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // create new user
    UserResponse create(UserCreateRequest request);

    Page<UserResponse> getAllWithPaging(int page, int pageSize);

    // LOGIC
    List<UserResponse> getAll();

    User getById(UUID id);

    void delete(UUID id);

}
