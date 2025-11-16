package com.api.security_setup;

import com.api.security_setup.entity.Client;
import com.api.security_setup.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SecuritySetupApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SecuritySetupApplication.class, args);
	}

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        Client client1 = new Client();
        client1.setClientId(1L);
        client1.setClientName("client1");
        client1.setPassword(passwordEncoder.encode("client1"));
        client1.setRole("CLIENT");
        clientRepository.save(client1);

        Client client2 = new Client();
        client2.setClientId(2L);
        client2.setClientName("admin");
        client2.setPassword(passwordEncoder.encode("admin"));
        client2.setRole("ADMIN");
        clientRepository.save(client2);

        Client client3 = new Client();
        client3.setClientId(3L);
        client3.setClientName("user");
        client3.setPassword(passwordEncoder.encode("user"));
        client3.setRole("USER");
        clientRepository.save(client3);


    }
}
