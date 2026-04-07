class Hero {
    private String nama;
    private int hp;
    private int mana;
    private int damage;

    public Hero(String nama, int hp, int mana, int damage) {
        this.nama = nama;

        if (hp < 0) hp = 0;
        if (hp > 100) hp = 100;
        this.hp = hp;

        if (mana < 0) mana = 0;
        if (mana > 100) mana = 100;
        this.mana = mana;

        if (damage < 0) damage = 0;
        if (damage > 15) damage = 15;
        this.damage = damage;
    }

    public void attack(Hero musuh) {
        if (hp <= 0) {
            System.out.println(nama + " tidak bisa menyerang");
            return;
        }

        musuh.hp -= damage;
        if (musuh.hp < 0) musuh.hp = 0;

        System.out.println(nama + " menyerang " + musuh.nama);
    }

    public void skill(Hero musuh) {
        if (hp <= 0) {
            System.out.println(nama + " sudah kalah");
            return;
        }

        if (mana < 25) {
            System.out.println(nama + " mana tidak cukup");
            return;
        }

        int skillDamage = damage * 2;
        mana -= 25;

        musuh.hp -= skillDamage;
        if (musuh.hp < 0) musuh.hp = 0;

        System.out.println(nama + " menggunakan skill ke " + musuh.nama);
    }

    public void regen() {
        if (hp == 100) {
            System.out.println(nama + " hp sudah penuh");
            return;
        }

        hp += 15;
        if (hp > 100) hp = 100;

        System.out.println(nama + " regen hp");
    }

    public void status() {
        String kondisi = hp > 0 ? "ALIVE" : "DEAD";

        System.out.println("Nama : " + nama);
        System.out.println("HP : " + hp);
        System.out.println("Mana : " + mana);
        System.out.println("Damage : " + damage);
        System.out.println("Status : " + kondisi);
        System.out.println();
    }
}

public class soal1 {
    public static void main(String[] args) {

        Hero hero1 = new Hero("Alucard", 100, 80, 12);
        Hero hero2 = new Hero("Miya", 90, 70, 10);

        hero1.status();
        hero2.status();

        hero1.attack(hero2);
        hero2.skill(hero1);

        hero1.regen();

        hero1.status();
        hero2.status();
    }
}