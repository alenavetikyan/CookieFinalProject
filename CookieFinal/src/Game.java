
public class Game {
    public int cookieCounter = 0;
    public int upgrade1Cost = 10;
    public int upgrade2Cost = 50;
    public int upgrade3Cost = 100;
    public int upgrade4Cost = 600;
    public int upgrade5Cost = 900;
    public int upgrade6Cost = 999999999;
    public int upgrade7Cost = 2000;
    public int upgrade8Cost = 60000;
    public int upgrade9Cost = 90000;


    public int cookiesPerClick = 1;
    private int cookiesPerSecond = 0;



    public void buyUpgrade1() {
        if (cookieCounter >= upgrade1Cost) {
            cookieCounter -= upgrade1Cost;
            cookiesPerClick += 5;
            upgrade1Cost += 10;
        }
    }
    public void buyUpgrade2() {
        if (cookieCounter >= upgrade2Cost) {
            cookieCounter -= upgrade2Cost;
            cookiesPerClick *= 10;
            upgrade2Cost += 50;
        }
    }
    public void buyUpgrade3() {
        if (cookieCounter >= upgrade3Cost) {
            cookieCounter -= upgrade3Cost;
            cookiesPerClick += 20;
            upgrade3Cost += 100;
        }
    }
    public void buyUpgrade4() {
        if (cookieCounter >= upgrade4Cost) {
            cookieCounter -= upgrade4Cost;
            cookiesPerClick += 6000;
            upgrade4Cost += 600;
        }
    }
    public void buyUpgrade5() {
        if (cookieCounter >= upgrade5Cost) {
            cookieCounter -= upgrade5Cost;
            cookiesPerClick += 9000;
            upgrade5Cost += 900;
        }
    }
    public void buyUpgrade6() {
        if (cookieCounter >= upgrade6Cost) {
            cookieCounter -= upgrade6Cost;
            cookiesPerClick -= 999999999;
            upgrade6Cost += 999999999;
        }
    }
    public void buyUpgrade7() {
        if (cookieCounter >= upgrade7Cost) {
            cookieCounter -= upgrade7Cost;
            cookiesPerClick += 9876543;
            upgrade7Cost += 2000;
        }
    }
    public void buyUpgrade8() {
        if (cookieCounter >= upgrade8Cost) {
            cookieCounter -= upgrade8Cost;
            cookiesPerClick += 98989898;
            upgrade8Cost += 60000;
        }
    }
    public void buyUpgrade9() {
        if (cookieCounter >= upgrade9Cost) {
            cookieCounter -= upgrade9Cost;
            cookiesPerClick += 999999999;
            upgrade9Cost += 90000;
        }
    }
    public void click() {
        cookieCounter += cookiesPerClick;
    }
}