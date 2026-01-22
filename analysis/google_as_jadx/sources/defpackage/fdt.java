package defpackage;

import android.content.pm.LauncherActivityInfo;
import android.os.UserHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fdt  reason: default package */
/* loaded from: classes.dex */
public final class fdt implements fdc {
    private final fjp a;
    private final fhy b;

    public fdt(fjp fjpVar, fhy fhyVar) {
        ogo.e(fjpVar, "systemRequest");
        ogo.e(fhyVar, "sessionManager");
        this.a = fjpVar;
        this.b = fhyVar;
    }

    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        int i;
        boolean z;
        boolean z2;
        String str;
        Object obj;
        UserHandle b;
        UserHandle b2;
        ogo.e(ewxVar, "predictionUpdate");
        if (!ewd.h.contains(ewxVar.a)) {
            boolean z3 = true;
            if (true != ogo.i(ewxVar.a, "hotseat")) {
                i = 5;
            } else {
                i = 10;
            }
            int a = this.b.a(ewxVar.a) + i;
            fjp fjpVar = this.a;
            List list = ewxVar.b;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof ewi) {
                    arrayList.add(obj2);
                }
            }
            List<ewi> as = obr.as(arrayList);
            ogo.e(as, "echoAppTargets");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList2 = new ArrayList();
            if (((fjw) fjpVar.c.f()).f && (b2 = fjpVar.b()) != null && fjpVar.a.isQuietModeEnabled(b2)) {
                z = true;
            } else {
                z = false;
            }
            ArrayList arrayList3 = new ArrayList(obr.aC(as));
            for (ewi ewiVar : as) {
                arrayList3.add(Integer.valueOf(ewiVar.d));
            }
            Set<Number> ax = obr.ax(arrayList3);
            ArrayList<UserHandle> arrayList4 = new ArrayList();
            for (Number number : ax) {
                UserHandle a2 = fjpVar.a(number.intValue());
                if (a2 != null) {
                    arrayList4.add(a2);
                }
            }
            for (UserHandle userHandle : arrayList4) {
                linkedHashMap.put(Integer.valueOf(userHandle.getIdentifier()), fjpVar.b.getActivityList(null, userHandle));
            }
            for (ewi ewiVar2 : as) {
                if (arrayList2.size() >= a) {
                    break;
                }
                UserHandle a3 = fjpVar.a(ewiVar2.d);
                if (a3 != null && !fjpVar.b.shouldHideFromSuggestions(ewiVar2.b, a3)) {
                    if (((fjw) fjpVar.c.f()).f && (b = fjpVar.b()) != null && ewiVar2.d == b.getIdentifier()) {
                        z2 = z3;
                    } else {
                        z2 = false;
                    }
                    if (!fjpVar.e(ewiVar2.d) && !z2) {
                        arrayList2.add(ewiVar2);
                    } else {
                        if (ewiVar2.a == evx.c) {
                            ewi c = fjpVar.c(ewiVar2.b, ewiVar2.d, 0.0f);
                            if (c == null || (str = c.c) == null) {
                                str = "";
                            }
                        } else {
                            str = ewiVar2.c;
                        }
                        List list2 = (List) linkedHashMap.get(Integer.valueOf(ewiVar2.d));
                        if (list2 != null) {
                            Iterator it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    obj = it.next();
                                    LauncherActivityInfo launcherActivityInfo = (LauncherActivityInfo) obj;
                                    if (ogo.i(launcherActivityInfo.getComponentName().getPackageName(), ewiVar2.b) && ogo.i(launcherActivityInfo.getComponentName().getClassName(), str)) {
                                        break;
                                    }
                                } else {
                                    obj = null;
                                    break;
                                }
                            }
                            LauncherActivityInfo launcherActivityInfo2 = (LauncherActivityInfo) obj;
                            if (launcherActivityInfo2 != null && (launcherActivityInfo2.getApplicationInfo().flags & 1073741824) == 0 && (!z2 || !z)) {
                                arrayList2.add(ewiVar2);
                            }
                            z3 = true;
                        }
                    }
                }
            }
            ewxVar.b.clear();
            ewxVar.b.addAll(arrayList2);
        }
        return ewxVar;
    }
}
