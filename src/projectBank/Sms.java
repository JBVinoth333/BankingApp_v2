package projectBank;

import java.time.LocalDateTime;

class Sms implements ShowDate{
    final String title;
    final LocalDateTime date;
    final String discription;
    final Account account;

    Sms(Account senter,String title,LocalDateTime date,String discription) {
     this.title = title;
     this.date = date;
     this.discription = discription;
     account = senter;
    }

    public LocalDateTime getTime(){
        return date;
    }

    String getTitle(){
        return title;
    }

    String getDiscription(){
        return discription;
    }

    public String toString() {
    	return "Date: "+date+
    			"\nTitle: "+title+
    			"\nDiscription: "+discription+"\n";
    }


    String getAccountNum() {
        return account.showAccountNumber();
    }
}
