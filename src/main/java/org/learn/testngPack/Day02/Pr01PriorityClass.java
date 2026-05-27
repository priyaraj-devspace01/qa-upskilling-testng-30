package org.learn.testngPack.Day02;

import org.testng.annotations.Test;

public class Pr01PriorityClass {
    @Test(priority = 3)
    public void registration()
    {
        System.out.println("Registration started");
    }


    @Test(priority = 2)
    public void login()
    {
        System.out.println("login started");
    }

    @Test(priority = 1)
    public void test()
    {
        System.out.println("test started");
    }


    // even if the written order is from bottom to top the test ng give priority based on number -1>0>1>2 ...


    // if in case two methods having the same priority it will go for alphabetical check
    @Test(priority = 1)
    public void aTest2()
    {
        System.out.println("test2 started");
    }

}
