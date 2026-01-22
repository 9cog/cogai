package com.google.android.gms.internal.play_billing;

import java.util.List;
/* loaded from: classes.dex */
final class o1 implements h5 {

    /* renamed from: a  reason: collision with root package name */
    private final n1 f6861a;

    private o1(n1 n1Var) {
        byte[] bArr = o2.f6865d;
        this.f6861a = n1Var;
        n1Var.f6860a = this;
    }

    public static o1 K(n1 n1Var) {
        o1 o1Var = n1Var.f6860a;
        return o1Var != null ? o1Var : new o1(n1Var);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void A(int i10, List list) {
        int i11 = 0;
        if (!(list instanceof u2)) {
            while (i11 < list.size()) {
                this.f6861a.n(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        u2 u2Var = (u2) list;
        while (i11 < list.size()) {
            Object c10 = u2Var.c(i11);
            if (c10 instanceof String) {
                this.f6861a.n(i10, (String) c10);
            } else {
                this.f6861a.f(i10, (f1) c10);
            }
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void B(int i10, int i11) {
        this.f6861a.g(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void C(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                n1 n1Var = this.f6861a;
                int intValue = ((Integer) list.get(i11)).intValue();
                n1Var.p(i10, (intValue >> 31) ^ (intValue + intValue));
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            int intValue2 = ((Integer) list.get(i13)).intValue();
            i12 += n1.w((intValue2 >> 31) ^ (intValue2 + intValue2));
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            n1 n1Var2 = this.f6861a;
            int intValue3 = ((Integer) list.get(i11)).intValue();
            n1Var2.q((intValue3 >> 31) ^ (intValue3 + intValue3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void D(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.r(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += n1.x(((Long) list.get(i13)).longValue());
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.s(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void E(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.g(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Integer) list.get(i13)).intValue();
            i12 += 4;
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.h(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void F(int i10, long j10) {
        this.f6861a.r(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    @Deprecated
    public final void G(int i10) {
        this.f6861a.o(i10, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void H(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                n1 n1Var = this.f6861a;
                long longValue = ((Long) list.get(i11)).longValue();
                n1Var.r(i10, (longValue >> 63) ^ (longValue + longValue));
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            long longValue2 = ((Long) list.get(i13)).longValue();
            i12 += n1.x((longValue2 >> 63) ^ (longValue2 + longValue2));
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            n1 n1Var2 = this.f6861a;
            long longValue3 = ((Long) list.get(i11)).longValue();
            n1Var2.s((longValue3 >> 63) ^ (longValue3 + longValue3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void I(int i10, Object obj, x3 x3Var) {
        n1 n1Var = this.f6861a;
        n1Var.o(i10, 3);
        x3Var.h((m3) obj, n1Var.f6860a);
        n1Var.o(i10, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void J(int i10, long j10) {
        this.f6861a.r(i10, (j10 >> 63) ^ (j10 + j10));
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void a(int i10, int i11) {
        this.f6861a.p(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void b(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.i(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).longValue();
            i12 += 8;
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.j(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void c(int i10, f1 f1Var) {
        this.f6861a.f(i10, f1Var);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    @Deprecated
    public final void d(int i10) {
        this.f6861a.o(i10, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void e(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f6861a.f(i10, (f1) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void f(int i10, int i11) {
        this.f6861a.g(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void g(int i10, boolean z9) {
        this.f6861a.e(i10, z9);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void h(int i10, long j10) {
        this.f6861a.r(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void i(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.e(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Boolean) list.get(i13)).booleanValue();
            i12++;
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.d(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void j(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.g(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Integer) list.get(i13)).intValue();
            i12 += 4;
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.h(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void k(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.k(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += n1.x(((Integer) list.get(i13)).intValue());
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.l(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void l(int i10, int i11) {
        this.f6861a.k(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void m(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.k(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += n1.x(((Integer) list.get(i13)).intValue());
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.l(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void n(int i10, int i11) {
        this.f6861a.k(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void o(int i10, double d10) {
        this.f6861a.i(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void p(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.i(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).longValue();
            i12 += 8;
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.j(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void q(int i10, float f10) {
        this.f6861a.g(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void r(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.r(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += n1.x(((Long) list.get(i13)).longValue());
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.s(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void s(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.i(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Double) list.get(i13)).doubleValue();
            i12 += 8;
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.j(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void t(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.g(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Float) list.get(i13)).floatValue();
            i12 += 4;
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.h(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void u(int i10, long j10) {
        this.f6861a.i(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void v(int i10, int i11) {
        this.f6861a.p(i10, (i11 >> 31) ^ (i11 + i11));
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void w(int i10, String str) {
        this.f6861a.n(i10, str);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void x(int i10, long j10) {
        this.f6861a.i(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void y(int i10, List list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f6861a.p(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f6861a.o(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += n1.w(((Integer) list.get(i13)).intValue());
        }
        this.f6861a.q(i12);
        while (i11 < list.size()) {
            this.f6861a.q(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.h5
    public final void z(int i10, Object obj, x3 x3Var) {
        m3 m3Var = (m3) obj;
        k1 k1Var = (k1) this.f6861a;
        k1Var.q((i10 << 3) | 2);
        k1Var.q(((o0) m3Var).a(x3Var));
        x3Var.h(m3Var, k1Var.f6860a);
    }
}
