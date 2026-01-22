package defpackage;

import java.io.Serializable;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: laf  reason: default package */
/* loaded from: classes.dex */
public final class laf implements Serializable, lab {
    private static final long serialVersionUID = 0;
    public final Object a;

    public laf(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.lab
    public final Object a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof laf) {
            return a.m(this.a, ((laf) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        String obj = this.a.toString();
        return "Suppliers.ofInstance(" + obj + ")";
    }
}
