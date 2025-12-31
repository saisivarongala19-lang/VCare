package com.crm.wecare.organisationtest;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.wecare.genericlibrary.BaseClass;
import com.crm.wecare.genericlibrary.FileUtility;
import com.crm.wecare.genericlibrary.ListenerImplementation;
import com.crm.wecare.genericlibrary.SeleniumUtility;

import objectrepository.HomePage;
import objectrepository.OrganisationPage;

@Listeners(ListenerImplementation.class)
public class CreateOrganisation extends BaseClass {

    @Test
    public void createOrganisationTest() throws IOException {

        HomePage hp = new HomePage(driver);
        hp.getOrgelement().click();

        OrganisationPage op = new OrganisationPage(driver);
        op.getPlusicon().click();
        FileUtility f = new FileUtility();


        String orgName = f.readStringDataFromExcelFile("OrganisationData", 1, 1);
        String email = f.readStringDataFromExcelFile("OrganisationData", 1, 3);
        String industryType = f.readStringDataFromExcelFile("OrganisationData", 1, 13);

        op.getOrgname().sendKeys(orgName);
        op.getPhoneno().sendKeys("9875468574");
        op.getEmailid().sendKeys(email);

        WebElement industryDropdown = op.getIndustrydrop();
        SeleniumUtility sutil = new SeleniumUtility();

        sutil.selectByVisibleText(industryDropdown, industryType);

        op.getBilladd().sendKeys(f.readStringDataFromExcelFile("OrganisationData", 1, 4));
        op.getBillcity().sendKeys(f.readStringDataFromExcelFile("OrganisationData", 1, 5));
        op.getBillstate().sendKeys(f.readStringDataFromExcelFile("OrganisationData", 1, 6));
        op.getBillcountry().sendKeys(f.readStringDataFromExcelFile("OrganisationData", 1, 7));

        op.getShipadd().sendKeys(f.readStringDataFromExcelFile("OrganisationData", 1, 8));
        op.getShipcity().sendKeys(f.readStringDataFromExcelFile("OrganisationData", 1, 9));
        op.getShipcountry().sendKeys(f.readStringDataFromExcelFile("OrganisationData", 1, 11));

        op.getDescription().sendKeys(f.readStringDataFromExcelFile("OrganisationData", 1, 12));

        op.getSavebtn().click();

        String actualHeaderText = op.getOrganisationHeaderText();
        Assert.assertTrue(actualHeaderText.contains(orgName),
                "Organisation creation failed");
    }
}
