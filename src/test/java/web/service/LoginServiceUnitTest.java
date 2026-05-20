package web.service;

import static org.junit.Assert.*;

import org.junit.Test;

public class LoginServiceUnitTest {

	@Test
	public void testCorrectCreds() {
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "2000-12-24";
		
		assertTrue(LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testWrongUsername() {
		String username = "user";
		String password = "amelia_pass";
		String dob = "2000-12-24";
		
		assertFalse(LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testLongUsername() {
		String username = "username_is_more_than_20_char";
		String password = "amelia_pass";
		String dob = "2000-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testWrongPassword() {
		String username = "amelia";
		String password = "wrong_pass";
		String dob = "2000-12-24";
	
		assertFalse(LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testLongPassword() {
		String username = "amelia";
		String password = "password_is_more_than_20_char";
		String dob = "2000-12-24";
	
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	

	@Test 
	public void testWrongDob() {
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "2002-10-14";
		
		assertFalse(LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testInvalidDateDob()	{
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "20000-15-32";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testTooEarlyDob()	{
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "1900-01-01";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testWrongDobFutureDate() {
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "2027-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	
	@Test 
	public void testEmptyUser() {
		String username = "";
		String password = "amelia_pass";
		String dob = "2000-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testEmptyPassword() {
		String username = "amelia";
		String password = "";
		String dob = "2000-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testEmptyDob() {
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testNullUser() {
		String username = null;
		String password = "amelia_pass";
		String dob = "2000-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testNullPassword() {
		String username = "amelia";
		String password = null;
		String dob = "2000-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testNullDob() {
		String username = "amelia";
		String password = "amelia_pass";
		String dob = null;
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
}
