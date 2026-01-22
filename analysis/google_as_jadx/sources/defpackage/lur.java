package defpackage;
/* compiled from: PG */
/* renamed from: lur  reason: default package */
/* loaded from: classes.dex */
final class lur {
    Object a;
    int b;

    public lur(Object obj, int i) {
        this.a = obj;
        this.b = i;
    }

    public final String toString() {
        int i = this.b;
        String valueOf = String.valueOf(this.a);
        return "countOrWorkerId[" + i + "][" + valueOf + "]";
    }
}
