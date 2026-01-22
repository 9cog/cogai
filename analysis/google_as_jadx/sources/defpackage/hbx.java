package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: hbx  reason: default package */
/* loaded from: classes.dex */
public final class hbx implements bqt {
    private final Executor b;
    private final ndp c;

    public hbx(ndp ndpVar, Executor executor) {
        this.c = ndpVar;
        this.b = executor;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [hcl, java.lang.Object] */
    @Override // defpackage.bqt
    public final boolean a(final bqs bqsVar) {
        final ?? r0 = this.c.a;
        if (r0 == 0) {
            return false;
        }
        this.b.execute(new Runnable() { // from class: hbw
            @Override // java.lang.Runnable
            public final void run() {
                hcl.this.e(bqsVar);
            }
        });
        return true;
    }

    @Override // defpackage.bqt
    public final /* synthetic */ void b() {
        a(bqt.a);
    }
}
