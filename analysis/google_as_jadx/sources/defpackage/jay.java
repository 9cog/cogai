package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: jay  reason: default package */
/* loaded from: classes.dex */
public final class jay {
    public final String a;
    public final String b;
    public final List c;
    public final jbl d;
    private final String e;
    private final Map f;
    private final List g;
    private final List h;

    public jay(String str, String str2, List list, Map map, List list2, jbl jblVar) {
        ogo.e(str2, "description");
        this.a = str;
        this.e = "None";
        this.b = str2;
        this.c = list;
        this.f = map;
        this.g = list2;
        this.d = jblVar;
        ArrayList<jaz> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List<jaz> list3 = ((jbb) it.next()).d;
            ArrayList arrayList2 = new ArrayList();
            for (jaz jazVar : list3) {
                obr.aA(arrayList2, a(jazVar));
            }
            obr.aA(arrayList, arrayList2);
        }
        this.h = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (jaz jazVar2 : arrayList) {
            obr.aA(arrayList3, jazVar2.c.keySet());
        }
        obr.ax(arrayList3);
    }

    private static final List a(jaz jazVar) {
        List N = obr.N(jazVar);
        ArrayList arrayList = new ArrayList();
        for (jaz jazVar2 : jazVar.d) {
            obr.aA(arrayList, a(jazVar2));
        }
        return obr.am(N, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jay)) {
            return false;
        }
        jay jayVar = (jay) obj;
        if (ogo.i(this.a, jayVar.a) && ogo.i(this.e, jayVar.e) && ogo.i(this.b, jayVar.b) && ogo.i(this.c, jayVar.c) && ogo.i(this.f, jayVar.f) && ogo.i(this.g, jayVar.g) && ogo.i(this.d, jayVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.e.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.f.hashCode()) * 31) + 1) * 31) + this.d.hashCode();
    }

    public final String toString() {
        return "Policy(name=" + this.a + ", egressType=" + this.e + ", description=" + this.b + ", targets=" + this.c + ", configs=" + this.f + ", annotations=" + this.g + ", allowedContext=" + this.d + ")";
    }
}
