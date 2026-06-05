package org.parabank.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.parabank.helpers.Customer;
import org.parabank.helpers.EntityHelper;
import org.parabank.pages.Billpaymentpage;
import org.parabank.pages.Updatecontactdetails;
import org.parabank.utilities.BaseClass;
import org.parabank.utilities.ConfigReader;

//import static com.sun.tools.doclint.Entity.ne;

public class Updatecontactdetailssteps extends BaseClass {
    Updatecontactdetails Updatecontactdetails;
    EntityHelper entityHelper;
    ConfigReader configReader;
    public Updatecontactdetailssteps(){
        Updatecontactdetails=new Updatecontactdetails(driver);
        entityHelper=new EntityHelper();
        configReader=new ConfigReader();
    }

    @Given("I click Update Contact information link")
    public void setUpdateContactInfoPage(){Updatecontactdetails.clickUpdateContactLink();}
    @And("I update the address{string} and phone{string}")
    public void setAddressPhone(String value,String value1){
        Updatecontactdetails.setAddress(value);
        Updatecontactdetails.setPhone(value1);
    }
    @And("I click update profile button")
    public void clickUpdateProfile(){Updatecontactdetails.clickUpdateProfile();}

    @Then("I validate the update message")
    public void validateProfileUpdateMsg(){
        System.out.println(Updatecontactdetails.getUpdateProfileMsg());
        System.out.println("Your updated address and phone number have been added to the system. ");
        assertEquals(Updatecontactdetails.getUpdateProfileMsg(),"Your updated address and phone number have been added to the system. ","Validation success");
    }

    @And("I update customer info in Json{string}")
    public void setUpdateContactPage(String id){
        Updatecontactdetails.clickUpdateContactLink();
        Customer customer=new Customer();
        customer.setFirstName(Updatecontactdetails.getFirstName());
        customer.setPhoneNumber(Updatecontactdetails.getPhone());
        customer.setCity(Updatecontactdetails.getCity());
        customer.setState(Updatecontactdetails.getState());
        customer.setAddress(Updatecontactdetails.getAddress());
        customer.setZipCode(Updatecontactdetails.getZipCode());
        Updatecontactdetails.clickUpdateProfile();
        entityHelper.updateCustomerDetails(id,customer);
    }
}