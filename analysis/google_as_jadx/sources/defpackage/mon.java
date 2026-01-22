package defpackage;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: mon  reason: default package */
/* loaded from: classes.dex */
public final class mon extends AbstractMap {
    public final moj a;
    private final Map b;

    public mon(Map map, moj mojVar) {
        this.b = map;
        this.a = mojVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new mom(this, this.b.entrySet());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2 = this.b.get(obj);
        if (obj2 == null) {
            return null;
        }
        return this.a.a(obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        Object valueOf;
        valueOf = Integer.valueOf(((mob) obj2).a());
        Object put = this.b.put(obj, valueOf);
        if (put == null) {
            return null;
        }
        return this.a.a(put);
    }
}
