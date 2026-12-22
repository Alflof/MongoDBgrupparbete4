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
| title               | String            |
| platform            | String            |

### Pierre

| Collection: musik | Java-klass: Musik |
|-------------------|-------------------|
| id                | String (not null) |
| title             | String            |
| genre             | String            |

### Antonia

| Collection: filmer | Java-klass: Movie |
|--------------------|-------------------|
| id                 | String (not null) |
| title              | String            |
| genre              | String            |

## Miljövariabler

Applikation: MONGODB_URI  
Tester: MONGODB_URI_TEST