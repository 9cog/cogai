package defpackage;

import android.app.prediction.AppTargetEvent;
import android.os.Bundle;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Set;
import java.util.regex.Matcher;
/* compiled from: PG */
/* renamed from: fdb  reason: default package */
/* loaded from: classes.dex */
public final class fdb implements fcv {
    public boolean a;
    public final lmp b;
    private final hdy c;
    private final fhy d;
    private final fjp e;

    public fdb(fil filVar, fhy fhyVar, fjp fjpVar, fam famVar, hdy hdyVar) {
        ogo.e(filVar, "echoSettingsRepository");
        ogo.e(fhyVar, "sessionManager");
        ogo.e(fjpVar, "systemRequest");
        ogo.e(famVar, "onPackageChangedListener");
        ogo.e(hdyVar, "configReader");
        this.d = fhyVar;
        this.e = fjpVar;
        this.c = hdyVar;
        filVar.h(new fcz(this));
        famVar.a(new fda(this));
        this.a = filVar.c("echo_pref_key_deduping_workspace_0_enabled", false);
        this.b = new lfz();
    }

    @Override // defpackage.fcv
    public final int a() {
        return Math.max(0, this.d.a("hotseat") - c().size());
    }

    @Override // defpackage.fcv
    public final Set b() {
        return this.b.A(ewe.c);
    }

    @Override // defpackage.fcv
    public final Set c() {
        Set<ewt> A = this.b.A(ewe.c);
        ArrayList arrayList = new ArrayList(obr.aC(A));
        for (ewt ewtVar : A) {
            arrayList.add(ewtVar.a);
        }
        return obr.ax(arrayList);
    }

    @Override // defpackage.fcv
    public final Set d() {
        if (this.a) {
            Set A = this.b.A(ewe.b);
            ArrayList<ewt> arrayList = new ArrayList();
            for (Object obj : A) {
                ewt ewtVar = (ewt) obj;
                evx evxVar = ewtVar.a.a;
                if (ewtVar.c == 0 && (evxVar == evx.b || evxVar == evx.c)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
            for (ewt ewtVar2 : arrayList) {
                arrayList2.add(ewtVar2.a);
            }
            return obr.ax(arrayList2);
        }
        return ode.a;
    }

    @Override // defpackage.fcv
    public final void e(String str, Bundle bundle) {
        ArrayList parcelableArrayList;
        ogo.e(str, "uiSurface");
        if (ogo.i("hotseat", str)) {
            this.b.n();
            if (bundle != null && bundle.containsKey("pin_events") && (parcelableArrayList = bundle.getParcelableArrayList("pin_events")) != null) {
                ArrayList<AppTargetEvent> arrayList = new ArrayList();
                for (Object obj : parcelableArrayList) {
                    if (((AppTargetEvent) obj).getAction() == 3) {
                        arrayList.add(obj);
                    }
                }
                ArrayList<ewk> arrayList2 = new ArrayList();
                for (AppTargetEvent appTargetEvent : arrayList) {
                    ogo.b(appTargetEvent);
                    Instant instant = Instant.EPOCH;
                    ogo.d(instant, "EPOCH");
                    ewk a = ewj.a(appTargetEvent, str, instant, this.e, eww.a, this.c);
                    if (a != null) {
                        arrayList2.add(a);
                    }
                }
                for (ewk ewkVar : arrayList2) {
                    f("hotseat", ewkVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.fcv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(String str, ewk ewkVar) {
        String group;
        String group2;
        Integer l;
        Integer l2;
        Integer l3;
        Integer l4;
        Integer l5;
        exa exaVar;
        ocb ocbVar;
        ewt ewtVar;
        ogo.e(str, "uiSurface");
        ogo.e(ewkVar, "appTargetEvent");
        if (ogo.i("hotseat", str)) {
            ogo.e(ewkVar, "appTargetEvent");
            Matcher matcher = ewd.n.matcher(ewkVar.d);
            Object obj = null;
            if (matcher.find() && (group = matcher.group(1)) != null) {
                ewe eweVar = ewe.a;
                ewe q = fha.q(group);
                if (q != ewe.a && (group2 = matcher.group(2)) != null && (l = ogy.l(group2)) != null) {
                    int intValue = l.intValue();
                    int ordinal = q.ordinal();
                    if (ordinal != 1) {
                        if (ordinal == 2) {
                            ocbVar = new ocb(new ewg(intValue, 0), ewu.a);
                            ewtVar = new ewt(ewkVar.c, q, intValue, (ewg) ocbVar.a, (exa) ocbVar.b);
                        }
                    } else {
                        String group3 = matcher.group(4);
                        if (group3 != null && (l2 = ogy.l(group3)) != null) {
                            int intValue2 = l2.intValue();
                            String group4 = matcher.group(5);
                            if (group4 != null && (l3 = ogy.l(group4)) != null) {
                                int intValue3 = l3.intValue();
                                String group5 = matcher.group(7);
                                if (group5 != null && (l4 = ogy.l(group5)) != null) {
                                    int intValue4 = l4.intValue();
                                    String group6 = matcher.group(8);
                                    if (group6 != null && (l5 = ogy.l(group6)) != null) {
                                        int intValue5 = l5.intValue();
                                        ewg ewgVar = new ewg(intValue2, intValue3);
                                        if (ewkVar.c.a == evx.e) {
                                            exaVar = new exa(intValue4, intValue5);
                                        } else {
                                            exaVar = ewu.a;
                                        }
                                        ocbVar = new ocb(ewgVar, exaVar);
                                        ewtVar = new ewt(ewkVar.c, q, intValue, (ewg) ocbVar.a, (exa) ocbVar.b);
                                    }
                                }
                            }
                        }
                    }
                    if (ewtVar == null) {
                        int i = ewkVar.b;
                        if (i != 3) {
                            if (i == 4) {
                                if (this.b.w(ewtVar.b, ewtVar)) {
                                    this.b.y(ewtVar.b, ewtVar);
                                    return;
                                }
                                for (Object obj2 : this.b.A(ewtVar.b)) {
                                    ewt ewtVar2 = (ewt) obj2;
                                    if (ogo.i(ewtVar2.a, ewtVar.a) && (ewtVar2.b == ewe.c || ewtVar2.c == ewtVar.c)) {
                                        obj = obj2;
                                        break;
                                    }
                                }
                                ewt ewtVar3 = (ewt) obj;
                                if (ewtVar3 != null) {
                                    this.b.y(ewtVar.b, ewtVar3);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        this.b.q(ewtVar.b, ewtVar);
                        return;
                    }
                    return;
                }
            }
            ewtVar = null;
            if (ewtVar == null) {
            }
        }
    }
}
