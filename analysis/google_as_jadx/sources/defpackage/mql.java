package defpackage;

import libcore.io.Memory;
import sun.misc.Unsafe;
/* compiled from: PG */
/* renamed from: mql  reason: default package */
/* loaded from: classes.dex */
final class mql extends mqn {
    public mql(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // defpackage.mqn
    public final byte a(long j) {
        return Memory.peekByte((int) j);
    }

    @Override // defpackage.mqn
    public final double b(Object obj, long j) {
        return Double.longBitsToDouble(k(obj, j));
    }

    @Override // defpackage.mqn
    public final float c(Object obj, long j) {
        return Float.intBitsToFloat(j(obj, j));
    }

    @Override // defpackage.mqn
    public final void d(long j, byte[] bArr, long j2, long j3) {
        Memory.peekByteArray((int) j, bArr, (int) j2, (int) j3);
    }

    @Override // defpackage.mqn
    public final void e(Object obj, long j, boolean z) {
        if (mqo.c) {
            mqo.o(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            mqo.p(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.mqn
    public final void f(Object obj, long j, byte b) {
        if (mqo.c) {
            mqo.o(obj, j, b);
        } else {
            mqo.p(obj, j, b);
        }
    }

    @Override // defpackage.mqn
    public final void g(Object obj, long j, double d) {
        m(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.mqn
    public final void h(Object obj, long j, float f) {
        l(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.mqn
    public final boolean i(Object obj, long j) {
        if (mqo.c) {
            return mqo.x(obj, j);
        }
        return mqo.y(obj, j);
    }
}
