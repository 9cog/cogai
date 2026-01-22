package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: iym  reason: default package */
/* loaded from: classes.dex */
public final class iym {
    public final Set a;
    public final Map b;

    public iym(Set set) {
        ogo.e(set, "policies");
        this.a = set;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            obr.aA(arrayList, ((jay) it.next()).c);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            String str = ((jbb) obj).a;
            Object obj2 = linkedHashMap.get(str);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(str, obj2);
            }
            ((List) obj2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(obr.B(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            ArrayList arrayList2 = new ArrayList();
            for (jbb jbbVar : (List) entry.getValue()) {
                obr.aA(arrayList2, hgz.k(jbbVar));
            }
            linkedHashMap2.put(key, obr.ax(arrayList2));
        }
        this.b = linkedHashMap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof iym) && ogo.i(this.a, ((iym) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DefaultPolicySet(policies=" + this.a + ")";
    }
}
