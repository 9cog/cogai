package defpackage;
/* compiled from: PG */
/* renamed from: mey  reason: default package */
/* loaded from: classes.dex */
public final class mey implements men {
    private final men a;
    private men b;
    private int c;
    private int d;

    public mey(men menVar) {
        this.a = menVar;
        this.b = menVar;
    }

    public static int e(int i, int i2, int i3) {
        int i4 = i2 + i3;
        return (i4 * 21) + 436 + (i * ((i4 * 3) + 78));
    }

    @Override // defpackage.men
    public final void a(meu meuVar, Exception exc) {
        this.b.a(meuVar, exc);
    }

    @Override // defpackage.men
    public final void b(int i) {
        int i2;
        int i3 = this.c;
        int i4 = this.d;
        int e = (4000 - e(0, i3, i4)) / (e(1, i3, i4) - e(0, i3, i4));
        if (e <= 1) {
            i2 = i;
        } else {
            i2 = ((i + e) - 1) / e;
        }
        mex mexVar = new mex(this.a, i2);
        this.b = mexVar;
        mexVar.b(i);
    }

    @Override // defpackage.men
    public final void c(lwl lwlVar) {
        lwk lwkVar;
        lwk lwkVar2;
        if (lwlVar.b == 1) {
            lwkVar = (lwk) lwlVar.c;
        } else {
            lwkVar = lwk.a;
        }
        this.c = lwkVar.e.length();
        if (lwlVar.b == 1) {
            lwkVar2 = (lwk) lwlVar.c;
        } else {
            lwkVar2 = lwk.a;
        }
        this.d = lwkVar2.f.length();
        this.b.c(lwlVar);
    }

    @Override // defpackage.men
    public final void d(meu meuVar) {
        this.b.d(meuVar);
    }
}
