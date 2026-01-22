package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: jyk  reason: default package */
/* loaded from: classes.dex */
public final class jyk implements jza {
    public final jyj a;
    private final jyi b;
    private final long c;
    private long d;

    public jyk(jyj jyjVar, jyi jyiVar, long j, TimeUnit timeUnit) {
        this.a = jyjVar;
        this.b = jyiVar;
        this.c = timeUnit.toMillis(j);
        this.d = jyiVar.a();
    }

    @Override // defpackage.jza
    public final void a(int i) {
        this.a.a(i);
        if (this.b.a() - this.d >= this.c) {
            this.a.b();
            this.d = this.b.a();
        }
    }

    @Override // defpackage.jza, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.b();
    }
}
