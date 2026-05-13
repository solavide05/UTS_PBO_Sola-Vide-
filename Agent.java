public abstract class Agent {
    protected String name;   // bisa diakses anak class
    private int hp;          // ENKAPSULASI WAJIB

    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) throws DeadAgentException {
        if (hp <= 0) {
            throw new DeadAgentException(name + " sudah mati!");
        }
        this.hp = hp;
    }

    public abstract void ultimateSkill();
}