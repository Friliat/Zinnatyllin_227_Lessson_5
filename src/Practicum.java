public class Practicum {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        bankAccount.setMoneyAmount(1000); // передайте в банкомат сумму на счету
        System.out.println("Количество денег на счету - " + bankAccount.getMoneyAmount() + " р.");
        System.out.println("Со счета снято " + bankAccount.getMoneyAmount() + " р.");
        bankAccount.setMoneyAmount(0);
        // вызовите метод вывода средств
        System.out.println("Количество денег на счету - " + bankAccount.getMoneyAmount() + " р.");
    }
}

class BankAccount {
    private long moneyAmount;

    public long getMoneyAmount(){
        return moneyAmount;
    }
    public long setMoneyAmount(long newMoneyAmount){
        moneyAmount = newMoneyAmount;
        return newMoneyAmount;
    }

    // допишите код методов
    // используйте параметр newMoneyAmount для установки нового значения
}