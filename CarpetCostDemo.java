import java.util.Scanner;
/**
 * This class demonstrates the RoomSIze and CarpetCost class
 * @author April Truong, atruong010@student.sdccd.edu
 * @version v1.1
 * @since 11/16/2025
 */
public class CarpetCostDemo
{
    public static void main(String[]args)
    {
        String name;
        double length, width, cost;
        
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter Room Name: ");
        name = keyboard.nextLine();
        System.out.print("Enter room length: ");
        length = keyboard.nextDouble();
        System.out.print("Enter room width: ");
        width = keyboard.nextDouble();
        System.out.print("Enter cost per square foot: ");
        cost = keyboard.nextDouble();
        
        RoomSize temp = new RoomSize(name,length,width);
        CarpetCost masterRoom = new CarpetCost(temp, cost);
        
        System.out.println(masterRoom);
        
        String var = keyboard.nextLine();
        
        System.out.print("Enter Room Name: ");
        name = keyboard.nextLine();
        System.out.print("Enter room length: ");
        length = keyboard.nextDouble();
        System.out.print("Enter room width: ");
        width = keyboard.nextDouble();
        System.out.print("Enter cost per square foot: ");
        cost = keyboard.nextDouble();
        
        CarpetCost LivingRoom = new CarpetCost(new RoomSize(name,length,width),cost);
        
        System.out.print(LivingRoom);
        
       
    }
}