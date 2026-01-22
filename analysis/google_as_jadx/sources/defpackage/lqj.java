package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lqj  reason: default package */
/* loaded from: classes.dex */
public final class lqj extends lqk {
    private final Map a;

    public lqj(lpt lptVar, lpt lptVar2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d(linkedHashMap, lptVar);
        d(linkedHashMap, lptVar2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((lot) entry.getKey()).b) {
                entry.setValue(DesugarCollections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.a = DesugarCollections.unmodifiableMap(linkedHashMap);
    }

    private static void d(Map map, lpt lptVar) {
        for (int i = 0; i < lptVar.b(); i++) {
            lot c = lptVar.c(i);
            Object obj = map.get(c);
            if (c.b) {
                List list = (List) obj;
                if (list == null) {
                    list = new ArrayList();
                    map.put(c, list);
                }
                list.add(c.c(lptVar.e(i)));
            } else {
                map.put(c, c.c(lptVar.e(i)));
            }
        }
    }

    @Override // defpackage.lqk
    public final int a() {
        return this.a.size();
    }

    @Override // defpackage.lqk
    public final Set b() {
        return this.a.keySet();
    }

    @Override // defpackage.lqk
    public final void c(lqa lqaVar, Object obj) {
        for (Map.Entry entry : this.a.entrySet()) {
            lot lotVar = (lot) entry.getKey();
            Object value = entry.getValue();
            if (lotVar.b) {
                lqaVar.b(lotVar, ((List) value).iterator(), obj);
            } else {
                lqaVar.a(lotVar, value, obj);
            }
        }
    }
}
