package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final float f7343a;

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f7344b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7345c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7346d;

    /* loaded from: classes.dex */
    static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final float f7347a;

        /* renamed from: b  reason: collision with root package name */
        private final float f7348b;

        /* renamed from: d  reason: collision with root package name */
        private c f7350d;

        /* renamed from: e  reason: collision with root package name */
        private c f7351e;

        /* renamed from: c  reason: collision with root package name */
        private final List<c> f7349c = new ArrayList();

        /* renamed from: f  reason: collision with root package name */
        private int f7352f = -1;

        /* renamed from: g  reason: collision with root package name */
        private int f7353g = -1;

        /* renamed from: h  reason: collision with root package name */
        private float f7354h = 0.0f;

        /* renamed from: i  reason: collision with root package name */
        private int f7355i = -1;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(float f10, float f11) {
            this.f7347a = f10;
            this.f7348b = f11;
        }

        private static float i(float f10, float f11, int i10, int i11) {
            return (f10 - (i10 * f11)) + (i11 * f11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b a(float f10, float f11, float f12) {
            return d(f10, f11, f12, false, true);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b b(float f10, float f11, float f12) {
            return c(f10, f11, f12, false);
        }

        b c(float f10, float f11, float f12, boolean z9) {
            return d(f10, f11, f12, z9, false);
        }

        b d(float f10, float f11, float f12, boolean z9, boolean z10) {
            float f13;
            float abs;
            float f14 = f12 / 2.0f;
            float f15 = f10 - f14;
            float f16 = f14 + f10;
            float f17 = this.f7348b;
            if (f16 > f17) {
                abs = Math.abs(f16 - Math.max(f16 - f12, f17));
            } else if (f15 >= 0.0f) {
                f13 = 0.0f;
                return e(f10, f11, f12, z9, z10, f13);
            } else {
                abs = Math.abs(f15 - Math.min(f15 + f12, 0.0f));
            }
            f13 = abs;
            return e(f10, f11, f12, z9, z10, f13);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b e(float f10, float f11, float f12, boolean z9, boolean z10, float f13) {
            if (f12 <= 0.0f) {
                return this;
            }
            if (z10) {
                if (z9) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.f7355i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f7355i = this.f7349c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f10, f11, f12, z10, f13);
            c cVar2 = this.f7350d;
            if (z9) {
                if (cVar2 == null) {
                    this.f7350d = cVar;
                    this.f7352f = this.f7349c.size();
                }
                if (this.f7353g != -1 && this.f7349c.size() - this.f7353g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f7350d.f7359d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f7351e = cVar;
                this.f7353g = this.f7349c.size();
            } else if (cVar2 == null && cVar.f7359d < this.f7354h) {
                throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
            } else {
                if (this.f7351e != null && cVar.f7359d > this.f7354h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f7354h = cVar.f7359d;
            this.f7349c.add(cVar);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b f(float f10, float f11, float f12, int i10) {
            return g(f10, f11, f12, i10, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b g(float f10, float f11, float f12, int i10, boolean z9) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    c((i11 * f12) + f10, f11, f12, z9);
                }
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public f h() {
            if (this.f7350d != null) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f7349c.size(); i10++) {
                    c cVar = this.f7349c.get(i10);
                    arrayList.add(new c(i(this.f7350d.f7357b, this.f7347a, this.f7352f, i10), cVar.f7357b, cVar.f7358c, cVar.f7359d, cVar.f7360e, cVar.f7361f));
                }
                return new f(this.f7347a, arrayList, this.f7352f, this.f7353g);
            }
            throw new IllegalStateException("There must be a keyline marked as focal.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        final float f7356a;

        /* renamed from: b  reason: collision with root package name */
        final float f7357b;

        /* renamed from: c  reason: collision with root package name */
        final float f7358c;

        /* renamed from: d  reason: collision with root package name */
        final float f7359d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f7360e;

        /* renamed from: f  reason: collision with root package name */
        final float f7361f;

        c(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, 0.0f);
        }

        c(float f10, float f11, float f12, float f13, boolean z9, float f14) {
            this.f7356a = f10;
            this.f7357b = f11;
            this.f7358c = f12;
            this.f7359d = f13;
            this.f7360e = z9;
            this.f7361f = f14;
        }

        static c a(c cVar, c cVar2, float f10) {
            return new c(y3.a.a(cVar.f7356a, cVar2.f7356a, f10), y3.a.a(cVar.f7357b, cVar2.f7357b, f10), y3.a.a(cVar.f7358c, cVar2.f7358c, f10), y3.a.a(cVar.f7359d, cVar2.f7359d, f10));
        }
    }

    private f(float f10, List<c> list, int i10, int i11) {
        this.f7343a = f10;
        this.f7344b = Collections.unmodifiableList(list);
        this.f7345c = i10;
        this.f7346d = i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f l(f fVar, f fVar2, float f10) {
        if (fVar.f() == fVar2.f()) {
            List<c> g10 = fVar.g();
            List<c> g11 = fVar2.g();
            if (g10.size() == g11.size()) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < fVar.g().size(); i10++) {
                    arrayList.add(c.a(g10.get(i10), g11.get(i10), f10));
                }
                return new f(fVar.f(), arrayList, y3.a.c(fVar.b(), fVar2.b(), f10), y3.a.c(fVar.i(), fVar2.i(), f10));
            }
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f m(f fVar, float f10) {
        b bVar = new b(fVar.f(), f10);
        float f11 = (f10 - fVar.j().f7357b) - (fVar.j().f7359d / 2.0f);
        int size = fVar.g().size() - 1;
        while (size >= 0) {
            c cVar = fVar.g().get(size);
            bVar.d(f11 + (cVar.f7359d / 2.0f), cVar.f7358c, cVar.f7359d, size >= fVar.b() && size <= fVar.i(), cVar.f7360e);
            f11 += cVar.f7359d;
            size--;
        }
        return bVar.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c a() {
        return this.f7344b.get(this.f7345c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f7345c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c c() {
        return this.f7344b.get(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c d() {
        for (int i10 = 0; i10 < this.f7344b.size(); i10++) {
            c cVar = this.f7344b.get(i10);
            if (!cVar.f7360e) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<c> e() {
        return this.f7344b.subList(this.f7345c, this.f7346d + 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float f() {
        return this.f7343a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<c> g() {
        return this.f7344b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c h() {
        return this.f7344b.get(this.f7346d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i() {
        return this.f7346d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c j() {
        List<c> list = this.f7344b;
        return list.get(list.size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c k() {
        for (int size = this.f7344b.size() - 1; size >= 0; size--) {
            c cVar = this.f7344b.get(size);
            if (!cVar.f7360e) {
                return cVar;
            }
        }
        return null;
    }
}
