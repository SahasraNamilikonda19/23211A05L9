package Stage1;
import java.util.*;

public class PriorityNotif {

    static class Notifn {
        String ID;
        String Type;
        String Message;
        String Timestamp;
        long sc;

        Notifn(String ID, String Type, String Message, String Timestamp) {
            this.ID = ID;
            this.Type = Type;
            this.Message = Message;
            this.Timestamp = Timestamp;
            this.sc = calScore();
        }

        private long calScore() {
            int wt;
            Type=Type.toLowerCase();
            if(Type.equals("placement")) wt=3;
            if(Type.equals("result"))  wt=2;
            if(Type.equals("event")) wt=1;
            wt=0;
            return wt;
        }
    }

    public static void main(String[] args) {

            
            List<Notifn> top10 =
                    getTop10Notif();

            System.out.println("\nTOP 10 PRIORITY NOTIFICATIONS \n");

            for (Notifn n : top10) {
                System.out.println(n);
            }

        
    }

    
}
