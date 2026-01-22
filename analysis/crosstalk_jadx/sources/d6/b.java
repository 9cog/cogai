package d6;

import android.graphics.Point;
import android.graphics.Rect;
import b3.r;
import b6.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import q3.ji;
import q3.ki;
import q3.li;
import q3.ni;
import q3.oi;
import q3.pi;
import q3.qi;
import q3.ri;
import q3.si;
import q3.ti;
import q3.ui;
import q3.vi;
import q3.wi;
/* loaded from: classes.dex */
public final class b implements c6.a {

    /* renamed from: a  reason: collision with root package name */
    private final wi f8343a;

    public b(wi wiVar) {
        this.f8343a = wiVar;
    }

    private static a.b o(ki kiVar) {
        if (kiVar == null) {
            return null;
        }
        return new a.b(kiVar.h(), kiVar.e(), kiVar.b(), kiVar.c(), kiVar.d(), kiVar.f(), kiVar.l(), kiVar.j());
    }

    @Override // c6.a
    public final a.i a() {
        si l10 = this.f8343a.l();
        if (l10 != null) {
            return new a.i(l10.c(), l10.b());
        }
        return null;
    }

    @Override // c6.a
    public final a.e b() {
        oi f10 = this.f8343a.f();
        if (f10 != null) {
            return new a.e(f10.h(), f10.l(), f10.y(), f10.w(), f10.s(), f10.d(), f10.b(), f10.c(), f10.e(), f10.x(), f10.t(), f10.j(), f10.f(), f10.v());
        }
        return null;
    }

    @Override // c6.a
    public final Rect c() {
        Point[] z9 = this.f8343a.z();
        if (z9 != null) {
            int i10 = Integer.MIN_VALUE;
            int i11 = Integer.MIN_VALUE;
            int i12 = Integer.MAX_VALUE;
            int i13 = Integer.MAX_VALUE;
            for (Point point : z9) {
                i12 = Math.min(i12, point.x);
                i10 = Math.max(i10, point.x);
                i13 = Math.min(i13, point.y);
                i11 = Math.max(i11, point.y);
            }
            return new Rect(i12, i13, i10, i11);
        }
        return null;
    }

    @Override // c6.a
    public final String d() {
        return this.f8343a.x();
    }

    @Override // c6.a
    public final a.c e() {
        li d10 = this.f8343a.d();
        if (d10 != null) {
            return new a.c(d10.j(), d10.d(), d10.e(), d10.f(), d10.h(), o(d10.c()), o(d10.b()));
        }
        return null;
    }

    @Override // c6.a
    public final int f() {
        return this.f8343a.c();
    }

    @Override // c6.a
    public final a.j g() {
        ti s9 = this.f8343a.s();
        if (s9 != null) {
            return new a.j(s9.b(), s9.c());
        }
        return null;
    }

    @Override // c6.a
    public final int getFormat() {
        return this.f8343a.b();
    }

    @Override // c6.a
    public final a.k getUrl() {
        ui t9 = this.f8343a.t();
        if (t9 != null) {
            return new a.k(t9.b(), t9.c());
        }
        return null;
    }

    @Override // c6.a
    public final a.d h() {
        ni e10 = this.f8343a.e();
        if (e10 != null) {
            ri b10 = e10.b();
            a.h hVar = b10 != null ? new a.h(b10.c(), b10.h(), b10.f(), b10.b(), b10.e(), b10.d(), b10.j()) : null;
            String c10 = e10.c();
            String d10 = e10.d();
            si[] h10 = e10.h();
            ArrayList arrayList = new ArrayList();
            if (h10 != null) {
                for (si siVar : h10) {
                    if (siVar != null) {
                        arrayList.add(new a.i(siVar.c(), siVar.b()));
                    }
                }
            }
            pi[] f10 = e10.f();
            ArrayList arrayList2 = new ArrayList();
            if (f10 != null) {
                for (pi piVar : f10) {
                    if (piVar != null) {
                        arrayList2.add(new a.f(piVar.b(), piVar.c(), piVar.e(), piVar.d()));
                    }
                }
            }
            List asList = e10.j() != null ? Arrays.asList((String[]) r.k(e10.j())) : new ArrayList();
            ji[] e11 = e10.e();
            ArrayList arrayList3 = new ArrayList();
            if (e11 != null) {
                for (ji jiVar : e11) {
                    if (jiVar != null) {
                        arrayList3.add(new a.C0077a(jiVar.b(), jiVar.c()));
                    }
                }
            }
            return new a.d(hVar, c10, d10, arrayList, arrayList2, asList, arrayList3);
        }
        return null;
    }

    @Override // c6.a
    public final String i() {
        return this.f8343a.w();
    }

    @Override // c6.a
    public final byte[] j() {
        return this.f8343a.y();
    }

    @Override // c6.a
    public final Point[] k() {
        return this.f8343a.z();
    }

    @Override // c6.a
    public final a.f l() {
        pi h10 = this.f8343a.h();
        if (h10 == null) {
            return null;
        }
        return new a.f(h10.b(), h10.c(), h10.e(), h10.d());
    }

    @Override // c6.a
    public final a.g m() {
        qi j10 = this.f8343a.j();
        if (j10 != null) {
            return new a.g(j10.b(), j10.c());
        }
        return null;
    }

    @Override // c6.a
    public final a.l n() {
        vi v9 = this.f8343a.v();
        if (v9 != null) {
            return new a.l(v9.d(), v9.c(), v9.b());
        }
        return null;
    }
}
