package defpackage;
/* compiled from: PG */
/* renamed from: bdh  reason: default package */
/* loaded from: classes.dex */
public final class bdh implements bcw {
    public final bcp a;
    public final boolean b;
    private final String c;
    private final int d;

    public bdh(String str, int i, bcp bcpVar, boolean z) {
        this.c = str;
        this.d = i;
        this.a = bcpVar;
        this.b = z;
    }

    @Override // defpackage.bcw
    public final bak a(azw azwVar, azj azjVar, bdl bdlVar) {
        return new baz(azwVar, bdlVar, this);
    }

    public final String toString() {
        return "ShapePath{name=" + this.c + ", index=" + this.d + "}";
    }
}
