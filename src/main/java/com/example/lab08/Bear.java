package com.example.lab08;


import android.content.Context;
import android.media.MediaPlayer;

public class Bear implements Animal {
    @Override
    public String getName() {
        return "Niedzwiedz";
    }

    @Override
    public void makeSound(Context context) {
        MediaPlayer mediaPlayer = MediaPlayer.create(context, R.raw.bear_sound);
        mediaPlayer.start();
        mediaPlayer.setOnCompletionListener(mp -> mp.release());
    }

    @Override
    public int getImageResource() {
        return R.drawable.bear_icon;
    }

}
