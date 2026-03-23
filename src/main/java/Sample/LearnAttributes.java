package Sample;

import org.testng.annotations.Test;

public class LearnAttributes {
  
	@Test
	public void signUp() {
		System.out.println("signUp");
	}
	@Test(dependsOnMethods = {"signUp"})
	public void login() {
		System.out.println("login");
	}
	@Test(dependsOnMethods = {"login"})
	public void searchProduct() {
		System.out.println("searchProduct");
	}
	@Test(dependsOnMethods = {"searchProduct"})
	public void addToCart() {
		System.out.println("addToCart");
	}
	@Test(dependsOnMethods = {"addToCart"})
	public void signOut() {
		System.out.println("signOut");
	}
}
