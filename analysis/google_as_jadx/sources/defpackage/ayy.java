package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: ayy  reason: default package */
/* loaded from: classes.dex */
public final class ayy {
    public static final String a = apt.a("DiagnosticsWrkr");

    public static final String a(awf awfVar, axk axkVar, avz avzVar, List list) {
        Integer num;
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            awp awpVar = (awp) it.next();
            avy h = ann.h(avzVar, wn.P(awpVar));
            if (h != null) {
                num = Integer.valueOf(h.c);
            } else {
                num = null;
            }
            String str = awpVar.a;
            agx a2 = agx.a("SELECT name FROM workname WHERE work_spec_id=?", 1);
            a2.g(1, str);
            awh awhVar = (awh) awfVar;
            awhVar.a.o();
            Cursor p = wl.p(awhVar.a, a2, false);
            try {
                ArrayList arrayList = new ArrayList(p.getCount());
                while (p.moveToNext()) {
                    arrayList.add(p.getString(0));
                }
                p.close();
                a2.j();
                String aE = obr.aE(arrayList, ",", null, null, 0, null, null, 62);
                String aE2 = obr.aE(axkVar.a(awpVar.a), ",", null, null, 0, null, null, 62);
                sb.append("\n" + awpVar.a + "\t " + awpVar.c + "\t " + num + "\t " + awpVar.b.name() + "\t " + aE + "\t " + aE2 + '\t');
            } catch (Throwable th) {
                p.close();
                a2.j();
                throw th;
            }
        }
        return sb.toString();
    }
}
