package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: eio  reason: default package */
/* loaded from: classes.dex */
public final class eio extends LinkedHashMap {
    final /* synthetic */ fhq a;

    public eio(fhq fhqVar) {
        this.a = fhqVar;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map, java.lang.Object] */
    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry entry) {
        boolean z;
        if (size() > 1000) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fhq fhqVar = this.a;
            fhqVar.c.remove(entry.getKey());
        }
        return z;
    }
}
