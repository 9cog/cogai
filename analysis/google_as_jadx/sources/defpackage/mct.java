package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: mct  reason: default package */
/* loaded from: classes.dex */
public final class mct implements Map.Entry {
    mct a;
    mct b;
    mct c;
    mct d;
    mct e;
    public final Object f;
    final boolean g;
    public Object h;
    int i;

    public mct(boolean z) {
        this.f = null;
        this.g = z;
        this.e = this;
        this.d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.h;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int hashCode;
        Object obj = this.f;
        int i = 0;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        Object obj2 = this.h;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return hashCode ^ i;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.g) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.h;
        this.h = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f);
        String valueOf2 = String.valueOf(this.h);
        return valueOf + "=" + valueOf2;
    }

    public mct(boolean z, mct mctVar, Object obj, mct mctVar2, mct mctVar3) {
        this.a = mctVar;
        this.f = obj;
        this.g = z;
        this.i = 1;
        this.d = mctVar2;
        this.e = mctVar3;
        mctVar3.d = this;
        mctVar2.e = this;
    }
}
