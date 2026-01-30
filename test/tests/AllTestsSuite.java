package tests;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
    MultiplicarIncompatiblesTest.class,
    Multiplicar3x3Test.class,
    Trasponer3x3Test.class,
    OperacionesCompuestasTest.class
})
public class AllTestsSuite {}
