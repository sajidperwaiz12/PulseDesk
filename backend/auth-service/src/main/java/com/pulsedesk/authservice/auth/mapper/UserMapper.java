package com.pulsedesk.authservice.auth.mapper;

import com.pulsedesk.authservice.auth.dto.response.AuthenticatedUserResponse;
import com.pulsedesk.authservice.auth.dto.response.RegisterResponse;
import com.pulsedesk.authservice.auth.entity.User;
import com.pulsedesk.authservice.common.helper.AuthUserDetails;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    RegisterResponse toResponse(User user);

    AuthenticatedUserResponse toAuthenticatedUserResponse(User user);

    AuthenticatedUserResponse toAuthenticatedUserResponse(AuthUserDetails userDetails);

}
