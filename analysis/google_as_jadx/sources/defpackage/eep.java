package defpackage;
/* compiled from: PG */
/* renamed from: eep  reason: default package */
/* loaded from: classes.dex */
public final class eep {
    public final boolean a;
    public final int b;
    public final int c;

    public eep(boolean z, int i, int i2) {
        this.a = z;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eep)) {
            return false;
        }
        eep eepVar = (eep) obj;
        if (this.a == eepVar.a && this.b == eepVar.b && this.c == eepVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((a.g(this.a) * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        return "BoundedExecutorsConfig(enable=" + this.a + ", queueLimit=" + this.b + ", exceptionEntriesLimit=" + this.c + ")";
    }

    public eep() {
        this(false, 300000, 2);
    }
}
