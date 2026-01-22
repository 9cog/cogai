package com.google.android.gms.internal.play_billing;

import java.util.Set;
/* loaded from: classes.dex */
public abstract class n extends g implements Set {

    /* renamed from: f  reason: collision with root package name */
    private transient j f6857f;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return w.a(this);
    }

    @Override // com.google.android.gms.internal.play_billing.g
    public j s() {
        j jVar = this.f6857f;
        if (jVar == null) {
            j x9 = x();
            this.f6857f = x9;
            return x9;
        }
        return jVar;
    }

    j x() {
        Object[] array = toArray();
        int i10 = j.f6826g;
        return j.y(array, array.length);
    }
}
