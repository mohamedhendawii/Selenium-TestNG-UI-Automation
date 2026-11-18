package main;
import EdgesFramework.SeleniumFrameWork;
import org.openqa.selenium.By;


public class App {
    public static final String TestURL="https://the-internet.herokuapp.com/login";
    public static void main (String[] args)
    {
        By usernameLocator        = By.id("username");
        By passwordLocator        = By.id("password");
        By buttonLocator          = By.cssSelector(".radius > i");
        By SucessLoginTagLocator  = By.cssSelector(".flash");
        String correcUsername ="tomsmith";
        String correctPassword ="SuperSecretPassword!";
        SeleniumFrameWork myFramework = new SeleniumFrameWork();
        myFramework.Edges_initializeBrowser();
        myFramework.Edges_navigateToURL(TestURL);
        myFramework.Edges_explicitWait(usernameLocator, 10);
        myFramework.Edges_sendKeys(usernameLocator,correcUsername);
        myFramework.Edges_explicitWait(passwordLocator, 10);
        myFramework.Edges_sendKeys(passwordLocator,correctPassword);
        myFramework.Edges_explicitWait(buttonLocator, 10);
        myFramework.Edges_click(buttonLocator);
        myFramework.Edges_explicitWait(SucessLoginTagLocator, 10);
        System.out.println(myFramework.Edges_getText(SucessLoginTagLocator));
        
    }
}
