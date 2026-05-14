<!DOCTYPE suite SYSTEM "http://testng.org/testng-1.0.dtd">
<suite name="Selenium Grid Parallel Test Suite" parallel="tests" thread-count="3">
    
    <listeners>
        <listener class-name="org.example.listeners.TestListener"/>
    </listeners>
    
    <!-- Тесты на Chrome -->
    <test name="Chrome Tests on Windows">
        <parameter name="browser" value="chrome"/>
        <classes>
            <class name="org.example.tests.GoogleSearchTest"/>
            <class name="org.example.tests.LoginTest"/>
        </classes>
    </test>
    
    <!-- Тесты на Firefox -->
    <test name="Firefox Tests on Windows">
        <parameter name="browser" value="firefox"/>
        <classes>
            <class name="org.example.tests.GoogleSearchTest"/>
            <class name="org.example.tests.LoginTest"/>
        </classes>
    </test>
    
    <!-- Тесты на Edge -->
    <test name="Edge Tests on Windows">
        <parameter name="browser" value="edge"/>
        <classes>
            <class name="org.example.tests.GoogleSearchTest"/>
            <class name="org.example.tests.LoginTest"/>
        </classes>
    </test>
    
</suite>