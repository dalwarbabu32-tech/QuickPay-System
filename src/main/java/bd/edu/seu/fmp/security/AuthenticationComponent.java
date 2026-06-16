package bd.edu.seu.fmp.security;


import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.RegistrationService;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

import static bd.edu.seu.fmp.Utility.AccountType.user;

@Component
public class AuthenticationComponent implements AuthenticationProvider {
    private final RegistrationService registrationService;

  private final PasswordEncoder passwordEncoder;

    public AuthenticationComponent(RegistrationService registrationService, PasswordEncoder passwordEncoder) {
        this.registrationService = registrationService;
        this.passwordEncoder =new BCryptPasswordEncoder();
    }


    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String number=authentication.getName();
        String password=authentication.getCredentials().toString();
        Registration registration = registrationService.get(number);
        System.out.println(number);
        System.out.println("getCrediatls.toString ="+password);
        System.out.println("get object password="+registration.getPassword());

        if(registration == null || !passwordEncoder.matches(password,registration.getPassword())) {
            throw new UsernameNotFoundException("number or password incorrect");

        }
        List<GrantedAuthority> authorities=registration.getRoleList()
                .stream().map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
        System.out.println("User roles: "+registration.getRoleList());

        return new UsernamePasswordAuthenticationToken(number,null,authorities);
    }

    @Override
    public boolean supports(Class<?> authentication) {

        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
