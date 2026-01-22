package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final class l2 {

    /* renamed from: a  reason: collision with root package name */
    private final List<m2> f2349a = new ArrayList();

    private static void b(List<int[]> list, int i10, int[] iArr, int i11) {
        boolean z9;
        if (i11 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    z9 = false;
                    break;
                } else if (i12 == iArr[i13]) {
                    z9 = true;
                    break;
                } else {
                    i13++;
                }
            }
            if (!z9) {
                iArr[i11] = i12;
                b(list, i10, iArr, i11 + 1);
            }
        }
    }

    private List<int[]> c(int i10) {
        ArrayList arrayList = new ArrayList();
        b(arrayList, i10, new int[i10], 0);
        return arrayList;
    }

    public boolean a(m2 m2Var) {
        return this.f2349a.add(m2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<m2> d(List<m2> list) {
        int i10;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() != this.f2349a.size()) {
            return null;
        }
        List<int[]> c10 = c(this.f2349a.size());
        m2[] m2VarArr = new m2[list.size()];
        Iterator<int[]> it = c10.iterator();
        while (true) {
            i10 = 0;
            if (!it.hasNext()) {
                break;
            }
            int[] next = it.next();
            boolean z9 = true;
            while (i10 < this.f2349a.size()) {
                if (next[i10] < list.size()) {
                    z9 &= this.f2349a.get(i10).g(list.get(next[i10]));
                    if (!z9) {
                        break;
                    }
                    m2VarArr[next[i10]] = this.f2349a.get(i10);
                }
                i10++;
            }
            if (z9) {
                i10 = 1;
                break;
            }
        }
        if (i10 != 0) {
            return Arrays.asList(m2VarArr);
        }
        return null;
    }
}
