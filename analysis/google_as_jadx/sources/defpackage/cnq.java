package defpackage;

import android.content.Context;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cnq  reason: default package */
/* loaded from: classes.dex */
public final class cnq implements clx {
    public static final lph a = flc.a;
    public final Context b;
    public final cji c;
    public final cpc d;
    public final Optional e;
    public final maq f;
    public final bdy v;
    private final maq w;
    private final bdy y;
    public final List g = new CopyOnWriteArrayList();
    public final AtomicReference h = new AtomicReference(lmh.a);
    public final AtomicReference i = new AtomicReference(lmh.a);
    public final AtomicReference j = new AtomicReference(Optional.of(Locale.US));
    public final AtomicReference k = new AtomicReference(Optional.empty());
    public final AtomicReference l = new AtomicReference(dzi.DETECTION_RESET);
    public final AtomicReference m = new AtomicReference(Locale.ROOT);
    public final AtomicReference n = new AtomicReference(Locale.ROOT);
    public final AtomicBoolean o = new AtomicBoolean(false);
    public final AtomicBoolean p = new AtomicBoolean(false);
    public final AtomicBoolean q = new AtomicBoolean(false);
    public final AtomicBoolean r = new AtomicBoolean(false);
    private int x = 0;
    int s = 0;
    public Optional t = Optional.empty();
    public final ihp u = ihp.a(getClass());

    public cnq(Context context, cji cjiVar, bdy bdyVar, cpc cpcVar, Optional optional, maq maqVar, bdy bdyVar2) {
        this.b = context;
        this.c = cjiVar;
        this.y = bdyVar;
        this.d = cpcVar;
        this.e = optional;
        this.w = maqVar;
        this.v = bdyVar2;
        this.f = new hsx(maqVar);
    }

    private final void A(String str, cnl cnlVar) {
        mgb.Q(z(), new cnk(cnlVar, str, 0), this.w);
    }

    public static boolean w(Locale locale, Optional optional) {
        if (optional.isPresent() && ((Locale) optional.get()).equals(locale)) {
            return true;
        }
        return false;
    }

    public static final void x(Throwable th, String str, Optional optional) {
        ((lpe) ((lpe) ((lpe) a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl", "logErrorAndMaybeUpdateListener", 812, "RemoteLanguageManagerImpl.java")).v("%s", str);
        optional.ifPresent(new cnd(0));
    }

    private final man z() {
        return this.u.b(new lab() { // from class: cmy
            @Override // defpackage.lab
            public final Object a() {
                cnq cnqVar = cnq.this;
                ihp ihpVar = cnqVar.u;
                Objects.requireNonNull(ihpVar);
                return lys.g(maf.q(ckz.b(cnqVar.b, Optional.of(new pac(ihpVar)))), new cng(cnqVar, 0), lzj.a);
            }
        });
    }

    @Override // defpackage.clq
    public final man a() {
        return lys.g(maf.q(z()), new cng(this, 1), this.w);
    }

    @Override // defpackage.clq
    public final man b(Locale locale) {
        throw null;
    }

    @Override // defpackage.clq
    public final void c(Optional optional) {
        mgb.Q(z(), new cnj(optional), this.w);
    }

    @Override // defpackage.clq
    public final void d(Locale locale) {
        throw null;
    }

    @Override // defpackage.clq
    public final void e(Locale locale, Optional optional) {
        mgb.Q(z(), new cnk(locale, optional, 1), this.w);
    }

    @Override // defpackage.clq
    public final void f(Locale locale, cre creVar, Optional optional, Optional optional2) {
        mgb.Q(z(), new cni(locale, creVar, optional, optional2), this.w);
    }

    @Override // defpackage.clx
    public final int g() {
        return this.s;
    }

    @Override // defpackage.clx
    public final int h() {
        return this.x;
    }

    @Override // defpackage.clx
    public final Optional i() {
        return (Optional) this.k.get();
    }

    @Override // defpackage.clx
    public final void j() {
        this.q.set(false);
        this.r.set(false);
        this.e.ifPresent(new cnd(2));
        n(Optional.empty(), dzi.DETECTION_RESET);
        Collection.EL.stream(this.g).forEach(new cnd(1));
        if (this.c.S()) {
            A("clearTempSessionLanguagesInfo", new cne(this, 0));
        } else {
            A("clearTempSessionLanguagesInfo", new cne(this, 2));
        }
    }

    @Override // defpackage.clx
    public final void k() {
        this.x++;
    }

    @Override // defpackage.clx
    public final void l(final Consumer consumer) {
        this.v.g(this.f.b(new Callable() { // from class: cmx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                cnq cnqVar = cnq.this;
                Optional of = Optional.of(consumer);
                cnqVar.t = of;
                return of;
            }
        }), a);
    }

    @Override // defpackage.clx
    public final void m(clw clwVar) {
        this.g.remove(clwVar);
    }

    @Override // defpackage.clx
    public final void n(Optional optional, dzi dziVar) {
        mgb.Q(z(), new cnh(this, optional, dziVar), this.f);
    }

    @Override // defpackage.clx
    public final void o(Locale locale) {
        this.q.set(true);
        if (this.c.S()) {
            u(locale);
        } else {
            A("setActiveLanguageAndUpdateListeners", new cne(locale, 1));
        }
    }

    @Override // defpackage.clx
    public final void p() {
        this.r.set(true);
        y((Optional) this.j.get(), dzi.SWITCH_SUCCEEDED);
    }

    @Override // defpackage.clx
    public final boolean q() {
        return this.q.get();
    }

    @Override // defpackage.clx
    public final long s() {
        return this.y.d();
    }

    @Override // defpackage.clx
    public final void t(final clw clwVar) {
        A("addListenerAndGetInfo", new cnl() { // from class: cnf
            @Override // defpackage.cnl
            public final void a(cky ckyVar) {
                Locale forLanguageTag;
                cnq cnqVar = cnq.this;
                List list = cnqVar.g;
                clw clwVar2 = clwVar;
                list.add(clwVar2);
                clwVar2.aY((lgy) cnqVar.h.get());
                if (cnqVar.c.S()) {
                    a.s(cnqVar.m, Locale.ROOT, Locale.forLanguageTag(ckyVar.b.f()));
                    forLanguageTag = (Locale) cnqVar.m.get();
                } else {
                    forLanguageTag = Locale.forLanguageTag(ckyVar.b.e());
                }
                clwVar2.j(forLanguageTag);
                cnqVar.c.am();
                if (!cnqVar.q()) {
                    final Optional optional = (Optional) cnqVar.k.get();
                    if (optional.isEmpty()) {
                        clwVar2.k(Optional.empty(), dzi.DETECTION_RESET);
                    } else {
                        Runnable runnable = new Runnable() { // from class: cnc
                            @Override // java.lang.Runnable
                            public final void run() {
                                ((lpe) cnq.a.l().j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl", "updateOnDetectedAudioLanguageChanged", 1001, "RemoteLanguageManagerImpl.java")).v("updateOnDetectedAudioLanguageChanged(): No translation preference for %s", Optional.this);
                            }
                        };
                        Integer num = (Integer) ((lgy) cnqVar.i.get()).get((Locale) optional.get());
                        if (num == null) {
                            runnable.run();
                        } else {
                            num.intValue();
                        }
                        clwVar2.k(optional, (dzi) cnqVar.l.get());
                    }
                }
                clwVar2.c(cnqVar.p.get());
            }
        });
    }

    public final void u(Locale locale) {
        if (((lgy) this.h.get()).containsKey(locale) && ((lgy) this.h.get()).get(locale) == cll.DOWNLOADED) {
            this.m.set(locale);
            Collection.EL.forEach(this.g, new cnb(locale, 1));
            return;
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl", "setSelectedAudioLanguageAndUpdateListeners", 933, "RemoteLanguageManagerImpl.java")).v("setSourceLanguageAndUpdateListeners(): %s resources are missing, not set as source language.", locale);
    }

    public final boolean v(Locale locale, dzi dziVar) {
        if (!((Optional) this.k.get()).isEmpty() && ((Locale) ((Optional) this.k.get()).get()).equals(locale) && dziVar == this.l.get()) {
            return false;
        }
        return true;
    }

    public final void y(final Optional optional, final dzi dziVar) {
        if (dziVar == dzi.SWITCH_SUCCEEDED || dziVar == dzi.NO_SWITCH_ALREADY_DETECTED || dziVar == dzi.DETECTION_RESET) {
            this.j.set(optional);
        }
        this.k.set(optional);
        this.l.set(dziVar);
        if (!optional.isEmpty()) {
            Optional optional2 = this.e;
            Instant.now();
            optional2.ifPresent(new cnb(optional, 0));
        }
        Collection.EL.stream(this.g).forEach(new Consumer() { // from class: cna
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                lph lphVar = cnq.a;
                ((clw) obj).k(Optional.this, dziVar);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.clx
    public final void r() {
    }
}
