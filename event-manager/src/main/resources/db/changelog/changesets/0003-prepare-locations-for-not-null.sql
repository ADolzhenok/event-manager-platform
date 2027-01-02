UPDATE Locations
SET name = 'unknown'
WHERE name IS NULL;

UPDATE Locations
SET address = 'unknown'
WHERE  address IS NULL;

UPDATE Locations
SET capacity = 0
WHERE capacity IS NULL;
