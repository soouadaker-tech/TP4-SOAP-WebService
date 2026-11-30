using System;
using System.Threading.Tasks;
using Proxy;

namespace ClientDotNet
{
    class Program
    {
        static async Task Main(string[] args)
        {
            EBankServiceClient stub = new EBankServiceClient();

            var resConversion = await stub.conversionEuroToDhAsync(100);
            Console.WriteLine($"100 Euro en DH = {resConversion.@return}");

            Console.WriteLine("\n--- Consultation d'un compte (id=1) ---");
            var resCompte = await stub.getAccountAsync(1);
            var cp = resCompte.@return;
            Console.WriteLine($"Compte [ID={cp.accountId}, Solde={cp.balance}, Date={cp.createdAt}]");

            Console.WriteLine("\n--- Liste des comptes ---");
            var resListe = await stub.accountListAsync();
            foreach (var c in resListe.@return)
            {
                Console.WriteLine($"ID={c.accountId} | Solde={c.balance} | Date={c.createdAt}");
            }

            await stub.CloseAsync();
        }
    }
}