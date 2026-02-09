package Array2D;
import java.util.*;

import static Array2D.transpose2.print;

public class rotateArray {
    public static void main(String[] args) {
        int [][] arr={{1,2,3},{4,5,6},{7,8,9}};
        int m=arr.length;
       // print(arr);
        //transpose
        for (int i = 0; i < m; i++) {
            for (int j = 0; j <=i ; j++) {
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;

            }
        }
       // print(arr);

        //rotate -> reverse each row
        for (int i = 0; i < m; i++) {
           int a=0 ;int b= m-1;
           //swap arr[i][a]and int arr[i][b]
            while(a<b){
                int temp=arr[i][a];
                arr[i][a]=arr[i][b];
                arr[i][b]=temp;
                a++;
                b--;
            }
        }

        //print(arr);
    }
}
