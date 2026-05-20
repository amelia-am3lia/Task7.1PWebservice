package web.service;

import static org.junit.Assert.*;

import org.junit.Test;

public class LoginServiceUnitTest {

	@Test
	public void testcorrectcreds() {
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "2000-12-24";
		
		assertTrue(LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testwrongusername() {
		String username = "user";
		String password = "amelia_pass";
		String dob = "2000-12-24";
		
		assertFalse(LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testlongusername() {
		String username = "username_is_more_than_20_char";
		String password = "amelia_pass";
		String dob = "2000-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testwrongpassword() {
		String username = "amelia";
		String password = "wrong_pass";
		String dob = "2000-12-24";
	
		assertFalse(LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testlongpassword() {
		String username = "amelia";
		String password = "password_is_more_than_20_char";
		String dob = "2000-12-24";
	
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	

	@Test 
	public void testwrongdob() {
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "2002-10-14";
		
		assertFalse(LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testinvaliddatedob()	{
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "20000-15-32";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testtooearlydob()	{
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "1900-01-01";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testwrongdobfuturedate() {
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "2027-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	
	@Test 
	public void testemptyuser() {
		String username = "";
		String password = "amelia_pass";
		String dob = "2000-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testemptypassword() {
		String username = "amelia";
		String password = "";
		String dob = "2000-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testemptydob() {
		String username = "amelia";
		String password = "amelia_pass";
		String dob = "";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testnulluser() {
		String username = null;
		String password = "amelia_pass";
		String dob = "2000-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testnullpassword() {
		String username = "amelia";
		String password = null;
		String dob = "2000-12-24";
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
	
	@Test 
	public void testnulldob() {
		String username = "amelia";
		String password = "amelia_pass";
		String dob = null;
		
		assertThrows(IllegalArgumentException.class,() -> LoginService.login(username, password, dob));
	}
}
