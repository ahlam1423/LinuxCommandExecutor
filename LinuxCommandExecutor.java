import java.io.BufferedReader;
import java.io.InputStreamReader;

public class LinuxCommandExecutor {

    public static void executeCommand(String command) {
        ProcessBuilder processBuilder = new ProcessBuilder();
        
        // This configures the builder to run the command inside the Linux Bash shell
        processBuilder.command("bash", "-c", command);

        try {
            Process process = processBuilder.start();

            // Read the output from the executed Linux command
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            String line;
            System.out.println("--- Output of '" + command + "' ---");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            // Wait for the process to complete and check the exit code
            int exitCode = process.waitFor();
            System.out.println("\nProcess exited with code: " + exitCode);

        } catch (Exception e) {
            System.err.println("Error executing command: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Example 1: List all files in detailed format
        executeCommand("ls -la");
        
        System.out.println("\n=====================================\n");
        
        // Example 2: Check current working directory path
        executeCommand("pwd");
    }
}
