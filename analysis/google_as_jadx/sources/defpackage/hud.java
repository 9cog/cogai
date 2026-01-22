package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: hud  reason: default package */
/* loaded from: classes.dex */
public final class hud {
    private static final AtomicBoolean a = new AtomicBoolean(false);

    public static void a() {
        if (a.compareAndSet(false, true)) {
            mnl a2 = mnl.a();
            mnl mnlVar = oam.a;
            a.x(a2, "newRegistry");
            oam.a = a2;
        }
    }
}
