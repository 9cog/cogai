package com.google.android.gms.internal.play_billing;

import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e4 implements Map.Entry, Comparable {

    /* renamed from: e  reason: collision with root package name */
    private final Comparable f6791e;

    /* renamed from: f  reason: collision with root package name */
    private Object f6792f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ k4 f6793g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e4(k4 k4Var, Comparable comparable, Object obj) {
        this.f6793g = k4Var;
        this.f6791e = comparable;
        this.f6792f = obj;
    }

    private static final boolean i(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f6791e.compareTo(((e4) obj).f6791e);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return i(this.f6791e, entry.getKey()) && i(this.f6792f, entry.getValue());
        }
        return false;
    }

    public final Comparable g() {
        return this.f6791e;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f6791e;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6792f;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f6791e;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f6792f;
        return hashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f6793g.n();
        Object obj2 = this.f6792f;
        this.f6792f = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f6791e);
        String valueOf2 = String.valueOf(this.f6792f);
        return valueOf + "=" + valueOf2;
    }
}
