package com.stepsJobApply;

import java.io.IOException;
import java.util.Map;

import com.baseJobApply.ExcelResource;
import com.baseJobApply.SchoolLogin_Base;
import com.pomjobapply.POM_JobApply;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.apache.poi.EncryptedDocumentException;
import org.junit.Assert;

public class JobApply_Steps extends SchoolLogin_Base {

	POM_JobApply pom_jobapply;

	private static String CRED_FILE = System.getProperty("user.dir") + "/src/test/resources/ResourceFiles/UKTeach_SchoolCredentials.xlsx";

	@Given("the recruiter logs in to UK Teach School using {string} credentials")
	public void the_recruiter_logs_in_to_uk_teach_school_using_credentials(String string) throws EncryptedDocumentException, IOException {


		Map<String, String> data = ExcelResource.getRowData(CRED_FILE, "Sheet1", string);

		pom_jobapply = new POM_JobApply(driver);

		pom_jobapply.navigateToUKTeach();
		pom_jobapply.enterPassCode("Tal-UKTLive@2026!");
		pom_jobapply.handleCookiesPopup();

		pom_jobapply.enterEmailID(data.get("EmailID"));
		pom_jobapply.enterPassword(data.get("Password"));
		pom_jobapply.clkRLog();

	}

	@When("the recruiter views the dashboard")
	public void the_recruiter_views_the_dashboard() {

		pom_jobapply.getUserNameDashBoard();
		pom_jobapply.getTotalJobCount();
		pom_jobapply.getActiveJobCount();
		pom_jobapply.getAppilcationsCount();
		pom_jobapply.clkCreateVcny();

	}

	@When("the recruiter completes the Job Advert Details page using {string} data")
	public void the_recruiter_completes_the_job_advert_details_page_using_data(String string) throws EncryptedDocumentException, IOException {


		Map<String, String> data = ExcelResource.getRowData(CRED_FILE, "Sheet1", string);

		pom_jobapply.openJobAdvertTab();
		pom_jobapply.enterJobTitle(data.get("JobTitle"));

		System.out.println("Job Title entered");

		pom_jobapply.selectLocation(data.get("Location"));
		pom_jobapply.clkAddBtn();
		pom_jobapply.enterJobAdvertText(data.get("JobAdvertText"));
		pom_jobapply.enbJScheckbX();
		pom_jobapply.enableContractType();
		pom_jobapply.enableHours();
		pom_jobapply.enableSector();
		pom_jobapply.enableJobLevel();
		pom_jobapply.enableVacancyType();
		pom_jobapply.enablePhase();
		pom_jobapply.enableSpecialism();

		pom_jobapply.enterSalaryFrom(data.get("SalaryFrom"));
		pom_jobapply.enterSalaryTo(data.get("SalaryTo"));
		pom_jobapply.selectPayPer("Per Year");
		pom_jobapply.enterSalaryDescp(data.get("Salary Description"));
		pom_jobapply.clkSaveCntu();

		System.out.println("CurrentPage URL is: " + driver.getCurrentUrl());
		System.out.println("Excel data: " + data);


	}

	@When("the recruiter completes the Application Method page for an online application using {string} data")
	public void the_recruiter_completes_the_application_method_page_for_an_online_application_using_data(String string) throws EncryptedDocumentException, IOException  {
		Map<String, String> data2 = ExcelResource.getRowData(CRED_FILE, "Sheet1", string);

		pom_jobapply.enableApplicationMethod();
		pom_jobapply.selectOnlForm(data2.get("Online Application Form"));
		pom_jobapply.enterJobScoreC(data2.get("Criteria1 JS"));
		pom_jobapply.selectWorkFlow(data2.get("Application Workflow"));
		pom_jobapply.clkSaveCntu2();

		System.out.println("CurrentPage URL is: " + driver.getCurrentUrl());
		System.out.println("Excel data: " + data2);

	}

	@When("the recruiter selects the options on the Publishing page")
	public void the_recruiter_selects_the_options_on_the_publishing_page() {

		pom_jobapply.enableEnhancedJob();
		pom_jobapply.enableFeaturedJob();
		pom_jobapply.clkPublishAdv1();
		pom_jobapply.clkSchoolPublish();
		pom_jobapply.clkInternalPublish();
		pom_jobapply.clkSavePublish();

		System.out.println("CurrentPage URL is: " + driver.getCurrentUrl());

	}

	@Then("the job is created and its title appears on the Broadcast page")
	public void the_job_is_created_and_its_title_appears_on_the_broadcast_page() {

		pom_jobapply.getJobPostSuccessfully();
		pom_jobapply.clkViewJobUKT();

		System.out.println("CurrentPage URL is: " + driver.getCurrentUrl());

	}

	@When("the recruiter completes the Application Method page for an external application using {string} data")
	public void the_recruiter_completes_the_application_method_page_for_an_external_application_using_data(String string) throws EncryptedDocumentException, IOException {
		
		Map<String, String> data3 = ExcelResource.getRowData(CRED_FILE, "Sheet1", string);

		// no enableApplicationMethod() here: that clicks the ONLINE form radio
		pom_jobapply.enableExternalJob();
		pom_jobapply.enterExURL(data3.get("ExternalURL"));
		pom_jobapply.clkSaveCntu2();

		System.out.println("Excel data: " + data3);
		
	}

	@When("the recruiter completes the Application Method page for an email application using {string} data")
	public void the_recruiter_completes_the_application_method_page_for_an_email_application_using_data(String string) {

		pom_jobapply.enableEmailJob();
		
	}

}