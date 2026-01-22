package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: kyy  reason: default package */
/* loaded from: classes.dex */
public final class kyy implements Serializable {
    private static final long serialVersionUID = 0;
    private final kyz a;
    private final Object b;

    public kyy(kyz kyzVar, Object obj) {
        this.a = kyzVar;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kyy) {
            kyy kyyVar = (kyy) obj;
            if (this.a.equals(kyyVar.a)) {
                return this.a.d(this.b, kyyVar.b);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.c(this.b);
    }

    public final String toString() {
        Object obj = this.b;
        String obj2 = this.a.toString();
        String obj3 = obj.toString();
        return obj2 + ".wrap(" + obj3 + ")";
    }
}
