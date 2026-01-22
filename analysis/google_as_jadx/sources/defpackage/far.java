package defpackage;
/* compiled from: PG */
/* renamed from: far  reason: default package */
/* loaded from: classes.dex */
public final class far {
    public final ewx a;
    public final int b;
    public final int c;

    public far(ewx ewxVar, int i, int i2) {
        ogo.e(ewxVar, "predictions");
        this.a = ewxVar;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof far)) {
            return false;
        }
        far farVar = (far) obj;
        if (ogo.i(this.a, farVar.a) && this.b == farVar.b && this.c == farVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        return "PredictionValue(predictions=" + this.a + ", numTrainingEvents=" + this.b + ", currentStateEventCount=" + this.c + ")";
    }
}
