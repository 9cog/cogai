package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Comparator;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ial  reason: default package */
/* loaded from: classes.dex */
public final class ial implements icd {
    public final iet a;
    public final icj b;
    public final ibn c;
    public final Executor d;
    public final huz e;
    private final ibn f;
    private final Uri g;
    private final Uri h;
    private final ico i;
    private final nzn j;

    public ial(iet ietVar, icj icjVar, ibn ibnVar, ibn ibnVar2, Uri uri, Uri uri2, ico icoVar, nzn nznVar, Executor executor, huz huzVar) {
        this.a = ietVar;
        this.b = icjVar;
        this.c = ibnVar;
        this.f = ibnVar2;
        this.g = uri;
        this.h = uri2;
        this.i = icoVar;
        this.j = nznVar;
        this.d = executor;
        this.e = huzVar;
    }

    private static man j() {
        return mgb.H(new IllegalStateException("Migration flag had unexpected state"));
    }

    private final void k(Uri uri) {
        if (this.j.o(uri)) {
            this.j.m(uri);
        }
    }

    @Override // defpackage.icd
    public final man a() {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return j();
                }
                return this.f.a();
            }
            return knj.D(b(this.b.a()), new iaf(this, 0), this.d);
        }
        return this.b.a();
    }

    public final man b(man manVar) {
        return knj.y(knj.C(manVar, new kza() { // from class: iaj
            @Override // defpackage.kza
            public final Object a(Object obj) {
                if (r1 != 0) {
                    return new igi(true, obj, null);
                }
                return new igi(false, null, (Exception) obj);
            }
        }, this.d), Exception.class, new kza() { // from class: iaj
            @Override // defpackage.kza
            public final Object a(Object obj) {
                if (r1 != 0) {
                    return new igi(true, obj, null);
                }
                return new igi(false, null, (Exception) obj);
            }
        }, this.d);
    }

    @Override // defpackage.icd
    public final man c() {
        Comparator comparator = new Comparator() { // from class: iai
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return gsc.v((hvw) obj).compareTo(gsc.v((hvw) obj2));
            }
        };
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return j();
                }
                return this.f.c();
            }
            return knj.D(b(this.b.c()), new iae(this, comparator, 8), this.d);
        }
        return this.b.c();
    }

    @Override // defpackage.icd
    public final man d() {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return j();
                }
                try {
                    k(this.g);
                    return this.f.d();
                } catch (IOException e) {
                    return mgb.H(e);
                }
            }
            try {
                k(this.h);
                return knj.D(this.b.d(), new iaf(this, 1), this.d);
            } catch (IOException e2) {
                return mgb.H(e2);
            }
        }
        try {
            k(this.g);
            k(this.h);
            return this.b.d();
        } catch (IOException e3) {
            return mgb.H(e3);
        }
    }

    @Override // defpackage.icd
    public final man e(hvw hvwVar) {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return j();
                }
                return this.f.e(hvwVar);
            }
            return knj.D(b(this.b.e(hvwVar)), new iae(this, hvwVar, 2), this.d);
        }
        return this.b.e(hvwVar);
    }

    @Override // defpackage.icd
    public final man f(lhz lhzVar) {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return j();
                }
                return this.f.f(lhzVar);
            }
            return knj.D(b(this.b.f(lhzVar)), new iae(this, lhzVar, 4), this.d);
        }
        return this.b.f(lhzVar);
    }

    @Override // defpackage.icd
    public final man g(hvw hvwVar) {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return j();
                }
                return this.f.g(hvwVar);
            }
            return knj.D(b(this.b.g(hvwVar)), new iae(this, hvwVar, 6), this.d);
        }
        return this.b.g(hvwVar);
    }

    @Override // defpackage.icd
    public final man h(hvw hvwVar, hvy hvyVar) {
        int ordinal = this.i.a().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return j();
                }
                return this.f.h(hvwVar, hvyVar);
            }
            return knj.D(b(this.b.h(hvwVar, hvyVar)), new iah(this, hvwVar, hvyVar, 2), this.d);
        }
        return this.b.h(hvwVar, hvyVar);
    }

    public final man i(igi igiVar, igi igiVar2, int i) {
        this.e.D();
        if (iey.b(10000L)) {
            if (igiVar.equals(igiVar2)) {
                this.a.p(1106);
            } else {
                this.a.p(i);
            }
        }
        if (igiVar.a) {
            return mgb.I(igiVar.a());
        }
        return mgb.H((Throwable) igiVar.b());
    }
}
