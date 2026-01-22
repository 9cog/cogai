package defpackage;
/* compiled from: PG */
/* renamed from: oly  reason: default package */
/* loaded from: classes.dex */
public final class oly extends org implements olh {
    @Override // defpackage.olh
    public final boolean bD() {
        return true;
    }

    public final String c(String str) {
        StringBuilder sb = new StringBuilder("List{");
        sb.append(str);
        sb.append("}[");
        Object f = f();
        ogo.c(f, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        boolean z = true;
        for (ori oriVar = (ori) f; !ogo.i(oriVar, this); oriVar = oriVar.h()) {
            if (oriVar instanceof olq) {
                if (!z) {
                    sb.append(", ");
                }
                sb.append(oriVar);
                z = false;
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // defpackage.ori
    public final String toString() {
        if (okk.a) {
            return c("Active");
        }
        return super.toString();
    }

    @Override // defpackage.olh
    public final oly bB() {
        return this;
    }
}
