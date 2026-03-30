import java.util.*;
public class App {
    public static void main(String[] args){
        int[] a={80,20,50};

        for(int i=0;i<a.length-1;i++)
            for(int j=0;j<a.length-i-1;j++)
                if(a[j]>a[j+1]){
                    int t=a[j];a[j]=a[j+1];a[j+1]=t;
                }

        for(int x:a) System.out.print(x+" ");

        for(int i=1;i<a.length;i++){
            int key=a[i],j=i-1;
            while(j>=0 && a[j]<key){
                a[j+1]=a[j];j--;
            }
            a[j+1]=key;
        }

        System.out.println();
        for(int x:a) System.out.print(x+" ");
    }
}