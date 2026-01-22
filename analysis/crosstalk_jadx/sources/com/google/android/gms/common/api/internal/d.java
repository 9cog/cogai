package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.internal.c;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class d {
    public static <L> c<L> a(L l10, Looper looper, String str) {
        b3.r.l(l10, "Listener must not be null");
        b3.r.l(looper, "Looper must not be null");
        b3.r.l(str, "Listener type must not be null");
        return new c<>(looper, l10, str);
    }

    public static <L> c<L> b(L l10, Executor executor, String str) {
        b3.r.l(l10, "Listener must not be null");
        b3.r.l(executor, "Executor must not be null");
        b3.r.l(str, "Listener type must not be null");
        return new c<>(executor, l10, str);
    }

    public static <L> c.a<L> c(L l10, String str) {
        b3.r.l(l10, "Listener must not be null");
        b3.r.l(str, "Listener type must not be null");
        b3.r.f(str, "Listener type must not be empty");
        return new c.a<>(l10, str);
    }
}
