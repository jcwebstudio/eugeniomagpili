import java.util.*;

public class CustomerTransactionManager {
    static Scanner sc = new Scanner(System.in);

    static boolean cmp(int a, int b, double[] x, boolean asc) {
        return asc ? x[a] > x[b] : x[a] < x[b];
    }

    static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }

    public static void main(String[] args) {
        System.out.println("CUSTOMER TRANSACTION MANAGEMENT");
        System.out.print("Number of customers: ");
        int n = sc.nextInt();
        System.out.print("Number of categories: ");
        int items = sc.nextInt();

        if (n <= 0 || items <= 0) {
            System.out.println("Invalid input!");
            return;
        }

        String[] id = new String[n];
        double[] amount = new double[n];
        double[][] details = new double[n][items];
        int[] index = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Transaction ID: ");
            id[i] = sc.next();
            System.out.print("Total Amount: ");
            amount[i] = sc.nextDouble();
            for (int j = 0; j < items; j++) {
                System.out.print("Category " + (j+1) + ": ");
                details[i][j] = sc.nextDouble();
            }
            index[i] = i;
        }

        System.out.println("1.Bubble 2.Selection 3.Insertion 4.Merge");
        System.out.print("Choose: ");
        int c = sc.nextInt();
        System.out.print("1.Ascending 2.Descending: ");
        boolean asc = sc.nextInt() == 1;

        if (c < 1 || c > 4) {
            System.out.println("Invalid choice!");
            return;
        }

        if (c == 1) {
            for (int i=0; i<n-1; i++)
                for (int j=0; j<n-i-1; j++)
                    if (cmp(index[j],index[j+1],amount,asc))
                        swap(index,j,j+1);
        } else if (c == 2) {
            for (int i=0; i<n-1; i++) {
                int p=i;
                for (int j=i+1; j<n; j++)
                    if (cmp(index[p],index[j],amount,asc)) p=j;
                swap(index,i,p);
            }
        } else if (c == 3) {
            for (int i=1; i<n; i++) {
                int key=index[i], j=i-1;
                while (j>=0 && cmp(index[j],key,amount,asc))
                    index[j+1]=index[j--];
                index[j+1]=key;
            }
        } else {
            Integer[] temp = new Integer[n];
            for (int i=0; i<n; i++) temp[i]=index[i];
            Arrays.sort(temp, (a,b) -> asc ?
                Double.compare(amount[a],amount[b]) :
                Double.compare(amount[b],amount[a]));
            for (int i=0; i<n; i++) index[i]=temp[i];
        }

        System.out.println("\nSORTED TRANSACTIONS");
        for (int i:index)
            System.out.println(id[i]+" - "+amount[i]);

        System.out.println("Program Completed!");
    }
}