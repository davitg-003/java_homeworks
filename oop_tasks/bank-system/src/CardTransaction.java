public class CardTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        CardAccount card = requireCard(account);
        requireUnblocked(card);
        requireValidAmount(amount);
        card.setBalance(balanceAfterDeposit(card, amount));
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        CardAccount card = requireCard(account);
        requireUnblocked(card);
        requireValidAmount(amount);
        requireSufficientFunds(card, amount);
        card.setBalance(card.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        CardAccount source = requireCard(fromAccount);
        CardAccount target = requireCard(toAccount);
        requireUnblocked(source);
        requireUnblocked(target);
        requireValidAmount(amount);
        requireSufficientFunds(source, amount);
        if (source == target) {
            return;
        }
        double targetBalance = balanceAfterDeposit(target, amount);
        source.setBalance(source.getBalance() - amount);
        target.setBalance(targetBalance);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        return requireCard(account).getBalance();
    }

    public void blockCard(CardAccount cardAccount) {
        cardAccount.setCardStatus(CardStatus.BLOCKED);
    }

    private CardAccount requireCard(Account account) throws BankTransactionException {
        if (account instanceof CardAccount card) {
            return card;
        }
        throw new BankTransactionException("A card account is required");
    }

    private void requireUnblocked(CardAccount card) throws BankTransactionException {
        if (card.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("The card is blocked");
        }
    }

    private void requireValidAmount(double amount) throws BankTransactionException {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new BankTransactionException("Amount must be positive and finite");
        }
    }

    private void requireSufficientFunds(CardAccount card, double amount)
            throws InsufficientFundsException {
        if (card.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient card balance");
        }
    }

    private double balanceAfterDeposit(CardAccount card, double amount)
            throws BankTransactionException {
        double balance = card.getBalance() + amount;
        if (!Double.isFinite(balance)) {
            throw new BankTransactionException("The resulting card balance is out of range");
        }
        return balance;
    }
}
