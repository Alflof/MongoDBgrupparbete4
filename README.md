Java-version: 25
Spring Boot-version: 4.2.1
Ordinarie databas:

Valideringsregel i JSON-format (alla databaser delar samma):
{
$jsonSchema: {
required: [
'title'
],
properties: {
text: {
bsonType: 'string'
}
}
}
}

## Alfred

Snygga till med tabeller senare  
Collectionnamn: tv-spel  
Fältnamn: id, title, plattform  
Datatyper: Integer, String, String  
Obligatoriskt fält: title (String)

## Pierre

Collectionnamn: musik  
Fältnamn: id, title, genre  
Datatyper: Integer, String, String  
Obligatoriskt fält: title (String)

## Antonia

Collectionnamn: filmer  
Fältnamn: id, title, genre  
Datatyper: Integer, String, String  
Obligatoriskt fält: title (String)  