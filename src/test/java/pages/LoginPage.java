package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	
	private final Page page;
	private final String usernameTextbox="input[name='username']";
	private final String passwordTextbox="input[name='password']";
	private final String loginButton="button[type='submit']";
//	private final String usernameTextbox="getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(\"Username\"))";
//	private final String passwordTextbox="getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(\"Password\"))";
//	private final String loginButton="getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Login\"))";
//	
	public LoginPage(Page page) {
		this.page=page;
	}
	
	public void addUsername(String username) {
		page.fill(usernameTextbox, username);
	}
    public void addPassword(String password) {
    	page.fill(passwordTextbox, password);
	}
    public void clickLoginButton() {
    	page.click(loginButton);
    }
}
