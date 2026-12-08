public class Main {
    public static void main (String[] args)
    {
     String sensorID = "TEMP-002";
     String location = "Test Lab";
     double temperatureCelsius = 20.0;
     double minTemperatureCelsius = 10.0;
     double maxTemperatureCelsius = 30.0;

     System.out.println("Device Monitor Started");
     System.out.println("Sensor " + sensorID + " ready");
     System.out.println("Temperature: " + temperatureCelsius + " C");
     System.out.println("Location: " + location);

     if (temperatureCelsius > maxTemperatureCelsius)
     {
         System.out.println("WARNING: Temperature too high");
     }
     else if (temperatureCelsius < minTemperatureCelsius)
     {
         System.out.println("WARNING: Temperature too low");
     }
     else
     {
         System.out.println("Temperature normal");
     }
    }
}
