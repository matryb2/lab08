package com.example.lab08;

import android.content.Context;
import android.media.MediaPlayer;

public class Cow implements Animal {
    @Override
    public String getName() {
        return "Krowa";
    }
    @Override
    public void makeSound(Context context) {
        MediaPlayer mediaPlayer = MediaPlayer.create(context, R.raw.cow_sound);
        mediaPlayer.start();
        mediaPlayer.setOnCompletionListener(mp -> mp.release());
    }

    @Override
    public int getImageResource() {
        return R.drawable.cow_icon;
    }

}