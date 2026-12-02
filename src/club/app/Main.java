
package club.app;

import club.model.Membership;
import club.model.BasicMembership;
import club.model.PremiumMembership;
import club.model.Freezable;
import club.model.InvalidDurationException;
import club.model.FreezeLimitException;

public class Main {

    public static void main(String[] args) {

        // Enrollment No: D26DCS153

        // Step 1: Create memberships
        Membership[] members = {
            new BasicMembership("Asha", 3),
            new BasicMembership("Ravi"),
            new PremiumMembership("Meera", 6),
            new PremiumMembership("Karan", 12)
        };

        for (Membership member : members) {
            System.out.println("Created: " + member.receipt());
        }

        // Step 2: Test invalid duration
        try {
            Membership tina = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        // Step 3: Handle freeze requests
        Membership[] freezeMembers = {
            members[2], members[2], members[3], members[0]
        };

        int[] freezeDays = {20, 15, 30, 10};

        for (int i = 0; i < freezeMembers.length; i++) {

            Membership member = freezeMembers[i];

            if (member instanceof Freezable) {

                Freezable f = (Freezable) member;

                try {
                    f.freeze(freezeDays[i]);

                    System.out.println(
                        member.getName() + ": frozen "
                        + freezeDays[i] + " day(s)"
                    );

                } catch (FreezeLimitException e) {

                    System.out.println(
                        member.getName() + ": " + e.getMessage()
                    );
                }

            } else {

                System.out.println(
                    member.getName()
                    + ": freezing not available for "
                    + member.type()
                );
            }
        }

        // Step 4: Display summary
        double total = 0;

        for (Membership member : members) {
            total += member.totalFee();
        }

        System.out.println(
            "Memberships created: " + Membership.getCreated()
        );

        System.out.printf("Total fees: Rs. %.2f%n", total);
    }
}
