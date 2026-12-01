package site.scalarstudios.equoria;

import net.neoforged.neoforge.common.ModConfigSpec;

public class EquoriaConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    // How often Entropic blocks spread, as a 1 in N chance per random tick
    public static final ModConfigSpec.IntValue SPREAD_CHANCE = BUILDER
            .comment(
                    " How often Entropic blocks try to spread, as a 1 in N chance each time the block gets a random tick.",
                    " At the default random tick speed (3) a block gets a random tick about every 68 seconds, so the default of 3",
                    " means each Entropic block tries to spread about every 3.4 minutes. Set it to 1 to make Entropy spread",
                    " faster while testing (and raise the randomTickSpeed game rule to make it faster still)."
            )
            .defineInRange("spreadChance", 3, 1, 1000);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
