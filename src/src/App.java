public class App {
    public static void main(String[] args){
        String[] a={"B","A","B","C"};
        String t="B";

        for(int i=0;i<a.length;i++)
            if(a[i].equals(t)){System.out.println(i);break;}

        java.util.Arrays.sort(a);
        int l=0,h=a.length-1;
        while(l<=h){
            int m=(l+h)/2;
            if(a[m].equals(t)){System.out.println(m);break;}
            else if(a[m].compareTo(t)<0) l=m+1;
            else h=m-1;
        }
    }
}