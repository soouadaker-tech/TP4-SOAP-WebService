# Client SOAP .NET

1. Demarrer le service Spring Boot.
2. Lancer generate-proxy.bat (Windows) ou generate-proxy.sh -> genere EBankProxy.cs
3. dotnet run

Si le nom de la classe ou des methodes differe dans EBankProxy.cs,
adapter Program.cs (ex: EBankServiceClient, conversionEuroToDhAsync...).
Sous Visual Studio : Add > Connected Service > WCF Web Service Reference.
