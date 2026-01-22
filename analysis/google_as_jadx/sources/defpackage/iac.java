package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: iac  reason: default package */
/* loaded from: classes.dex */
public final class iac implements hzw {
    public final ibf a;
    public final Executor b;
    private final iet c;
    private final icg d;
    private final ibf e;
    private final Uri f;
    private final Uri g;
    private final huz h;
    private final ico i;
    private final nzn j;

    public iac(iet ietVar, icg icgVar, ibf ibfVar, ibf ibfVar2, Uri uri, Uri uri2, ico icoVar, nzn nznVar, Executor executor, huz huzVar) {
        this.c = ietVar;
        this.d = icgVar;
        this.e = ibfVar2;
        this.a = ibfVar;
        this.f = uri;
        this.g = uri2;
        this.i = icoVar;
        this.j = nznVar;
        this.b = executor;
        this.h = huzVar;
    }

    private static man q() {
        return mgb.H(new IllegalStateException("Migration flag had unexpected state"));
    }

    private final void r(Uri uri) {
        if (this.j.o(uri)) {
            this.j.m(uri);
        }
    }

    @Override // defpackage.hzw
    public final man a(hvj hvjVar) {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.a(hvjVar);
            }
            return knj.D(n(this.d.a(hvjVar)), new hzx(this, (mnz) hvjVar, 16), this.b);
        }
        return this.d.a(hvjVar);
    }

    @Override // defpackage.hzw
    public final man b() {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.b();
            }
            return knj.D(n(this.d.b()), new hzz(this, 1), this.b);
        }
        return this.d.b();
    }

    @Override // defpackage.hzw
    public final man c() {
        iab iabVar = new iab(0);
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.c();
            }
            return knj.D(n(this.d.c()), new hzx(this, iabVar, 0), this.b);
        }
        return this.d.c();
    }

    @Override // defpackage.hzw
    public final man d() {
        iab iabVar = new iab(1);
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.d();
            }
            return knj.D(n(this.d.d()), new hzx(this, iabVar, 12), this.b);
        }
        return this.d.d();
    }

    @Override // defpackage.hzw
    public final man e() {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.e();
            }
            return knj.D(n(this.d.e()), new hzz(this, 2), this.b);
        }
        return this.d.e();
    }

    @Override // defpackage.hzw
    public final man f() {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                try {
                    r(this.f);
                    return mai.a;
                } catch (IOException e) {
                    return mgb.H(e);
                }
            }
            try {
                r(this.g);
                return mai.a;
            } catch (IOException e2) {
                return mgb.H(e2);
            }
        }
        try {
            r(this.f);
            r(this.g);
            return mai.a;
        } catch (IOException e3) {
            return mgb.H(e3);
        }
    }

    @Override // defpackage.hzw
    public final man g(hvs hvsVar) {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.g(hvsVar);
            }
            return knj.D(n(this.d.g(hvsVar)), new hzx(this, (mnz) hvsVar, 15), this.b);
        }
        return this.d.g(hvsVar);
    }

    @Override // defpackage.hzw
    public final man h(hvs hvsVar) {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.h(hvsVar);
            }
            return knj.D(n(this.d.h(hvsVar)), new hzx(this, (mnz) hvsVar, 10), this.b);
        }
        return this.d.h(hvsVar);
    }

    @Override // defpackage.hzw
    public final man i(hvs hvsVar) {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.i(hvsVar);
            }
            return knj.D(n(this.d.i(hvsVar)), new hzx(this, (mnz) hvsVar, 9), this.b);
        }
        return this.d.i(hvsVar);
    }

    @Override // defpackage.hzw
    public final man j(List list) {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.j(list);
            }
            return knj.D(n(this.d.j(list)), new hzx(this, list, 13), this.b);
        }
        return this.d.j(list);
    }

    @Override // defpackage.hzw
    public final man k() {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.k();
            }
            return knj.D(n(this.d.k()), new hzz(this, 0), this.b);
        }
        return this.d.k();
    }

    @Override // defpackage.hzw
    public final man l(hvs hvsVar, hvj hvjVar) {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.l(hvsVar, hvjVar);
            }
            return knj.D(n(this.d.l(hvsVar, hvjVar)), new iaa(this, hvsVar, hvjVar, 0), this.b);
        }
        return this.d.l(hvsVar, hvjVar);
    }

    @Override // defpackage.hzw
    public final man m(List list) {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return q();
                }
                return this.e.m(list);
            }
            return knj.D(n(this.d.m(list)), new hzx(this, list, 5), this.b);
        }
        return this.d.m(list);
    }

    public final man n(man manVar) {
        return knj.y(knj.C(manVar, new kza() { // from class: hzy
            @Override // defpackage.kza
            public final Object a(Object obj) {
                if (r1 != 0) {
                    return new igi(true, obj, null);
                }
                return new igi(false, null, (Exception) obj);
            }
        }, this.b), Exception.class, new kza() { // from class: hzy
            @Override // defpackage.kza
            public final Object a(Object obj) {
                if (r1 != 0) {
                    return new igi(true, obj, null);
                }
                return new igi(false, null, (Exception) obj);
            }
        }, this.b);
    }

    public final man o(igi igiVar, igi igiVar2, int i) {
        this.h.D();
        if (iey.b(10000L)) {
            if (igiVar.equals(igiVar2)) {
                this.c.p(1107);
            } else {
                this.c.p(i);
            }
        }
        if (igiVar.a) {
            return mgb.I(igiVar.a());
        }
        return mgb.H((Throwable) igiVar.b());
    }

    public final man p(igi igiVar, igi igiVar2, Comparator comparator, int i) {
        this.h.D();
        if (iey.b(10000L)) {
            if (igi.d(igiVar, igiVar2, comparator)) {
                this.c.p(1106);
            } else {
                this.c.p(i);
            }
        }
        if (igiVar.a) {
            List list = (List) igiVar.a();
            hgz.at(list);
            return mgb.I(list);
        }
        Object b = igiVar.b();
        hgz.at(b);
        return mgb.H((Throwable) b);
    }
}
