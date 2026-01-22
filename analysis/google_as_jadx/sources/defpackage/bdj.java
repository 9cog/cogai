package defpackage;
/* compiled from: PG */
/* renamed from: bdj  reason: default package */
/* loaded from: classes.dex */
public final class bdj implements bcw {
    public final bcj a;
    public final bcj b;
    public final bcj c;
    public final boolean d;
    public final int e;

    public bdj(int i, bcj bcjVar, bcj bcjVar2, bcj bcjVar3, boolean z) {
        this.e = i;
        this.a = bcjVar;
        this.b = bcjVar2;
        this.c = bcjVar3;
        this.d = z;
    }

    @Override // defpackage.bcw
    public final bak a(azw azwVar, azj azjVar, bdl bdlVar) {
        return new bbb(bdlVar, this);
    }

    public final String toString() {
        bcj bcjVar = this.c;
        bcj bcjVar2 = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(bcjVar2);
        String valueOf3 = String.valueOf(bcjVar);
        return "Trim Path: {start: " + valueOf + ", end: " + valueOf2 + ", offset: " + valueOf3 + "}";
    }
}
