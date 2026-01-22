package defpackage;
/* compiled from: PG */
/* renamed from: efb  reason: default package */
/* loaded from: classes.dex */
public final class efb implements dyk {
    public final boolean a;
    public final boolean b;

    public efb(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    @Override // defpackage.dyk
    public final /* bridge */ /* synthetic */ lhz a(Object obj) {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof efb)) {
            return false;
        }
        efb efbVar = (efb) obj;
        if (this.a == efbVar.a && this.b == efbVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (a.g(this.a) * 31) + a.g(this.b);
    }

    public final String toString() {
        return "PccFloggerConfig(enablePccFloggerBackend=" + this.a + ", enableFloggerRedaction=" + this.b + ")";
    }
}
