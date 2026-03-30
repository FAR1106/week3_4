import java.util.*;
public class App {
    static void merge(int[] a,int l,int m,int r){
        int[] t=new int[r-l+1];
        int i=l,j=m+1,k=0;
        while(i<=m && j<=r)
            t[k++]=(a[i]<a[j])?a[i++]:a[j++];
        while(i<=m) t[k++]=a[i++];
        while(j<=r) t[k++]=a[j++];
        for(i=l;i<=r;i++) a[i]=t[i-l];
    }
    static void ms(int[] a,int l,int r){
        if(l<r){
            int m=(l+r)/2;
            ms(a,l,m);ms(a,m+1,r);
            merge(a,l,m,r);
        }
    }
    static int part(int[] a,int l,int r){
        int p=a[r],i=l-1;
        for(int j=l;j<r;j++)
            if(a[j]>p){
                i++;int t=a[i];a[i]=a[j];a[j]=t;
            }
        int t=a[i+1];a[i+1]=a[r];a[r]=t;
        return i+1;
    }
    static void qs(int[] a,int l,int r){
        if(l<r){
            int p=part(a,l,r);
            qs(a,l,p-1);qs(a,p+1,r);
        }
    }
    public static void main(String[] args){
        int[] a={500,100,300};
        ms(a,0,a.length-1);
        for(int x:a) System.out.print(x+" ");
        qs(a,0,a.length-1);
        System.out.println();
        for(int x:a) System.out.print(x+" ");
    }
}