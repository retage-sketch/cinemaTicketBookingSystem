import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static int count= 0;
  static   Scanner s = new Scanner(System.in);


   static void displaySeats(char [][] seats ){
       for (int i = 0; i < seats.length; i++) {
           for (int j = 0; j < seats[i].length; j++) {
               System.out.print(seats[i][j]+" ");
           }
           System.out.println();
       }

   }
   static void bookSeat(char seats[][]){
       int row;
       int coloumn;
       boolean check = false;
       do {

           if (check==true){
               System.out.println("'Invalid Seat.'");
           } check=true;
           System.out.println("ENTER THE SEAT NUMBER");
           System.out.println("entre the number of row ");
            row= s.nextInt();
           System.out.println("enter the number of coloumn");
           coloumn = s.nextInt();

       }while (row>5 || row <1 || coloumn >6 || coloumn <1);
       check=false;
       seats[row-1][coloumn-1]='x';
       System.out.println("booking done");
       count++;
    if (count>24)
       System.out.println("'Almost Full'");

   }
static void cancelSeat(char [][] seats ){
    int row;
    int coloumn;
    boolean check = false;
    do {

        if (check==true){
            System.out.println("'Invalid Seat.'");
        } check=true;
        System.out.println("ENTER THE SEAT NUMBER");
        System.out.println("entre the number of row ");
        row= s.nextInt();
        System.out.println("enter the number of coloumn");
        coloumn = s.nextInt();

    }while (row>5 || row <1 || coloumn >6 || coloumn <1);
    check=false;

    seats[row-1][coloumn-1]='o';

    System.out.println("cancellation done");
    count--;

   }
   static void showmovies(String [] movies ){

       for (int i = 0; i < movies.length; i++) {
           System.out.println(movies[i]);
       }
   }
   static void available(char seats[][] ){
    int available=0;
    int booked=0;

       for (int i = 0; i < seats.length; i++) {
           for (int j = 0; j < seats[i].length; j++) {
               if (seats[i][j]=='o')
                   available++;
               if (seats[i][j]=='x')
                   booked++;


       }
       }
       System.out.println("the number of available seats = "+ available);
       System.out.println("the number of booked seats = "+ booked);
   }


    public static void main(String[] args) {


 char[][] seats = new char[5][6];
 int n;
 int row;
 int coloumn;
 int choice ;
 boolean check=false;
 int r;
 int c;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'o';

            }
            }

        System.out.println("enter the number of the movies");
        n=s.nextInt();
        s.nextLine();
 String[] movieNames=new String[n];

        for (int i = 0; i < n; i++) {
            System.out.println("enter the Name of the movie"+(i+1));
            movieNames[i]=s.nextLine();

        }

        do {

            System.out.println("1. Display Seats\n" +
                    "2. Book Seat\n" +
                    "3. Cancel Booking\n" +
                    "4. Show all movies.\n" +
                    "5. Show number of available and booked seats\n" +
                    "0. Exit");
            System.out.println("please enter  the choice number");
            choice=s.nextInt();
            switch (choice) {
                case 1:
                    displaySeats(seats);
                    break;
                case 2:
                bookSeat(seats);
                break;
                case 3:
                    cancelSeat(seats);
                    break;
                case 4:
                    showmovies(movieNames);
                    break;
                case 5:
                    available(seats);
                    break;
                case 0:
                    System.out.println("goodbye");
                    break;
                default:
                    System.out.println("invalid choice");


            }// switch
        }while (choice !=0);






    }
}