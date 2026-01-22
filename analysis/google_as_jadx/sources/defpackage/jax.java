package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: jax  reason: default package */
/* loaded from: classes.dex */
public final class jax {
    private final String a;
    private final List b;

    public jax(String str, String... strArr) {
        List aO = obr.aO(strArr);
        ogo.e(aO, "selectors");
        this.a = str;
        this.b = aO;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jax)) {
            return false;
        }
        jax jaxVar = (jax) obj;
        if (ogo.i(this.a, jaxVar.a) && ogo.i(this.b, jaxVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        if (this.b.isEmpty()) {
            return this.a;
        }
        String str = this.a;
        String aE = obr.aE(this.b, ".", null, null, 0, null, null, 62);
        return str + "::" + aE;
    }
}
