package com.pulsedesk.authservice.auth.mapper;

import com.pulsedesk.authservice.auth.dto.request.RegisterRequest;
import com.pulsedesk.authservice.auth.dto.response.RegisterResponse;
import com.pulsedesk.authservice.auth.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ObjectFactory;

@Mapper(componentModel = "spring")
public interface UserMapper {

    RegisterResponse toResponse(User user);

}
