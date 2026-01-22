package defpackage;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lrk  reason: default package */
/* loaded from: classes.dex */
public final class lrk extends AbstractMap {
    public static final Comparator a = new lrh(0);
    public final Object[] b;
    public final int[] c;
    public final Set d = new lrj(this, -1);
    private Integer e = null;
    private String f = null;

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0123, code lost:
        if (r1 < 0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lrk(lrk lrkVar, lrk lrkVar2) {
        int i;
        Object obj;
        Object[] objArr;
        int size = lrkVar.size() + lrkVar2.size();
        int b = lrkVar.b() + lrkVar2.b();
        int i2 = size + 1;
        Object[] objArr2 = new Object[b];
        int[] iArr = new int[i2];
        int i3 = 0;
        iArr[0] = size;
        int i4 = size;
        Map.Entry c = lrkVar.c(0);
        Map.Entry c2 = lrkVar2.c(0);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (c == null && c2 == null) {
                break;
            }
            int i8 = i5 + 1;
            if (c != null) {
                if (c2 != null) {
                    int compareTo = ((String) c.getKey()).compareTo((String) c2.getKey());
                    if (compareTo == 0) {
                        int i9 = i6 + 1;
                        int i10 = i7 + 1;
                        objArr2[i5] = d((String) c.getKey(), i5);
                        lrj lrjVar = (lrj) c.getValue();
                        lrj lrjVar2 = (lrj) c2.getValue();
                        int i11 = i3;
                        int i12 = i11;
                        while (true) {
                            if (i12 >= lrjVar.size() && i11 >= lrjVar2.size()) {
                                break;
                            }
                            int i13 = i12 == lrjVar.size() ? 1 : i11 == lrjVar2.size() ? -1 : i3;
                            if (i13 == 0) {
                                i = i9;
                                i13 = lrm.a.compare(lrjVar.c(i12), lrjVar2.c(i11));
                            } else {
                                i = i9;
                            }
                            if (i13 < 0) {
                                obj = lrjVar.c(i12);
                                i12++;
                            } else {
                                int i14 = i11 + 1;
                                Object c3 = lrjVar2.c(i11);
                                i12 = i13 == 0 ? i12 + 1 : i12;
                                obj = c3;
                                i11 = i14;
                            }
                            objArr2[i4] = obj;
                            i4++;
                            i9 = i;
                            i3 = 0;
                        }
                        iArr[i8] = i4;
                        c = lrkVar.c(i9);
                        c2 = lrkVar2.c(i10);
                        i6 = i9;
                        i7 = i10;
                        i5 = i8;
                    }
                }
                int i15 = i6 + 1;
                int a2 = a(c, i5, i4, objArr2, iArr);
                c = lrkVar.c(i15);
                i4 = a2;
                i6 = i15;
                i5 = i8;
                i3 = 0;
            }
            int i16 = i7 + 1;
            int a3 = a(c2, i5, i4, objArr2, iArr);
            c2 = lrkVar2.c(i16);
            i4 = a3;
            i7 = i16;
            i5 = i8;
            i3 = 0;
        }
        int i17 = iArr[i3];
        int i18 = i17 - i5;
        if (i18 != 0) {
            for (int i19 = i3; i19 <= i5; i19++) {
                iArr[i19] = iArr[i19] - i18;
            }
            int i20 = iArr[i5];
            int i21 = i20 - i5;
            if (e(b, i20)) {
                objArr = new Object[i20];
                System.arraycopy(objArr2, i3, objArr, i3, i5);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i17, objArr, i5, i21);
            objArr2 = objArr;
        }
        this.b = objArr2;
        int i22 = iArr[i3] + 1;
        this.c = e(i2, i22) ? Arrays.copyOf(iArr, i22) : iArr;
    }

    private final int a(Map.Entry entry, int i, int i2, Object[] objArr, int[] iArr) {
        lrj lrjVar = (lrj) entry.getValue();
        int a2 = lrjVar.a() - lrjVar.b();
        System.arraycopy(lrjVar.b.b, lrjVar.b(), objArr, i2, a2);
        objArr[i] = d((String) entry.getKey(), i);
        int i3 = i2 + a2;
        iArr[i + 1] = i3;
        return i3;
    }

    private final int b() {
        return this.c[size()];
    }

    private final Map.Entry c(int i) {
        if (i < this.c[0]) {
            return (Map.Entry) this.b[i];
        }
        return null;
    }

    private final Map.Entry d(String str, int i) {
        return new AbstractMap.SimpleImmutableEntry(str, new lrj(this, i));
    }

    private static boolean e(int i, int i2) {
        if (i > 16 && i * 9 > i2 * 10) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.e == null) {
            this.e = Integer.valueOf(super.hashCode());
        }
        return this.e.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.f == null) {
            this.f = super.toString();
        }
        return this.f;
    }

    public lrk(List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                int[] iArr = {0};
                this.b = e(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.c = iArr;
                return;
            }
            Object obj = ((nzl) it2.next()).a;
            throw null;
        }
        Object obj2 = ((nzl) it.next()).a;
        throw null;
    }
}
