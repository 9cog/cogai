package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: ohi  reason: default package */
/* loaded from: classes.dex */
public class ohi implements Iterable, ogz {
    public final int a;
    public final int b;
    public final int c;

    public ohi(int i, int i2, int i3) {
        if (i3 != 0) {
            this.a = i;
            this.b = ogl.C(i, i2, i3);
            this.c = i3;
            return;
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public boolean a() {
        if (this.c > 0) {
            if (this.a > this.b) {
                return true;
            }
            return false;
        } else if (this.a < this.b) {
            return true;
        } else {
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ohi)) {
            return false;
        }
        if (a() && ((ohi) obj).a()) {
            return true;
        }
        ohi ohiVar = (ohi) obj;
        if (this.a != ohiVar.a || this.b != ohiVar.b || this.c != ohiVar.c) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        if (a()) {
            return -1;
        }
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    @Override // java.lang.Iterable
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return new odh(this.a, this.b, this.c);
    }

    public String toString() {
        StringBuilder sb;
        String str;
        int i = this.c;
        int i2 = this.a;
        int i3 = this.b;
        if (i > 0) {
            sb = new StringBuilder();
            sb.append(i2);
            str = "..";
        } else {
            i = -i;
            sb = new StringBuilder();
            sb.append(i2);
            str = " downTo ";
        }
        sb.append(str);
        sb.append(i3);
        sb.append(" step ");
        sb.append(i);
        return sb.toString();
    }
}
