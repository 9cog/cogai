package defpackage;
/* compiled from: PG */
/* renamed from: fvf  reason: default package */
/* loaded from: classes.dex */
public final class fvf extends fvj {
    private final bqh a;
    private final String b;

    public fvf(bqh bqhVar) {
        this.a = bqhVar;
        this.b = String.valueOf(bqhVar.hashCode());
    }

    @Override // defpackage.fvj
    public final String a() {
        return this.b;
    }

    @Override // defpackage.fvj
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fvf) && ogo.i(this.a, ((fvf) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ConversationActivityId(activityId=" + this.a + ")";
    }
}
