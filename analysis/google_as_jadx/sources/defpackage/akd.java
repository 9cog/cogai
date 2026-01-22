package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: akd  reason: default package */
/* loaded from: classes.dex */
public final class akd implements ajr {
    public final Context a;
    public final String b;
    public final ajn c;
    public final boolean d;
    public final boolean e;
    public boolean f;
    private final obx g;

    public akd(Context context, String str, ajn ajnVar, boolean z, boolean z2) {
        ogo.e(context, "context");
        this.a = context;
        this.b = str;
        this.c = ajnVar;
        this.d = z;
        this.e = z2;
        this.g = new ocf(new akc(this));
    }

    private final akb a() {
        return (akb) this.g.a();
    }

    @Override // defpackage.ajr
    public final ajm b() {
        return a().b();
    }

    @Override // defpackage.ajr
    public final void c(boolean z) {
        if (this.g.b()) {
            a().setWriteAheadLoggingEnabled(z);
        }
        this.f = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.g.b()) {
            a().close();
        }
    }
}
