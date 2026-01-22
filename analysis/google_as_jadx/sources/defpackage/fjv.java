package defpackage;

import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: fjv  reason: default package */
/* loaded from: classes.dex */
public final class fjv {
    public final Set a;
    public final fcv b;
    public final Optional c;
    private final eyu d;
    private final eyp e;
    private final nco f;
    private final hdy g;
    private final fau h;

    public fjv(final Set set, fcv fcvVar, Optional optional, eyu eyuVar, eyp eypVar, fau fauVar, nco ncoVar, hdy hdyVar) {
        this.a = set;
        this.b = fcvVar;
        this.c = optional;
        this.d = eyuVar;
        this.e = eypVar;
        this.h = fauVar;
        this.f = ncoVar;
        this.g = hdyVar;
        lph lphVar = dwy.a;
        duy.a.execute(new Runnable() { // from class: fju
            @Override // java.lang.Runnable
            public final void run() {
                Collection.EL.forEach(set, new fjt(1));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [egr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10, types: [egr] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.Map, java.lang.Object] */
    public final void a(final String str, ewk ewkVar) {
        String str2;
        Object obj;
        float f;
        bge bgeVar;
        ewi ewiVar;
        Object obj2;
        float f2;
        int i = ewkVar.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i == 5 && ((exb) this.g.f()).i) {
                        this.e.c(ewkVar);
                        return;
                    }
                    return;
                }
                this.b.f(str, ewkVar);
                this.c.isPresent();
                ((oft) this.f.a()).a("hotseat");
                ((oft) this.f.a()).a("home");
                ((oft) this.f.a()).a("widgets");
                ((oft) this.f.a()).a("widgets_hub");
                return;
            }
            this.e.b(ewkVar);
            return;
        }
        fau fauVar = this.h;
        Object obj3 = fauVar.c;
        if (ohg.b.a() < ((exb) fauVar.d).V) {
            int b = ((ohg) fauVar.c).b(100000000);
            Iterator it = fauVar.e.entrySet().iterator();
            while (true) {
                ewi ewiVar2 = null;
                str2 = "Unknown echo prediction source.";
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                fas fasVar = (fas) entry.getKey();
                far farVar = (far) entry.getValue();
                bgf bgfVar = fasVar.a;
                String str3 = fasVar.b;
                ewx ewxVar = farVar.a;
                int i2 = farVar.b;
                List list = ewxVar.b;
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    if (obj4 instanceof ewi) {
                        arrayList.add(obj4);
                    }
                }
                List ap = obr.ap(arrayList, new fat());
                if (bgfVar == bgf.UNKNOWN_SOURCE) {
                    ((lpe) fli.a.h()).s("Unknown echo prediction source.");
                } else if (i2 >= ((exb) fauVar.d).W) {
                    Iterator it2 = ap.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        ?? next = it2.next();
                        if (ogo.i((ewi) next, ewkVar.c)) {
                            ewiVar2 = next;
                            break;
                        }
                    }
                    Object obj5 = fauVar.a;
                    ewi ewiVar3 = ewiVar2;
                    if (ewiVar3 != null) {
                        obj2 = obj5;
                        f2 = ((float) Math.rint(ewiVar3.f * 100.0f)) / 100.0f;
                    } else {
                        obj2 = obj5;
                        f2 = 0.0f;
                    }
                    obj2.b(fau.c(f2, bgfVar, obr.ad(ap, ewiVar3), str3, ap.size(), i2, ewkVar.d, b, farVar.c, fau.e(ewkVar), -1, bge.UNKNOWN_PROMOTER_STATE));
                    it = it;
                }
            }
            for (Map.Entry entry2 : fauVar.f.entrySet()) {
                fas fasVar2 = (fas) entry2.getKey();
                faq faqVar = (faq) entry2.getValue();
                bgf bgfVar2 = fasVar2.a;
                String str4 = fasVar2.b;
                List list2 = faqVar.b;
                int i3 = faqVar.a;
                if (bgfVar2 == bgf.UNKNOWN_SOURCE) {
                    ((lpe) fli.a.h()).s(str2);
                } else if (!list2.isEmpty()) {
                    Iterator it3 = list2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            obj = it3.next();
                            if (ogo.i(((ocb) obj).a, ewkVar.c)) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    ?? r13 = fauVar.a;
                    ocb ocbVar = (ocb) obj;
                    if (ocbVar != null && (ewiVar = (ewi) ocbVar.a) != null) {
                        f = ewiVar.f;
                    } else {
                        f = 0.0f;
                    }
                    int ad = obr.ad(list2, ocbVar);
                    int size = list2.size();
                    String str5 = ewkVar.d;
                    boolean e = fau.e(ewkVar);
                    if (ocbVar == null || (bgeVar = (bge) ocbVar.b) == null) {
                        bgeVar = bge.APP_NOT_PROMOTED;
                    }
                    r13.b(fau.c(f, bgfVar2, ad, str4, size, 0, str5, b, 0, e, i3, bgeVar));
                    str2 = str2;
                }
            }
        }
        ((Optional) fauVar.b).isPresent();
        dud dudVar = (dud) ((Optional) fauVar.b).get().f();
        fauVar.e.clear();
        fauVar.b();
        this.d.e(ewkVar);
        Collection.EL.forEach(this.a, new Consumer() { // from class: fjr
            @Override // java.util.function.Consumer
            public final void accept(Object obj6) {
                ((ffs) obj6).l(str);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        ((oft) this.f.a()).a("hotseat");
    }
}
