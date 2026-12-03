public class EnumDemo {
    public static void main(String[] args) {
        MemberTier tier = MemberTier.GOLD;
        
        System.out.println(tier);

        for (MemberTier t : MemberTier.values()) {
            System.out.println("- " + t);
        }

        System.out.println(tier == MemberTier.GOLD);
    }
}
