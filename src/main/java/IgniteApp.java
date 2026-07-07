import org.apache.ignite.client.IgniteClient;
import java.util.Random;

public class IgniteApp {
    public static void main(String[] args) {
        System.out.println("Starting Apache Ignite 3 Thin Client...");


        try (IgniteClient client = IgniteClient.builder()
                .addresses("127.0.0.1:10800")
                .build()) {

            System.out.println("\n" +
                    "Successfully Connected to Apache Ignite");


            client.sql().execute(null, "DROP TABLE IF EXISTS Subscriber");
            client.sql().execute(null,
                    "CREATE TABLE Subscriber (" +
                            "customerId INT PRIMARY KEY, " +
                            "dataUsage INT, " +
                            "smsUsage INT, " +
                            "callUsage INT)"
            );
            System.out.println(">>> The Subscriber table was reset and recreated.");


            System.out.println("\n>>> 5 Sample Subscribers Are Being Added to the Database...");
            for (int i = 1; i <= 5; i++) {
                client.sql().execute(null,
                        "INSERT INTO Subscriber (customerId, dataUsage, smsUsage, callUsage) VALUES (?, 0, 0, 0)",
                        i
                );
            }


            System.out.println("Usage simulation is starting");
            Random random = new Random();

            for (int i = 1; i <= 5; i++) {

                var resultSet = client.sql().execute(null, "SELECT dataUsage, smsUsage, callUsage FROM Subscriber WHERE customerId = ?", i);
                if (resultSet.hasNext()) {
                    var row = resultSet.next();


                    int currentData = row.intValue("dataUsage") + random.nextInt(500);
                    int currentSms = row.intValue("smsUsage") + random.nextInt(100);
                    int currentCall = row.intValue("callUsage") + random.nextInt(300);


                    client.sql().execute(null,
                            "UPDATE Subscriber SET dataUsage = ?, smsUsage = ?, callUsage = ? WHERE customerId = ?",
                            currentData, currentSms, currentCall, i
                    );
                }
            }
            System.out.println("Simulation and update processes have been completed.");


            System.out.println("\n================ CONSOLE VERIFICATION (CURRENT STATUS) ================");
            var finalResult = client.sql().execute(null, "SELECT * FROM Subscriber ORDER BY customerId");

            while (finalResult.hasNext()) {
                var row = finalResult.next();
                System.out.printf("Abone No: %d | Data: %d MB | SMS: %d Adet | Konuşma: %d Dk%n",
                        row.intValue("customerId"),
                        row.intValue("dataUsage"),
                        row.intValue("smsUsage"),
                        row.intValue("callUsage")
                );
            }
            System.out.println("===============================================================");

        } catch (Exception e) {
            System.err.println("!!! An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}