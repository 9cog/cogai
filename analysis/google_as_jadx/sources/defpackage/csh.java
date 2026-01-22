package defpackage;

import android.content.Context;
import j$.time.Duration;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: csh  reason: default package */
/* loaded from: classes.dex */
public final class csh implements crf {
    public static final lph a = flc.a;
    public final Optional b;
    public final ctl c;
    public final cji d;
    public final maq e;
    public final maq f;
    public final HashMap g = new HashMap();
    final cjh h;
    public final nxn i;
    public final fhq j;
    public final bdy k;
    private final Context l;

    public csh(Context context, Optional optional, ctl ctlVar, fhq fhqVar, cji cjiVar, nxn nxnVar, maq maqVar, bdy bdyVar) {
        csd csdVar = new csd(this);
        this.h = csdVar;
        this.l = context;
        this.b = optional;
        this.c = ctlVar;
        this.j = fhqVar;
        this.d = cjiVar;
        this.i = nxnVar;
        this.e = maqVar;
        this.f = new hsx(maqVar);
        this.k = bdyVar;
        cjiVar.A(csdVar);
    }

    public static ijj j(ijj ijjVar, csg csgVar) {
        iji f = ijj.f();
        f.d(csgVar.a);
        f.e(ijjVar.a());
        lgq h = ijjVar.h(csgVar.b);
        int i = ((lmc) h).c;
        for (int i2 = 0; i2 < i; i2++) {
            inn f2 = ((ino) h.get(i2)).f();
            f2.l(csgVar.a);
            f2.n(false);
            f.b(f2.a());
        }
        return f.a();
    }

    public static final csg l(Locale locale) {
        return new csg(ctc.a(locale), 1610612736L, new crr(locale));
    }

    @Override // defpackage.crf
    public final man a(Set set) {
        ArrayList arrayList = new ArrayList();
        int i = ctc.b;
        arrayList.add(this.c.d("captions_i18n_v0_mandatory", this.e));
        if (this.d.aj()) {
            arrayList.add(((crl) this.b.get()).c());
        }
        arrayList.addAll((Collection) Collection.EL.stream(set).map(new crn(this, 0)).collect(Collectors.toCollection(new crq(0))));
        return lys.g(maf.q(mgb.E(arrayList)), new cro(1), this.e);
    }

    @Override // defpackage.crf
    public final man b() {
        return lys.h(maf.q(mgb.N(new crv(this, 0), this.f)), new crw(this, 0), this.f);
    }

    @Override // defpackage.crf
    public final man c(Locale locale) {
        return this.c.f(lgq.m(ctc.a(locale)));
    }

    @Override // defpackage.crf
    public final man d(final Locale locale, cre creVar, Optional optional) {
        if (Objects.equals(creVar, cre.BACKGROUND) && dph.b(this.l)) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceDownloaderImpl", "downloadLanguageResources", 166, "CaptionsResourceDownloaderImpl.java")).s("downloadLanguageResources(), skip due to in repair mode.");
            return mai.a;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(lys.h(maf.q(lys.h(h(), new crt(this, locale, creVar, 2), this.f)), new crt(this, creVar, locale, 1), this.f));
        if (this.d.aj()) {
            arrayList.add(lys.h(maf.q(((crl) this.b.get()).g()), new csb(this, locale, 1), this.f));
        }
        final man E = mgb.E(arrayList);
        optional.ifPresent(new Consumer() { // from class: crs
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                final ctm ctmVar = new ctm(ctc.a(locale), Duration.ofSeconds(1L), (pac) obj);
                long j = ivf.a;
                ivl.a.a(ctmVar);
                E.c(new Runnable() { // from class: cru
                    @Override // java.lang.Runnable
                    public final void run() {
                        lph lphVar = csh.a;
                        long j2 = ivf.a;
                        ivl.a.b(ivh.this);
                    }
                }, lzj.a);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return lys.g(E, new cro(2), this.e);
    }

    @Override // defpackage.crf
    public final man e(Set set, cre creVar) {
        man k;
        ArrayList arrayList = new ArrayList();
        if (Objects.equals(creVar, cre.BACKGROUND) && dph.b(this.l)) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceDownloaderImpl", "downloadMandatoryResources", 486, "CaptionsResourceDownloaderImpl.java")).s("downloadMandatoryResources(), skip due to in repair mode.");
            k = mai.a;
        } else {
            int i = ctc.b;
            k = k(creVar, new csg("captions_i18n_v0_mandatory", 104857600L, new csc(0)));
        }
        arrayList.add(k);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(d((Locale) it.next(), creVar, Optional.empty()));
        }
        return lys.g(mgb.E(arrayList), new cro(3), this.e);
    }

    @Override // defpackage.crf
    public final man f(Locale locale) {
        man I;
        if (this.d.aj()) {
            I = ((crl) this.b.get()).f();
        } else {
            I = mgb.I(0L);
        }
        return lys.g(mgb.F(I, lys.g(maf.q(mgb.N(new crv(this, 1), this.f)), new crz(new csg(ctc.a(locale), 1610612736L, new crr(locale)), 1), this.f)), new cro(4), this.f);
    }

    @Override // defpackage.crf
    public final man g() {
        return lys.g(lys.h(maf.q(h()), new crw(this, 1), this.e), new cro(0), this.e);
    }

    @Override // defpackage.crf
    public final man h() {
        HashSet hashSet = new HashSet(this.d.w());
        if (this.d.aj()) {
            return lys.g(((crl) this.b.get()).a(), new crz(hashSet, 2), this.e);
        }
        return mgb.I(lhz.G(hashSet));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [cji, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [cji, java.lang.Object] */
    @Override // defpackage.crf
    public final man i(Set set) {
        fhq fhqVar = this.j;
        nxn nxnVar = (nxn) fhqVar.c;
        nxnVar.b = nxnVar.a.i();
        nxnVar.c = nxn.a(nxnVar.a.q(), nxnVar.b);
        ((HashMap) fhqVar.b).clear();
        return e(set, cre.BACKGROUND);
    }

    public final man k(final cre creVar, final csg csgVar) {
        return mgb.N(new lzb() { // from class: crm
            @Override // defpackage.lzb
            public final man a() {
                csh cshVar = csh.this;
                HashMap hashMap = cshVar.g;
                csg csgVar2 = csgVar;
                cre creVar2 = creVar;
                String str = csgVar2.a;
                if (hashMap.containsKey(str)) {
                    cse cseVar = (cse) cshVar.g.get(str);
                    if (cseVar.a.equals(creVar2) && !cseVar.b.isDone()) {
                        return cseVar.b;
                    }
                }
                cshVar.g.put(str, new cse(creVar2, lys.h(maf.q(mgb.N(new cry(cshVar, creVar2, 1), cshVar.f)), new crt(cshVar, csgVar2, creVar2, 0), cshVar.f)));
                return ((cse) cshVar.g.get(str)).b;
            }
        }, this.f);
    }
}
