package com.pulsedesk.authservice.common.helper;

import com.pulsedesk.authservice.auth.entity.AccountStatus;
import com.pulsedesk.authservice.auth.entity.Role;
import com.pulsedesk.authservice.auth.entity.User;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Getter
public final class AuthUserDetails implements UserDetails {

    private final UUID id;
    private final String email;
    private final String password;
    private final Role role;
    private final Collection<? extends GrantedAuthority> authorities;
    private final AccountStatus accountStatus;

    private AuthUserDetails(
            UUID id,
            String email,
            String password,
            Role role,
            Collection<? extends GrantedAuthority> authorities,
            AccountStatus accountStatus
    ) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.role = role;
        this.authorities = authorities;
        this.accountStatus = accountStatus;
    }

    public static AuthUserDetails from(User user) {

        return new AuthUserDetails(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                user.getRole(),
                List.of(new SimpleGrantedAuthority(user.getRole().name())),
                user.getAccountStatus()
        );

    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "AuthUserDetails{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", authorities=" + authorities +
                '}';
    }
}