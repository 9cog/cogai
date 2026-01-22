package androidx.camera.core.impl;

import androidx.camera.core.impl.h2;
import java.util.List;
/* loaded from: classes.dex */
final class g extends h2.e {

    /* renamed from: a  reason: collision with root package name */
    private final x0 f2290a;

    /* renamed from: b  reason: collision with root package name */
    private final List<x0> f2291b;

    /* renamed from: c  reason: collision with root package name */
    private final String f2292c;

    /* renamed from: d  reason: collision with root package name */
    private final int f2293d;

    /* renamed from: e  reason: collision with root package name */
    private final x.z f2294e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b extends h2.e.a {

        /* renamed from: a  reason: collision with root package name */
        private x0 f2295a;

        /* renamed from: b  reason: collision with root package name */
        private List<x0> f2296b;

        /* renamed from: c  reason: collision with root package name */
        private String f2297c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f2298d;

        /* renamed from: e  reason: collision with root package name */
        private x.z f2299e;

        @Override // androidx.camera.core.impl.h2.e.a
        public h2.e a() {
            String str = "";
            if (this.f2295a == null) {
                str = " surface";
            }
            if (this.f2296b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.f2298d == null) {
                str = str + " surfaceGroupId";
            }
            if (this.f2299e == null) {
                str = str + " dynamicRange";
            }
            if (str.isEmpty()) {
                return new g(this.f2295a, this.f2296b, this.f2297c, this.f2298d.intValue(), this.f2299e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.h2.e.a
        public h2.e.a b(x.z zVar) {
            if (zVar != null) {
                this.f2299e = zVar;
                return this;
            }
            throw new NullPointerException("Null dynamicRange");
        }

        @Override // androidx.camera.core.impl.h2.e.a
        public h2.e.a c(String str) {
            this.f2297c = str;
            return this;
        }

        @Override // androidx.camera.core.impl.h2.e.a
        public h2.e.a d(List<x0> list) {
            if (list != null) {
                this.f2296b = list;
                return this;
            }
            throw new NullPointerException("Null sharedSurfaces");
        }

        @Override // androidx.camera.core.impl.h2.e.a
        public h2.e.a e(int i10) {
            this.f2298d = Integer.valueOf(i10);
            return this;
        }

        public h2.e.a f(x0 x0Var) {
            if (x0Var != null) {
                this.f2295a = x0Var;
                return this;
            }
            throw new NullPointerException("Null surface");
        }
    }

    private g(x0 x0Var, List<x0> list, String str, int i10, x.z zVar) {
        this.f2290a = x0Var;
        this.f2291b = list;
        this.f2292c = str;
        this.f2293d = i10;
        this.f2294e = zVar;
    }

    @Override // androidx.camera.core.impl.h2.e
    public x.z b() {
        return this.f2294e;
    }

    @Override // androidx.camera.core.impl.h2.e
    public String c() {
        return this.f2292c;
    }

    @Override // androidx.camera.core.impl.h2.e
    public List<x0> d() {
        return this.f2291b;
    }

    @Override // androidx.camera.core.impl.h2.e
    public x0 e() {
        return this.f2290a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h2.e) {
            h2.e eVar = (h2.e) obj;
            return this.f2290a.equals(eVar.e()) && this.f2291b.equals(eVar.d()) && ((str = this.f2292c) != null ? str.equals(eVar.c()) : eVar.c() == null) && this.f2293d == eVar.f() && this.f2294e.equals(eVar.b());
        }
        return false;
    }

    @Override // androidx.camera.core.impl.h2.e
    public int f() {
        return this.f2293d;
    }

    public int hashCode() {
        int hashCode = (((this.f2290a.hashCode() ^ 1000003) * 1000003) ^ this.f2291b.hashCode()) * 1000003;
        String str = this.f2292c;
        return ((((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f2293d) * 1000003) ^ this.f2294e.hashCode();
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f2290a + ", sharedSurfaces=" + this.f2291b + ", physicalCameraId=" + this.f2292c + ", surfaceGroupId=" + this.f2293d + ", dynamicRange=" + this.f2294e + "}";
    }
}
