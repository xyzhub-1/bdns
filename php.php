

1️⃣ Create.php (Insert document)

<?php
$m = new MongoClient();
echo "Connected successfully\n";

$db = $m->MYDB259723;
$col = $db->MyCol;

$doc = array(
    "name" => "Romal",
    "age" => 20,
    "dept" => "TYIT",
    "roll no." => 259723
);

$col->insert($doc);
echo "Document inserted successfully\n";
?>


2️⃣ Read.php (Fetch documents)

<?php
$m = new MongoClient();
echo "Connected successfully\n";

$db = $m->MYDB259723;
$col = $db->MyCol;

echo "Fetching documents:\n";
$cursor = $col->find();

foreach ($cursor as $document) {
    echo $document["name"] . " | " . $document["age"] . " | " . $document["dept"] . " | " . $document["roll no."] . "\n";
}
?>



3️⃣ Update.php (Update document)

<?php
$m = new MongoClient();
echo "Connected successfully\n";

$db = $m->MYDB259723;
$col = $db->MyCol;

$col->update(
    array("name" => "Romal"),                 // condition
    array('$set' => array("age" => 21))       // update
);

echo "Document updated successfully\n";
?>


4️⃣ Delete.php (Delete document)

<?php
$m = new MongoClient();
echo "Connected successfully\n";

$db = $m->MYDB259723;
$col = $db->MyCol;

$col->remove(array("name" => "Romal"));
echo "Document deleted successfully\n";
?>
