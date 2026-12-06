import java.io.*;
import java.net.*;
import java.util.*;
public class Client{
    public static void main(String args[])throws Exception{
        Socket socket = new Socket("localhost",9876);
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("Enter order of the matrix:");
        int n = sc.nextInt();
        if(n <=0){
            System.out.println("Enter a positive number");
            socket.close();
            sc.close();
            return;
        }
        int[][] matrix = new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                matrix[i][j] = rand.nextInt(50) + 1;
            }
        }
        int type = rand.nextInt(4);
        switch(type){
            case 0:
               for(int i=0;i<n;i++){
                    for(int j=0;j<n;j++){
                        if(i>j){
                            matrix[i][j] = 0;
                        }
                    }
                }
                break;
            case 1:
                for(int i=0;i<n;i++){
                    for(int j=0;j<n;j++){
                        if(i<j){
                            matrix[i][j] = 0;
                        }
                    }
                }
                break;
            case 2:
                for(int i=0;i<n;i++){
                    for(int j=0;j<n;j++){
                        if(i!=j){
                            matrix[i][j] = 0;
                        }
                    }
                }
                break;
            default:
                break;
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
               System.out.print(matrix[i][j] + " "); 
            }
            System.out.println();
        }
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        out.writeInt(n);
        out.writeObject(matrix);
        out.flush();
        DataInputStream in = new DataInputStream(socket.getInputStream());
        String result = in.readUTF();
        System.out.println("Matrix Type:" + result);
        socket.close();
        sc.close();
    }
}
