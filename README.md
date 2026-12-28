# Grupp 4 - Pierre, Antonia, och Alfred

## Databasuppgifter:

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

## Collections, fältnamn, och datatyper

### Alfred

| Collection: tv-spel | Java-klass: Game  |
|---------------------|-------------------|
| id                  | String (not null) |
| title               | String (not null) |
| platform            | String            |

### Pierre

| Collection: musik | Java-klass: Musik |
|-------------------|-------------------|
| id                | String (not null) |
| title             | String (not null) |
| genre             | String            |
| artist            | String            |

### Antonia

| Collection: filmer | Java-klass: Movie |
|--------------------|-------------------|
| id                 | String (not null) |
| title              | String (not null) |
| genre              | String            |

## Miljövariabler

Applikation: MONGODB_URI  
Tester: MONGODB_URI_TEST

Med miljövariabeln MONGODB_URI kopplas vi till huvuddatabasen med en användare som har read/write-behörigheter.
MONGODB_URI_TEST-variabeln använder en annan testdatabas och testerna kopplas till en testanvändare.