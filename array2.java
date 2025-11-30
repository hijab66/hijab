package javaProject;

public class array2 {
    public static void main(String[] args) {
        int[] values={5, 10, 15, 20, 25};
        int sum=0;
        for(int numbers:values){
            sum+=numbers;
            }
        int average=(int)sum/values.length;
        System.out.println("the average is: " + average);

        }

    }

