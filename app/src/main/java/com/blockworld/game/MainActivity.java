
package com.blockworld.game;

import android.app.Activity;
import android.os.Bundle;
import android.opengl.GLSurfaceView;
import android.content.pm.ActivityInfo;
import android.view.View;

public class MainActivity extends Activity {

    private GLSurfaceView glView;

    // Hide Android status and navigation bars
    private void hideSystemUI() {

        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN
            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
        );
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Force landscape orientation
        setRequestedOrientation(
            ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        );

        // Create OpenGL surface
        glView = new GLSurfaceView(this);

        // Initialize OpenGL ES 2.0
        glView.setEGLContextClientVersion(2);

        // Attach game renderer
        glView.setRenderer(new GameRenderer());

        // Continuous rendering
        glView.setRenderMode(
            GLSurfaceView.RENDERMODE_CONTINUOUSLY
        );

        // Display OpenGL surface
        setContentView(glView);

        // Enable fullscreen
        hideSystemUI();
    }

    // Restore fullscreen when window regains focus
    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);

        if (hasFocus) {
            hideSystemUI();
        }
    }

    // Pause rendering
    @Override
    protected void onPause() {
        super.onPause();

        if (glView != null) {
            glView.onPause();
        }
    }

    // Resume rendering
    @Override
    protected void onResume() {
        super.onResume();

        if (glView != null) {
            glView.onResume();
        }
    }
}
