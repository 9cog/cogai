package com.google.android.gms.internal.play_billing;

import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class n1 extends u0 {

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f6858b = Logger.getLogger(n1.class.getName());

    /* renamed from: c  reason: collision with root package name */
    private static final boolean f6859c = y4.C();

    /* renamed from: a  reason: collision with root package name */
    o1 f6860a;

    private n1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ n1(m1 m1Var) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public static int t(int i10, m3 m3Var, x3 x3Var) {
        int w9 = w(i10 << 3);
        return w9 + w9 + ((o0) m3Var).a(x3Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int u(m3 m3Var, x3 x3Var) {
        int a10 = ((o0) m3Var).a(x3Var);
        return w(a10) + a10;
    }

    public static int v(String str) {
        int length;
        try {
            length = e5.c(str);
        } catch (d5 unused) {
            length = str.getBytes(o2.f6863b).length;
        }
        return w(length) + length;
    }

    public static int w(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int x(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public static n1 y(byte[] bArr, int i10, int i11) {
        return new k1(bArr, 0, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(String str, d5 d5Var) {
        f6858b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) d5Var);
        byte[] bytes = str.getBytes(o2.f6863b);
        try {
            int length = bytes.length;
            q(length);
            m(bytes, 0, length);
        } catch (IndexOutOfBoundsException e10) {
            throw new l1(e10);
        }
    }

    public abstract int c();

    public abstract void d(byte b10);

    public abstract void e(int i10, boolean z9);

    public abstract void f(int i10, f1 f1Var);

    public abstract void g(int i10, int i11);

    public abstract void h(int i10);

    public abstract void i(int i10, long j10);

    public abstract void j(long j10);

    public abstract void k(int i10, int i11);

    public abstract void l(int i10);

    public abstract void m(byte[] bArr, int i10, int i11);

    public abstract void n(int i10, String str);

    public abstract void o(int i10, int i11);

    public abstract void p(int i10, int i11);

    public abstract void q(int i10);

    public abstract void r(int i10, long j10);

    public abstract void s(long j10);

    public final void z() {
        if (c() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }
}
