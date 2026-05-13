public class GuildMain {
    public static void main(String[] args) {

        // 🔥 POLYMORPHISM (Upcasting)
        Agent[] agents = new Agent[2];
        agents[0] = new Hacker("Zero", 100);
        agents[1] = new Cyborg("Titan", 120);

        // 🔁 Loop semua agent
        for (Agent a : agents) {
            a.ultimateSkill();

            // 🔍 instanceof untuk cek tipe objek
            if (a instanceof Hackable) {
                Hackable h = (Hackable) a; // Downcasting aman
                h.bypassFirewall();
            }
        }

        System.out.println("\n--- Uji DeadAgentException ---");

        try {
            // 🔥 memaksa HP jadi 0 (akan error)
            agents[0].setHp(0);
        } catch (DeadAgentException e) {
            System.out.println("ERROR TERDETEKSI: " + e.getMessage());
        }
    }
}