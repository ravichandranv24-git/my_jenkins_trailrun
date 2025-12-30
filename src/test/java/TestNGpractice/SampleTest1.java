package TestNGpractice;

import org.testng.annotations.Test;

public class SampleTest1 {
@Test
public void sample_m1()
{
int a[] = {1,2,3};
System.out.println(a[5]);
System.out.println("----create----");
}

@Test
public void sample_m3()
{
	System.out.println("----delete-----");
}

@Test(dependsOnMethods = "sample_m1",invocationCount = 2)
public void sample_m2()
{
	System.out.println("-----edit------");
}
}