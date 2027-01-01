package dev.femboyfps.mixin;

import dev.femboyfps.FpsConfig;
import net.minecraft.client.gui.hud.DebugHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(DebugHud.class)
public class DebugHudMixin {
    @Inject(method = "getLeftText", at = @At("RETURN"), cancellable = true)
    private void femboyfps$replaceFpsLine(CallbackInfoReturnable<List<String>> cir) {
        List<String> original = cir.getReturnValue();
        if (original == null) return;
        List<String> changed = new ArrayList<>();
        for (String line : original) {
            // Remove vanilla's actual FPS counter line; retain all other F3 diagnostics.
            if (!line.toLowerCase(java.util.Locale.ROOT).matches("^\\s*\\d+\\s*fps.*")) changed.add(line);
        }
        changed.add(Math.min(1, changed.size()), "FPS (установлено): " + String.format("%,d", FpsConfig.getFps()));
        cir.setReturnValue(changed);
    }
}
