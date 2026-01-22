package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: aco  reason: default package */
/* loaded from: classes.dex */
public abstract class aco {
    public final Map b = new LinkedHashMap();

    public abstract Object a(acn acnVar);

    public final boolean equals(Object obj) {
        if ((obj instanceof aco) && ogo.i(this.b, ((aco) obj).b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.b + ')';
    }
}
