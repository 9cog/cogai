package io.flutter.plugin.platform;

import android.view.Surface;
/* loaded from: classes.dex */
public interface p {
    void a(int i10, int i11);

    int getHeight();

    long getId();

    Surface getSurface();

    int getWidth();

    void release();

    void scheduleFrame();
}
