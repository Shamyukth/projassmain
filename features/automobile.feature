Feature: Automobile 
Scenario Outline: Automobile Insurance
Given the user in the automobile insurance page
When the user enter the vehicle data for the automobile "Make", "Engineperformace","manudate","noofseats","fueltype","listprice","mileage"
When the user enter the insurant data for the automobile "fname", "lname", "dob","country","zipcode", "occ","hobby"
When the user enter the prod data for the automobile "startdate", "insurancesum", "Merit Rating","Damage Insurance","Optional Products","Courtesy Car"
When the user select the price option for the automobile 
Then the user should able to see the quotation

Examples:
|Make|Engineperformace|manudate|noofseats|fueltype|listprice|mileage|
|Renault|34|08/03/2001|2|Petrol|20000|344|

|fname|lname|dob|country|zipcode|occ|hobby|
|sam|maha|08/03/2001|India|123456|Farmer|Speeding|

|startdate|insurancesum|Merit Rating|Damage Insurance|Optional Products|Courtesy Car|
|08/10/2039|3.000.000,00|Bonus 1|No Coverage|Euro Protection|No