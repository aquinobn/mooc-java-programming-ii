public class Bot extends Player{
    
    public Bot(String name){
        super(name);
    }

    @Override
    public void play(){
        System.out.print("BOT: ");
        super.play();
    }

    public void addMove(String move) {
        
    }

}
