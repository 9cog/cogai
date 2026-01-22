package defpackage;
/* compiled from: PG */
/* renamed from: gfc  reason: default package */
/* loaded from: classes.dex */
public final class gfc {
    private final boolean a;

    public gfc() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof gfc) && this.a == ((gfc) obj).a) {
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
        return "SettingsConfig{enableInternalSettings=" + this.a + "}";
    }

    public gfc(boolean z) {
        this.a = z;
    }
}
