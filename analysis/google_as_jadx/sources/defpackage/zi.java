package defpackage;

import android.animation.ValueAnimator;
import android.util.AndroidRuntimeException;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: zi  reason: default package */
/* loaded from: classes.dex */
public final class zi {
    public static final zh a = new zb();
    public static final zh b = new zc();
    public static final zh c = new zd();
    public static final zh d = new ze();
    public static final zh e = new zf();
    public static final zh f = new za();
    final Object j;
    final zj k;
    public final float o;
    public zk r;
    private float t;
    private boolean u;
    public float g = 0.0f;
    public float h = Float.MAX_VALUE;
    public boolean i = false;
    public boolean l = false;
    public final float m = Float.MAX_VALUE;
    public final float n = -3.4028235E38f;
    private long s = 0;
    public final ArrayList p = new ArrayList();
    public final ArrayList q = new ArrayList();

    public zi(Object obj, zj zjVar) {
        this.j = obj;
        this.k = zjVar;
        float f2 = 0.1f;
        if (zjVar != c && zjVar != d && zjVar != e) {
            if (zjVar == f) {
                f2 = 0.00390625f;
            } else {
                f2 = 0.002f;
                if (zjVar != a && zjVar != b) {
                    f2 = 1.0f;
                }
            }
        }
        this.o = f2;
        this.r = null;
        this.t = Float.MAX_VALUE;
        this.u = false;
    }

    private static void e(ArrayList arrayList) {
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                if (arrayList.get(size) == null) {
                    arrayList.remove(size);
                }
            } else {
                return;
            }
        }
    }

    final void a(float f2) {
        this.k.b(this.j, f2);
        for (int i = 0; i < this.q.size(); i++) {
            if (this.q.get(i) != null) {
                wr wrVar = (wr) this.q.get(i);
                throw null;
            }
        }
        e(this.q);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(long j) {
        long j2;
        float f2;
        float min;
        boolean z;
        long j3 = this.s;
        if (j3 == 0) {
            this.s = j;
            a(this.h);
            return;
        }
        long j4 = j - j3;
        this.s = j;
        float f3 = yz.a().f;
        if (f3 == 0.0f) {
            j2 = 2147483647L;
        } else {
            j2 = ((float) j4) / f3;
        }
        long j5 = j2;
        if (this.u) {
            float f4 = this.t;
            if (f4 != Float.MAX_VALUE) {
                this.r.d(f4);
                this.t = Float.MAX_VALUE;
            }
            this.h = this.r.a();
            this.g = 0.0f;
            this.u = false;
        } else {
            if (this.t != Float.MAX_VALUE) {
                long j6 = j5 / 2;
                zg b2 = this.r.b(this.h, this.g, j6);
                this.r.d(this.t);
                this.t = Float.MAX_VALUE;
                zg b3 = this.r.b(b2.a, b2.b, j6);
                f2 = b3.a;
                this.h = f2;
                this.g = b3.b;
            } else {
                zg b4 = this.r.b(this.h, this.g, j5);
                f2 = b4.a;
                this.h = f2;
                this.g = b4.b;
            }
            float max = Math.max(f2, -3.4028235E38f);
            this.h = max;
            this.h = Math.min(max, Float.MAX_VALUE);
            float f5 = this.g;
            zk zkVar = this.r;
            if (Math.abs(f5) < zkVar.d && Math.abs(min - zkVar.a()) < zkVar.c) {
                this.h = this.r.a();
                this.g = 0.0f;
            } else {
                z = false;
                float min2 = Math.min(this.h, Float.MAX_VALUE);
                this.h = min2;
                float max2 = Math.max(min2, -3.4028235E38f);
                this.h = max2;
                a(max2);
                if (!z) {
                    this.l = false;
                    yz a2 = yz.a();
                    a2.a.remove(this);
                    int indexOf = a2.b.indexOf(this);
                    if (indexOf >= 0) {
                        a2.b.set(indexOf, null);
                        a2.e = true;
                    }
                    this.s = 0L;
                    this.i = false;
                    for (int i = 0; i < this.p.size(); i++) {
                        if (this.p.get(i) != null) {
                            pac pacVar = (pac) this.p.get(i);
                            throw null;
                        }
                    }
                    e(this.p);
                    return;
                }
                return;
            }
        }
        z = true;
        float min22 = Math.min(this.h, Float.MAX_VALUE);
        this.h = min22;
        float max22 = Math.max(min22, -3.4028235E38f);
        this.h = max22;
        a(max22);
        if (!z) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [android.animation.ValueAnimator$DurationScaleChangeListener, java.lang.Object] */
    public final void c(float f2) {
        if (this.l) {
            this.t = f2;
            return;
        }
        if (this.r == null) {
            this.r = new zk(f2);
        }
        this.r.d(f2);
        zk zkVar = this.r;
        if (zkVar != null) {
            double a2 = zkVar.a();
            if (a2 <= 3.4028234663852886E38d) {
                if (a2 >= -3.4028234663852886E38d) {
                    double abs = Math.abs(this.o * 0.75f);
                    zkVar.c = abs;
                    zkVar.d = abs * 62.5d;
                    if (yz.a().b()) {
                        if (!this.l) {
                            this.l = true;
                            if (!this.i) {
                                this.h = this.k.a(this.j);
                            }
                            float f3 = this.h;
                            if (f3 <= Float.MAX_VALUE && f3 >= -3.4028235E38f) {
                                yz a3 = yz.a();
                                if (a3.b.size() == 0) {
                                    a3.h.e(a3.c);
                                    a3.f = ValueAnimator.getDurationScale();
                                    if (a3.g == null) {
                                        a3.g = new yx(a3);
                                    }
                                    final yx yxVar = a3.g;
                                    if (yxVar.a == null) {
                                        yxVar.a = new ValueAnimator.DurationScaleChangeListener() { // from class: yw
                                            public final void onChanged(float f4) {
                                                ((yz) yx.this.b).f = f4;
                                            }
                                        };
                                        ValueAnimator.registerDurationScaleChangeListener(yxVar.a);
                                    }
                                }
                                if (!a3.b.contains(this)) {
                                    a3.b.add(this);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
                }
                throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public final void d() {
        if (this.r.b > 0.0d) {
            if (yz.a().b()) {
                if (this.l) {
                    this.u = true;
                    return;
                }
                return;
            }
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
    }
}
