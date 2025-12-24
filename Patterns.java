public class Patterns{

    static void rectangle(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void rghttriangle(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void invertrtri(int n){
        for(int i=0;i<n;i++){
            for(int j=n;j>i;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void rightnumbers(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j +" ");
            }
            System.out.println();
        }
    }

    static void rightsamenumber(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }

    }
    // static void numberpat(int n){
        
    // }
    public static void main(String[] args) {
        int n=5;
        rectangle(n);
        System.out.println("---------------");
        rghttriangle(n);
        System.out.println("---------------");
        invertrtri(n);
        System.out.println("---------------");
        rightnumbers(n);
        System.out.println("---------------");
        rightsamenumber(n);
        System.out.println("---------------");

        
    }
}