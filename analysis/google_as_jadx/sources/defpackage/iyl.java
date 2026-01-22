package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: iyl  reason: default package */
/* loaded from: classes.dex */
public final class iyl {
    public final Set a;
    public final Set b;
    public final jfz c;
    public final Map d;
    public final Map e;
    public final Map f;
    public final Map g;
    public final iym h;
    public final ico i;

    public iyl(Set set, Set set2, iym iymVar, ico icoVar, jfz jfzVar) {
        ogo.e(set, "connectionProviders");
        ogo.e(iymVar, "policySet");
        ogo.e(icoVar, "dataTypeDescriptorSet");
        this.a = set;
        this.b = set2;
        this.h = iymVar;
        this.i = icoVar;
        this.c = jfzVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            iyw iywVar = (iyw) it.next();
            izb c = iywVar.c();
            for (Class cls : c.b()) {
                iyw iywVar2 = (iyw) linkedHashMap.get(cls);
                String cls2 = cls.toString();
                ogo.d(cls2, "toString(...)");
                if (iywVar2 == null) {
                    linkedHashMap.put(cls, iywVar);
                    linkedHashMap3.put(cls, c.a());
                } else {
                    throw new jam(cls2, obr.aW(new iyw[]{iywVar2, iywVar}));
                }
            }
            c.c();
        }
        this.d = linkedHashMap;
        this.e = linkedHashMap2;
        this.f = linkedHashMap3;
        this.g = linkedHashMap4;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!ogo.i(cls2, cls)) {
            return false;
        }
        ogo.c(obj, "null cannot be cast to non-null type com.google.android.libraries.pcc.chronicle.analysis.DefaultChronicleContext");
        iyl iylVar = (iyl) obj;
        if (ogo.i(this.a, iylVar.a) && ogo.i(this.b, iylVar.b) && ogo.i(this.h, iylVar.h) && ogo.i(this.c, iylVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.h.hashCode()) * 31) + this.c.hashCode();
    }
}
