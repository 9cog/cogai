package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
/* compiled from: PG */
/* renamed from: eim  reason: default package */
/* loaded from: classes.dex */
public final class eim implements eil {
    public final TimeUnit a;
    public long c;
    private final LongSupplier d;
    public boolean b = false;
    private long e = 0;

    public eim(LongSupplier longSupplier, TimeUnit timeUnit) {
        this.d = longSupplier;
        this.a = timeUnit;
    }

    @Override // defpackage.eil
    public final long a(TimeUnit timeUnit) {
        long j = this.c;
        if (this.b) {
            j += this.d.getAsLong() - this.e;
        }
        return timeUnit.convert(j, this.a);
    }

    @Override // defpackage.eil
    public final long b(TimeUnit timeUnit) {
        throw null;
    }

    @Override // defpackage.eil
    public final void c(long j, TimeUnit timeUnit) {
        throw null;
    }

    @Override // defpackage.eil
    public final void d() {
        this.c = 0L;
        this.b = false;
    }

    @Override // defpackage.eil
    public final void e() {
        if (this.b) {
            return;
        }
        this.e = this.d.getAsLong();
        this.b = true;
    }

    @Override // defpackage.eil
    public final void f() {
        if (!this.b) {
            return;
        }
        this.c += this.d.getAsLong() - this.e;
        this.b = false;
    }
}
