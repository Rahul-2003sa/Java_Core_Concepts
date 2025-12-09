package Testcases;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

// JUnit 5 suite
@Suite
@SelectClasses({ Demo.class, Muldiv.class })

public class AllTests {
	// This class stays empty, it only holds the annotations
}
