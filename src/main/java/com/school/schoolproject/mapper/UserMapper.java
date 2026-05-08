package com.school.schoolproject.mapper;


import com.school.schoolproject.dto.base.UserDto;
import com.school.schoolproject.model.entity.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "cdi")
public interface UserMapper {
    UserDto UserToDto(User user);

    User UserToEntity(UserDto userDto);

    List<User> UserListToEntity(List<UserDto> userDtoList);

    List<UserDto> UserListToDto(List<User> userList);


}
