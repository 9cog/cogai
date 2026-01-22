package androidx.camera.core.impl;

import android.view.Surface;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public interface o1 {

    /* loaded from: classes.dex */
    public interface a {
        void a(o1 o1Var);
    }

    androidx.camera.core.o acquireLatestImage();

    int b();

    void c();

    void close();

    int d();

    androidx.camera.core.o e();

    void f(a aVar, Executor executor);

    int getHeight();

    Surface getSurface();

    int getWidth();
}
