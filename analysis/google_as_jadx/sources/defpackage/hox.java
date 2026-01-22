package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: hox  reason: default package */
/* loaded from: classes.dex */
public final class hox implements hpe {
    public final hph a;
    private final Executor b;

    public hox(Executor executor, hph hphVar) {
        this.b = executor;
        this.a = hphVar;
    }

    @Override // defpackage.hpe
    public final void a(hpd hpdVar) {
        this.b.execute(new how(this, hpdVar));
    }
}
