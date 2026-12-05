package site.scalarstudios.equoria.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import site.scalarstudios.equoria.disguise.Disguise;
import site.scalarstudios.equoria.network.DisguisePayload;

/**
 * The box a Mirrorbloom or Whisperleaf opens to type a name into: a username to copy the skin of, or the name to show
 * above the player's head. Done is only clickable once the name can be used.
 */
public class DisguiseScreen extends Screen {
    private final InteractionHand hand;
    private final Disguise.Kind kind;
    private final Component prompt;
    private EditBox nameBox;
    private Button doneButton;

    public DisguiseScreen(InteractionHand hand, Disguise.Kind kind) {
        super(Component.translatable(kind == Disguise.Kind.SKIN ? "item.equoria.mirrorbloom" : "item.equoria.whisperleaf"));
        this.hand = hand;
        this.kind = kind;
        this.prompt = Component.translatable(kind == Disguise.Kind.SKIN ? "disguise.equoria.skin.prompt" : "disguise.equoria.name.prompt");
    }

    @Override
    protected void init() {
        String typed = nameBox == null ? "" : nameBox.getValue();
        nameBox = new EditBox(font, width / 2 - 100, height / 2 - 20, 200, 20, prompt);
        nameBox.setMaxLength(Disguise.MAX_LENGTH);
        nameBox.setValue(typed);
        nameBox.setResponder(value -> updateDoneButton());
        addRenderableWidget(nameBox);
        doneButton = addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> confirm())
                .bounds(width / 2 - 100, height / 2 + 10, 98, 20)
                .build());
        addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, button -> onClose())
                .bounds(width / 2 + 2, height / 2 + 10, 98, 20)
                .build());
        updateDoneButton();
    }

    @Override
    protected void setInitialFocus() {
        setInitialFocus(nameBox);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (doneButton.active && getFocused() == nameBox && event.isConfirmation()) {
            confirm();
            return true;
        }
        return super.keyPressed(event);
    }

    /**
     * Only lets Done be clicked once the typed name can be used
     */
    private void updateDoneButton() {
        doneButton.active = Disguise.clean(kind, nameBox.getValue()) != null;
    }

    /**
     * Sends the typed name to the server, which puts the disguise on, and closes the box
     */
    private void confirm() {
        ClientPacketDistributor.sendToServer(new DisguisePayload(hand, kind, nameBox.getValue()));
        onClose();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractRenderState(graphics, mouseX, mouseY, a);
        graphics.centeredText(font, title, width / 2, height / 2 - 50, -1);
        graphics.text(font, prompt, width / 2 - 100 + 1, height / 2 - 32, -6250336);
    }
}
