package defpackage;
/* compiled from: PG */
/* renamed from: mhv  reason: default package */
/* loaded from: classes.dex */
public final class mhv extends mhw {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public mhv(mhu mhuVar) {
        super(mhuVar);
        this.a = mhuVar.k;
        this.b = mhuVar.l;
        this.c = mhuVar.m;
        this.d = mhuVar.n;
    }

    @Override // defpackage.mhw
    public final void a(StringBuilder sb) {
        sb.append(", getRelativeWordStartIndex=");
        sb.append(this.a);
        sb.append(", getRelativeWordEndIndex=");
        sb.append(this.b);
        sb.append(", getRelativeSuggestedWordStartIndex=");
        sb.append(this.c);
        sb.append(", getRelativeSuggestedWordEndIndex=");
        sb.append(this.d);
    }
}
