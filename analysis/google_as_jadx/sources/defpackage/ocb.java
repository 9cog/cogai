package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: ocb  reason: default package */
/* loaded from: classes.dex */
public final class ocb implements Serializable {
    public final Object a;
    public final Object b;

    public ocb(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ocb)) {
            return false;
        }
        ocb ocbVar = (ocb) obj;
        if (ogo.i(this.a, ocbVar.a) && ogo.i(this.b, ocbVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Object obj = this.a;
        int i = 0;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        Object obj2 = this.b;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return (hashCode * 31) + i;
    }

    public final String toString() {
        return "(" + this.a + ", " + this.b + ")";
    }
}
