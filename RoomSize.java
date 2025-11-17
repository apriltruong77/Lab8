
/**
 * This class finds the room size of a room
 * @author April Truong, atruong010@student.sdccd.edu
 * @version v1.1
 * @since 11/16/2025
 */
public class RoomSize
{
    private String name;
    private double length;
    private double width;

    /**
     * Constructor for objects of class RoomSize
     * @param inName the name of the room
     * @param inLength the length of the room
     * @param inWidth the width of the room
     */
    public RoomSize(String inName, double inLen, double inWidth)
    {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /**
     * Copy Constructor
     * @param object2 The object to copy
     */
    public RoomSize(RoomSize object2)
    {
        name = object2.name;
        length = object2.length;
        width = object2.width;
    }

    /**
     * Calculates the area of the rectangle
     * @return the area
     */
    public double getArea()
    {
        return width*length;
    }

    /**
     * Returns a string of the room name, length, width, and area
     * @return A string with the room's name, length, width, and area
     */
    public String toString()
    {
        String str = "\nRoom Name: " + name + "\nLength: " + length + "\nWidth: " + width + "\nArea: " + getArea();
        return str;
    }

}