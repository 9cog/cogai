package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: fye  reason: default package */
/* loaded from: classes.dex */
public final class fye {
    public static final Set a(Object obj, Set set) {
        fxi fxiVar = (fxi) obj;
        ogo.e(fxiVar, "labeler");
        if (fxiVar.d().isEmpty()) {
            return ode.a;
        }
        Set d = fxiVar.d();
        LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(obr.aC(d)), 16));
        for (Object obj2 : d) {
            Class cls = (Class) obj2;
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : set) {
                if (((fxi) obj3).c().contains(cls)) {
                    arrayList.add(obj3);
                }
            }
            linkedHashMap.put(obj2, arrayList);
        }
        Collection<List> values = linkedHashMap.values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            for (List list : values) {
                if (list.isEmpty()) {
                    String format = String.format("Missing dependency for Labeler [%s]", Arrays.copyOf(new Object[]{fxiVar.getClass().getSimpleName()}, 1));
                    ogo.d(format, "format(...)");
                    throw new IllegalArgumentException(format.toString());
                }
            }
        }
        Collection<List> values2 = linkedHashMap.values();
        if (!(values2 instanceof Collection) || !values2.isEmpty()) {
            for (List list2 : values2) {
                if (list2.size() == 1) {
                    return obr.ax(obr.U(linkedHashMap.values()));
                }
            }
        }
        String format2 = String.format("Multiple dependencies for Labeler [%s]", Arrays.copyOf(new Object[]{fxiVar.getClass().getSimpleName()}, 1));
        ogo.d(format2, "format(...)");
        throw new IllegalArgumentException(format2.toString());
    }

    public static final String b(String str) {
        UUID randomUUID = UUID.randomUUID();
        Objects.toString(randomUUID);
        return str.concat(String.valueOf(randomUUID));
    }

    public static final oft c(lph lphVar, String str) {
        ogo.e(lphVar, "<this>");
        return new fxu(lphVar, str);
    }

    public static final fxk d(fvu fvuVar) {
        ogo.e(fvuVar, "packageName");
        return new fxk("DEVICE_USER", fvuVar, true, null, 113);
    }

    public static final int e(boolean z) {
        if (z) {
            return 1;
        }
        return 0;
    }

    public static final String f(Object obj) {
        ogo.e(obj, "<this>");
        return String.valueOf(Math.abs(obj.hashCode()) % 100);
    }

    public static final Class g(fxi fxiVar, fvr fvrVar) {
        Object obj;
        ogo.e(fxiVar, "<this>");
        ogo.e(fvrVar, "label");
        Iterator it = fxiVar.c().iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((Class) obj).isInstance(fvrVar)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (Class) obj;
    }

    public static final String h(fxi fxiVar) {
        ogo.e(fxiVar, "<this>");
        return fxiVar.getClass().getSimpleName();
    }

    public static final /* synthetic */ ftc i(mns mnsVar) {
        ogo.e(mnsVar, "builder");
        return new ftc(mnsVar);
    }

    public static final /* synthetic */ ftc j(mns mnsVar) {
        ogo.e(mnsVar, "builder");
        return new ftc(mnsVar);
    }
}
