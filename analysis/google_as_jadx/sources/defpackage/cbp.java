package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: cbp  reason: default package */
/* loaded from: classes.dex */
public final class cbp implements caj {
    public static final lph a = flb.a;
    public final nzn b;
    private final Executor c;

    public cbp(nzn nznVar, Executor executor) {
        this.b = nznVar;
        this.c = executor;
        mgb.Q(((drb) nznVar.K(drb.class)).a(), new cbo(this, 0), executor);
    }

    @Override // defpackage.caj
    public final void a(cax caxVar) {
        mgb.Q(((drb) this.b.K(drb.class)).b(caxVar), new cbo(this, 1), this.c);
    }

    @Override // defpackage.caj
    public final void b() {
    }
}
