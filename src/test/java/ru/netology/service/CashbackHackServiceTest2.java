package ru.netology.service;


import org.junit.Assert;

public class CashbackHackServiceTest2 {

    @org.junit.Test
    public void HowMachSpendBeforeBonus() {
        ru.netology.service.CashbackHackService service = new ru.netology.service.CashbackHackService();

        int amount = 2000;
        int expected = 0;
        int actual = service.remain(amount);

        Assert.assertEquals("Для суммы " + amount + " остаток должен быть " + expected, expected, actual);


    }

    @org.junit.Test
    public void HowMachSpendBeforeBonusTest2() {
        ru.netology.service.CashbackHackService service = new ru.netology.service.CashbackHackService();

        int amount = 1511;
        int expected = 489;
        int actual = service.remain(amount);

        org.junit.Assert.assertEquals("Для суммы " + amount + " остаток должен быть " + expected, actual, expected);


    }

    @org.junit.Test
    public void HowMachSpendBeforeBonusTest3() {
        ru.netology.service.CashbackHackService service = new ru.netology.service.CashbackHackService();

        int amount = 900;
        int expected = 100;
        int actual = service.remain(amount);

        org.junit.Assert.assertEquals("Для суммы " + amount + " остаток должен быть " + expected, actual, expected);


    }

}
