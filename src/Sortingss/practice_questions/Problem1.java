package Sortingss.practice_questions;

/*level : easy
* A school is arranging students for a class photo.
You are given an array of student heights.
Use Bubble Sort to sort them in ascending order so the shortest student stands first.

Input Example:
int[] heights = {150, 145, 160, 155, 140}; */
public class Problem1 {
    public static void main(String args[]){
        double heights[] = {55.4,41.2,33.4,110};
        for(int i = 0 ; i < heights.length - 1 ; i ++){
            for(int j = 0 ; j < heights.length - i - 1 ; j++){
                if(heights[j]>heights[j+1]){
                    double temp = heights[j+1];
                    heights[j+1] = heights[j];
                    heights[j] = temp;
                }
            }
        }
        printArr( heights);
    }
    public static void printArr(double heights[]){
        for (int i = 0 ; i  < heights.length  ; i ++){
            System.out.print(heights[i] + "  ");
        }
    }
}
