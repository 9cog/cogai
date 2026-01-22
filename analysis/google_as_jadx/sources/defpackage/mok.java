package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: mok  reason: default package */
/* loaded from: classes.dex */
final class mok implements Map.Entry {
    final /* synthetic */ mon a;
    private final Map.Entry b;

    public mok(mon monVar, Map.Entry entry) {
        this.a = monVar;
        this.b = entry;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof Map.Entry) && getKey().equals(((Map.Entry) obj).getKey()) && getValue().equals(getValue())) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.a.a.a(this.b.getValue());
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object valueOf;
        Map.Entry entry = this.b;
        valueOf = Integer.valueOf(((mob) obj).a());
        Object value = entry.setValue(valueOf);
        if (value == null) {
            return null;
        }
        return this.a.a.a(value);
    }
}
