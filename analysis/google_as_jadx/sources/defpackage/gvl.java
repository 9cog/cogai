package defpackage;

import android.icu.util.ULocale;
import android.text.TextUtils;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: gvl  reason: default package */
/* loaded from: classes.dex */
public final class gvl extends gut {
    public static final /* synthetic */ int q = 0;
    public final clx m;
    public final cji n;
    public final Map o;
    public final Map p;
    private final gvk r;

    public gvl(maq maqVar, clx clxVar, cji cjiVar) {
        super(maqVar);
        this.r = new gvk(this);
        this.o = new HashMap();
        this.p = new HashMap();
        this.m = clxVar;
        this.n = cjiVar;
    }

    private final man r(final String str) {
        return lys.g(o(), new kza() { // from class: gva
            @Override // defpackage.kza
            public final Object a(Object obj) {
                Void r1 = (Void) obj;
                return gvl.this.p(str);
            }
        }, this.b);
    }

    private final man s() {
        return lys.g(lys.h(maf.q(o()), new gvb(this, 1), this.b), new kza() { // from class: guw
            @Override // defpackage.kza
            public final Object a(Object obj) {
                Void r3 = (Void) obj;
                gvl gvlVar = gvl.this;
                return (List) Collection.EL.stream(gvlVar.o.entrySet()).map(new guz(gvlVar, 2)).collect(Collectors.toCollection(new gvc(0)));
            }
        }, this.b);
    }

    @Override // defpackage.gut
    public final void a(String str) {
        if (!TextUtils.equals(str, ULocale.ENGLISH.getName())) {
            q(str, true);
        }
    }

    @Override // defpackage.gut
    public final void b() {
        this.m.c(Optional.empty());
    }

    @Override // defpackage.gut
    public final void d(String str) {
        mgb.Q(r(str), new gvd(this, 4), this.b);
    }

    @Override // defpackage.gut
    public final void e() {
        gse a = gsf.a();
        a.d(ULocale.ENGLISH.getName());
        this.c.i(a.a());
    }

    @Override // defpackage.gut
    public final void g() {
        mgb.Q(s(), new gvd(this, 2), this.b);
    }

    @Override // defpackage.gut
    public final void h() {
        mgb.Q(s(), new gvd(this, 3), this.b);
    }

    @Override // defpackage.gut
    public final void i() {
        mgb.Q(s(), new gvd(this, 0), this.b);
    }

    @Override // defpackage.gut
    public final void j() {
        mgb.Q(s(), new gvd(this, 1), this.b);
    }

    @Override // defpackage.gut
    public final void k() {
        this.m.t(this.r);
    }

    @Override // defpackage.gut
    public final void l(String str) {
        if (!TextUtils.equals(str, ULocale.ENGLISH.getName())) {
            q(str, false);
        }
    }

    @Override // defpackage.gut
    public final void m() {
        this.m.m(this.r);
    }

    @Override // defpackage.gut
    public final void n(String str) {
        this.m.c(Optional.of(str));
    }

    public final man o() {
        if (!this.o.isEmpty()) {
            return mai.a;
        }
        return lys.h(maf.q(this.m.a()), new gvb(this, 0), this.b);
    }

    public final Optional p(final String str) {
        Optional findFirst = Collection.EL.stream(this.o.entrySet()).filter(new Predicate() { // from class: gux
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i = gvl.q;
                return TextUtils.equals(clu.c((Locale) ((Map.Entry) obj).getKey()), str);
            }
        }).findFirst();
        if (findFirst.isPresent()) {
            return Optional.of((Locale) ((Map.Entry) findFirst.get()).getKey());
        }
        return Optional.empty();
    }

    public final void q(String str, boolean z) {
        mgb.Q(r(str), new gvi(this, z), this.b);
    }
}
