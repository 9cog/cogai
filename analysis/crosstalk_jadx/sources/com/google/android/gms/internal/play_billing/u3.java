package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class u3 {

    /* renamed from: c  reason: collision with root package name */
    private static final u3 f6941c = new u3();

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentMap f6943b = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    private final y3 f6942a = new e3();

    private u3() {
    }

    public static u3 a() {
        return f6941c;
    }

    public final x3 b(Class cls) {
        o2.c(cls, "messageType");
        x3 x3Var = (x3) this.f6943b.get(cls);
        if (x3Var == null) {
            x3Var = this.f6942a.a(cls);
            o2.c(cls, "messageType");
            x3 x3Var2 = (x3) this.f6943b.putIfAbsent(cls, x3Var);
            if (x3Var2 != null) {
                return x3Var2;
            }
        }
        return x3Var;
    }
}
