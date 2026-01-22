package androidx.camera.core.impl;

import android.util.Size;
/* loaded from: classes.dex */
public abstract class m2 {

    /* loaded from: classes.dex */
    public enum a {
        VGA(0),
        s720p(1),
        PREVIEW(2),
        s1440p(3),
        RECORD(4),
        MAXIMUM(5),
        ULTRA_MAXIMUM(6),
        NOT_SUPPORT(7);
        
        final int mId;

        a(int i10) {
            this.mId = i10;
        }

        int i() {
            return this.mId;
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        PRIV,
        YUV,
        JPEG,
        RAW
    }

    public static m2 a(b bVar, a aVar) {
        return new i(bVar, aVar, 0L);
    }

    public static m2 b(b bVar, a aVar, long j10) {
        return new i(bVar, aVar, j10);
    }

    public static b e(int i10) {
        return i10 == 35 ? b.YUV : i10 == 256 ? b.JPEG : i10 == 32 ? b.RAW : b.PRIV;
    }

    public static m2 h(int i10, int i11, Size size, n2 n2Var) {
        b e10 = e(i11);
        a aVar = a.NOT_SUPPORT;
        int a10 = g0.d.a(size);
        if (i10 == 1) {
            if (a10 <= g0.d.a(n2Var.i(i11))) {
                aVar = a.s720p;
            } else if (a10 <= g0.d.a(n2Var.g(i11))) {
                aVar = a.s1440p;
            }
        } else if (a10 <= g0.d.a(n2Var.b())) {
            aVar = a.VGA;
        } else if (a10 <= g0.d.a(n2Var.e())) {
            aVar = a.PREVIEW;
        } else if (a10 <= g0.d.a(n2Var.f())) {
            aVar = a.RECORD;
        } else if (a10 <= g0.d.a(n2Var.c(i11))) {
            aVar = a.MAXIMUM;
        } else {
            Size k10 = n2Var.k(i11);
            if (k10 != null && a10 <= g0.d.a(k10)) {
                aVar = a.ULTRA_MAXIMUM;
            }
        }
        return a(e10, aVar);
    }

    public abstract a c();

    public abstract b d();

    public abstract long f();

    public final boolean g(m2 m2Var) {
        return m2Var.c().i() <= c().i() && m2Var.d() == d();
    }
}
