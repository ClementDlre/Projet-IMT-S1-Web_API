#!/bin/sh
mongoimport --host mongo-monster -u mongoadmin -p password --authenticationDatabase admin --db database-monster --collection monster --file /data/data.json --jsonArray
