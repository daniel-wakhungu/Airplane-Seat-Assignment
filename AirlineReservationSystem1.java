import java.util.Scanner;

public class AirlineReservationSystem1
{
  private static final int TOTAL_SEATS = 10;
  private static final boolean[] seats = new boolean[TOTAL_SEATS];
  private static int choice;
  private static int seatCount = 1;
  private static final  Scanner input = new Scanner(System.in);

  public static void main(String[] args)
  {
    
    while (seatCount <= 10)
    {
      System.out.print("Please type 1 for First Class\nPlease type 2 for Economy\n");
      choice = input.nextInt();

      while (choice < 1 || choice > 2)
      {
        System.out.print("Invalid input!\nTry again.\nPlease type 1 for First Class\nPlease type 2 for Economy\n");
        choice = input.nextInt();
      }

      if (choice == 1)
      {
        firstClass();
      }

      if (choice == 2)
      {
        economy();
      }
      
      if (seatCount == 11)
         System.out.println("The plane is full.");
    }
  }

  private static void firstClass()
  {
    int seatNumber = 0;
    for (int i = 0; i <= 4; i++)
    {
      if (seats[i] == false)
      {
        seats[i] = true;
        seatNumber = i + 1;
        break;
      }
      else
      {
        seatNumber = 0;
      }
    }
      
    if (seatNumber > 0)
    {
      System.out.printf("%n%s%n%s%d%n%s%n%n", "Boarding pass","Seat Number: ", seatNumber, "Section: First Class");
      seatCount++;
    }
    else
    {
      System.out.println("First Class section is full.\nWould you like to be placed in Economy section? (1 = Yes, 2 = No)");
      int alt = input.nextInt();

      while (alt < 1 || alt > 2)
      {
        System.out.println("Invalid input!");
        System.out.print("Try again: ");
        alt = input.nextInt();
      }

      if (alt == 1)
      {
        economy();
      }
      else
      {
        System.out.println("Next flight leaves in 3 hours.\n");
      }
    }
  }

  private static void economy()
  {
    int seatNumber = 0;
    for (int i = 5; i <= 9; i++)
    {
      if (seats[i] == false)
      {
        seatNumber = i + 1;
        seats[i] = true;
        break;
      }
      else
      {
        seatNumber = 0;
      }
    }

    if (seatNumber > 0)
    {
      System.out.printf("%n%s%n%s%d%n%s%n%n", "Boarding pass","Seat Number: ", seatNumber, "Section: Economy");
      seatCount++;
    }
    else
    {
      System.out.println("Economy section is full.\nWould you like to be placed in First class section? (1 = Yes, 2 = No)");
      int alt = input.nextInt();

      while (alt < 1 || alt > 2)
      {
        System.out.println("Invalid input!");
        System.out.print("Try again: ");
        alt = input.nextInt();
      }

      if (alt == 1)
      {
        firstClass();
      }
      else
      {
        System.out.println("Next flight leaves in 3 hours.\n");
      }
    }
  }
}