package test;

import java.lang.reflect.InvocationTargetException;

// Run in a separate JVM because each suite may reset DataStore.
public class TestRunner {
    public static void main(String[] args) {
        int passed = 0, skipped = 0, failed = 0;
        for (String suite : new String[]{"ApplicationTests", "ApprovalTests", "ReportTests", "EvaluationTests"}) {
            try {
                // Let each teammate add a public static run() independently.
                Class.forName("test." + suite).getMethod("run").invoke(null);
                System.out.println("PASS " + suite);
                passed++;
            } catch (ClassNotFoundException missing) {
                System.out.println("SKIP " + suite + " (not compiled yet)");
                skipped++;
            } catch (InvocationTargetException failure) {
                System.err.println("FAIL " + suite);
                failure.getCause().printStackTrace();
                failed++;
            } catch (ReflectiveOperationException | LinkageError | RuntimeException failure) {
                System.err.println("FAIL " + suite + " " + failure);
                failed++;
            }
        }
        System.out.printf("%d passed, %d skipped, %d failed%n", passed, skipped, failed);
        if (failed > 0 || passed == 0 || (skipped > 0 && java.util.Arrays.asList(args).contains("--strict")))
            throw new AssertionError("Incomplete or failing test run");
    }
}
