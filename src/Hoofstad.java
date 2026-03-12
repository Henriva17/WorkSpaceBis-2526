public class Hoofstad extends Town {
    private String monuments;

    public Hoofstad() {
        super();
        monuments = "ManequinePis";
    }

    // this.nameTown ="Boom";
    public String describe() {
        String rst = super.descibe() + this.monuments + " Wat een moeie Monuments";
        return  rst;
    }
}

