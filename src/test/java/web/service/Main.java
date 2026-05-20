package web.service;

public class Main {
	
	public static void main(String[] args) {
		
		LoginServiceTest myTestingClass = new LoginServiceTest();
		
		myTestingClass.testLoginSuccess();

		myTestingClass.testLoginSuccess();
		myTestingClass.testBelowMinUserFail();
		myTestingClass.testMinlUserFail();
		myTestingClass.testAboveMinUserFail();
		myTestingClass.testMiddleUserFail();
		myTestingClass.testBelowMaxUserFail();
		myTestingClass.testMaxUserFail();
		myTestingClass.testAboveMaxUserFail();
		
		myTestingClass.testBelowMinPasswordFail();
		myTestingClass.testMinPasswordFail();
		myTestingClass.testAboveMinPasswordFail();
		myTestingClass.testMiddlePasswordFail();
		myTestingClass.testBelowMaxPasswordFail();
		myTestingClass.testMaxPasswordFail();
		myTestingClass.testAboveMaxPasswordFail();
		
		myTestingClass.testBelowMinDOBFail();
		myTestingClass.testMinDOBFail();
		myTestingClass.testAboveMinDOBFail();
		myTestingClass.testMiddleDOBFail();
		myTestingClass.testBelowMaxDOBFail();
		myTestingClass.testMaxDOBFail();
		myTestingClass.testAboveMaxDOBFail();
	}
}