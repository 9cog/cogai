package defpackage;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hpa  reason: default package */
/* loaded from: classes.dex */
public final class hpa implements hpe {
    public final Object a = new Object();
    public final hpb b;
    private final Executor c;

    public hpa(Executor executor, hpb hpbVar) {
        this.c = executor;
        this.b = hpbVar;
    }

    @Override // defpackage.hpe
    public final void a(hpd hpdVar) {
        synchronized (this.a) {
        }
        this.c.execute(new hoz(this, hpdVar));
    }
}
