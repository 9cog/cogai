package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ciq  reason: default package */
/* loaded from: classes.dex */
public final class ciq extends cit {
    final /* synthetic */ cit a;
    final /* synthetic */ cit b;
    final /* synthetic */ Executor c;

    public ciq(cit citVar, cit citVar2, Executor executor) {
        this.a = citVar;
        this.b = citVar2;
        this.c = executor;
    }

    @Override // defpackage.cit
    public final man a() {
        man a = this.a.a();
        final cit citVar = this.b;
        return lys.h(a, new lzc() { // from class: cip
            @Override // defpackage.lzc
            public final man a(Object obj) {
                cix cixVar = (cix) obj;
                if (cixVar.a) {
                    return mgb.I(cixVar);
                }
                return cit.this.a();
            }
        }, this.c);
    }
}
