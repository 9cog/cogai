package defpackage;

import java.io.Serializable;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: lxo  reason: default package */
/* loaded from: classes.dex */
public final class lxo implements Serializable {
    public static final lxo a = new lxo(new int[0]);
    private final int[] b;
    private final int c;

    private lxo(int[] iArr) {
        int length = iArr.length;
        this.b = iArr;
        this.c = length;
    }

    public static lxo b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return a;
        }
        return new lxo(Arrays.copyOf(iArr, length));
    }

    public final int a(int i) {
        hgz.as(i, this.c);
        return this.b[i];
    }

    public final boolean c() {
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lxo)) {
            return false;
        }
        lxo lxoVar = (lxo) obj;
        if (this.c != lxoVar.c) {
            return false;
        }
        for (int i = 0; i < this.c; i++) {
            if (a(i) != lxoVar.a(i)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.c; i2++) {
            i = (i * 31) + this.b[i2];
        }
        return i;
    }

    Object readResolve() {
        if (c()) {
            return a;
        }
        return this;
    }

    public final String toString() {
        if (c()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(this.c * 5);
        sb.append('[');
        sb.append(this.b[0]);
        for (int i = 1; i < this.c; i++) {
            sb.append(", ");
            sb.append(this.b[i]);
        }
        sb.append(']');
        return sb.toString();
    }

    Object writeReplace() {
        int[] iArr = this.b;
        int i = this.c;
        if (i < iArr.length) {
            return new lxo(Arrays.copyOfRange(iArr, 0, i));
        }
        return this;
    }
}
