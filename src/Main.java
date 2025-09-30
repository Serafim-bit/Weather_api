import java.util.Scanner;

public class Main {
    Scanner scanner = new Scanner(System.in);
    private WeatherService weatherService = this.weatherService = new WeatherService();;

    boolean a = true;

    public void start(){
        while(a) {
            printMenu();
            int mode = scanner.nextInt();
            scanner.nextLine();
            switch (mode) {
                case 1:
                    getWeatherCity();
                    a = false;
                    break;

                case 2:
                    return;
                default:
                    System.out.println("wrong data, try again");
            }
        }
    }

    public void printMenu(){
        System.out.println("Hello, this is weather app");
        System.out.println("Choose the mode:");
        System.out.println("1. Choose a city");
        System.out.println("2. Exit");
    }

    private void getWeatherCity(){
        System.out.println("Input city");
        String city = scanner.nextLine();
        try {
            String json = weatherService.getWeatherByCity(city);
            WeatherData data = WeatherData.fromJson(json);
            System.out.println(data);
        }
        catch (Exception e){
            System.out.println("Exception " + e);
        }
    }
    public static void main(String[] args) {
        Main app = new Main();
        app.start();
    }
}