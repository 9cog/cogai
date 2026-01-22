package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class u5 implements Map.Entry, Comparable {

    /* renamed from: e  reason: collision with root package name */
    private final Comparable f6691e;

    /* renamed from: f  reason: collision with root package name */
    private Object f6692f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ a6 f6693g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u5(a6 a6Var, Comparable comparable, Object obj) {
        this.f6693g = a6Var;
        this.f6691e = comparable;
        this.f6692f = obj;
    }

    private static final boolean i(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f6691e.compareTo(((u5) obj).f6691e);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return i(this.f6691e, entry.getKey()) && i(this.f6692f, entry.getValue());
        }
        return false;
    }

    public final Comparable g() {
        return this.f6691e;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f6691e;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6692f;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f6691e;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f6692f;
        return hashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f6693g.n();
        Object obj2 = this.f6692f;
        this.f6692f = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f6691e);
        String valueOf2 = String.valueOf(this.f6692f);
        return valueOf + "=" + valueOf2;
    }
}
