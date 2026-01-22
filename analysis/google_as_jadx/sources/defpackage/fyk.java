package defpackage;

import java.util.Collection;
/* compiled from: PG */
/* renamed from: fyk  reason: default package */
/* loaded from: classes.dex */
public final class fyk {
    public final fww a;
    public final fxa b;
    public final Collection c;

    public fyk(fww fwwVar, fxa fxaVar, Collection collection) {
        this.a = fwwVar;
        this.b = fxaVar;
        this.c = collection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fyk)) {
            return false;
        }
        fyk fykVar = (fyk) obj;
        if (ogo.i(this.a, fykVar.a) && ogo.i(this.b, fykVar.b) && ogo.i(this.c, fykVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final String toString() {
        return obr.aE(obr.P(this.a.toString(), this.b.toString(), this.c.toString()), "\n|", null, null, 0, null, null, 62);
    }
}
