package defpackage;

import j$.util.Collection;
import j$.util.Iterator$EL;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cmw  reason: default package */
/* loaded from: classes.dex */
public final class cmw implements clv {
    public static final lph a = flc.a;
    public static final String b = cly.a.toLanguageTag();
    public final crf c;
    public final cpd d;
    public final cnt e;
    public final cji f;
    public final Optional g;
    public final mar h;
    public final maq i;
    public final AtomicReference j = new AtomicReference(Locale.ROOT);
    public final AtomicReference k = new AtomicReference(Locale.ROOT);
    public final AtomicBoolean l = new AtomicBoolean(false);
    public final AtomicBoolean m = new AtomicBoolean(false);
    public final Map n = new HashMap();
    public final List o;
    public final bdy p;
    private final ihp q;

    public cmw(crf crfVar, cpd cpdVar, cnt cntVar, cji cjiVar, Optional optional, mar marVar, bdy bdyVar) {
        new HashMap();
        this.o = new CopyOnWriteArrayList();
        this.q = ihp.a(getClass());
        this.c = crfVar;
        this.d = cpdVar;
        this.e = cntVar;
        this.f = cjiVar;
        this.g = optional;
        this.h = marVar;
        this.i = new hsx(marVar);
        this.p = bdyVar;
    }

    private final man u() {
        return this.q.b(new lab() { // from class: cmg
            @Override // defpackage.lab
            public final Object a() {
                final cmw cmwVar = cmw.this;
                cmwVar.f.A(new cmv(cmwVar));
                final boolean isEmpty = cmwVar.d.f().isEmpty();
                return lys.g(lys.h(maf.q(lys.h(cmwVar.c.h(), new lzc() { // from class: cmm
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        Collection.EL.stream(cmw.this.f.v()).forEach(new cmf((Set) obj, 0));
                        return mai.a;
                    }
                }, cmwVar.h)), new lzc() { // from class: cmh
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        Void r1 = (Void) obj;
                        return cmw.this.p(isEmpty);
                    }
                }, lzj.a), new cmn(cmwVar, 1), lzj.a);
            }
        });
    }

    @Override // defpackage.clq
    public final man a() {
        return lys.g(maf.q(u()), new cmn(this, 0), this.i);
    }

    @Override // defpackage.clq
    public final man b(Locale locale) {
        return lys.h(maf.q(u()), new cmk(this, locale, 1), this.h);
    }

    @Override // defpackage.clq
    public final void c(Optional optional) {
        if (!optional.isEmpty() && !((String) optional.get()).isEmpty()) {
            Object obj = optional.get();
            cji cjiVar = this.f;
            lph lphVar = clu.a;
            Optional findAny = Collection.EL.stream(cjiVar.v()).filter(new clr(obj, 1)).findAny();
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "onSourceLanguageChanged", 592, "PersistentLanguageManagerImpl.java")).G("PersistentLanguageManagerImpl::onSourceLanguageChanged: %s (%s)", findAny, obj);
            Iterator$EL.forEachRemaining(this.o.iterator(), new cmf(findAny, 4));
            return;
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "onLanguageNoChanged", 647, "PersistentLanguageManagerImpl.java")).s("PersistentLanguageManagerImpl::onLanguageNoChanged: called!");
        Iterator$EL.forEachRemaining(this.o.iterator(), new cme(2));
    }

    @Override // defpackage.clq
    public final void d(Locale locale) {
        this.p.g(this.i.a(new cmp(this, locale, 1)), a);
    }

    @Override // defpackage.clq
    public final void e(Locale locale, Optional optional) {
        this.d.k(locale.toLanguageTag());
        mgb.Q(lys.h(lys.g(maf.q(u()), new cmr(this, locale, optional, 1), this.i), new cmk(this, locale, 0), this.h), new cmu(locale), this.h);
    }

    @Override // defpackage.clq
    public final void f(final Locale locale, final cre creVar, final Optional optional, Optional optional2) {
        this.d.g(locale.toLanguageTag());
        mgb.Q(lys.h(lys.g(maf.q(u()), new cmc(this, locale, 3), this.i), new lzc() { // from class: cmq
            @Override // defpackage.lzc
            public final man a(Object obj) {
                boolean booleanValue = ((Boolean) obj).booleanValue();
                cre creVar2 = creVar;
                if (booleanValue) {
                    Optional optional3 = optional;
                    Locale locale2 = locale;
                    cmw cmwVar = cmw.this;
                    cmwVar.d.m(locale2);
                    return cmwVar.c.d(locale2, creVar2, optional3.map(new Function() { // from class: cmd
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            cln clnVar = (cln) obj2;
                            lph lphVar = cmw.a;
                            Objects.requireNonNull(clnVar);
                            return new pac(clnVar);
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }));
                }
                return mgb.H(new cri("should not download", crg.NOT_EXECUTED, crh.SUPERPACKS, Optional.of(creVar2)));
            }
        }, this.h), new cmt(this, locale, creVar, optional2), this.i);
    }

    @Override // defpackage.clv
    @Deprecated
    public final Locale g() {
        a.s(this.j, Locale.ROOT, Locale.forLanguageTag(this.d.d(b)));
        return (Locale) this.j.get();
    }

    @Override // defpackage.clv
    public final Locale h() {
        return this.d.e(cly.a);
    }

    @Override // defpackage.clv
    public final void i() {
        if (this.f.S()) {
            return;
        }
        this.p.g(this.i.a(new cmo(this, 1)), a);
    }

    @Override // defpackage.clv
    public final void j() {
        if (this.f.S()) {
            return;
        }
        this.p.g(this.i.a(new cmo(this, 0)), a);
    }

    @Override // defpackage.clv
    public final void k(Locale locale) {
        if (this.f.S()) {
            return;
        }
        lph lphVar = a;
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "setActiveLanguageAndUpdateListeners", 131, "PersistentLanguageManagerImpl.java")).v("setActiveLanguageAndUpdateListeners: Persisting active language %s", locale);
        this.p.g(lys.g(maf.q(u()), new cmc(this, locale, 0), this.i), lphVar);
    }

    @Override // defpackage.clv
    public final void l(Locale locale, cll cllVar) {
        if (cllVar == cll.STATE_NOT_AVAILABLE) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "updateLanguageState", 193, "PersistentLanguageManagerImpl.java")).s("updateLanguageState(): state cannot be updated to 'not available'.");
        } else {
            this.p.g(lys.g(maf.q(u()), new cmr(this, locale, cllVar, 0), this.i), a);
        }
    }

    @Override // defpackage.clv
    public final void m(ckc ckcVar) {
        this.p.g(lys.g(maf.q(u()), new cmc(this, ckcVar, 4), this.i), a);
    }

    @Override // defpackage.clv
    public final void n(ckc ckcVar) {
        this.i.execute(new cmp(this, ckcVar, 0));
    }

    public final lgy o() {
        return lgy.h(this.n);
    }

    public final man p(final boolean z) {
        this.n.clear();
        ArrayList arrayList = new ArrayList();
        for (final Locale locale : this.f.v()) {
            arrayList.add(lys.g(lys.g(lys.g(maf.q(this.c.a(new lmy(locale))), new kza() { // from class: cmi
                @Override // defpackage.kza
                public final Object a(Object obj) {
                    Boolean bool = (Boolean) obj;
                    if (z && Boolean.TRUE.equals(bool)) {
                        cmw.this.d.g(locale.toLanguageTag());
                    }
                    return bool;
                }
            }, this.h), new cmc(this, locale, 2), this.h), new cmc(this, locale, 1), this.i));
        }
        return mgb.E(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void q() {
        Iterator$EL.forEachRemaining(this.o.iterator(), new cmf(o(), 5));
    }

    public final void r(Locale locale, cll cllVar) {
        if (cll.DOWNLOADING.equals(cllVar) || cll.DOWNLOADED.equals(cllVar)) {
            this.d.g(locale.toLanguageTag());
        }
        this.n.put(locale, cllVar);
        q();
    }

    public final boolean s() {
        if (!((Locale) this.j.get()).getLanguage().equals(((Locale) this.k.get()).getLanguage())) {
            return true;
        }
        return false;
    }

    public final boolean t() {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "uiShouldShowTranslateChip", 876, "PersistentLanguageManagerImpl.java")).J("uiShouldShowTranslateChip: %s, %s", this.l.get(), this.m.get());
        if (this.l.get() && this.m.get()) {
            return true;
        }
        return false;
    }
}
