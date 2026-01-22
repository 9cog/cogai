package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fyr  reason: default package */
/* loaded from: classes.dex */
public final class fyr {
    public static final lph a;

    static {
        lph lphVar = flt.a;
        ogo.d(lphVar, "people(...)");
        a = lphVar;
    }

    public static final fxf a(String str, fxi fxiVar, fxf fxfVar, String str2) {
        ogo.e(fxiVar, "labeler");
        ogo.e(fxfVar, "labelSet");
        ogo.e(str2, "className");
        a.l().M("[%s] - [%s] - [Version : %s] - [%s] : %s", str2, fye.h(fxiVar), Long.valueOf(fxiVar.a()), str, fxfVar);
        if (!(fxfVar instanceof Collection) || !fxfVar.isEmpty()) {
            Iterator<E> it = fxfVar.iterator();
            while (it.hasNext()) {
                fvr fvrVar = (fvr) it.next();
                Set<Class> c = fxiVar.c();
                if (!(c instanceof Collection) || !c.isEmpty()) {
                    for (Class cls : c) {
                        if (cls.isInstance(fvrVar)) {
                            break;
                        }
                    }
                }
                String format = String.format("Result LabelSet from %s contains invalid label(s). Expected in:[%s], Actual: [%s].", Arrays.copyOf(new Object[]{fye.h(fxiVar), obr.aE(fxiVar.c(), null, null, null, 0, null, fyo.b, 31), obr.aE(fxfVar, null, null, null, 0, null, fyo.a, 31)}, 3));
                ogo.d(format, "format(...)");
                throw new IllegalStateException(format.toString());
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : fxfVar) {
            if (((fvr) obj).a() != fxiVar.a()) {
                arrayList.add(obj);
            }
        }
        String aE = obr.aE(arrayList, ",", null, null, 0, null, fyo.c, 30);
        if (aE.length() > 0) {
            a.l().D("LabelerVersion mismatch detected [Expected %d] found: %s. Will return empty set.", fxiVar.a(), aE);
            return new fxf(ode.a);
        }
        return fxfVar;
    }
}
