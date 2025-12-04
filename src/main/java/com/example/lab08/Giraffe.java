package com.example.lab08;

import android.content.Context;
import android.media.MediaPlayer;

public class Giraffe implements Animal {
        public String getName() {
            return "Zyrafa";
        }
        public void makeSound(Context context) {
            MediaPlayer mediaPlayer = MediaPlayer.create(context, R.raw.giraffe_sound);

            if (mediaPlayer != null) {
                mediaPlayer.start();

                mediaPlayer.setOnCompletionListener(mp -> mp.release());
            }
        }

    @Override
    public int getImageResource() {
        return R.drawable.giraffe_icon;
    }

}
