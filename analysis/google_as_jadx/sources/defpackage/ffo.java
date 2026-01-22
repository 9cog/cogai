package defpackage;

import j$.util.Map;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ffo  reason: default package */
/* loaded from: classes.dex */
public final class ffo implements fez {
    public static final List a = obr.P(ffu.e, ffu.f, ffu.g, ffu.h);
    public final ofi b;
    private final Map c;
    private final Map d;
    private final hdy e;
    private final Optional f;
    private final Optional g;
    private final ffe h;
    private final Map i;
    private final fau j;
    private final fhy k;

    public ffo(ofi ofiVar, fau fauVar, Map map, Map map2, hdy hdyVar, ebm ebmVar, fjp fjpVar, Optional optional, fhy fhyVar, Optional optional2) {
        List P;
        ogo.e(ofiVar, "numHotseatPrediction");
        ogo.e(fauVar, "predictorScorer");
        ogo.e(hdyVar, "configReader");
        ogo.e(ebmVar, "buildInfo");
        ogo.e(fjpVar, "systemRequest");
        ogo.e(optional, "postureManager");
        ogo.e(fhyVar, "sessionManager");
        ogo.e(optional2, "avatarIngressOptional");
        this.b = ofiVar;
        this.j = fauVar;
        this.c = map;
        this.d = map2;
        this.e = hdyVar;
        this.f = optional;
        this.k = fhyVar;
        this.g = optional2;
        this.h = ffe.b;
        ocb[] ocbVarArr = new ocb[3];
        ocbVarArr[0] = new ocb("", obr.P(fdd.p, fdd.i, fdd.a, fdd.d, fdd.b, fdd.e, fdd.l));
        if (((exb) hdyVar.f()).j && ((exb) hdyVar.f()).O && ((fey) ogy.d(optional, new fey() { // from class: ffk
            @Override // defpackage.fey
            public final eww a() {
                List list = ffo.a;
                return eww.a;
            }
        })).a() != eww.c) {
            P = obr.P(fdd.f, fdd.g, fdd.m);
        } else {
            P = obr.P(fdd.f, fdd.n);
        }
        ocbVarArr[1] = new ocb("hotseat", P);
        ocbVarArr[2] = new ocb("home", obr.N(fdd.m));
        this.i = obr.D(ocbVarArr);
    }

    private final ffl h(String str) {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.c.entrySet()) {
            int ordinal = ((ffu) entry.getKey()).ordinal();
            if (ordinal != 4) {
                if (ordinal != 5) {
                    if (ordinal != 6) {
                        if (ordinal == 7) {
                            int i = ((exb) this.e.f()).aa;
                            if (((exb) this.e.f()).u && !ogo.i(str, "hotseat") && ogo.i(str, "home")) {
                                boolean z2 = ((exb) this.e.f()).v;
                            }
                        }
                    } else {
                        z = ((exb) this.e.f()).t;
                    }
                } else {
                    z = ((exb) this.e.f()).t;
                }
                if (z) {
                }
            }
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(obr.B(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            ffr ffrVar = (ffr) entry2.getValue();
            ewx b = ffrVar.b(str);
            if (!ogo.i(str, "hotseat") || ((Number) this.b.a()).intValue() != 0) {
                fau fauVar = this.j;
                ffu d = ffrVar.d();
                ewx a2 = ewx.a(b.a, obr.au(b.b));
                int a3 = ffrVar.a();
                ffrVar.k();
                fauVar.d(d, a2, a3);
            }
            linkedHashMap2.put(key, new ffl(b.a, b.b, ffrVar.a()));
        }
        ffl fflVar = (ffl) linkedHashMap2.get(ffu.h);
        ffl fflVar2 = (ffl) linkedHashMap2.get(ffu.e);
        int i2 = 0;
        if (((exb) this.e.f()).n) {
            ldv ldvVar = new ldv();
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                ffl fflVar3 = (ffl) entry3.getValue();
                Float f = (Float) g().get((ffu) entry3.getKey());
                if (f == null) {
                    ((lpe) flv.a.h()).s("No weight found for active predictor.");
                } else {
                    List list = fflVar3.b;
                    ArrayList<ewi> arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof ewi) {
                            arrayList.add(obj);
                        }
                    }
                    for (ewi ewiVar : arrayList) {
                        ldvVar.b(ewiVar).add(Float.valueOf(ewiVar.f * f.floatValue()));
                    }
                    i2 = Math.max(fflVar3.c, i2);
                }
            }
            float ac = obr.ac(g().values());
            Map u = ldvVar.u();
            ArrayList arrayList2 = new ArrayList(u.size());
            for (Map.Entry entry4 : u.entrySet()) {
                Object key2 = entry4.getKey();
                ogo.d(key2, "component1(...)");
                Object value = entry4.getValue();
                ogo.d(value, "component2(...)");
                arrayList2.add(ewi.e((ewi) key2, null, null, obr.ac((Collection) value) / ac, 31));
            }
            return new ffl(str, obr.au(arrayList2), i2);
        } else if (fflVar == null || fflVar.b.isEmpty()) {
            if (fflVar2 != null) {
                return fflVar2;
            }
            return new ffl(str, new ArrayList(), 0);
        } else {
            return fflVar;
        }
    }

    private final void i(ffl fflVar) {
        List list = fflVar.b;
        if (list.size() > 1) {
            obr.W(list, new ffm());
        }
        for (fdd fddVar : (Iterable) Map.EL.getOrDefault(this.i, "", odc.a)) {
            fdc fdcVar = (fdc) this.d.get(fddVar);
            if (fdcVar != null) {
                fdcVar.e(fflVar.a());
            }
        }
    }

    private final void j(ffl fflVar) {
        for (fdd fddVar : (Iterable) Map.EL.getOrDefault(this.i, fflVar.a, odc.a)) {
            fdc fdcVar = (fdc) this.d.get(fddVar);
            if (fdcVar != null) {
                fdcVar.e(fflVar.a());
            }
        }
    }

    @Override // defpackage.fez
    public final ffe a() {
        return this.h;
    }

    @Override // defpackage.fez
    public final void d(String str, oft oftVar) {
        ffl b;
        if (!this.c.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ffl h = h(str);
            i(h);
            ffl b2 = ffl.b(h, null, obr.au(h.b), 5);
            j(b2);
            linkedHashMap.put(str, b2);
            if (ogo.i(str, "hotseat") && this.k.f("home") && ((Number) this.b.a()).intValue() > 0) {
                if (((exb) this.e.f()).h) {
                    b = h("home");
                    i(b);
                } else {
                    b = ffl.b(h, "home", obr.au(h.b), 4);
                }
                obr.aH(b.b, new ffn(b2, this));
                j(b);
                linkedHashMap.put("home", b);
                this.g.isPresent();
            }
            for (ffl fflVar : linkedHashMap.values()) {
                oftVar.a(fflVar.a());
            }
            ffl fflVar2 = (ffl) linkedHashMap.get(str);
            if (fflVar2 != null) {
                if (!ogo.i(str, "hotseat") || ((Number) this.b.a()).intValue() != 0) {
                    this.j.a(this.h, fflVar2.a(), fflVar2.c);
                }
            }
        }
    }

    @Override // defpackage.fez
    public final void f(String str) {
        ogo.e(str, "packageName");
    }

    public final java.util.Map g() {
        return obr.D(new ocb(ffu.e, Float.valueOf(((exb) this.e.f()).X)), new ocb(ffu.f, Float.valueOf(((exb) this.e.f()).Y)), new ocb(ffu.g, Float.valueOf(((exb) this.e.f()).Z)));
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
