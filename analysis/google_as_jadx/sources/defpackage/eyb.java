package defpackage;

import android.app.prediction.AppPredictionSessionId;
import android.app.prediction.AppTarget;
import android.os.UserHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
/* compiled from: PG */
/* renamed from: eyb  reason: default package */
/* loaded from: classes.dex */
public final class eyb implements exo {
    private final bnv a;
    private final ehd b;
    private final ofi c;
    private final hdy d;
    private BiConsumer e;
    private final fjp f;
    private final fhy g;

    public eyb(bnv bnvVar, fjp fjpVar, fhy fhyVar, ehd ehdVar, ofi ofiVar, hdy hdyVar) {
        ogo.e(bnvVar, "uiSurfaceToBackendMapProvider");
        ogo.e(fjpVar, "systemRequest");
        ogo.e(fhyVar, "sessionManager");
        ogo.e(ehdVar, "activeUsersLogger");
        ogo.e(ofiVar, "isHotseatSuggestionsEnabled");
        ogo.e(hdyVar, "appPredictionConfigReader");
        this.a = bnvVar;
        this.f = fjpVar;
        this.g = fhyVar;
        this.b = ehdVar;
        this.c = ofiVar;
        this.d = hdyVar;
    }

    private final AppTarget e(ewi ewiVar, String str) {
        UserHandle a = this.f.a(ewiVar.d);
        if (a == null) {
            return null;
        }
        if (ogo.i(str, "share")) {
            return ewiVar.b(a);
        }
        return ewiVar.a(a);
    }

    private final void f(String str, List list) {
        if (!this.a.b().containsKey(str) || this.a.b().get(str) == bnu.ECHO) {
            fli.a.l().s("Posting suggestions");
            for (AppPredictionSessionId appPredictionSessionId : this.g.d(str)) {
                try {
                    BiConsumer biConsumer = this.e;
                    if (biConsumer != null) {
                        biConsumer.accept(appPredictionSessionId, list);
                    }
                } catch (Throwable th) {
                    obr.j(th);
                }
            }
            boolean isEmpty = list.isEmpty();
            boolean z = !isEmpty;
            if (ogo.i(str, "hotseat")) {
                ehd ehdVar = this.b;
                ofi ofiVar = this.c;
                ehc ehcVar = ehc.HYBRID_HOTSEAT;
                boolean z2 = false;
                if (((Boolean) ofiVar.a()).booleanValue() && !isEmpty) {
                    z2 = true;
                }
                ehdVar.a(ehcVar, z2);
            } else if (ogo.i(str, "home")) {
                this.b.a(ehc.ECHO_ALL_APPS, z);
            }
        }
    }

    @Override // defpackage.exo
    public final void a(BiConsumer biConsumer) {
        this.e = biConsumer;
    }

    @Override // defpackage.exo
    public final void b(String str) {
        ogo.e(str, "uiSurface");
        if (ogo.i(str, "share") || ((fjw) this.d.f()).d) {
            c(new ewx(str));
            if (ogo.i(str, "home")) {
                b("overview");
            }
        }
    }

    @Override // defpackage.exo
    public final void c(ewx ewxVar) {
        List list;
        ogo.e(ewxVar, "predictionUpdate");
        String str = ewxVar.a;
        if (ogo.i(str, "share") || ((fjw) this.d.f()).d) {
            List list2 = ewxVar.b;
            ArrayList<ewi> arrayList = new ArrayList();
            for (Object obj : list2) {
                if (obj instanceof ewi) {
                    arrayList.add(obj);
                }
            }
            List arrayList2 = new ArrayList();
            for (ewi ewiVar : arrayList) {
                AppTarget e = e(ewiVar, str);
                if (e != null) {
                    arrayList2.add(e);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList2 = arrayList2.subList(0, Math.min(arrayList2.size(), 50));
            }
            if (this.g.f(str)) {
                list = arrayList2;
            } else {
                int i = lgq.d;
                list = lmc.a;
                ogo.d(list, "of(...)");
            }
            f(str, list);
            if (ogo.i(str, "home")) {
                if (!this.g.f("home")) {
                    int i2 = lgq.d;
                    arrayList2 = lmc.a;
                    ogo.d(arrayList2, "of(...)");
                }
                f("overview", arrayList2);
            }
        }
    }

    @Override // defpackage.exo
    public final void d(ewx ewxVar) {
        ogo.e(ewxVar, "predictionUpdate");
        fhy fhyVar = this.g;
        String str = ewxVar.a;
        if (!fhyVar.d(str).isEmpty()) {
            List list = ewxVar.b;
            ArrayList<ewi> arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof ewi) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (ewi ewiVar : arrayList) {
                AppTarget e = e(ewiVar, str);
                if (e != null) {
                    arrayList2.add(e);
                }
            }
            f(str, arrayList2);
        }
    }
}
