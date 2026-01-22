package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: nqk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class nqk implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ nqk(nqm nqmVar, IOException iOException, int i) {
        this.c = i;
        this.b = nqmVar;
        this.a = iOException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                nqj nqjVar = new nqj((byte[]) null);
                nqm nqmVar = (nqm) this.b;
                nqjVar.b(nkh.b(nkf.k.f("Unable to resolve host ".concat(String.valueOf(nqmVar.b.j))).e((Throwable) this.a)));
                nqmVar.a.a(nqjVar.a());
                return;
            }
            nqj nqjVar2 = new nqj((byte[]) null);
            nqjVar2.b(nkh.b((nkf) ((nqj) this.b).a));
            ((nqm) this.a).a.a(nqjVar2.a());
            return;
        }
        ((nqm) this.a).a.a(((nqj) this.b).a());
    }

    public /* synthetic */ nqk(nqm nqmVar, nqj nqjVar, int i) {
        this.c = i;
        this.a = nqmVar;
        this.b = nqjVar;
    }
}
