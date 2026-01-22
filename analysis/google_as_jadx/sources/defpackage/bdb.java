package defpackage;
/* compiled from: PG */
/* renamed from: bdb  reason: default package */
/* loaded from: classes.dex */
public final class bdb implements bcw {
    public final String a;
    public final bct b;
    public final bct c;
    public final bcj d;
    public final boolean e;

    public bdb(String str, bct bctVar, bct bctVar2, bcj bcjVar, boolean z) {
        this.a = str;
        this.b = bctVar;
        this.c = bctVar2;
        this.d = bcjVar;
        this.e = z;
    }

    @Override // defpackage.bcw
    public final bak a(azw azwVar, azj azjVar, bdl bdlVar) {
        return new baw(azwVar, bdlVar, this);
    }

    public final String toString() {
        bct bctVar = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(bctVar);
        return "RectangleShape{position=" + valueOf + ", size=" + valueOf2 + "}";
    }
}
