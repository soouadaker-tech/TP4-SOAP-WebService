package ma.ebank.ws;

import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.Date;

@XmlRootElement
public class BankAccount {
    private long accountId;
    private double balance;
    private Date createdAt;

    public BankAccount() {}

    public BankAccount(long accountId, double balance, Date createdAt) {
        this.accountId = accountId;
        this.balance = balance;
        this.createdAt = createdAt;
    }

    public long getAccountId() { return accountId; }
    public void setAccountId(long accountId) { this.accountId = accountId; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}
