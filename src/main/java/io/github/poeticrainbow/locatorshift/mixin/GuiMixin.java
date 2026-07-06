package io.github.poeticrainbow.locatorshift.mixin;

import io.github.poeticrainbow.locatorshift.LocatorShiftConfig;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Hud.class)
public class GuiMixin {
    @ModifyVariable(method = "nextContextualInfoState", at = @At("STORE"), name = "canShowLocatorInfo")
    private boolean locatorshift$disable_default_locator_bar(boolean canShowLocatorInfo) {
        // true means show locator, false means hide locator bar
        return !LocatorShiftConfig.shiftLocatorBar && LocatorShiftConfig.locatorBarVisible;
    }
}
