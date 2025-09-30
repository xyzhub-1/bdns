#insert
from pymongo import MongoClient 

Client = MongoClient ('localhost', 27017)

db = Client.TYBSCITDB259728

def insert():

	try:

		name1 = input("Enter the Name:")

		age1= input("Enter the Age: ")

		dept1= input("Enter the department:")

		pin1= input("Enter the Pin No: ")

		db.MyCol.insertone ({

			"name": name1,

			"age": age 1

			"dept": dept1,

			"pin": pin1})

		print("Inserted data successfully")

	except Exception:

		print(str(e))

insert()



#read
from pymongo import MongoClient

client=MongoClient ('localhost', 27017)

db = client.TYITD259728

def read():

	try:

		col=db = MyCol.Find()

		print("\nAll data from database TYITDB 259728:")

		for MyCol in col:

			print(MyCol)

	except Exception:

		print(str(e))

read()

#update
From pymongo import MongoClient

client = MongoClient('localhost', 27017)

db=client.TYITDB259728

def update():

	try:

		name1= input("Enter the Name:")

		age1=input ("Enter the Age to update :")

		db.MyCol.updateOne({"name": name1}, { "$set":{"age": age1}})

		print("\nRecords updated successfully\n")

	except Exception:

		print (str(e))

update()

#delete
From pymongo import MongoClient

client=MongoClient('localhost', 27017)

db = client.TYITDB259728

def delete():

	try:

		name1 = input("Enter the name:")

		db.MyCol.delete_one({"name": name1})

		print("\n Data deleted successfully")

	except Exception:

		print(str(e))

delete()
