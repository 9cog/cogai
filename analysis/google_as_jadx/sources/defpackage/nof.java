package defpackage;

import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: nof  reason: default package */
/* loaded from: classes.dex */
final class nof implements nsk {
    private final AtomicLong a = new AtomicLong();

    @Override // defpackage.nsk
    public final void a() {
        this.a.getAndAdd(1L);
    }
}
