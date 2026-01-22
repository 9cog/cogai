package defpackage;
/* compiled from: PG */
/* renamed from: qc  reason: default package */
/* loaded from: classes.dex */
public final class qc {
    public static final Object a = new Object();

    public static final Object a(qb qbVar, int i) {
        Object obj;
        int a2 = qd.a(qbVar.b, qbVar.d, i);
        if (a2 >= 0 && (obj = qbVar.c[a2]) != a) {
            return obj;
        }
        return null;
    }

    public static final void b(qb qbVar) {
        int i = qbVar.d;
        int[] iArr = qbVar.b;
        Object[] objArr = qbVar.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        qbVar.a = false;
        qbVar.d = i2;
    }
}
