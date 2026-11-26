import java.util.Scanner;

class q002 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());//n個の整数

        int[] x = new int[n+1];
            x[0] = 0;
        int[] y = new int[n+1];
            y[0] = 0;

        String line = sc.nextLine();
        for (int i = 0; i < n; i++){
            char c = line.charAt(i);//0番目から一文字ずつ取り出す
            switch (c){
                case 'R':
                    x[i+1] = x[i]+1;
                    y[i+1] = y[i];
                    break;
                case 'L':
                    x[i+1] = x[i]-1;
                    y[i+1] = y[i];        
                    break;
                    //
                case 'U':
                    y[i+1] = y[i]+1;
                    x[i+1] = x[i];
                    break;
                case 'D':
                    y[i+1] = y[i]-1;
                    x[i+1] = x[i];
                    break;
            }
        }
            for (int i = 0; i < n+1; i++){
                int X = x[i];
                int Y = y[i];
                for (int j = i+1; j < n+1; j++){
                    int A = x[j];
                    if (X == A){
                        int B = y[j];
                        if (Y == B){
                        System.out.println("Yes");
                        return;
                        }
                        }
                }
            }
            System.out.println("No");   
       }    

            }