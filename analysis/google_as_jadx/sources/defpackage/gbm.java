package defpackage;

import j$.util.Objects;
/* compiled from: PG */
/* renamed from: gbm  reason: default package */
/* loaded from: classes.dex */
public final class gbm {
    private final gbl a;
    private final String b;
    private final gaq c;

    public gbm(gbl gblVar, String str, gaq gaqVar) {
        this.a = gblVar;
        this.b = str;
        this.c = gaqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof gbm)) {
            gbm gbmVar = (gbm) obj;
            if (this.a == gbmVar.a && ogo.i(null, null) && ogo.i(this.b, gbmVar.b) && ogo.i(this.c, gbmVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, null, this.b, this.c);
    }

    public final String toString() {
        return "PersonId(type=" + this.a + ", longValue=null, strValue=" + this.b + ", provenance=NATIVE, appId=" + this.c + ")";
    }
}
