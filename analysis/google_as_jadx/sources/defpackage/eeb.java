package defpackage;
/* compiled from: PG */
/* renamed from: eeb  reason: default package */
/* loaded from: classes.dex */
public final class eeb {
    public final boolean a;
    private final eed b;

    public eeb(eed eedVar, boolean z) {
        ogo.e(eedVar, "overlayMode");
        this.b = eedVar;
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eeb)) {
            return false;
        }
        eeb eebVar = (eeb) obj;
        if (this.b == eebVar.b && this.a == eebVar.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + a.g(this.a);
    }

    public final String toString() {
        return "DebugLogSettings(overlayMode=" + this.b + ", logDetailed=" + this.a + ")";
    }
}
