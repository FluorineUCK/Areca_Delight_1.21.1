package asia.zehao.arecadelight;

import com.mojang.serialization.Codec;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, ArecaDelight.MODID);

    public static final Supplier<AttachmentType<Integer>> TOTAL_DAGUO_EATEN =
            ATTACHMENT_TYPES.register("total_daguo_eaten", () -> AttachmentType.builder(() -> 0)
                    .serialize(Codec.INT).build());

    public static final Supplier<AttachmentType<Boolean>> EVER_HAD_ULCER =
            ATTACHMENT_TYPES.register("ever_had_ulcer", () -> AttachmentType.builder(() -> false)
                    .serialize(Codec.BOOL).build());

    public static final Supplier<AttachmentType<Long>> LAST_DAGUO_TIME =
            ATTACHMENT_TYPES.register("last_daguo_time", () -> AttachmentType.builder(() -> 0L)
                    .serialize(Codec.LONG).build());

    public static final Supplier<AttachmentType<Long>> DEATH_COUNTDOWN =
            ATTACHMENT_TYPES.register("death_countdown", () -> AttachmentType.builder(() -> 0L)
                    .build());

    public static final Supplier<AttachmentType<Boolean>> DIED_BY_ADDICTION =
            ATTACHMENT_TYPES.register("died_by_addiction", () -> AttachmentType.builder(() -> false)
                    .build());

    public static final Supplier<AttachmentType<Boolean>> RESPAWN_PUNISHMENT =
            ATTACHMENT_TYPES.register("respawn_punishment", () -> AttachmentType.builder(() -> false)
                    .build());

    public static final Supplier<AttachmentType<Integer>> ADDICTION_TIMER =
            ATTACHMENT_TYPES.register("addiction_timer", () -> AttachmentType.builder(() -> 0)
                    .serialize(Codec.INT).build());

    public static final Supplier<AttachmentType<Integer>> DAGUO_EAT_COUNT =
            ATTACHMENT_TYPES.register("daguo_eat_count", () -> AttachmentType.builder(() -> 0)
                    .serialize(Codec.INT).build());

    public static final Supplier<AttachmentType<Integer>> HE_ZHI_ZUI_TIMER =
            ATTACHMENT_TYPES.register("he_zhi_zui_timer", () -> AttachmentType.builder(() -> 0)
                    .build());

    public static final Supplier<AttachmentType<String>> PIGLIN_BARTER_TYPE =
            ATTACHMENT_TYPES.register("piglin_barter_type", () -> AttachmentType.builder(() -> "")
                    .build());

    public static final Supplier<AttachmentType<Boolean>> HAS_DRUNK_HE_ZHI_ZUI =
            ATTACHMENT_TYPES.register("has_drunk_he_zhi_zui", () -> AttachmentType.builder(() -> false)
                    .build());

    public static final Supplier<AttachmentType<Long>> LAST_ULCER_TIP_TIME =
            ATTACHMENT_TYPES.register("last_ulcer_tip_time", () -> AttachmentType.builder(() -> 0L)
                    .build());
}
