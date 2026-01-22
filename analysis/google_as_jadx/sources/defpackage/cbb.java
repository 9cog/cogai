package defpackage;

import android.util.ArrayMap;
import android.util.LruCache;
import android.util.Pair;
import j$.util.Optional;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: cbb  reason: default package */
/* loaded from: classes.dex */
final class cbb {
    private static final lph a = flb.a;
    private static final Pair b = Pair.create(null, null);
    private final Map c = new cba();
    private final Map d = new cba();
    private final LruCache e = new LruCache(5);
    private final edg f;
    private final Supplier g;
    private final bov h;

    public cbb(edg edgVar, Supplier supplier, bov bovVar) {
        this.f = edgVar;
        this.g = supplier;
        this.h = bovVar;
    }

    private final synchronized cat g(boq boqVar, String str, String str2, cah cahVar, long j, long j2, cai caiVar, can canVar) {
        cat catVar;
        catVar = new cat();
        catVar.d(0);
        catVar.e(cau.NONE);
        catVar.f(0L);
        catVar.c(0L);
        catVar.b = j2;
        catVar.k = (byte) (catVar.k | 1);
        catVar.c = this.f.a();
        catVar.k = (byte) (catVar.k | 2);
        catVar.d(((Integer) this.g.get()).intValue());
        catVar.d = boqVar;
        if (str != null) {
            catVar.e = str;
            if (str2 != null) {
                catVar.f = str2;
                catVar.g = cahVar;
                catVar.c(j);
                catVar.i = caiVar;
                catVar.j = canVar;
            } else {
                throw new NullPointerException("Null languageTags");
            }
        } else {
            throw new NullPointerException("Null deviceLocale");
        }
        return catVar;
    }

    private final synchronized cat h(boq boqVar, String str) {
        return (cat) this.d.remove(Pair.create(boq.f(boqVar), str));
    }

    private final synchronized Optional i(boq boqVar, String str, String str2) {
        cat catVar = (cat) this.d.get(Pair.create(boqVar, str));
        if (catVar == null) {
            ((lpe) a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "findCandidate", 248, "InputSessionDataGenerator.java")).G("InputSessionDataGenerator: No pending request for %s/%s", boqVar, str);
            return Optional.empty();
        }
        lnq it = catVar.b().iterator();
        while (it.hasNext()) {
            boa boaVar = (boa) it.next();
            if (boaVar.a.equals(str2)) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "findCandidate", 254, "InputSessionDataGenerator.java")).L("InputSessionDataGenerator: Matched candidate %s: '%s' for %s/%s", str2, boaVar.b.a, boqVar, str);
                return Optional.of(boaVar);
            }
        }
        ((lpe) a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "findCandidate", 259, "InputSessionDataGenerator.java")).L("InputSessionDataGenerator: No candidate [of %d] for %s [%s/%s]", Integer.valueOf(catVar.b().size()), str2, boqVar, str);
        return Optional.empty();
    }

    private final synchronized void j(boq boqVar, String str) {
        boq f = boq.f(boqVar);
        cat h = h(f, str);
        if (h != null) {
            oto o = o(f, str);
            if (o != null) {
                o.r(h.a());
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "addPendingRequestToPendingInputSessionIfPresent", 458, "InputSessionDataGenerator.java")).G("InputSessionDataGenerator - completed pending request for slot %s, autofillId %s", boqVar, str);
                return;
            }
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "addPendingRequestToPendingInputSessionIfPresent", 462, "InputSessionDataGenerator.java")).G("InputSessionDataGenerator - no pending input session for slot %s, autofillId %s; discarding request", boqVar, str);
        }
    }

    private final synchronized void k(String str, boq boqVar, String str2) {
        this.e.put(str, Pair.create(boq.f(boqVar), str2));
    }

    private final synchronized void l(boq boqVar, String str, cau cauVar, boa boaVar, caq caqVar) {
        cat h = h(boqVar, str);
        if (h == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "onUserAction", 320, "InputSessionDataGenerator.java")).G("InputSessionDataGenerator#onUserAction - no pending request for slot %s, autofillId %s; discarding request", boqVar, str);
            return;
        }
        oto o = o(boqVar, str);
        if (o == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "onUserAction", 329, "InputSessionDataGenerator.java")).G("InputSessionDataGenerator#onUserAction - no pending session for slot %s, autofillId %s; discarding request", boqVar, str);
            return;
        }
        h.f(hnd.K().toEpochMilli());
        h.e(cauVar);
        if (boaVar != null) {
            h.a.put(boaVar.a, cauVar);
            if (cauVar == cau.SUGGESTION_SELECTED) {
                h.h = boaVar;
            }
        }
        o.r(h.a());
        ((lpe) a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "onUserAction", 344, "InputSessionDataGenerator.java")).K("InputSessionDataGenerator#onUserAction - added fill request [%s] for slot %s, autofillId %s", boqVar, boqVar, str);
        caqVar.c(true);
    }

    private final synchronized void m(boq boqVar, String str, String str2, String str3, cah cahVar, long j, long j2, cai caiVar, can canVar) {
        cat g = g(boqVar, str2, str3, cahVar, j, j2, caiVar, canVar);
        this.d.put(Pair.create(boq.f(boqVar), str), g);
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "createPendingRequest", 433, "InputSessionDataGenerator.java")).G("InputSessionDataGenerator - created pending request for slot %s, autofillId %s", boqVar, str);
    }

    private final synchronized oto n(boq boqVar, String str) {
        Pair create;
        create = Pair.create(boq.f(boqVar), str);
        if (!this.c.containsKey(create)) {
            Map map = this.c;
            oto otoVar = new oto(null, null, null);
            otoVar.b = boqVar;
            if (str != null) {
                otoVar.e = str;
                map.put(create, otoVar);
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "ensurePendingInputSession", 362, "InputSessionDataGenerator.java")).G("InputSessionDataGenerator - created pending session for slot %s, autofillId %s", boqVar, str);
            } else {
                throw new NullPointerException("Null autofillId");
            }
        }
        return (oto) this.c.get(create);
    }

    private final synchronized oto o(boq boqVar, String str) {
        return (oto) this.c.get(Pair.create(boq.f(boqVar), str));
    }

    private final synchronized oto p(boq boqVar, String str) {
        return (oto) this.c.remove(Pair.create(boq.f(boqVar), str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized lgq a(boq boqVar) {
        lgl lglVar;
        ((lpe) a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "flush", 266, "InputSessionDataGenerator.java")).z("InputSessionDataGenerator - flushing %d remaining input sessions for %s", this.c.size(), boqVar);
        int i = lgq.d;
        lglVar = new lgl();
        Iterator it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j((boq) ((Pair) entry.getKey()).first, (String) ((Pair) entry.getKey()).second);
            lglVar.h(((oto) entry.getValue()).q());
            it.remove();
        }
        return lglVar.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized Optional b(bys bysVar) {
        boq a2 = bysVar.a();
        String str = bysVar.b;
        j(a2, str);
        oto p = p(a2, str);
        if (p == null) {
            return Optional.empty();
        }
        p.s(bysVar);
        ((lpe) a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "onInputSessionCompleted", 304, "InputSessionDataGenerator.java")).G("InputSessionDataGenerator#flush ### Completing %s for %s", p.q(), str);
        p.s(bysVar);
        return Optional.of(p.q());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void c(String str, boq boqVar, String str2, String str3, String str4, cah cahVar, long j, long j2, cai caiVar, can canVar) {
        k(str, boqVar, str2);
        j(boqVar, str2);
        oto n = n(boqVar, str2);
        if (!((cag) cahVar).b.d()) {
            n.r(g(boqVar, str3, str4, cahVar, j, j2, caiVar, canVar).a());
            ((lpe) a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "onAutofillRequested", 137, "InputSessionDataGenerator.java")).G("InputSessionDataGenerator#onAutofillRequested - added request for slot %s, autofillId %s", boqVar, str2);
            return;
        }
        m(boqVar, str2, str3, str4, cahVar, j, j2, caiVar, canVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void d(List list) {
        ArrayMap arrayMap = new ArrayMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bnx bnxVar = (bnx) it.next();
            if (bnxVar.c && bnxVar.b.isPresent()) {
                arrayMap.put(bnxVar.a, bnxVar);
            }
        }
        for (bnx bnxVar2 : arrayMap.values()) {
            lph lphVar = a;
            ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "onHistoryEvent", 206, "InputSessionDataGenerator.java")).G("InputSessionDataGenerator: History for %s = %s", bnxVar2.a, bnxVar2.b);
            Pair pair = (Pair) this.e.get(bnxVar2.a);
            Pair pair2 = b;
            if (pair != pair2) {
                String str = bnxVar2.a;
                caq b2 = car.b();
                b2.a = str;
                b2.d(cau.SUGGESTION_SELECTED);
                b2.b(hnd.K().toEpochMilli());
                if (pair == null) {
                    ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "onHistoryEvent", 221, "InputSessionDataGenerator.java")).v("InputSessionDataGenerator: No target for %s", bnxVar2.a);
                    this.h.a(b2.a());
                } else {
                    Optional i = i((boq) pair.first, (String) pair.second, (String) bnxVar2.b.get());
                    if (i.isPresent()) {
                        l((boq) pair.first, (String) pair.second, cau.SUGGESTION_SELECTED, (boa) i.get(), b2);
                    } else {
                        ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataGenerator", "onHistoryEvent", 235, "InputSessionDataGenerator.java")).K("LearningControllerImpl#onHistoryEvent: Unknown candidate %s in history for %s/%s", bnxVar2.b, pair.first, pair.second);
                    }
                    this.e.put(bnxVar2.a, pair2);
                    this.h.a(b2.a());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void e(boq boqVar, String str, boa boaVar) {
        caq b2 = car.b();
        b2.d(cau.SUGGESTION_DISMISSED);
        b2.b(hnd.K().toEpochMilli());
        l(boqVar, str, cau.SUGGESTION_DISMISSED, boaVar, b2);
        this.h.a(b2.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void f(boq boqVar, String str, boa boaVar) {
        caq b2 = car.b();
        b2.d(cau.SUGGESTION_SELECTED);
        b2.b(hnd.K().toEpochMilli());
        l(boqVar, str, cau.SUGGESTION_SELECTED, boaVar, b2);
        this.h.a(b2.a());
    }
}
