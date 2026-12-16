package com.blockworld.game;

import android.app.Activity;
import android.os.Bundle;
import android.opengl.GLSurfaceView;
import android.content.pm.ActivityInfo;

public class MainActivity extends Activity {

    private void hideSystemUI() {

    getWindow().getDecorView().setSystemUiVisibility(
        android.view.View.SYSTEM_UI_FLAG_FULLSCREEN
        | android.view.View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
        | android.view.View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        | android.view.View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        | android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        | android.view.View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
    );

    }

    private GLSurfaceView glView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setRequestedOrientation(
            ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        );

        glView = new GLSurfaceView(this);

        glView.setEGLContextClientVersion(2);

        glView.setRenderer(new GameRenderer());

        glView.setRenderMode(
            GLSurfaceView.RENDERMODE_CONTINUOUSLY
        );

        @Override
public void onWindowFocusChanged(boolean hasFocus) {
    super.onWindowFocusChanged(hasFocus);

    if (hasFocus) {
        hideSystemUI();
    }
}

        setContentView(glView);
        hideSystemUI();
    }

    @Override
    protected void onPause() {
        super.onPause();

        if (glView != null) {
            glView.onPause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (glView != null) {
            glView.onResume();
        }
    }
}