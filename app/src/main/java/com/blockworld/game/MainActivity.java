package com.blockworld.game;

import android.app.Activity;
import android.os.Bundle;
import android.opengl.GLSurfaceView;
import android.content.pm.ActivityInfo;

public class MainActivity extends Activity {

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

        setContentView(glView);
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