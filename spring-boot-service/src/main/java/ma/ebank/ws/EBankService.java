package ma.ebank.ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
@WebService(serviceName = "EBank", targetNamespace = "http://ws.ebank.ma/")
public class EBankService {

    private final List<BankAccount> accounts = List.of(
            new BankAccount(1L, 5000, new Date()),
            new BankAccount(2L, 12000, new Date()),
            new BankAccount(3L, 800, new Date()));

    @WebMethod
    public double conversionEuroToDh(@WebParam(name = "amount") double amount) {
        return amount * 10.8;
    }

    @WebMethod
    public BankAccount getAccount(@WebParam(name = "id") long id) {
        return accounts.stream()
                .filter(a -> a.getAccountId() == id)
                .findFirst()
                .orElse(null);
    }

    @WebMethod
    public List<BankAccount> accountList() {
        return accounts;
    }
}
