import java.util.Scanner;

public class Main
{
    public static void main (String[] args)
    {
     //Variables Assign a word to a value to be reused
     String sensorID = "TEMP-002";
     String location = "Test Lab";
     //System.in is a keyboard input
     Scanner input = new Scanner(System.in);
     double minTemperatureCelsius = 10.0;
     double maxTemperatureCelsius = 30.0;

     System.out.println("Device Monitor Started");

     //For loop. (=1 Start counter at 1) (<=3 Continue while counter is 3 or less)(++ add 1 after each)
     for(int reading = 1; reading <=3; reading++) {
         System.out.println("Reading " + reading + " of 3");

         //nextDouble() waits for an input and stores it in "temperatureCelsius"
         System.out.println("Enter temperature in °C :");
     //While Loop repeats condition while its true.
     //! means NOT this while loop runs while the input is NOT a number
         while (!input.hasNextDouble())
         {
             System.out.print("Please enter a valid number: ");
             input.next();
         }
         double temperatureCelsius = input.nextDouble();

         System.out.println("Sensor " + sensorID + " ready");
         System.out.println("Temperature: " + temperatureCelsius + " C");
         System.out.println("Location: " + location);

         //Call method
        String temperatureStatus = checkTemperature(
                temperatureCelsius, minTemperatureCelsius, maxTemperatureCelsius
        );
        System.out.println(temperatureStatus);
     }
     input.close();
    }

    //METHOD. This is a block of code that can be called
    //private - used in THIS class
    //static - allows calling directly from "main"
    //void - returns no value
    //String - method must send back a text value
    private static String checkTemperature(
            double temperatureCelsius,
            double minTemperatureCelsius,
            double maxTemperatureCelsius)
    {
        if (temperatureCelsius > maxTemperatureCelsius) {
            return "WARNING: Temperature too high";
        } else if (temperatureCelsius < minTemperatureCelsius) {
            return "WARNING: Temperature too low";
        } else {
            return "Temperature normal";
        }
    }
}
