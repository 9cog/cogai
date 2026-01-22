package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: bxy  reason: default package */
/* loaded from: classes.dex */
public final class bxy {
    public final List a;
    public final cai b;

    public bxy(List list, cai caiVar) {
        ogo.e(list, "candidates");
        this.a = list;
        this.b = caiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bxy)) {
            return false;
        }
        bxy bxyVar = (bxy) obj;
        if (ogo.i(this.a, bxyVar.a) && ogo.i(this.b, bxyVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "AutofillRequestHandlerResult(candidates=" + this.a + ", providersStatus=" + this.b + ")";
    }
}
