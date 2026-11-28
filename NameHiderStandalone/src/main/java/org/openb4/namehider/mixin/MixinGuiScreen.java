package org.openb4.namehider.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import org.openb4.namehider.NameHiderMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiScreen.class)
public class MixinGuiScreen {
    @Inject(method = "sendChatMessage(Ljava/lang/String;Z)V", at = @At("HEAD"), cancellable = true)
    private void b4namehider$command(String message, boolean addToChat, CallbackInfo ci) {
        if (NameHiderMod.handleCommand(message)) {
            if (addToChat) Minecraft.getMinecraft().ingameGUI.getChatGUI().addToSentMessages(message);
            ci.cancel();
        }
    }
}
