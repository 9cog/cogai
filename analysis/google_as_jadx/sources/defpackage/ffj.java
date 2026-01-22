package defpackage;

import j$.util.Map;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ffj  reason: default package */
/* loaded from: classes.dex */
public final class ffj implements fez {
    public static final List a = obr.P(ffu.e, ffu.f, ffu.g, ffu.h);
    public final ofi b;
    private final Map c;
    private final Map d;
    private final hdy e;
    private final Optional f;
    private final Optional g;
    private final ffe h;
    private final fhy i;
    private final fau j;

    public ffj(ofi ofiVar, fhy fhyVar, fau fauVar, Map map, Map map2, hdy hdyVar, Optional optional, Optional optional2, hdy hdyVar2) {
        ogo.e(ofiVar, "numHotseatPrediction");
        ogo.e(fhyVar, "sessionManager");
        ogo.e(fauVar, "predictorScorer");
        ogo.e(hdyVar, "configReader");
        ogo.e(optional, "postureManager");
        ogo.e(optional2, "avatarIngressOptional");
        ogo.e(hdyVar2, "avatarConfigReader");
        this.b = ofiVar;
        this.i = fhyVar;
        this.j = fauVar;
        this.c = map;
        this.d = map2;
        this.e = hdyVar;
        this.f = optional;
        this.g = optional2;
        this.h = ffe.a;
    }

    private final ewx h(ewx ewxVar, boolean z) {
        String str;
        List P;
        ewx e;
        if (z) {
            str = "";
        } else {
            str = ewxVar.a;
        }
        ocb[] ocbVarArr = new ocb[3];
        ocbVarArr[0] = new ocb("", obr.P(fdd.p, fdd.i, fdd.a, fdd.d, fdd.b, fdd.e, fdd.l));
        if (((exb) this.e.f()).j && ((exb) this.e.f()).O && ((fey) ogy.d(this.f, new fey() { // from class: ffg
            @Override // defpackage.fey
            public final eww a() {
                List list = ffj.a;
                return eww.a;
            }
        })).a() != eww.c) {
            P = obr.P(fdd.f, fdd.g, fdd.m);
        } else {
            P = obr.P(fdd.f, fdd.n);
        }
        ocbVarArr[1] = new ocb("hotseat", P);
        ocbVarArr[2] = new ocb("home", obr.N(fdd.m));
        List<fdd> list = (List) obr.D(ocbVarArr).get(str);
        if (list == null) {
            return ewxVar;
        }
        ewx ewxVar2 = ewxVar;
        for (fdd fddVar : list) {
            fdc fdcVar = (fdc) this.d.get(fddVar);
            if (fdcVar != null && (e = fdcVar.e(ewxVar)) != null) {
                ewxVar2 = e;
            }
        }
        return ewxVar2;
    }

    private final boolean i() {
        if (this.i.g() && this.i.f("hotseat")) {
            return true;
        }
        return false;
    }

    private final boolean j() {
        if (i() && ((Number) this.b.a()).intValue() > 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.fez
    public final ffe a() {
        return this.h;
    }

    @Override // defpackage.fez
    public final void d(String str, oft oftVar) {
        ewx ewxVar;
        List list;
        if (!this.c.isEmpty()) {
            Map map = this.c;
            LinkedHashMap linkedHashMap = new LinkedHashMap(obr.B(map.size()));
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                ffr ffrVar = (ffr) entry.getValue();
                ewx b = ffrVar.b(str);
                i = Math.max(i, ffrVar.a());
                if (!ogo.i(str, "hotseat") || j()) {
                    fau fauVar = this.j;
                    ffu d = ffrVar.d();
                    ewx a2 = ewx.a(b.a, obr.au(b.b));
                    int a3 = ffrVar.a();
                    ffrVar.k();
                    fauVar.d(d, a2, a3);
                }
                linkedHashMap.put(key, b);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (g().keySet().contains(entry2.getKey())) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            this.g.isPresent();
            if (!ogo.i(str, "hotseat") || i()) {
                ewx ewxVar2 = (ewx) Map.EL.getOrDefault(linkedHashMap2, exc.c, new ewx(str));
                if (((exb) this.e.f()).n) {
                    ldv ldvVar = new ldv();
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        ewx ewxVar3 = (ewx) entry3.getValue();
                        Float f = (Float) g().get((ffu) entry3.getKey());
                        if (f == null) {
                            ((lpe) flv.a.h()).s("No weight found for active predictor.");
                        } else {
                            List list2 = ewxVar3.b;
                            ArrayList<ewi> arrayList = new ArrayList();
                            for (Object obj : list2) {
                                if (obj instanceof ewi) {
                                    arrayList.add(obj);
                                }
                            }
                            for (ewi ewiVar : arrayList) {
                                ldvVar.b(ewiVar).add(Float.valueOf(ewiVar.f * f.floatValue()));
                            }
                        }
                    }
                    float ac = obr.ac(g().values());
                    java.util.Map u = ldvVar.u();
                    ArrayList arrayList2 = new ArrayList(u.size());
                    for (Map.Entry entry4 : u.entrySet()) {
                        Object key2 = entry4.getKey();
                        ogo.d(key2, "component1(...)");
                        Object value = entry4.getValue();
                        ogo.d(value, "component2(...)");
                        arrayList2.add(ewi.e((ewi) key2, null, null, obr.ac((Collection) value) / ac, 31));
                    }
                    ewxVar2 = new ewx(str, obr.au(arrayList2));
                } else if (((exb) this.e.f()).g != ffu.h || ((exb) this.e.f()).u) {
                    ffu ffuVar = ((exb) this.e.f()).g;
                    ffu ffuVar2 = ffu.h;
                    if (ffuVar != ffuVar2 || ((ewxVar = (ewx) linkedHashMap2.get(ffuVar2)) != null && (list = ewxVar.b) != null && !list.isEmpty())) {
                        ewxVar2 = (ewx) Map.EL.getOrDefault(linkedHashMap2, ((exb) this.e.f()).g, ewxVar2);
                    }
                }
                List list3 = ewxVar2.b;
                if (list3.size() > 1) {
                    obr.W(list3, new ffh());
                }
                ewx h = h(ewxVar2, true);
                ewx h2 = h(ewx.a(h.a, obr.au(h.b)), false);
                oftVar.a(h2);
                if (!ogo.i(str, "hotseat") || j()) {
                    this.j.a(this.h, h2, i);
                }
                if (ogo.i(str, "hotseat") && j()) {
                    ewx a4 = ewx.a("home", obr.au(h.b));
                    obr.aH(a4.b, new ffi(h2, this));
                    ewx h3 = h(a4, false);
                    this.g.isPresent();
                    oftVar.a(h3);
                }
            }
        }
    }

    @Override // defpackage.fez
    public final void f(String str) {
        ogo.e(str, "packageName");
    }

    public final java.util.Map g() {
        return obr.D(new ocb(ffu.e, Float.valueOf(((exb) this.e.f()).X)), new ocb(ffu.f, Float.valueOf(((exb) this.e.f()).Y)), new ocb(ffu.g, Float.valueOf(((exb) this.e.f()).Z)), new ocb(ffu.h, Float.valueOf(0.0f)));
    }

    @Override // defpackage.fez
    public final void b() {
    }

    @Override // defpackage.fez
    public final void e() {
    }

    @Override // defpackage.fez
    public final void c(ewx ewxVar, oft oftVar) {
    }
}
