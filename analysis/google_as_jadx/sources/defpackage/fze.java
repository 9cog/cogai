package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fze  reason: default package */
/* loaded from: classes.dex */
public final class fze {
    private static final lph a;
    private static final String b;
    private final fyl c;

    static {
        lph lphVar = flt.a;
        ogo.d(lphVar, "people(...)");
        a = lphVar;
        ogo.d("fze", "getSimpleName(...)");
        b = "fze";
    }

    public fze(fyl fylVar) {
        ogo.e(fylVar, "storage");
        this.c = fylVar;
    }

    public final fxh a(fxd fxdVar, fxi fxiVar) {
        ogo.e(fxdVar, "<this>");
        ogo.e(fxiVar, "labeler");
        fxdVar.a().a();
        Set<Class> z = obr.z(fxiVar.d(), fxiVar.c());
        ArrayList arrayList = new ArrayList();
        for (Class cls : z) {
            fvr c = this.c.c(cls);
            if (c != null) {
                ogo.e(fxiVar, "<this>");
                if (fye.g(fxiVar, c) != null) {
                    c = fxiVar.h();
                }
            } else {
                c = null;
            }
            if (c != null) {
                arrayList.add(c);
            }
        }
        return new fxh(fxdVar, new fxf(obr.ax(arrayList)));
    }

    public final void b(String str, Instant instant, String str2, fxi fxiVar, fxf fxfVar) {
        if (fxfVar.isEmpty()) {
            a.l().K("[%s] Labeler[%s] returned no results for %s; removing stored labels.", b, fye.h(fxiVar), str);
            for (Class cls : fxiVar.c()) {
                this.c.d(cls);
            }
        }
        Iterator<E> it = fxfVar.iterator();
        while (it.hasNext()) {
            fvr fvrVar = (fvr) it.next();
            Class g = fye.g(fxiVar, fvrVar);
            if (g == null) {
                a.l().G("[%s]: Labeler does not support label type of [%s]", b, fvrVar.getClass());
            } else {
                Object cast = g.cast(fvrVar);
                ogo.b(cast);
                this.c.e(g, (fvr) cast, instant, str2);
            }
        }
    }
}
