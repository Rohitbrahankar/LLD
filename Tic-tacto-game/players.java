public class players {
    
   public String pname;
   public playingpices pices;
    public players(String pname, playingpices crossPiece) {
        this.pname = pname;
        // Option A: cast (only works if playingpicesX is a subtype of playingpices)
        this.pices =  crossPiece;

        // Option B (recommended): change the constructor parameter to playingpices and keep simple assignment:
        // public players(String pname, playingpices crossPiece) {
        //     this.pname = pname;
        //     this.pices = crossPiece;
        // }
    }
    public String getPname() {
        return pname;
    }
    public playingpices getPices() {
        return pices;
    }
    public void setPices(playingpices pices) {
        this.pices = pices;
    }   
    public void setPname(String pname) {
        this.pname = pname;
    }


}