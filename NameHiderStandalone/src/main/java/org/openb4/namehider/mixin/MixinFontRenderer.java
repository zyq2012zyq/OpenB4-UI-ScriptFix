package org.openb4.namehider.mixin;

import net.minecraft.client.gui.FontRenderer;
import org.openb4.namehider.NameHiderMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(FontRenderer.class)
public class MixinFontRenderer {
    @ModifyVariable(method = "renderStringAtPos", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private String b4namehider$render(String text) {
        return NameHiderMod.replaceName(text);
    }

    @ModifyVariable(method = "getStringWidth", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private String b4namehider$width(String text) {
        return NameHiderMod.replaceName(text);
    }
}
