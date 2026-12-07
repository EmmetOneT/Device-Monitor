public class Main {
    public static void main (String[] args)
    {
     String sensorID = "TEMP-002";
     String location = "Test Lab";
     double temperatureCelsius = 28.7;

     System.out.println("Device Monitor Started");
     System.out.println("Sensor " + sensorID + " ready");
     System.out.println("Temperature: " + temperatureCelsius + " C");
     System.out.println("Location: " + location);
    }
}
