

public class Graph {
    public static void main(String[] args){
//        Scanner scanner = new Scanner(System.in);
//        int numNodes = scanner.nextInt();
        boolean[][] mat = new boolean[5][5];

        addEdge(mat, 1, 2, true);
        addEdge(mat, 2, 3, true);
        addEdge(mat, 1, 4, true);


        for(int i = 0; i <= 4; i++){
            System.out.print(i + "->");
            for(int j = 0; j <= 4; j++){
                if(mat[i][j])
                    System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void addEdge(boolean[][] mat, int u, int v, boolean isBiDir){
        mat[u][v] = true;
        if(isBiDir) mat[v][u] = true;
    }





//    public static void addEdge(boolean[][] mat, int u, int v, boolean isBiDir){
//        mat[u][v] = true;
//
//        if(isBiDir){
//            mat[v][u] = true;
//        }
//    }
//
//    public static void main(String[] arg){
//        int v = 4;
//        boolean[][] mat = new boolean[v + 1][v + 1];
//
//        addEdge(mat, 1, 2, true);
//        addEdge(mat, 2, 3, true);
//        addEdge(mat, 1, 4, true);
//
//        for(int i = 0; i <= v; i++){
//            System.out.print(i + "->");
//            for(int j = 0; j <= v; j++){
//                if(mat[i][j] == true) System.out.print(j + " ");
//            }
//            System.out.println();
//        }
//    }
}
