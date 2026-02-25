import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction{
    private String type;
    private double amount;
    private LocalDateTime date;
    private final DateTimeFormatter FORMATTER =  DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public Transaction(String type, double amount){
        this.type = type;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }

    public String getType(){
        return type;
    }

    public double getAmount(){
        return amount;
    }

    public LocalDateTime getDate(){
        return date;
    }

    public String showTransaction(){
        return type + " - " + amount + " - " + date.format(FORMATTER);
    }

}
