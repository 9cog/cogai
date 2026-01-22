package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: ffl  reason: default package */
/* loaded from: classes.dex */
final class ffl {
    public final String a;
    public final List b;
    public final int c;

    public ffl(String str, List list, int i) {
        ogo.e(str, "uiSurface");
        ogo.e(list, "predictionsList");
        this.a = str;
        this.b = list;
        this.c = i;
    }

    public static /* synthetic */ ffl b(ffl fflVar, String str, List list, int i) {
        if ((i & 1) != 0) {
            str = fflVar.a;
        }
        int i2 = fflVar.c;
        ogo.e(str, "uiSurface");
        return new ffl(str, list, i2);
    }

    public final ewx a() {
        return new ewx(this.a, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ffl)) {
            return false;
        }
        ffl fflVar = (ffl) obj;
        if (ogo.i(this.a, fflVar.a) && ogo.i(this.b, fflVar.b) && this.c == fflVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c;
    }

    public final String toString() {
        return "AppPredictionUpdate(uiSurface=" + this.a + ", predictionsList=" + this.b + ", numberOfTrainingEvents=" + this.c + ")";
    }
}
