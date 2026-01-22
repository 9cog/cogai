package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayDeque;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class i5 {

    /* renamed from: a */
    private final ArrayDeque f6570a = new ArrayDeque();

    public /* synthetic */ i5(h5 h5Var) {
    }

    public static /* bridge */ /* synthetic */ f2 a(i5 i5Var, f2 f2Var, f2 f2Var2) {
        i5Var.b(f2Var);
        i5Var.b(f2Var2);
        f2 f2Var3 = (f2) i5Var.f6570a.pop();
        while (!i5Var.f6570a.isEmpty()) {
            f2Var3 = new m5((f2) i5Var.f6570a.pop(), f2Var3);
        }
        return f2Var3;
    }

    private final void b(f2 f2Var) {
        f2 f2Var2;
        f2 f2Var3;
        if (!f2Var.w()) {
            if (!(f2Var instanceof m5)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(f2Var.getClass())));
            }
            m5 m5Var = (m5) f2Var;
            f2Var2 = m5Var.f6594j;
            b(f2Var2);
            f2Var3 = m5Var.f6595k;
            b(f2Var3);
            return;
        }
        int c10 = c(f2Var.s());
        int O = m5.O(c10 + 1);
        if (this.f6570a.isEmpty() || ((f2) this.f6570a.peek()).s() >= O) {
            this.f6570a.push(f2Var);
            return;
        }
        int O2 = m5.O(c10);
        f2 f2Var4 = (f2) this.f6570a.pop();
        while (!this.f6570a.isEmpty() && ((f2) this.f6570a.peek()).s() < O2) {
            f2Var4 = new m5((f2) this.f6570a.pop(), f2Var4);
        }
        m5 m5Var2 = new m5(f2Var4, f2Var);
        while (!this.f6570a.isEmpty()) {
            if (((f2) this.f6570a.peek()).s() >= m5.O(c(m5Var2.s()) + 1)) {
                break;
            }
            m5Var2 = new m5((f2) this.f6570a.pop(), m5Var2);
        }
        this.f6570a.push(m5Var2);
    }

    private static final int c(int i10) {
        int binarySearch = Arrays.binarySearch(m5.f6592n, i10);
        return binarySearch < 0 ? (-(binarySearch + 1)) - 1 : binarySearch;
    }
}
