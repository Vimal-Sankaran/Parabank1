package org.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v145.fedcm.model.AccountUrlType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.parabank.utilities.BaseClass;

public class CreateSavingsAccPage extends BaseClass {
    public WebDriver driver;
    public CreateSavingsAccPage(WebDriver driver1) {
        this.driver = driver1;
        PageFactory.initElements(driver, this);
    }
@FindBy(xpath = "//a[contains(text( ), 'Open New Account')]")
    private WebElement openAccountLink;

    @FindBy(id = "type")
    private WebElement selectAccountUrlType;

    @FindBy(id = "fromAccountId")
    private WebElement getTheAccountNumber;

    @FindBy(xpath = "//input[@type='button']")
    private WebElement clickOpenNewAccountButton;

    @FindBy(id = "newAccountId")
    private WebElement newAccountID;

    @FindBy(id = "accountId")
    private WebElement getAccountNumber;

    @FindBy(id = "accountType")
    private WebElement checkAccountType;

    @FindBy(id = "balance")
    private WebElement getBalance;

    @FindBy(id = "availableBalance")
    private WebElement getAvailable;
public void ClickNewAccountButton (){clickOnElement(openAccountLink);}
    public void setSelectAccountUrlType(String value){
    clickOnElement(selectAccountUrlType);
    waitForElementVisible(selectAccountUrlType,10);
    selectDropDownByValue(selectAccountUrlType,value);
    }

    public void clickOpenAccount()  {
    waitForElementVisible(clickOpenNewAccountButton,10);
    waitForElementClickable(clickOpenNewAccountButton,10);
    clickOnElement(clickOpenNewAccountButton);
    }
    public void clickNewAccountid() throws InterruptedException {
    Thread.sleep(3000);
    clickOnElement(newAccountID);}

    public void clickAccountType(){clickOnElement(selectAccountUrlType);}
    public String getaccountnumber(){return getElementText(getAccountNumber);}
    public String getaccounttype(){return getElementText(checkAccountType);}
    public String getaccountbalance(){return getElementText(getBalance);}
    public String getaccountavailabe(){return getElementText(getAvailable);}
}
