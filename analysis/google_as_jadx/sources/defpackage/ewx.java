package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ewx  reason: default package */
/* loaded from: classes.dex */
public final class ewx {
    public final String a;
    public final List b;

    public ewx(String str, List list) {
        ogo.e(str, "uiSurface");
        ogo.e(list, "predictionsList");
        this.a = str;
        this.b = list;
    }

    public static final ewx a(String str, List list) {
        ogo.e(str, "uiSurface");
        return new ewx(str, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ewx)) {
            return false;
        }
        ewx ewxVar = (ewx) obj;
        if (ogo.i(this.a, ewxVar.a) && ogo.i(this.b, ewxVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "PredictionUpdate(uiSurface=" + this.a + ", predictionsList=" + this.b + ")";
    }

    public /* synthetic */ ewx(String str) {
        this(str, new ArrayList());
    }
}
