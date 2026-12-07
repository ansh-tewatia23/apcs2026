
/**
 * Write a description of class ArrayDriver here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayDriver
{
    public static void main(String[] args) {
        //Create an array with an initializer list
        int [] scores = {88,72,95,64,91,77,83};
        
        //Create an array with default values
        int[] emptySlots= new int[5];
        
        ArrayToolbox.curveScores(scores, 10);
        //ArrayToolbox.selectionSort(scores);
        ArrayToolbox.insertionSort(scores);
        ArrayToolbox.printArray(scores);
        System.out.println();
        ArrayToolbox.printArray(emptySlots);
        
        //ArrayIndexOutOfBoundsException
        //System.out.println(scores[scores.length]);
        
        
    }
}
