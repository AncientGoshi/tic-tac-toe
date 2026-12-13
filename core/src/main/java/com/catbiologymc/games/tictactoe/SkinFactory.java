
package com.catbiologymc.games.tictactoe;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class SkinFactory {

    public static Skin create() {

        Skin skin = new Skin();

        // Create a 1x1 white texture
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(Color.WHITE);
        pixmap.fill();

        Texture texture = new Texture(pixmap);
        pixmap.dispose();

        TextureRegion region = new TextureRegion(texture);

        // Create button backgrounds
        Drawable normal =
            new TextureRegionDrawable(region).tint(
                new Color(0.12f, 0.14f, 0.19f, 1)
            );

        Drawable hover =
            new TextureRegionDrawable(region).tint(
                new Color(0.20f, 0.35f, 0.55f, 1)
            );

        Drawable pressed =
            new TextureRegionDrawable(region).tint(
                new Color(0.08f, 0.25f, 0.45f, 1)
            );

        // Generate font
        FreeTypeFontGenerator generator =
            new FreeTypeFontGenerator(
                Gdx.files.internal("fonts/nerdfont.ttf")
            );

        FreeTypeFontGenerator.FreeTypeFontParameter params =
            new FreeTypeFontGenerator.FreeTypeFontParameter();

        params.size = 24;
        params.color = Color.WHITE;

        BitmapFont font = generator.generateFont(params);
        generator.dispose();

        // Register resources
        skin.add("default-font", font);
        skin.add("default", font);

        // Button style
        TextButton.TextButtonStyle buttonStyle =
            new TextButton.TextButtonStyle();

        buttonStyle.font = font;
        buttonStyle.fontColor = Color.WHITE;
        buttonStyle.up = normal;
        buttonStyle.over = hover;
        buttonStyle.down = pressed;

        skin.add("default", buttonStyle);

        // Label style
        Label.LabelStyle labelStyle =
            new Label.LabelStyle();

        labelStyle.font = font;
        labelStyle.fontColor = Color.WHITE;

        skin.add("default", labelStyle);

        // Register texture for disposal
        skin.add("white-texture", texture);

        return skin;
    }
}
