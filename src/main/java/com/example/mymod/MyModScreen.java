package com.example.mymod;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MyModScreen extends Screen {

    public MyModScreen() {
        super(Text.literal("MyMod"));
    }

    @Override
    protected void init() {
        addDrawableChild(ButtonWidget.builder(
            getNightVisionText(),
            button -> {
                MyModClient.toggleNightVision(client);
                button.setMessage(getNightVisionText());
            }
        ).dimensions(width / 2 - 100, height / 2 - 20, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Закрыть"),
            button -> close()
        ).dimensions(width / 2 - 100, height / 2 + 20, 200, 20).build());
    }

    private Text getNightVisionText() {
        return Text.literal("Повышенная яркость: " +
            (MyModClient.nightVisionEnabled ? "ВКЛ" : "ВЫКЛ"));
    }
}
