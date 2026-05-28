CREATE DEFINER=`root`@`localhost` PROCEDURE `spring_cert`.`Withdraw`(parameter_amount DECIMAL(6,2), parameter_teller_id INTEGER, parameter_customer_id INTEGER)
    MODIFIES SQL DATA
BEGIN                        -- Routine body
    UPDATE Customers SET balance = balance - parameter_amount WHERE customer_id = parameter_customer_id;
    UPDATE Tellers SET cash_on_hand = cash_on_hand + parameter_amount WHERE teller_id = parameter_teller_id;
    INSERT INTO Transactions VALUES (parameter_customer_id, parameter_teller_id, parameter_amount);
END
