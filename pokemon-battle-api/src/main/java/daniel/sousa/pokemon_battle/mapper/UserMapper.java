package daniel.sousa.pokemon_battle.mapper;

import daniel.sousa.pokemon_battle.dto.UserRequest;
import daniel.sousa.pokemon_battle.dto.UserResponse;
import daniel.sousa.pokemon_battle.entity.User;

public class UserMapper {
    public static User toEntity(UserRequest request) {
        User entity = new User();
        entity.setName(request.getName());
        entity.setEmail(request.getEmail());
        return entity;
    }

    public static UserResponse toResponse(User entity) {
        UserResponse response = new UserResponse();
        response.setId(entity.getId());
        response.setName(entity.getName());
        response.setEmail(entity.getEmail());
        return response;
    }
}
