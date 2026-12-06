import java.io.*;
import java.net.*;
public class Server{
    public static void main(String args[]) throws Exception{
        ServerSocket server = new ServerSocket(9876);
        System.out.println("Server is waiting for client");
        Socket socket = server.accept();
        System.out.println("New Client connected");
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
        int n = in.readInt();
        int[][] matrix = (int[][]) in.readObject();
        System.out.println("Received matrix:");
        for(int i =0; i <n; i++){
            for(int j =0; j <n; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        boolean upper=true;
        boolean lower=true;
        boolean diagonal=true;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i>j && matrix[i][j]!=0){
                    upper=false;
                }
                 if(i<j && matrix[i][j]!=0){
                    lower=false;
                }
                 if(i!=0 && matrix[i][j]!=0){
                    diagonal=false;
                }
            }
        }
        String result;
        if(diagonal){
            result = "Diagonal Matrix";
        }
        else if(upper){
            result = "Upper Triangular Matrix";
        }
        else if(lower){
            result = "Lower Traingular Matrix";
        }
        else{
            result = "Normal Matrix";
        }
        System.out.println("Matrix:" + result);
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        out.writeUTF(result);
        socket.close();
        server.close();
    }
}
