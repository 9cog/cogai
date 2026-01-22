package defpackage;

import java.util.Locale;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ksf  reason: default package */
/* loaded from: classes.dex */
public final class ksf implements Map.Entry {
    final /* synthetic */ ksi a;
    private Object b;
    private final ksk c;

    public ksf(ksi ksiVar, ksk kskVar, Object obj) {
        this.a = ksiVar;
        this.c = kskVar;
        hgz.at(obj);
        this.b = obj;
    }

    @Override // java.util.Map.Entry
    /* renamed from: a */
    public final String getKey() {
        String str = this.c.c;
        if (this.a.b.a) {
            return str.toLowerCase(Locale.US);
        }
        return str;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (getKey().equals(entry.getKey()) && this.b.equals(entry.getValue())) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.b.hashCode() ^ getKey().hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.b;
        hgz.at(obj);
        this.b = obj;
        this.c.e(this.a.a, obj);
        return obj2;
    }
}
