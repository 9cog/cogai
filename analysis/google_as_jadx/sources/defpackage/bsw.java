package defpackage;

import java.util.function.IntConsumer;
/* compiled from: PG */
/* renamed from: bsw  reason: default package */
/* loaded from: classes.dex */
public final class bsw {
    public int a;
    public int b;
    public int c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public float i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;

    public static void a(int i, int i2, int i3, int i4, IntConsumer intConsumer) {
        if (i >= i2 && i <= i3) {
            return;
        }
        ((lpe) ((lpe) bsx.a.h()).j("com/google/android/apps/miphone/aiai/attention/config/AttentionConfig$Builder", "validate", 277, "AttentionConfig.java")).L("Bad value (%s); must be in [%s, %s]; applying default (%s).", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        intConsumer.accept(i4);
    }

    public final float b() {
        if ((this.r & 256) != 0) {
            return this.i;
        }
        throw new IllegalStateException("Property \"accelSensorThresholdMss\" has not been set");
    }

    public final void c(int i) {
        this.j = i;
        this.r |= 512;
    }

    public final void d(float f) {
        this.i = f;
        this.r |= 256;
    }

    public final void e(int i) {
        this.c = i;
        this.r |= 4;
    }

    public final void f(int i) {
        this.b = i;
        this.r |= 2;
    }

    public final void g(int i) {
        this.k = i;
        this.r |= 1024;
    }

    public final void h(int i) {
        this.l = i;
        this.r |= 2048;
    }

    public final void i(int i) {
        this.o = i;
        this.r |= 16384;
    }

    public final void j(int i) {
        this.q = i;
        this.r |= 65536;
    }

    public final void k(int i) {
        this.n = i;
        this.r |= 8192;
    }

    public final void l(int i) {
        this.m = i;
        this.r |= 4096;
    }

    public final void m(int i) {
        this.e = i;
        this.r |= 16;
    }

    public final void n(int i) {
        this.a = i;
        this.r |= 1;
    }
}
