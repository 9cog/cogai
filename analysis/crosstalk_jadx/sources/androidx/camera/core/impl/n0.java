package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public abstract class n0 {
    public static n0 a(Executor executor, Handler handler) {
        return new c(executor, handler);
    }

    public abstract Executor b();

    public abstract Handler c();
}
