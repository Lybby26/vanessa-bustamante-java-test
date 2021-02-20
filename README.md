# vanessa-bustamante-java-test

Rest application that expose methods that allows to user store and retrieve data about Transaccions.

#How to install:
 Under project directory vanessa-bustamante-java-test/

  mvn clean install 

#How to run:
 Under project directory vanessa-bustamante-java-test/target/

java -jar vanessa-bustamante-java-test-0.0.1-SNAPSHOT.jar

#How to test:

 1)Add Transaction
 
  Add a transaction to the user specified in <user_id> using the information specified in <transaction_data>.
 
  Request: 
  
  POST/addTransaction/add/{userId}
  
  -without date in request
 
  
    curl -d '{"amount":2000,"description":"Transaction description"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456
  
  - Specifying the date in request 
 
    curl -d '{"amount":2000,"description":"Transaction description","date":"2020-02-18"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456
 
  Response:
  
    {
    "transaction_id": "VBADD52d56725-0bba-4ec0-986b-045675145393",
    "amount": 20,
    "description": "Transaction desc",
    "date": "2020-02-18",
    "user_id": "456"
    }


 2) Show Transaction

   This method return the transaction specified in the transaction_id.
   If the user_id is not the user_id that corresponds with the user_id for the specified transaction, you should return Transaction not found.
   
   Request: 
   
   GET/showTransaction/{userId}/{transactionId}
   
    curl -v http://localhost:7002/showTransaction/456/VBADD52d56725-0bba-4ec0-986b-045675145393
   
   Response:
   [ {
   
    "transaction_id": "VBADD52d56725-0bba-4ec0-986b-045675145393",
    "amount": 20,
    "description": "Transaction desc",
    "date": "2020-02-18",
    "user_id": "456"
    
   }] 


 3) List Transactions

   This feature should print all the transactions associated with the user specified by user_id. The transactions should be in chronological order.
  
  Request:    
  
  GET/listTransactions/{userId}
  
    curl -v http://localhost:7002/listTransactions/456
  
  Response:
    [
    {
    
        "transaction_id": "VBADD7f16c2d7-f8f5-4505-975e-0f95b109c9a8",
        "amount": 20,
        "description": "Transaction desc",
        "date": "2021-02-17",
        "user_id": "456"
    },
    {
        "transaction_id": "VBADD0e88703d-ac24-4848-87c8-7e0a0c03097d",
        "amount": 30,
        "description": "Transaction desc",
        "date": "2021-02-17",
        "user_id": "456"
    }
   ]

 4) Sum Transactions
    This method sum all the transactions associated with the user specified by user_id
     Request:
     
   GET/sumTransactions/{userId}
     
      curl -v http://localhost:7002/sumTransactions/253
    
   Response:
   [
   
     {
        "user_id": "253",
        "sumAm": 120
    }
   ] 
  
  5) Transactions Report Service

   This command should return all transactions accumulated by week, where the week starts on Friday and finishes on Thursday.
    Also if it is the first day of the month, it should start the next week.

   Request:
   GET/reportService/{userId}
   
       curl -v http://localhost:7002/reportService/456
    
   Response:
   
   [
    {
    
        "user_id": "456",
        "weekStartDate": "2021-01-01",
        "weekFinishDate": "2021-01-07",
        "quantity": 1,
        "weekAmountSum": "20",
        "totalAmount": "0"
    },
    {
        "user_id": "456",
        "weekStartDate": "2021-01-15",
        "weekFinishDate": "2021-01-21",
        "quantity": 1,
        "weekAmountSum": "20",
        "totalAmount": "20"
    },
    {
        "user_id": "456",
        "weekStartDate": "2021-01-22",
        "weekFinishDate": "2021-01-28",
        "quantity": 1,
        "weekAmountSum": "20",
        "totalAmount": "40"
    },
    {
        "user_id": "456",
        "weekStartDate": "2021-02-12",
        "weekFinishDate": "2021-02-18",
        "quantity": 1,
        "weekAmountSum": "20",
        "totalAmount": "60"
    },
    {
        "user_id": "456",
        "weekStartDate": "2021-02-26",
        "weekFinishDate": "2021-02-28",
        "quantity": 2,
        "weekAmountSum": "40",
        "totalAmount": "80"
    }
 ]
   
   
  6) Random Single Transaction
    Doesn't receive params.
    This method return one transaction in a random way. 
    
   Request: 
  
   GET/randomTransaction 
   
     curl -v http://localhost:7002/randomTransaction
    
   Response:
   
    {
    "transaction_id": "VBADD4a9e586e-b31a-4fb0-a424-7bfc3807af05",
    "amount": 20,
    "description": "Transaction desc",
    "date": "2020-02-28",
    "user_id": "253"
   }
  
  
  
  
#Insert below data to test funtionality of Service Report:

curl -d '{"user_id":"254","amount":100,"description":"Transaction description", "date": "2021-02-03"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":500,"description":"Transaction description", "date": "2021-02-15"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":500,"description":"Transaction description", "date": "2021-02-01"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":500,"description":"Transaction description", "date": "2021-02-15"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":500,"description":"Transaction description", "date": "2021-02-15"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":500,"description":"Transaction description", "date": "2021-02-15"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":500,"description":"Transaction description", "date": "2021-01-01"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":12.33,"description":"Transaction description", "date": "2021-02-13"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":30,"description":"Transaction description", "date": "2021-01-15"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":2000,"description":"Transaction description", "date": "2021-02-08"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":50,"description":"Transaction description", "date": "2021-01-01"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":10,"description":"Transaction description", "date": "2021-01-26"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":10,"description":"Transaction description", "date": "2021-01-20"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":2000,"description":"Transaction description", "date": "2021-01-28"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":100,"description":"Transaction description", "date": "2021-02-15"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":1200,"description":"Transaction description", "date": "2021-02-15"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456

curl -d '{"user_id":"254","amount":5,"description":"Transaction description", "date": "2021-02-15"}' -H 'Content-Type: application/json'  http://localhost:7002/addTransaction/add/456
