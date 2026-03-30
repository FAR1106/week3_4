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
    public static void main(String[] args){
        int[] a={12,8,15};
        ms(a,0,a.length-1);
        for(int x:a) System.out.print(x+" ");
        Arrays.sort(a);
        for(int i=a.length-1;i>=0;i--) System.out.print(a[i]+" ");
    }
}