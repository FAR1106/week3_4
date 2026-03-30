public class App {
    public static void main(String[] args){
        int[] a={10,25,50,100};
        int x=30,l=0,h=a.length-1,f=-1,c=-1;

        while(l<=h){
            int m=(l+h)/2;
            if(a[m]<=x){f=a[m];l=m+1;}
            else h=m-1;
        }

        l=0;h=a.length-1;
        while(l<=h){
            int m=(l+h)/2;
            if(a[m]>=x){c=a[m];h=m-1;}
            else l=m+1;
        }

        System.out.println(f+" "+c);
    }
}