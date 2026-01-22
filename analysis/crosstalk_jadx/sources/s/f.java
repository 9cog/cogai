package s;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final a f15204a;

    /* loaded from: classes.dex */
    interface a {
        void a(long j10);

        void b(Surface surface);

        void c(long j10);

        String d();

        void e();

        void f(String str);

        Object g();

        Surface getSurface();
    }

    public f(int i10, Surface surface) {
        a hVar;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            hVar = new n(i10, surface);
        } else if (i11 >= 28) {
            hVar = new m(i10, surface);
        } else if (i11 >= 26) {
            hVar = new k(i10, surface);
        } else if (i11 < 24) {
            this.f15204a = new o(surface);
            return;
        } else {
            hVar = new h(i10, surface);
        }
        this.f15204a = hVar;
    }

    private f(a aVar) {
        this.f15204a = aVar;
    }

    public static f i(Object obj) {
        if (obj == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        a l10 = i10 >= 33 ? n.l((OutputConfiguration) obj) : i10 >= 28 ? m.k((OutputConfiguration) obj) : i10 >= 26 ? k.j((OutputConfiguration) obj) : i10 >= 24 ? h.i((OutputConfiguration) obj) : null;
        if (l10 == null) {
            return null;
        }
        return new f(l10);
    }

    public void a(Surface surface) {
        this.f15204a.b(surface);
    }

    public void b() {
        this.f15204a.e();
    }

    public String c() {
        return this.f15204a.d();
    }

    public Surface d() {
        return this.f15204a.getSurface();
    }

    public void e(long j10) {
        this.f15204a.c(j10);
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f15204a.equals(((f) obj).f15204a);
        }
        return false;
    }

    public void f(String str) {
        this.f15204a.f(str);
    }

    public void g(long j10) {
        this.f15204a.a(j10);
    }

    public Object h() {
        return this.f15204a.g();
    }

    public int hashCode() {
        return this.f15204a.hashCode();
    }
}
