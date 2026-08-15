package com.atm;

import com.atm.bank.HDFCBankAccount;
import com.atm.threads.DepositerThread;
import com.atm.threads.WithdraweeThread;


public class App 
{
    public static void main( String[] args ) throws InterruptedException
    {
        System.out.println( "Atm Service Started." );

        HDFCBankAccount acc1 = new HDFCBankAccount(1234, "HK", 10000);
        HDFCBankAccount acc2 = new HDFCBankAccount(4567, "BK", 20000);
        HDFCBankAccount acc3 = new HDFCBankAccount(4321, "PK", 30000);

        DepositerThread dt1 = new DepositerThread(acc1, 5000);
        DepositerThread dt2 = new DepositerThread(acc2, 3000);
        WithdraweeThread dt3 = new WithdraweeThread(acc3, 2000);

        dt1.start();
        dt2.start();
        dt3.start();

        Thread.sleep(5000); //pausing main thread for 5 seconds

        System.out.print(acc1 +" "); acc1.currentBalance();
        System.out.print(acc2 +" "); acc2.currentBalance();
        System.out.print(acc3 +" "); acc3.currentBalance();

        System.out.println( "Atm Service Ended." );
    }
}
