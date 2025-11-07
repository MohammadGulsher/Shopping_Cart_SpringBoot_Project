package com.example.ecom.SeriveImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.ecom.Dto.User;
import com.example.ecom.Repository.UserRepository;
import com.example.ecom.Serive.UserService;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public User insertUser(User user) {
		user.setRole("ROLE_USER");
		String pass=passwordEncoder.encode(user.getPassword());
		user.setPassword(pass);
		User us=userRepository.save(user);
		return us;
	}

	@Override
	public User getUserByEmail(String email) {
		User u=userRepository.findByEmail(email);
		return u;
	}

	@Override
	public void updateUserResetToken(String email, String resetToken) {
		User FindByEmail=userRepository.findByEmail(email);
		FindByEmail.setReset_token(resetToken);
		userRepository.save(FindByEmail);
	}

}
