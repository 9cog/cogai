package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import android.util.Size;
import androidx.camera.camera2.internal.l0;
import androidx.lifecycle.LiveData;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import x.r;
/* loaded from: classes.dex */
public final class l0 implements androidx.camera.core.impl.f0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f1917a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.f0 f1918b;

    /* renamed from: c  reason: collision with root package name */
    private final w.h f1919c;

    /* renamed from: e  reason: collision with root package name */
    private s f1921e;

    /* renamed from: h  reason: collision with root package name */
    private final a<x.r> f1924h;

    /* renamed from: j  reason: collision with root package name */
    private final androidx.camera.core.impl.b2 f1926j;

    /* renamed from: k  reason: collision with root package name */
    private final androidx.camera.core.impl.d1 f1927k;

    /* renamed from: l  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.x0 f1928l;

    /* renamed from: d  reason: collision with root package name */
    private final Object f1920d = new Object();

    /* renamed from: f  reason: collision with root package name */
    private a<Integer> f1922f = null;

    /* renamed from: g  reason: collision with root package name */
    private a<x.n1> f1923g = null;

    /* renamed from: i  reason: collision with root package name */
    private List<Pair<androidx.camera.core.impl.k, Executor>> f1925i = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a<T> extends androidx.lifecycle.p<T> {

        /* renamed from: m  reason: collision with root package name */
        private LiveData<T> f1929m;

        /* renamed from: n  reason: collision with root package name */
        private final T f1930n;

        a(T t9) {
            this.f1930n = t9;
        }

        @Override // androidx.lifecycle.LiveData
        public T e() {
            LiveData<T> liveData = this.f1929m;
            return liveData == null ? this.f1930n : liveData.e();
        }

        /* JADX WARN: Multi-variable type inference failed */
        void r(LiveData<T> liveData) {
            LiveData liveData2 = (LiveData<T>) this.f1929m;
            if (liveData2 != null) {
                super.q(liveData2);
            }
            this.f1929m = liveData;
            super.p(liveData, new androidx.lifecycle.s() { // from class: androidx.camera.camera2.internal.k0
                @Override // androidx.lifecycle.s
                public final void a(Object obj) {
                    l0.a.this.o(obj);
                }
            });
        }
    }

    public l0(String str, androidx.camera.camera2.internal.compat.x0 x0Var) {
        String str2 = (String) w0.h.k(str);
        this.f1917a = str2;
        this.f1928l = x0Var;
        androidx.camera.camera2.internal.compat.f0 c10 = x0Var.c(str2);
        this.f1918b = c10;
        this.f1919c = new w.h(this);
        this.f1926j = t.g.a(str, c10);
        this.f1927k = new g1(str);
        this.f1924h = new a<>(x.r.a(r.b.CLOSED));
    }

    private void r() {
        s();
    }

    private void s() {
        String str;
        int p10 = p();
        if (p10 == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (p10 == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (p10 == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (p10 == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (p10 != 4) {
            str = "Unknown value: " + p10;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        x.r0.e("Camera2CameraInfo", "Device Level: " + str);
    }

    @Override // x.p
    public int a() {
        return h(0);
    }

    @Override // androidx.camera.core.impl.f0
    public String b() {
        return this.f1917a;
    }

    @Override // x.p
    public LiveData<Integer> c() {
        synchronized (this.f1920d) {
            s sVar = this.f1921e;
            if (sVar == null) {
                if (this.f1922f == null) {
                    this.f1922f = new a<>(0);
                }
                return this.f1922f;
            }
            a<Integer> aVar = this.f1922f;
            if (aVar != null) {
                return aVar;
            }
            return sVar.E().f();
        }
    }

    @Override // androidx.camera.core.impl.f0
    public /* synthetic */ androidx.camera.core.impl.f0 d() {
        return androidx.camera.core.impl.e0.a(this);
    }

    @Override // x.p
    public LiveData<x.r> e() {
        return this.f1924h;
    }

    @Override // x.p
    public int f() {
        Integer num = (Integer) this.f1918b.a(CameraCharacteristics.LENS_FACING);
        w0.h.b(num != null, "Unable to get the lens facing of the camera.");
        return j2.a(num.intValue());
    }

    @Override // androidx.camera.core.impl.f0
    public List<Size> g(int i10) {
        Size[] a10 = this.f1918b.b().a(i10);
        return a10 != null ? Arrays.asList(a10) : Collections.emptyList();
    }

    @Override // x.p
    public int h(int i10) {
        return androidx.camera.core.impl.utils.c.a(androidx.camera.core.impl.utils.c.b(i10), o(), 1 == f());
    }

    @Override // x.p
    public boolean i() {
        androidx.camera.camera2.internal.compat.f0 f0Var = this.f1918b;
        Objects.requireNonNull(f0Var);
        return u.g.a(new j0(f0Var));
    }

    @Override // androidx.camera.core.impl.f0
    public androidx.camera.core.impl.b2 j() {
        return this.f1926j;
    }

    @Override // androidx.camera.core.impl.f0
    public List<Size> k(int i10) {
        Size[] b10 = this.f1918b.b().b(i10);
        return b10 != null ? Arrays.asList(b10) : Collections.emptyList();
    }

    @Override // x.p
    public LiveData<x.n1> l() {
        synchronized (this.f1920d) {
            s sVar = this.f1921e;
            if (sVar == null) {
                if (this.f1923g == null) {
                    this.f1923g = new a<>(t3.g(this.f1918b));
                }
                return this.f1923g;
            }
            a<x.n1> aVar = this.f1923g;
            if (aVar != null) {
                return aVar;
            }
            return sVar.G().i();
        }
    }

    public w.h m() {
        return this.f1919c;
    }

    public androidx.camera.camera2.internal.compat.f0 n() {
        return this.f1918b;
    }

    int o() {
        Integer num = (Integer) this.f1918b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        w0.h.k(num);
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int p() {
        Integer num = (Integer) this.f1918b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        w0.h.k(num);
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(s sVar) {
        synchronized (this.f1920d) {
            this.f1921e = sVar;
            a<x.n1> aVar = this.f1923g;
            if (aVar != null) {
                aVar.r(sVar.G().i());
            }
            a<Integer> aVar2 = this.f1922f;
            if (aVar2 != null) {
                aVar2.r(this.f1921e.E().f());
            }
            List<Pair<androidx.camera.core.impl.k, Executor>> list = this.f1925i;
            if (list != null) {
                for (Pair<androidx.camera.core.impl.k, Executor> pair : list) {
                    this.f1921e.u((Executor) pair.second, (androidx.camera.core.impl.k) pair.first);
                }
                this.f1925i = null;
            }
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(LiveData<x.r> liveData) {
        this.f1924h.r(liveData);
    }
}
