package defpackage;

import java.util.Collection;
import java.util.Collections;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.android.AndroidExceptionPreHandler;
/* compiled from: PG */
/* renamed from: oqu  reason: default package */
/* loaded from: classes.dex */
public final class oqu {
    public static final Collection a;

    static {
        CoroutineExceptionHandler.class.getClassLoader();
        a = ogo.p(ogo.o(new oif(Collections.singletonList(AndroidExceptionPreHandler.class.getDeclaredConstructor(null).newInstance(null)).iterator())));
    }

    public static final void a(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }
}
