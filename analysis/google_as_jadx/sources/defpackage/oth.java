package defpackage;

import java.util.Arrays;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: oth  reason: default package */
/* loaded from: classes.dex */
public final class oth implements Iterable, ogz {
    private final String[] a;

    public oth(String[] strArr) {
        this.a = strArr;
    }

    public final int a() {
        return this.a.length >> 1;
    }

    public final String b(String str) {
        String[] strArr = this.a;
        int length = strArr.length - 2;
        int C = ogl.C(length, 0, -2);
        if (C > length) {
            return null;
        }
        while (!ogy.A(str, strArr[length])) {
            if (length == C) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final String c(int i) {
        return this.a[i + i];
    }

    public final String d(int i) {
        return this.a[i + i + 1];
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Collection, java.lang.Object] */
    public final ftc e() {
        ftc ftcVar = new ftc(null, null);
        obr.aB(ftcVar.a, this.a);
        return ftcVar;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof oth) && Arrays.equals(this.a, ((oth) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int a = a();
        ocb[] ocbVarArr = new ocb[a];
        for (int i = 0; i < a; i++) {
            ocbVarArr[i] = new ocb(c(i), d(i));
        }
        return ogl.g(ocbVarArr);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int a = a();
        for (int i = 0; i < a; i++) {
            String c = c(i);
            String d = d(i);
            sb.append(c);
            sb.append(": ");
            if (true == oty.w(c)) {
                d = "██";
            }
            sb.append(d);
            sb.append("\n");
        }
        return sb.toString();
    }
}
