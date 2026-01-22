package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: qb  reason: default package */
/* loaded from: classes.dex */
public final class qb implements Cloneable {
    public /* synthetic */ boolean a;
    public /* synthetic */ int[] b;
    public /* synthetic */ Object[] c;
    public /* synthetic */ int d;

    public qb() {
        int d = qd.d(10);
        this.b = new int[d];
        this.c = new Object[d];
    }

    public final int a(int i) {
        if (this.a) {
            qc.b(this);
        }
        return this.b[i];
    }

    public final int b() {
        if (this.a) {
            qc.b(this);
        }
        return this.d;
    }

    public final Object c(int i) {
        if (this.a) {
            qc.b(this);
        }
        Object[] objArr = this.c;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        Object clone = super.clone();
        ogo.c(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        qb qbVar = (qb) clone;
        qbVar.b = (int[]) this.b.clone();
        qbVar.c = (Object[]) this.c.clone();
        return qbVar;
    }

    public final void d(int i, Object obj) {
        int a = qd.a(this.b, this.d, i);
        if (a >= 0) {
            this.c[a] = obj;
            return;
        }
        int i2 = ~a;
        int i3 = this.d;
        if (i2 < i3) {
            Object[] objArr = this.c;
            if (objArr[i2] == qc.a) {
                this.b[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.a && i3 >= this.b.length) {
            qc.b(this);
            i2 = ~qd.a(this.b, this.d, i);
        }
        int i4 = this.d;
        int[] iArr = this.b;
        if (i4 >= iArr.length) {
            int d = qd.d(i4 + 1);
            int[] copyOf = Arrays.copyOf(iArr, d);
            ogo.d(copyOf, "copyOf(...)");
            this.b = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.c, d);
            ogo.d(copyOf2, "copyOf(...)");
            this.c = copyOf2;
        }
        int i5 = this.d;
        if (i5 - i2 != 0) {
            int[] iArr2 = this.b;
            int i6 = i2 + 1;
            obr.aZ(iArr2, iArr2, i6, i2, i5);
            Object[] objArr2 = this.c;
            obr.ba(objArr2, objArr2, i6, i2, this.d);
        }
        this.b[i2] = i;
        this.c[i2] = obj;
        this.d++;
    }

    public final String toString() {
        if (b() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(a(i2));
            sb.append('=');
            Object c = c(i2);
            if (c != this) {
                sb.append(c);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
