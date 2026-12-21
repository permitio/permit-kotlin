import java.nio.file.Path;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;

/** Require real JUnit test results before accepting the Gradle build. */
final class CheckTests {
    public static void main(String[] reports) throws Exception {
        var factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
        var parser = factory.newDocumentBuilder();
        long total = 0;
        for (var report : reports) {
            var suite = parser.parse(Path.of(report).toFile()).getDocumentElement();
            int tests = suite.getElementsByTagName("testcase").getLength();
            if (!suite.getTagName().equals("testsuite")
                    || !Integer.toString(tests).equals(suite.getAttribute("tests"))) {
                throw new IllegalStateException("Invalid JUnit test count in " + report);
            }
            for (var field : new String[] {"skipped", "errors", "failures"}) {
                if (!"0".equals(suite.getAttribute(field))) {
                    throw new IllegalStateException("Check JUnit " + field + " in " + report);
                }
            }
            total += tests;
        }
        if (total == 0) {
            throw new IllegalStateException("Gradle did not report any executed tests.");
        }
        System.out.println("Verified " + total + " passing Kotlin tests.");
    }
}
