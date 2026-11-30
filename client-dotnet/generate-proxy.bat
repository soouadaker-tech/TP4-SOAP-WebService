@echo off
set DOTNET_ROLL_FORWARD=Major
dotnet-svcutil http://localhost:8142/?wsdl -n "*,Proxy" -o EBankProxy.cs