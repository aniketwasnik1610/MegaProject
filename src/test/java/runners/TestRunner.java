package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.DataProvider;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps"},   // ✅ FIXED
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

        // ✅ Disable parallel for stability
        @Override
        @DataProvider(parallel = false)
        public Object[][] scenarios() {
                return super.scenarios();
        }

        @AfterSuite
        public void executeJMeterCLI() {
                System.out.println("=====================================================");
                System.out.println("UI & API COMPLETE. INITIATING JMETER NON-GUI MODE...");
                System.out.println("=====================================================");

                try {
                        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

                        String jmxPath = "src/test/resources/jmeter/LoadTest.jmx";
                        String jtlPath = "target/jmeter_results_" + timestamp + ".jtl";
                        String htmlReportDir = "target/HTML_Dashboard_" + timestamp;

                        // ✅ FIX: wrap paths in quotes (important for Windows)
                        String command = String.format(
                                "jmeter -n -t \"%s\" -l \"%s\" -e -o \"%s\"",
                                jmxPath, jtlPath, htmlReportDir
                        );

                        System.out.println("Executing Command: " + command);

                        ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", command);
                        processBuilder.redirectErrorStream(true);

                        Process process = processBuilder.start();

                        BufferedReader reader = new BufferedReader(
                                new InputStreamReader(process.getInputStream())
                        );

                        String line;
                        while ((line = reader.readLine()) != null) {
                                System.out.println(line);
                        }

                        int exitCode = process.waitFor();

                        if (exitCode == 0) {
                                System.out.println("=====================================================");
                                System.out.println("SUCCESS! HTML Report generated at: " + htmlReportDir);
                                System.out.println("=====================================================");
                        } else {
                                System.err.println("JMETER EXECUTION FAILED. EXIT CODE: " + exitCode);
                        }

                } catch (Exception e) {
                        System.err.println("Failed to execute JMeter: " + e.getMessage());
                        e.printStackTrace();
                }
        }
}