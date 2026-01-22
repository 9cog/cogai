package androidx.work;

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class OverwritingInputMerger extends apj {
    @Override // defpackage.apj
    public final apa a(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map unmodifiableMap = DesugarCollections.unmodifiableMap(((apa) it.next()).b);
            ogo.d(unmodifiableMap, "unmodifiableMap(values)");
            linkedHashMap2.putAll(unmodifiableMap);
        }
        xm.e(linkedHashMap2, linkedHashMap);
        return xm.d(linkedHashMap);
    }
}
