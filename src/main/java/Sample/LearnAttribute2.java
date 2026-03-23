package Sample;

import org.testng.annotations.Test;

public class LearnAttribute2 {
	
	@Test(groups = {"smoke"})
	public void signUp() {
		System.out.println("signUp");
	}
	@Test(groups = {"reg"})
	public void login() {
		System.out.println("login");
	}
	@Test(groups = {"sanity"})
	public void searchProduct() {
		System.out.println("searchProduct");
	}

}
