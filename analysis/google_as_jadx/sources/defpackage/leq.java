package defpackage;
/* compiled from: PG */
/* renamed from: leq  reason: default package */
/* loaded from: classes.dex */
final class leq extends les {
    @Override // defpackage.les
    public final int a() {
        return 0;
    }

    @Override // defpackage.les
    public final les b(Comparable comparable, Comparable comparable2) {
        int compareTo = comparable.compareTo(comparable2);
        if (compareTo < 0) {
            return les.c;
        }
        if (compareTo > 0) {
            return les.d;
        }
        return les.b;
    }
}
