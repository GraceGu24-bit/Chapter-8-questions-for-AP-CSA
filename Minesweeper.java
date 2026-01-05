
/**
 * Write a description of class Minesweeper here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
import java.util.Arrays;
public class Minesweeper
{
    static char[][] playerView;
    static MinesMap map;
    static int[][] directions = {{-1,0}, {1,0}, {0,-1}, {0,1}, {-1,-1}, {-1,1}, {1,-1}, {1,1}};
    static int toReveal;
    //10 x 8, 10 bombs
    //18 x 14, 40
    //24 x 20  99
    
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to minesweeper!");
        System.out.println("Please choose your difficulty level: easy   medium   hard");
        System.out.println("Type   quit   at any time to leave");
        int width = 0;
        int height = 0;
        int bombs = 0;
        
        while(true){
            String level = scan.nextLine();
            if(level.equals("easy")){
                width = 10;
                height = 8;
                bombs = 10;
                break;
            }else if(level.equals("medium")){
                width = 18;
                height = 14;
                bombs = 40;
                break;
            }else if(level.equals("hard")){
                width = 24;
                height = 20;
                bombs = 99;
                break;
            }else if(level.equals("quit")){
                return;
            }else{
                System.out.println("That's not a difficulty. Try again.");
            }
        }
        
        toReveal = width*height-bombs;
        
         //bomb, width then height
        map = new MinesMap(bombs,width,height);
        playerView = new char[height][width];
        for(char[] i : playerView){
            Arrays.fill(i, '?');
        }
        
        System.out.println("Enter input in this format: open / flag y x");
        System.out.println("Make sure each part is separated by a space");
        System.out.println("Note: the flag is printed as an exclamation mark. If you try to flag a flag, it gets unflagged");
        System.out.println();
        
        while(true){
            print();
            System.out.print("Put stuff in: ");
            String str = scan.nextLine();
            System.out.println();
            
            if(str.equals("quit")){
                return;
            }
            
            if(!checker(str)){
                System.out.println("Input invalid. Try again");
                continue;
            }
            
            String[] arr = str.split(" ");
            if(arr[0].equals("flag")){
                if(playerView[Integer.parseInt(arr[1])][Integer.parseInt(arr[2])] == '#'){
                    playerView[Integer.parseInt(arr[1])][Integer.parseInt(arr[2])] = '?';
                }else{
                playerView[Integer.parseInt(arr[1])][Integer.parseInt(arr[2])] = '#';
                }
            }else{
                int y = Integer.parseInt(arr[1]);
                int x = Integer.parseInt(arr[2]);
                if(map.Num(y,x) == -1){
                    System.out.println("You blew up!");
                    loser();
                    break;
                }
                
                if(map.Num(y,x) == 0){
                    bigBlock(y, x);
                }else{
                    playerView[y][x] = ' ';
                    toReveal--;
                }
                
            }
            
            if(toReveal == 0){
                System.out.println("You won!");
                break;
            }
            
        }
        
       
    }
    
    public static void print(){
        System.out.print("   ");
        for(int i = 0; i<playerView[0].length; i++){
            if(i<10){
            System.out.print(i + "  ");
            }else{
            System.out.print(i + " ");
            }
        }
        
        System.out.println();
        
        for(int i = 0; i<playerView.length; i++){
            if(i<10){
            System.out.print(i + "  ");
            }else{
            System.out.print(i + " ");
            }
            
            for(int j = 0; j<playerView[0].length; j++){
                if(playerView[i][j] == ' '){
                    System.out.print(map.Num(i,j) + "  ");
                }else{
                    System.out.print(playerView[i][j] + "  ");
                }
            }
            
            System.out.println();
        }
    }
    
    public static void loser(){
        System.out.print("  ");
        for(int i = 0; i<playerView[0].length; i++){
            if(i<10){
            System.out.print(i + "  ");
            }else{
            System.out.print(i + " ");
            }
        }
        
        System.out.println();
        
        for(int i = 0; i<playerView.length; i++){
            if(i<10){
            System.out.print(i + "  ");
            }else{
            System.out.print(i + " ");
            }
            for(int j = 0; j<playerView[0].length; j++){
                if(map.bombs[i][j] == -1){
                    System.out.print("@  ");
                }else if(map.bombs[i][j] == 0){
                    System.out.print("   ");
                }else{
                    System.out.print(map.bombs[i][j] + "  ");
                }
            }
            
            System.out.println();
        }
    }
    
    public static boolean checker(String input){
        String[] beep = input.split(" ");
        if(!beep[0].toLowerCase().equals("flag") && !beep[0].toLowerCase().equals("open")){
            return false;
        }
        
        int c;
        int d;
        
        try{
            c = Integer.parseInt(beep[1]);
            d = Integer.parseInt(beep[2]);
        }catch(Exception e){
            return false;
        }
        
        if(c < 0 || c >= map.height || d < 0 || d >= map.width || playerView[c][d] == ' '){
            return false;
        }
        
        return true;
    }
    
    public static void bigBlock(int y, int x){
        int a = map.Num(y,x);
        if(a > 0){
            playerView[y][x] = ' ';
            toReveal--;
        }else if(a==0){
            playerView[y][x] = ' ';
            toReveal--;
            for(int i = 0; i<8; i++){
                if(y+directions[i][0] >= 0 && y+directions[i][0] < map.height && x+directions[i][1] >= 0 && x+directions[i][1] < map.width && playerView[y+directions[i][0]][x+directions[i][1]] != ' '){
                    bigBlock(y+directions[i][0], x+directions[i][1]);
                }
            }
        }
    }
    
    //do a reveal the big blocks thing: edges are numbers
    //a bomb is @
    //
}