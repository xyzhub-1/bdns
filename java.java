//insert
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.MongoClient;
import org.bson.Document;
public class insert
{
	public static void main(String[] args)
	{
		MongoClient mongo = new MongoClient("localhost", 27017);
		System.out.println("connected to the database successfully.");
		MongoDatabase database = mongo.getDatabase("TYITDB259701");
		MongoCollection<Document> collection = database.getCollection("myCol");
		System.out.println("collection myCol selected successfully.");
		Document document = new Document();
		document.append("id", 1);
		document.append("name", "Hiral");
		document.append("rollNo", 259707);
		document.append("age", 20);
		document.append("college", "MCC");
		collection.insertOne(document);
		System.out.println("document inserted successfully.");
	}
}

//read
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.MongoClient;
import com.mongodb.MongoCredential;
import org.bson.Document;
import java.util.Iterator;
import com.mongodb.client.FindIterable;
public class retrieve {
	public static void main(String[] args){
		// Creating a Mongo client
		MongoClient mongo = new MongoClient("localhost", 27017);
		System.out.println("connected to the database successfully."); // ❌ Missing semicolon
		// Accessing the database
		MongoDatabase database = mongo.getDatabase("TYITDB259707");
		// Retrieving a collection
		MongoCollection<Document> collection = database.getCollection("myCol"); // ❌ Incorrect method name (getCollecton)
		System.out.println("collection myCol selected successfully.");
		// Getting the iterable object
		FindIterable<Document> iterDoc = collection.find();
		int i = 1;
		// Getting an iterator
		Iterator it = iterDoc.iterator();
		// Iterating the documents
		while(it.hasNext()){
			System.out.println(it.next());
			i++;
		}
	}
}

//update
import com.mongodb.DB;
import com.mongodb.DBCollection;
import com.mongodb.BasicDBObject;
import com.mongodb.MongoClient;
import com.mongodb.WriteResult;
import java.net.UnknownHostException;
public class update
{
	public static void main(String[] args)
	{
		MongoClient mongo = new MongoClient("localhost", 27017);
		System.out.println("connected to the database successfully.");
		DB db = mongo.getDB("TYITDB259707");
		DBCollection col = db.getCollection("myCol");
		BasicDBObject query = new BasicDBObject("id", 1);
	}
}

//delete
// delete the document in mongodb using java.
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.MongoClient;
import com.mongodb.MongoCredential;
import org.bson.Document;
import com.mongodb.client.model.Filters;
public class delete
{
	public static void main(String[] args){
		MongoClient mongo new MongoClient("localhost", 27017);
		System.out.println("connected to the database successfully.");
		MongoDatabase database = mongo.getDatabase("TYITDB259707");
		MongoCollection<Document> collection = database.getCollection("myCol");
		System.out.println("collection myCol selected successfully.");
		collection.deleteOne(Filters.eq("id", 1));
		System.out.println("document deleted successfully.");
}
System.out.println("deleted successfully");