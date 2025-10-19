package com.zidio_connection_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfException;
import org.springframework.stereotype.Service;
import com.zidio_connection_DTO.UserDTO;
import com.zidio_connection_Entity.User;
import com.zidio_connection_Repository.UserRepository;



public class AuthService 
{
	@Autowired
	private UserRepository userRepo;
	
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private AuthenticationManager authmanage;
	
	
	public User register (UserDTO dto)
	{
		User user = new User();
		
		user.setUserName(dto.userName);
		user.setUserEmail(dto.userEmail);
		user.setPassword(passwordEncoder.encode(dto.password));
		user.setRole(dto.role);
		
		return userRepo.save(user);
		
		
		
		
	}
	
	public User login(String userName, String password) {
		User user = userRepo.findByUserName(userName).orElseThrow(()-> new CsrfException("Invalid userName or password"));
		if(!passwordEncoder.matches(password, user.getPassword())) {
			throw new RuntimeException("Invalid credential");
		}
		return user;
	}

}



