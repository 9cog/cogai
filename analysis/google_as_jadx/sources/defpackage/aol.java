package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: aol  reason: default package */
/* loaded from: classes.dex */
public final class aol {
    public final List a;

    public aol(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ogo.i(getClass(), obj.getClass())) {
            return ogo.i(this.a, ((aol) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return obr.aE(this.a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", 0, null, null, 56);
    }
}
