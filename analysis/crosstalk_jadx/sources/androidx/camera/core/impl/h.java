package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.k2;
/* loaded from: classes.dex */
final class h extends k2 {

    /* renamed from: b  reason: collision with root package name */
    private final Size f2303b;

    /* renamed from: c  reason: collision with root package name */
    private final x.z f2304c;

    /* renamed from: d  reason: collision with root package name */
    private final Range<Integer> f2305d;

    /* renamed from: e  reason: collision with root package name */
    private final t0 f2306e;

    /* loaded from: classes.dex */
    static final class b extends k2.a {

        /* renamed from: a  reason: collision with root package name */
        private Size f2307a;

        /* renamed from: b  reason: collision with root package name */
        private x.z f2308b;

        /* renamed from: c  reason: collision with root package name */
        private Range<Integer> f2309c;

        /* renamed from: d  reason: collision with root package name */
        private t0 f2310d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b() {
        }

        private b(k2 k2Var) {
            this.f2307a = k2Var.e();
            this.f2308b = k2Var.b();
            this.f2309c = k2Var.c();
            this.f2310d = k2Var.d();
        }

        @Override // androidx.camera.core.impl.k2.a
        public k2 a() {
            String str = "";
            if (this.f2307a == null) {
                str = " resolution";
            }
            if (this.f2308b == null) {
                str = str + " dynamicRange";
            }
            if (this.f2309c == null) {
                str = str + " expectedFrameRateRange";
            }
            if (str.isEmpty()) {
                return new h(this.f2307a, this.f2308b, this.f2309c, this.f2310d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.k2.a
        public k2.a b(x.z zVar) {
            if (zVar != null) {
                this.f2308b = zVar;
                return this;
            }
            throw new NullPointerException("Null dynamicRange");
        }

        @Override // androidx.camera.core.impl.k2.a
        public k2.a c(Range<Integer> range) {
            if (range != null) {
                this.f2309c = range;
                return this;
            }
            throw new NullPointerException("Null expectedFrameRateRange");
        }

        @Override // androidx.camera.core.impl.k2.a
        public k2.a d(t0 t0Var) {
            this.f2310d = t0Var;
            return this;
        }

        @Override // androidx.camera.core.impl.k2.a
        public k2.a e(Size size) {
            if (size != null) {
                this.f2307a = size;
                return this;
            }
            throw new NullPointerException("Null resolution");
        }
    }

    private h(Size size, x.z zVar, Range<Integer> range, t0 t0Var) {
        this.f2303b = size;
        this.f2304c = zVar;
        this.f2305d = range;
        this.f2306e = t0Var;
    }

    @Override // androidx.camera.core.impl.k2
    public x.z b() {
        return this.f2304c;
    }

    @Override // androidx.camera.core.impl.k2
    public Range<Integer> c() {
        return this.f2305d;
    }

    @Override // androidx.camera.core.impl.k2
    public t0 d() {
        return this.f2306e;
    }

    @Override // androidx.camera.core.impl.k2
    public Size e() {
        return this.f2303b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k2) {
            k2 k2Var = (k2) obj;
            if (this.f2303b.equals(k2Var.e()) && this.f2304c.equals(k2Var.b()) && this.f2305d.equals(k2Var.c())) {
                t0 t0Var = this.f2306e;
                t0 d10 = k2Var.d();
                if (t0Var == null) {
                    if (d10 == null) {
                        return true;
                    }
                } else if (t0Var.equals(d10)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // androidx.camera.core.impl.k2
    public k2.a f() {
        return new b(this);
    }

    public int hashCode() {
        int hashCode = (((((this.f2303b.hashCode() ^ 1000003) * 1000003) ^ this.f2304c.hashCode()) * 1000003) ^ this.f2305d.hashCode()) * 1000003;
        t0 t0Var = this.f2306e;
        return hashCode ^ (t0Var == null ? 0 : t0Var.hashCode());
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.f2303b + ", dynamicRange=" + this.f2304c + ", expectedFrameRateRange=" + this.f2305d + ", implementationOptions=" + this.f2306e + "}";
    }
}
