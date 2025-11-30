package javaProject;

public class array3 {
    public static void main(String[] args) {
        double []score={75, 80.0, 82, 65, 88, 92,};
        int count=0;

        for(double scores : score){
                if(scores > 80){
                    count++;
                }

            }
        System.out.println(count);
        }

    }

