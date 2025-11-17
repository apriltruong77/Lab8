
/**
 * Finds the cost of the carpet
 * @author April Truong, atruong010@student.sdccd.edu
 * @version v1.1
 * @since 11/16/2025
 */
public class CarpetCost
{
    private RoomSize size;
    private double costPerSqFt;

    /**
     * Constructor for objects of class CarpetCost
     * @param area The RoomSize object
     * @param cost The cost of the carpet per square feet
     */
    public CarpetCost(RoomSize area, double cost)
    {
        costPerSqFt = cost;
        //create a new RoomSize object as an argument to the copy constructor
        size = new RoomSize(area);
    }

    /**
     * Calculates the total cost of carpet
     * @return the cost of the carpet
     */
    public double getCost()
    {
        return size.getArea()*costPerSqFt;
    }

    /**
     * Creates a string representing the object
     * @return A string with the room's cost per square feet and total cost of the carpet
     */
    public String toString()
    {
        String str = String.format("%s\nThe cost per sq ft is: $%.2f\nThe total cost is: $%,.2f\n", size.toString(), costPerSqFt, getCost());
        return str;
    }
}