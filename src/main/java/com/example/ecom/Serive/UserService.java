package com.example.ecom.Serive;

import com.example.ecom.Dto.User;

public interface UserService {

	public User insertUser(User user);
	
	public User getUserByEmail(String email);

	public void updateUserResetToken(String email, String resetToken);
}
