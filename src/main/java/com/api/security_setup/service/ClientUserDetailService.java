package com.api.security_setup.service;

import com.api.security_setup.entity.Client;
import com.api.security_setup.repository.ClientRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ClientUserDetailService implements UserDetailsService {

    private final ClientRepository clientRepository;

    public ClientUserDetailService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String clientName) throws UsernameNotFoundException {

        Client client = clientRepository.findByClientName(clientName).orElseThrow(
                ()->new RuntimeException("user not fount "));
        return User.builder()
                .username(client.getClientName())
                .password(client.getPassword())
                .roles(client.getRole())
                .build();
    }
}
