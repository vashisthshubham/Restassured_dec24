package utils;

import org.testng.annotations.DataProvider;

public class UserDataProvider {

    @DataProvider(name = "userIds")

    public Object [][] getUserIds() {
        return new Object[][] {
                {2},
             //   {3},
             //   {4}
        };

    }

}
