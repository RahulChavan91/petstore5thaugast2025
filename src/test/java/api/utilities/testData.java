package api.utilities;

import api.payload.User;

public class testData {

	public User createUserPayload(int id, String username) {

		User user = new User();
		user.setId(id);
		user.setUsername(username);
		user.setFirstName("Rahul");
		user.setLastName("Tambe");
		user.setEmail("T@gmail.com");
		user.setPassword("password");
		user.setPhone("1236589632");
		user.setUserStatus(1);
		return user;
}
	
	
}
