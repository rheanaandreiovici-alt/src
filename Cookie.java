public class Cookie {
    private int count;
    private int clickValue;
    private int upgradeCost;

    public Cookie() {
        this.count = 0;
        this.clickValue = 1;
        this.upgradeCost = 10;
    }

    public int getCount() {
        return count;
    }

    public void upgradeClick() {
        if (count >= upgradeCost) {
            count -= upgradeCost;
            clickValue++;
            upgradeCost *= 2;
        }
    }
    public int getUpgradeCost() {
        return upgradeCost;
    }

    public void addCookie() {
        count += clickValue;
    }

}
