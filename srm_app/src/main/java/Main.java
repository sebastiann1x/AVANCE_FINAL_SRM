import GUI.ATM;
import GUI.ServerWindow;
import Util.SQLConnection;

import java.sql.Connection;

/*

CREATE SCHEMA `srm_app`;
USE `srm_app`;

CREATE TABLE `users` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `national_id` VARCHAR(45) NOT NULL,
  `name` VARCHAR(45) NOT NULL,
  `pin` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `national_id_UNIQUE` (`national_id` ASC)
);

CREATE TABLE `accounts` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `client_id` INT NOT NULL,
  `name` VARCHAR(45) NOT NULL,
  `balance` FLOAT NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `client_id_idx` (`client_id` ASC),
  CONSTRAINT `client_id`
    FOREIGN KEY (`client_id`)
    REFERENCES `users` (`id`)
);

CREATE TABLE `transactions` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `transaction_type` ENUM('DEPOSIT', 'WITHDRAW', 'TRANSFER') NOT NULL,
  `description` VARCHAR(45) NOT NULL,
  `origin_account` INT NOT NULL,
  `destiny_account` INT NOT NULL,
  `amount` FLOAT NOT NULL,
  `transaction_date` DATETIME NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `origin_account_idx` (`origin_account` ASC),
  INDEX `destiny_account_idx` (`destiny_account` ASC),
  CONSTRAINT `destiny_account`
    FOREIGN KEY (`destiny_account`)
    REFERENCES `accounts` (`id`),
  CONSTRAINT `origin_account`
    FOREIGN KEY (`origin_account`)
    REFERENCES `accounts` (`id`)
);

*/

public class Main {

    public static void main(String[] args) {  

        ATM atm = new ATM();
        atm.setLocationRelativeTo(null);
        atm.setVisible(true);
        
        ServerWindow serverWindow = new ServerWindow();
        serverWindow.setVisible(true);

    }
}
