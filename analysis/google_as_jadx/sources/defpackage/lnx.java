package defpackage;

import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: lnx  reason: default package */
/* loaded from: classes.dex */
final class lnx extends loy {
    public static final lon a = new lnv();
    public final AtomicLong b = new AtomicLong(-1);

    @Override // defpackage.loy
    public final void a() {
        this.b.set(Math.max(-this.b.get(), 0L));
    }
}
