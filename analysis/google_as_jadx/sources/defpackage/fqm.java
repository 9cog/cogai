package defpackage;

import java.util.function.BiFunction;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: PG */
/* renamed from: fqm  reason: default package */
/* loaded from: classes.dex */
final class fqm {
    public final lgq a;
    public final lgq b;
    public final lgy c;
    public final lgq d;

    public fqm() {
        throw null;
    }

    public static lgq a(JSONObject jSONObject, String str, BiFunction biFunction) {
        int i = lgq.d;
        lgl lglVar = new lgl();
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            lglVar.h(biFunction.apply(jSONArray, Integer.valueOf(i2)));
        }
        return lglVar.f();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fqm) {
            fqm fqmVar = (fqm) obj;
            if (hie.T(this.a, fqmVar.a) && hie.T(this.b, fqmVar.b) && hie.L(this.c, fqmVar.c) && hie.T(this.d, fqmVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        return this.d.hashCode() ^ (((hashCode * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        String obj2 = this.b.toString();
        String J = hie.J(this.c);
        String obj3 = this.d.toString();
        return "ModeledLineJoinerConfig{means=" + obj + ", scales=" + obj2 + ", featureIndexMap=" + J + ", outputLabels=" + obj3 + "}";
    }

    public fqm(lgq lgqVar, lgq lgqVar2, lgy lgyVar, lgq lgqVar3) {
        if (lgqVar == null) {
            throw new NullPointerException("Null means");
        }
        this.a = lgqVar;
        if (lgqVar2 != null) {
            this.b = lgqVar2;
            this.c = lgyVar;
            if (lgqVar3 != null) {
                this.d = lgqVar3;
                return;
            }
            throw new NullPointerException("Null outputLabels");
        }
        throw new NullPointerException("Null scales");
    }
}
