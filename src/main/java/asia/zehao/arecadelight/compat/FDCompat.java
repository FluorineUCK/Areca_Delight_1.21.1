package asia.zehao.arecadelight.compat;

import net.neoforged.fml.ModList;

public class FDCompat {
    public static final String FD_ID = "farmersdelight";

    public static boolean isLoaded() {
        return ModList.get().isLoaded(FD_ID);
    }
}
