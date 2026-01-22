package defpackage;
/* compiled from: PG */
/* renamed from: mer  reason: default package */
/* loaded from: classes.dex */
public abstract class mer implements Runnable {
    protected final String e;
    public final meu f;
    public final men g;
    protected final long h;
    protected final int i;
    public final iht j;
    protected final mpe k;
    public final nzl l;

    /* JADX INFO: Access modifiers changed from: protected */
    public mer(meq meqVar) {
        meu meuVar = meqVar.e;
        hgz.at(meuVar);
        this.f = meuVar;
        nzl nzlVar = meqVar.k;
        hgz.at(nzlVar);
        this.l = nzlVar;
        String str = meqVar.d;
        hgz.at(str);
        this.e = str;
        men menVar = meqVar.f;
        hgz.at(menVar);
        this.g = menVar;
        this.h = meqVar.g;
        this.i = meqVar.h;
        iht ihtVar = meqVar.i;
        hgz.at(ihtVar);
        this.j = ihtVar;
        this.k = meqVar.j;
    }

    public abstract man a();

    public abstract void b();

    public abstract boolean c();

    public abstract mpe d();
}
