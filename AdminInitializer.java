package com.krikbuzz.service;
import com.krikbuzz.model.AppUser;import com.krikbuzz.repository.UserRepository;import org.springframework.boot.CommandLineRunner;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.stereotype.Component;
@Component public class AdminInitializer implements CommandLineRunner{
 private final UserRepository users;private final PasswordEncoder encoder;public AdminInitializer(UserRepository u,PasswordEncoder e){users=u;encoder=e;}
 public void run(String...args){String email=System.getenv().getOrDefault("ADMIN_EMAIL","admin@krikbuzz.local");String password=System.getenv().getOrDefault("ADMIN_PASSWORD","ChangeMe123!");if(users.findByEmail(email).isEmpty())users.save(new AppUser(email,encoder.encode(password),"Krikbuzz Admin","ADMIN"));}
}
