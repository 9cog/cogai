package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: krx  reason: default package */
/* loaded from: classes.dex */
final class krx implements Map.Entry {
    final /* synthetic */ ksa a;
    private final int b;

    public krx(ksa ksaVar, int i) {
        this.a = ksaVar;
        this.b = i;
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
        if (a.m(getKey(), entry.getKey()) && a.m(getValue(), entry.getValue())) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        int i = this.b;
        if (i >= 0) {
            ksa ksaVar = this.a;
            if (i < ksaVar.a) {
                return ksaVar.b[i + i];
            }
            return null;
        }
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.a.b(this.b);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int i;
        Object key = getKey();
        Object value = getValue();
        int i2 = 0;
        if (key != null) {
            i = key.hashCode();
        } else {
            i = 0;
        }
        if (value != null) {
            i2 = value.hashCode();
        }
        return i ^ i2;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        return this.a.d(this.b, obj);
    }
}
