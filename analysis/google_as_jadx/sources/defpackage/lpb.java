package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: lpb  reason: default package */
/* loaded from: classes.dex */
final class lpb extends loy {
    public static final lon a = new loz();
    public static final ThreadLocal b = new lpa();
    final AtomicInteger e = new AtomicInteger();

    @Override // defpackage.loy
    public final void a() {
        this.e.decrementAndGet();
    }
}
