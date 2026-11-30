#!/bin/sh
# Le service Spring Boot doit etre demarre
dotnet tool install --global dotnet-svcutil
dotnet-svcutil http://localhost:8142/services/EBank?wsdl -n "*,Proxy" -o EBankProxy.cs -d . --outputDir .
