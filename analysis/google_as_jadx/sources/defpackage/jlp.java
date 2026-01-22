package defpackage;

import android.content.Context;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jlp  reason: default package */
/* loaded from: classes.dex */
public final class jlp {
    public static final lph a = lph.o("LPRequestClient");
    public final jkz b;
    public final jlv c;
    public final jir d;
    public final maq e;
    private final Context f;

    public jlp(jkz jkzVar, jlv jlvVar, Context context, jir jirVar, maq maqVar) {
        ogo.e(jkzVar, "languagePackManager");
        ogo.e(jlvVar, "languagePackRequestState");
        ogo.e(context, "context");
        ogo.e(jirVar, "appFlowLogger");
        ogo.e(maqVar, "lightweightExecutor");
        this.b = jkzVar;
        this.c = jlvVar;
        this.f = context;
        this.d = jirVar;
        this.e = maqVar;
    }

    public static final /* synthetic */ man d(jlp jlpVar, bjs bjsVar, String str, Optional optional, jkw jkwVar, kzi kziVar, Optional optional2) {
        if (!ogo.i(str, jkwVar.a.toLanguageTag())) {
            ((lpe) a.h()).G("Requested locale %s does not match the locale of the download candidate: %s. This could be API misuse.", str, jkwVar.a);
        }
        jlv jlvVar = jlpVar.c;
        bdy r = jro.r(jno.b.createBuilder());
        r.D(str);
        final jlj jljVar = new jlj(r, 3);
        optional.ifPresent(new Consumer() { // from class: jlb
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                lph lphVar = jlp.a;
                oft.this.a(obj);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        man a2 = jlvVar.a(r.C());
        man D = knj.D(a2, new jle(new jlm(jlpVar, jkwVar, optional2, kziVar), 1), jlpVar.e);
        Context context = jlpVar.f;
        String languageTag = jkwVar.a.toLanguageTag();
        ogo.d(languageTag, "toLanguageTag(...)");
        knj.E(D, new jli(context, languageTag, jkwVar.b), jlpVar.e);
        return knj.C(a2, new jld(new jll(bjsVar, D, 0), 1), jlpVar.e);
    }

    public final man a() {
        ((lpe) a.f()).s("#getAllPacks");
        jkz jkzVar = this.b;
        final man c = jkzVar.c();
        final man f = jkzVar.f();
        final man d = jkzVar.d();
        return knj.L(c, f, d).m(new Callable() { // from class: jlf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                lph lphVar = jlp.a;
                return new jlg((lgq) mgb.P(man.this), (lgq) mgb.P(f), (lgq) mgb.P(d));
            }
        }, this.e);
    }

    public final man b(final jno jnoVar) {
        ogo.e(jnoVar, "languagePackRequest");
        jkz jkzVar = this.b;
        final man c = jkzVar.c();
        final man d = jkzVar.d();
        return knj.L(c, d).m(new Callable() { // from class: jlc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                lgq<jkw> lgqVar = (lgq) mgb.P(man.this);
                lgq lgqVar2 = (lgq) mgb.P(d);
                ogo.b(lgqVar2);
                ArrayList<jkw> arrayList = new ArrayList();
                Iterator<E> it = lgqVar2.iterator();
                while (true) {
                    boolean z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    jkw jkwVar = (jkw) next;
                    if (lgqVar.isEmpty()) {
                        ((lpe) jlp.a.g()).s("No downloadable packs available. Return installed packs.");
                    } else {
                        ogo.b(lgqVar);
                        if (!(lgqVar instanceof Collection) || !lgqVar.isEmpty()) {
                            for (jkw jkwVar2 : lgqVar) {
                                if (jkwVar2.a.equals(jkwVar.a) && jkwVar2.b >= jkwVar.b) {
                                    break;
                                }
                            }
                        }
                        z = false;
                        ((lpe) jlp.a.b()).H("Due to rollback enablement, inspecting validity of pack %s. Result: %b", jkwVar.b(), z);
                        if (z) {
                        }
                    }
                    arrayList.add(next);
                }
                ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
                for (jkw jkwVar3 : arrayList) {
                    ogo.b(lgqVar);
                    ogo.e(jkwVar3, "installedPack");
                    ogo.e(lgqVar, "downloadablePacks");
                    if (jkwVar3.d.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : lgqVar) {
                            if (((jkw) obj).d(jkwVar3)) {
                                arrayList3.add(obj);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : arrayList3) {
                            if (((jkw) obj2).c()) {
                                arrayList4.add(obj2);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj3 : arrayList4) {
                            if (!((jkw) obj3).d.isEmpty()) {
                                arrayList5.add(obj3);
                            }
                        }
                        if (arrayList5.isEmpty()) {
                            ((lpe) jlp.a.b()).E("No feature-containing match found for [%s, %d].", jkwVar3.a, jkwVar3.b);
                        } else {
                            if (arrayList5.size() > 1) {
                                ((lpe) jlp.a.f()).K("Multiple downloadable packs found for [%s %d] which could perform a feature override. Merging configs with one of them arbitrarily: %s", jkwVar3.a, Integer.valueOf(jkwVar3.b), arrayList5.get(0));
                            }
                            jkwVar3 = new jkw(jkwVar3.a, jkwVar3.b, jkwVar3.h, jkwVar3.c, ((jkw) arrayList5.get(0)).d, jkwVar3.e, jkwVar3.f, jkwVar3.g);
                        }
                    }
                    arrayList2.add(jkwVar3);
                }
                return jro.k(jro.l(hgz.C(arrayList2), jnoVar));
            }
        }, this.e);
    }

    public final man c(jno jnoVar) {
        ogo.e(jnoVar, "languagePackRequest");
        return knj.C(this.b.c(), new jld(new jlj(jnoVar, 2), 0), this.e);
    }

    public final man e(String str, int i, Optional optional, kzi kziVar, Optional optional2) {
        ogo.e(str, "locale");
        ogo.e(optional, "applicationDomain");
        ogo.e(optional2, "downloadCondition");
        this.d.a(jjc.E);
        ogo.e(str, "locale");
        ogo.e(optional, "applicationDomain");
        ogo.e(optional2, "downloadCondition");
        return knj.D(a(), new jle(new jlo(str, i, this, optional, kziVar, optional2), 0), this.e);
    }
}
