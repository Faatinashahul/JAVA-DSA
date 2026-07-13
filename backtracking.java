public class backtracking {
    public static void main(String[] args){
        //System.out.println(uniquePaths(3,7));
        boolean[][] maze=new boolean[3][3];
        //maze[1][1]=true;
        //path(maze,"",0,0);
        //pathwithD("",3,3);
        pathAll(maze,"",0,0);
       
    }

    //COUTNING THE WAYS TO REACH FROM START TO BOTTOM
    public static int uniquePaths(int m,int n){
        if(m==1 || n==1){
            return 1;
        }
        int left=uniquePaths(m-1,n);
        int right=uniquePaths(m,n-1);
        return left+right;
    }

    //PRINTING THE PATHS only right and down
    public static void path(boolean[][] maze,String p,int r,int c){
        if(r==maze.length-1 && c==maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(maze[r][c]){
            return;
        }
        if(r<maze.length-1){
            path(maze,p+'D',r+1,c);
        }
        if(c<maze[0].length-1){
            path(maze,p+'R',r,c+1);
        }
    }
    //PRINTING THE PATHS -all paths - should use backtracking else stack overflow
    public static void pathAll(boolean[][] maze,String p,int r,int c){
        if(r==maze.length-1 && c==maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(maze[r][c]){
            return;
        }
        maze[r][c]=true;
        if(r<maze.length-1){
            pathAll(maze,p+'D',r+1,c);
        }
        if(c<maze[0].length-1){
            pathAll(maze,p+'R',r,c+1);
        }
        if(r>0){
            pathAll(maze,p+'U',r-1,c);
        }
        if(c>0){
            pathAll(maze,p+'L',r,c-1);
        }
        maze[r][c]=false;
    }

    //Printing also the diagonal paths 
    public static void pathwithD(String p,int r,int c){
        if(r==1 && c==1){
            System.out.println(p);
            return;
        }
        if(r>1){
            pathwithD(p+'D',r-1,c);
        }
        if(c>1){
            pathwithD(p+'R',r,c-1);
        }
        if(c>1 && r>1){
            pathwithD(p+'C',r-1,c-1);
        }
    }

}
