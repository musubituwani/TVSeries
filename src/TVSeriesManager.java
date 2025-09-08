import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

class TVSeries{
    String title;
    String genre;
    int seasons;

    public TVSeries(String title, String genre, int seasons){
        this.title = title;
        this.genre = genre;
        this.seasons = seasons;
    }
    @Override
    public String toString(){
        return "Title: "+title+", Genre: "+genre+", Seasons: "+seasons;
    }
    public String toFileString(){
        return title+ "|"+genre+"|"+seasons;
    }
    public static TVSeries fromFileString(String line){
        String[] parts = line.split("\\|");
        if(parts.length !=3) return null;
        String title = parts[0];
        String genre = parts[1];
        int seasons = Integer.parseInt(parts[2]);
        return new TVSeries(title, genre, seasons);
    }
}

public class TVSeriesManager{
    static final String FILE_NAME = "series.txt";
    static ArrayList<TVSeries> series = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws IOException{
        loadFromFile();
        while(true){
            showMenu();
            int choice = getIntegerInput("Enter your choice: ");
            switch(choice){
                case 1:
                    captureNewSeries();
                    break;
                case 2:
                    searchSeries();
                    break;
                case 3:
                    updateSeries();
                    break;
                case 4:
                    deleteSeries();
                    break;
                case 5:
                    printReport();
                    break;
                case 6:
                    System.out.println("Exiting App!.");
                    return;
                default:
                    System.out.println("Invalid choice.Try again.");
            }
        }
    }
    static void showMenu(){
        System.out.println("\n Latest TV Series");
        System.out.println("1. Capture new series");
        System.out.println("2. Search for a series");
        System.out.println("3. Update a series");
        System.out.println("4. Delete a series");
        System.out.println("5. Print series report");
        System.out.println("6. Exit App!");
    }
    static void captureNewSeries() throws IOException{
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.println("Enter genre");
        String genre = sc.nextLine();
        int seasons = getIntegerInput("Enter number of seasons");

        series.add(new TVSeries(title, genre, seasons));
        System.out.println("Series successfully added");
        saveToFile();
    }
    static void searchSeries(){
        System.out.println("Enter the title of the series");
        String title = sc.nextLine();
        for (TVSeries ser: series){
            if(ser.title.equalsIgnoreCase(title)){
                System.out.println("Found: "+ser);
                return;
            }
        }
        System.out.println("Series not found");
    }
    static void updateSeries() throws IOException{
        System.out.print("Enter the series to update");
        String title = sc.nextLine();
        for(TVSeries ser: series){
            if(ser.title.equalsIgnoreCase(title)){
                System.out.print("Enter the new title: ");
                ser.title = sc.nextLine();
                System.out.println("Enter the new genre: ");
                ser.genre = sc.nextLine();
                ser.seasons = getIntegerInput("Enter new number of seasons");
                saveToFile();
                System.out.println("Series successfully updated");
                return;
            }
        }
        System.out.println("Series not found.");
    }
    static void deleteSeries() throws IOException{
        System.out.println("Enter the series to delete: ");
        String title = sc.nextLine();
        for(int i=0; i<series.size(); i++){
            if(series.get(i).title.equalsIgnoreCase(title)){
                series.remove(i);
                saveToFile();
                System.out.println("Series deleted!");
                return;
            }
        }
        System.out.println("Series not found.");
    }
    static void printReport(){
        System.out.println("\n Series Report");
        if(series.isEmpty()){
            System.out.println("No series captured yet.");
        }else{
            for(TVSeries ser: series){
                System.out.println(ser);
            }
        }
    }
    static int getIntegerInput(String p){
        int input;
        while(true){
            System.out.print(p);
            String line = sc.nextLine();
            input = Integer.parseInt(line);
            return input;
        }
    }
    static void loadFromFile(){
        try(BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))){
            String line;
            while((line = reader.readLine()) != null){
                TVSeries ser = TVSeries.fromFileString(line);
                if(ser != null){
                    series.add(ser);
                }
            }
        }catch(IOException e){
            System.out.println("File not found");
        }
    }
    static void saveToFile(){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))){
            for (TVSeries ser: series){
                writer.write(ser.toFileString());
                writer.newLine();
            }
        }catch(IOException e){
            System.out.println("Error saving data: "+e.getMessage());
        }
    }
}