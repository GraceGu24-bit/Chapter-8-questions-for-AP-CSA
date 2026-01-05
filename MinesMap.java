
/**
 * Write a description of class Minesweeper here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.List;
import java.util.ArrayList;
public class MinesMap
{
    public static int[][] bombs;
    public static int width;
    public static int height;
    //10 x 8, 10 bombs
    //18 x 14, 40
    //24 x 20  99
    public static void main(String[] args){
        
    }
    
    public MinesMap(int bomb, int width, int height){
        //List<int[]> bombCoords = new ArrayList<>();
        this.bombs = new int[height][width];
        this.width = width;
        this.height = height;
        
        for(int i =0; i<bomb; i++){
            int y = (int) (Math.random() * height);
            int x = (int) (Math.random() * width);
            int[] coord = {y, x};
            if(this.bombs[y][x] != -1){
                //bombCoords.add(coord);
                this.bombs[y][x] = -1;
                
                for(int j = y-1; j<=y+1; j++){
                    for(int k = x-1; k<=x+1; k++){
                        if(j>=0 && j<height && k>=0 && k<width && !(j==y && k==x) && this.bombs[j][k] != -1){
                            this.bombs[j][k]++;
                        }
                    }
                }
                
                
            }else{
                i--;
            }
        }
        
        
    }
    
    public int Num(int y, int x){
        return bombs[y][x];
    }
 
}