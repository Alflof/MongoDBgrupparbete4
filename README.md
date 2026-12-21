# Databas uppgifter: 
- Java-version: 25
- Spring Boot-version: 4.2.1
- Ordinarie databas: mediashop_app

## Valideringsregel i JSON-format (alla databaser delar samma):

```
{
$jsonSchema: {
required: [
'title'
],
properties: {
title: {
bsonType: 'string'
      }
    }
 }
 }
```
## Alfred

Snygga till med tabeller senare  
Collectionnamn: tv-spel  
Fältnamn: id, title, plattform  
Datatyper: String, String, String  
Obligatoriskt fält: title (String)

## Pierre

Collectionnamn: musik  
Fältnamn: id, title, genre  
Datatyper: String, String, String  
Obligatoriskt fält: title (String)

## Antonia

Collectionnamn: filmer  
Java-klass : Movie
Fältnamn: id, title, genre  
Datatyper: String, String, String  
Obligatoriskt fält: title (String)  