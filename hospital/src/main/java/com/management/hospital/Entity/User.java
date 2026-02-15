package com.management.hospital.Entity;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.management.hospital.Entity.type.AuthProviderType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "app_user")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(unique = true, nullable = false)
    private String username;
    private String password;
    private String providerId;
    @Enumerated(EnumType.STRING)
    private AuthProviderType providerType;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }

    // private String providerId;

    // @Enumerated(EnumType.STRING)
    // private AuthProviderType providerType;

    // @ElementCollection(fetch = FetchType.EAGER)
    // @Enumerated(EnumType.STRING)
    // Set<RoleType> roles = new HashSet<>();

    // @Override
    // public Collection<? extends GrantedAuthority> getAuthorities() {
    // // return roles.stream()
    // // .map(role -> new SimpleGrantedAuthority("ROLE_"+role.name()))
    // // .collect(Collectors.toSet());
    // Set<SimpleGrantedAuthority> authorities = new HashSet<>();
    // roles.forEach(
    // role -> {
    // Set<SimpleGrantedAuthority> permissions =
    // RolePermissionMapping.getAuthoritiesForRole(role);
    // authorities.addAll(permissions);
    // authorities.add(new SimpleGrantedAuthority("ROLE_"+role.name()));
    // }
    // );
    // return authorities;
    // }
}