package defpackage;
/* compiled from: PG */
/* renamed from: ejx  reason: default package */
/* loaded from: classes.dex */
public final class ejx {
    private final boolean a;

    public ejx() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ejx) && this.a == ((ejx) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        return i ^ 1000003;
    }

    public final String toString() {
        return "PluginApplicationConfig{enablePluginApplication=" + this.a + "}";
    }

    public ejx(boolean z) {
        this.a = z;
    }
}
