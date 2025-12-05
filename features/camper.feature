Feature: camper 
Scenario Outline: camper Insurance
Given the user in the camper insurance page
When the user enter the vehicle data for the camper "Make3", "Engineperformace3","manudate3","noofseats3","fueltype3","Payload3","Total Weight3","listprice3","mileage3"
When the user enter the insurant data for the camper "fname3", "lname3", "dob3","country3","zipcode3", "occ3","hobby3"
When the user enter the prod data for the camper "startdate3", "insurancesum3", "Damage Insurance3","Optional Products3"
When the user select the price option for the camper 
Then the user should able to see the quotation for camper

Examples:
|Make3|Engineperformace3|manudate3|noofseats3|fueltype3|Payload3|Total Weight3|listprice3|mileage3|
|Renault|34|08/03/2001|2|Petrol|566|8768|7675|8900|

|fname3|lname3|dob3|country3|zipcode3|occ3|hobby3|
|sam|maha|08/03/2001|India|123456|Farmer|Speeding|

|startdate3|insurancesum3|Damage Insurance3|Optional Products3|
|08/10/2039|3.000.000,00|No Coverage|Euro Protection|