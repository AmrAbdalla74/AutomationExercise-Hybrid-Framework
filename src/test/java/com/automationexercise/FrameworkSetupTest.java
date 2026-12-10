package com.automationexercise;

import org.testng.annotations.Test;
import org.testng.Assert;

public class FrameworkSetupTest {

    @Test
    public void shouldRunOnJava21() {
        int javaVersion = Runtime.version().feature();
        Assert.assertEquals(javaVersion, 21, "Tests must run on Java 21");
    }
}
