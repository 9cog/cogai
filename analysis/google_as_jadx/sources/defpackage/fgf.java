package defpackage;

import android.content.pm.ShortcutInfo;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fgf  reason: default package */
/* loaded from: classes.dex */
public final class fgf implements fal {
    final /* synthetic */ fgj a;

    public fgf(fgj fgjVar) {
        this.a = fgjVar;
    }

    @Override // defpackage.fal
    public final /* synthetic */ void c(String str, int i) {
        ogo.e(str, "packageName");
    }

    @Override // defpackage.fal
    public final void d(String str, List list, int i) {
        ewi ewiVar;
        List<ocb> list2;
        Instant instant;
        ogo.e(str, "packageName");
        ogo.e(list, "shortcuts");
        ogo.e(str, "packageName");
        ogo.e(list, "shortcuts");
        fgj fgjVar = this.a;
        ocg ocgVar = fgjVar.c;
        if (ocgVar != null && (ewiVar = (ewi) ocgVar.a) != null && (list2 = (List) ocgVar.b) != null && (instant = (Instant) ocgVar.c) != null && ewiVar.d == i && ogo.i(ewiVar.b, str)) {
            ArrayList<ShortcutInfo> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ShortcutInfo) obj).getLastChangedTimestamp() > instant.toEpochMilli()) {
                    arrayList.add(obj);
                }
            }
            for (ShortcutInfo shortcutInfo : arrayList) {
                for (ocb ocbVar : list2) {
                    Map map = fgjVar.b;
                    Object obj2 = map.get(ocbVar);
                    if (obj2 == null) {
                        obj2 = new fqf();
                        map.put(ocbVar, obj2);
                    }
                    ((fqf) obj2).b(ewi.e(ewiVar, null, shortcutInfo, 0.0f, 47), instant);
                }
            }
            fgjVar.c = null;
        }
    }

    @Override // defpackage.fal
    public final /* synthetic */ void e() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void f() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void g() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void h() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void a(String str, int i) {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void b(String str, int i) {
    }
}
