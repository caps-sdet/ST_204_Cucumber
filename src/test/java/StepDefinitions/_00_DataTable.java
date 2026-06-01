package StepDefinitions;

import Pages.DialogContent;
import Pages.LeftNav;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;

import java.util.List;

public class _00_DataTable {

    LeftNav ln = new LeftNav();
    DialogContent dc = new DialogContent();


    @And("Click on the Elmenet in LeftNav")
    public void clickOnTheElmenetInLeftNav(DataTable dt) {
        // DataTable-da 1 sutunlu list lazimdir
        List<String> keys = dt.asList(String.class);
        // Her key ucun Pagede olan elementi tapib click etmek ucun dongu
        for (String key : keys) {
//            WebElement el = ln.getWebElement(key);
//            ln.myClick(el);  // ln.myClick(ln.openNewAccount);

            ln.myClick(ln.getWebElement(key));
        }
    }

    @And("Click on the element in Dialog")
    public void clickOnTheElementInDialog(DataTable dt) {
        List<String> keys = dt.asList(String.class); // List
        for (String key : keys) { dc.myClick(dc.getWebElement(key)); }
    }

    @When("User select type element from Dialog")
    public void userSelectTypeElementFromDialog(DataTable dt) {
        // 2 sutunlu listlerin idaresi ucun
        // | accountTypeDwopDown | 0 |

        List<List<String>> rows = dt.asLists(String.class); // Listler
        for (List<String> row : rows){
            String elementKey = row.get(0);
            int index = Integer.parseInt(row.get(1));

            WebElement dd = dc.getWebElement(elementKey); // Selecti tapdiq
            dc.mySelectByIndex(dd,index);
        }
    }
}
