-----------------Start modified by Teja on 27-09-23-------------
CREATE TABLE `batch8`.`product` (
  `pid` INT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(233) NULL,
  `price` INT NULL,
  `catg` VARCHAR(45) NULL,
  PRIMARY KEY (`pid`),
  UNIQUE INDEX `pid_UNIQUE` (`pid` ASC) VISIBLE);
  
  
ALTER TABLE `batch8`.`product` 
ADD COLUMN `company` VARCHAR(45) NULL AFTER `catg`;
-----------------End-------------------------------
SET SQL_SAFE_UPDATES = 0;
UPDATE springbatch7.transactions
SET instrument = 'Wallet'
WHERE instrument = 'Main Wallet';
SET SQL_SAFE_UPDATES = 1;

ALTER TABLE springbatch7.transactions
DROP COLUMN instrument;
ALTER TABLE springbatch7.transactions
RENAME COLUMN source to instrument;