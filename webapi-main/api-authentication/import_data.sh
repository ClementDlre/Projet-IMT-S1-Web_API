#!/bin/sh
mongoimport --host mongo-authentication -u mongoadmin -p password --authenticationDatabase admin --db database-authentication --collection user --file /data/data.json --jsonArray