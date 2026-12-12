package com.codecat.drop;


import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms.
 */
public class Main implements ApplicationListener {
    Vector2 touchPos;
    SpriteBatch spriteBatch;
    FitViewport viewport;

    Texture backgroundTexture;
    Texture bucketTexture;
    Texture dropTexture;
    Sound dropSound;
    Music music;
    Sprite bucketSprite;

    @Override
    public void create() {
        // Оголошуємо ресурси та музику
        backgroundTexture = new Texture("background.png");
        // Текстура фону
        bucketTexture = new Texture("bucket.png");
        // Текстура відра
        dropTexture = new Texture("drop.png");
        // Текстура краплі
        dropSound = Gdx.audio.newSound(Gdx.files.internal("drop.mp3"));
        // Звук краплі
        music = Gdx.audio.newMusic(Gdx.files.internal("music.mp3"));
        // Фонова музика
        spriteBatch = new SpriteBatch();
        viewport = new FitViewport(8, 5);
        bucketSprite = new Sprite(bucketTexture); // Ініціалізувати спрайт на основі текстури
        bucketSprite.setSize(1, 1); // Визначте розмір спрайта
        touchPos = new Vector2();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true); //центрує камеру
    }

    @Override
    public void render() {
        input();
        logic();
        draw();
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);
        spriteBatch.begin();
        // додайте тут рядки для малювання

        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();

        spriteBatch.draw(backgroundTexture, 0, 0, worldWidth, worldHeight); // намалювати фон
        bucketSprite.draw(spriteBatch);// намалювати відро
        spriteBatch.end();
    }

    private void logic() {
        // Збережемо worldWidth і worldHeight у локальних змінних для стислості
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();

        // Збережемо розмір бакета для стислості
        float bucketWidth = bucketSprite.getWidth();
        float bucketHeight = bucketSprite.getHeight();

        // Обмежити x значеннями в діапазоні від 0 до worldWidth
        bucketSprite.setX(MathUtils.clamp(bucketSprite.getX(), 0, worldWidth - bucketWidth));
    }

    private void input() {
        float speed = 4f;
        float delta = Gdx.graphics.getDeltaTime(); // час між двома кадрами

        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) { //Виконати дію, коли користувач натисне стрілку вправо
            bucketSprite.translateX(speed * delta); // Перемістити відро праворуч
        } else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            bucketSprite.translateX(-speed * delta); // Перемістити відро ліворуч
        } if (Gdx.input.isTouched()){ // Якщо користувач клацнув або торкнувся екрана
            // Відреагувати на дотик гравця до екрана
            touchPos.set(Gdx.input.getX(), Gdx.input.getY()); // Отримати координати місця на екрані, де відбувся дотик
            viewport.unproject(touchPos); // Перетворити одиниці на світові одиниці області перегляду
            bucketSprite.setCenterX(touchPos.x); // Змініть горизонтально центроване положення відра
        }
    }

    @Override
    public void pause() {
        // Викликається, коли ваш застосунок призупиняється.
    }

    @Override
    public void resume() {
        // Викликається, коли ваш застосунок відновлює роботу після паузи.
    }

    @Override
    public void dispose() {
        // Звільніть ресурси програми тут.
    }
}
