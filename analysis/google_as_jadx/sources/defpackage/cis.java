package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: cis  reason: default package */
/* loaded from: classes.dex */
public final class cis extends cit {
    final /* synthetic */ cit a;
    final /* synthetic */ ciw b;
    final /* synthetic */ Executor c;

    public cis(cit citVar, ciw ciwVar, Executor executor) {
        this.a = citVar;
        this.b = ciwVar;
        this.c = executor;
    }

    @Override // defpackage.cit
    public final man a() {
        man a = this.a.a();
        final ciw ciwVar = this.b;
        return lys.g(a, new kza() { // from class: cir
            @Override // defpackage.kza
            public final Object a(Object obj) {
                cix cixVar = (cix) obj;
                if (cixVar.a) {
                    return cixVar;
                }
                return ciw.this.a();
            }
        }, this.c);
    }
}
