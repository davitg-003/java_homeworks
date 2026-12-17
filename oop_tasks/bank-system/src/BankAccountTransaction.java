public class BankAccountTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        BankAccount bankAccount = requireBankAccount(account);
        requireType(bankAccount, BankAccountType.DEBIT);
        requireValidAmount(amount);
        bankAccount.setBalance(balanceAfterDeposit(bankAccount, amount));
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        BankAccount bankAccount = requireBankAccount(account);
        requireType(bankAccount, BankAccountType.CREDIT);
        requireValidAmount(amount);
        requireSufficientFunds(bankAccount, amount);
        bankAccount.setBalance(bankAccount.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        BankAccount source = requireBankAccount(fromAccount);
        BankAccount target = requireBankAccount(toAccount);
        requireType(source, BankAccountType.DEBIT);
        requireType(target, BankAccountType.CREDIT);
        requireValidAmount(amount);
        requireSufficientFunds(source, amount);
        double targetBalance = balanceAfterDeposit(target, amount);
        source.setBalance(source.getBalance() - amount);
        target.setBalance(targetBalance);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        return requireBankAccount(account).getBalance();
    }

    private BankAccount requireBankAccount(Account account) throws BankTransactionException {
        if (account instanceof BankAccount bankAccount) {
            return bankAccount;
        }
        throw new BankTransactionException("A bank account is required");
    }

    private void requireType(BankAccount account, BankAccountType expectedType)
            throws BankTransactionException {
        if (account.getBankAccountType() != expectedType) {
            throw new BankTransactionException("This operation requires a " + expectedType + " account");
        }
    }

    private void requireValidAmount(double amount) throws BankTransactionException {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new BankTransactionException("Amount must be positive and finite");
        }
    }

    private void requireSufficientFunds(BankAccount account, double amount)
            throws InsufficientFundsException {
        if (account.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient bank account balance");
        }
    }

    private double balanceAfterDeposit(BankAccount account, double amount)
            throws BankTransactionException {
        double balance = account.getBalance() + amount;
        if (!Double.isFinite(balance)) {
            throw new BankTransactionException("The resulting bank account balance is out of range");
        }
        return balance;
    }
}
