package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cma  reason: default package */
/* loaded from: classes.dex */
public final class cma implements cly {
    private final Optional b;
    private final maq c;
    private final cji d;

    public cma(Optional optional, cji cjiVar, maq maqVar) {
        this.b = optional;
        this.c = maqVar;
        this.d = cjiVar;
    }

    @Override // defpackage.cly
    public final man a() {
        return ws.k(this.b, this.d, this.c);
    }
}
