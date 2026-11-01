package Module2_1;

public class Television {
    private int channel;

    public Television() {
        this.channel = 1;
    }

    public int getChannel() {
        int currentChannel = this.channel;  // save the current channel\
        this.channel++; // increase 1 channel after everytime
        if (this.channel > 10) {
            this.channel = 1;  //comeback to 1 if reach over 10
        }
        return currentChannel;
    }
}
