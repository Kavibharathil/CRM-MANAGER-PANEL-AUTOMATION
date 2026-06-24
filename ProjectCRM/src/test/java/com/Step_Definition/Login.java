package com.Step_Definition;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Assert;

import com.Pom_Class.Pom_Class;

import io.cucumber.java.en.*;

public class Login extends com.Bass_Class.Base_Class {

	Pom_Class pom = new Pom_Class(driver);

	@Given("user should navigate to the application")
	public void user_should_navigate_to_the_application() {
		browserlaunch();
	}

	@When("User enter valid email {string}")
	public void user_enter_valid_email(String string) {
		sendKey(pom.loginEmailBox, string);
	}

	@When("User enter valid password {string}")
	public void user_enter_valid_password(String string) {
		sendKey(pom.loginPasswordBox, string);
	}

	@When("user click on the login button")
	public void user_click_on_the_login_button() throws InterruptedException {
		jsClick(pom.loginButton);

	}

	@Then("user should logged succesfully")
	public void user_should_logged_succesfully() {
		if (isDisplayed(pom.loginButton)) {
			System.out.println("user is in dashboard page");
		} else {
			System.out.println("Dashboard verification page is failed");

		}

	}

	@When("the user enters username {string} and password {string}")
	public void the_user_enters_username_and_password(String string, String string2) {
		sendKey(pom.loginEmailBox, string2);
		sendKey(pom.loginPasswordBox, string2);
	}

	@Then("clicks the login button")
	public void clicks_the_login_button() throws InterruptedException {
		click(pom.loginButton);

	}

	@When("user click on the payements option")
	public void user_click_on_the_payements_option() throws InterruptedException {
		visibilityOfElementLocated(pom.paymentoption);
		click(pom.paymentoption);
	}

	@When("user click on the search option")
	public void user_click_on_the_search_option() {
		visibilityOfElementLocated(pom.searchoption);
		click(pom.searchoption);
	}

	@When("user enter the valid alphabets {string}")
	public void user_enter_the_valid_alphabets(String string) {
		sendKey(pom.searchoption, string);
		Assert.assertTrue(isDisplayed(pom.searchoption));
		System.out.println("the values are displayed");
	}

	@When("user click the omega services eye icon option")
	public void user_click_the_omega_services_eye_icon_option() {
		jsClick(pom.iconbutton);

		String text = pom.icontext.getText();
		Assert.assertEquals("Invoice Details", text);
	}

	@When("user click add follow up button")
	public void user_click_add_follow_up_button() {
		jsClick(pom.addflowbutton);
	}

	@When("user click the calender option")
	public void user_click_the_calender_option() throws InterruptedException {
		jsClick(pom.calendar);

	}

	@When("user enter the valid date")
	public void user_enter_the_valid_date() throws InterruptedException {
		pom.calendar.clear();

		Jscalandar(driver, 9 - 9 - 2026, pom.calendar);
		Thread.sleep(2000);

	}

	@When("user click the notes bar")
	public void user_click_the_notes_bar() {
		pom.notes.click();
	}

	@When("user enter the valid notes {string}")
	public void user_enter_the_valid_notes(String string) {
		sendKey(pom.notes, string);
	}

	@Then("user click the cancel button")
	public void user_click_the_cancel_button() {
		click(pom.cancel);
	}

	@Then("user click the close button1")
	public void user_click_the_close_button1() {
		jsClick(pom.close);
	}
	@When("user click on the support button")
	public void user_click_on_the_support_button() {
	    click(pom.supportbutton);
	}

	@When("user click on open cart")
	public void user_click_on_open_cart() {
		click(pom.opencart);
	}

	@When("user click on the in progress cart and resolved cart")
	public void user_click_on_the_in_progress_cart_and_resolved_cart() {
		jsClick(pom.inprogress);
		jsClick(pom.resolved);
	}

	@When("user click on the high priority cart")
	public void user_click_on_the_high_priority_cart() {
		jsClick(pom.highprioritycart);
	}

	@When("user click on the search icon and enter the valid name")
	public void user_click_on_the_search_icon_and_enter_the_valid_name() {
		jsClick(pom.search);

	}

	@When("user click the all status dropdown button")
	public void user_click_the_all_status_dropdown_button() throws InterruptedException {
		jsClick(pom.dropdown2);
		Thread.sleep(3000);
		singleSelectDropdown(pom.dropdown2, "All Status");
	}

	@When("user click the open dropdown button and in progress button")
	public void user_click_the_open_dropdown_button_and_in_progress_button() {
		singleSelectDropdown(pom.dropdown2, "In Progress");
	}

	@Then("user click the onhold dropdoen button and resolved button")
	public void user_click_the_onhold_dropdoen_button_and_resolved_button() {
		singleSelectDropdown(pom.dropdown2, "Onhold");
		singleSelectDropdown(pom.dropdown2, "Resolved");
	}

}