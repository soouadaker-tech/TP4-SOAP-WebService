package client;

import proxy.BankAccount;
import proxy.EBank;
import proxy.EBankService;

import java.util.List;

public class ClientWS {
    public static void main(String[] args) {
        EBankService middleware = new EBank().getEBankServicePort();
        System.out.println(middleware.conversionEuroToDh(6500));
        BankAccount bankAccount = middleware.getAccount(1);
        System.out.println(bankAccount.getAccountId());
        System.out.println(bankAccount.getBalance());
        System.out.println(bankAccount.getCreatedAt());

        List<BankAccount> accounts = middleware.accountList();
        accounts.forEach(acc->{
        System.out.println("----------------");
        System.out.println(acc.getAccountId());
        System.out.println(acc.getBalance());
        System.out.println(acc.getCreatedAt());
        });
    }
}
