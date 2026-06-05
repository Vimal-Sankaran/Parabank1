package org.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import org.parabank.helpers.EntityHelper;
import org.parabank.pages.CreateSavingsAccPage;
import org.parabank.utilities.BaseClass;
import org.parabank.utilities.ConfigReader;
import org.parabank.helpers.Account;

public class CreatSavingsAccPageSteps extends BaseClass {
    CreateSavingsAccPage createSavingsAccPage;
    EntityHelper entityHelper;
    ConfigReader configReader;
    public CreatSavingsAccPageSteps(){
        createSavingsAccPage = new CreateSavingsAccPage(driver);
        entityHelper = new EntityHelper();
        configReader = new ConfigReader();
    }
    @Given("I create savings account{string} and savingaccunt details in json{string}")
    public void createSavingAccount(String value,String id) throws InterruptedException {
        createSavingsAccPage.ClickNewAccountButton();
//        createSavingsAccPage.setSelectAccountUrlType(value);
        createSavingsAccPage.clickOpenAccount();
        createSavingsAccPage.clickNewAccountid();
        Account account = new Account();
        account.setAccountNumber(createSavingsAccPage.getaccountnumber());
        account.setAccountType(createSavingsAccPage.getaccounttype());
        account.setBalance(createSavingsAccPage.getaccountbalance());
        account.setAvailableBalance(createSavingsAccPage.getaccountavailabe());
        entityHelper.addAccountById(id,account);
    }
}
