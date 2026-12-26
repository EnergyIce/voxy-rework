package me.cortex.voxy.common.world.other;

import me.cortex.voxy.common.Logger;
import me.cortex.voxy.commonImpl.VoxyCommon;
import net.minecraft.world.level.block.state.BlockState;

//Blocks left out of the LoD entirely, as if they were air (dev builds only, goes with Distant Trains' distant tracks). Create's train tracks (and every add-on track, all of them
// implement ITrackBlock): Voxy can only show them as smeared blocks and none of their curves, which Create draws with
// a block entity renderer. Distant Trains draws the real tracks out there instead. Found through reflection, so this
// works without Create.
public final class HiddenBlocks {
    private static final Class<?> TRACK = VoxyCommon.IS_DEV_BUILD ? find("com.simibubi.create.content.trains.track.ITrackBlock") : null;

    private HiddenBlocks() {}

    private static Class<?> find(String name) {
        try {
            Class<?> found = Class.forName(name);
            Logger.info("Voxy: train tracks are left out of the LoD");
            return found;
        } catch (ReflectiveOperationException | LinkageError e) {
            return null;
        }
    }

    public static boolean isHidden(BlockState state) {
        return TRACK != null && TRACK.isInstance(state.getBlock());
    }
}
