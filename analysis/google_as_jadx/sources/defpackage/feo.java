package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: feo  reason: default package */
/* loaded from: classes.dex */
final class feo {
    public final ewi a;
    public final Instant b;

    public feo(ewi ewiVar, Instant instant) {
        ogo.e(instant, "installationTime");
        this.a = ewiVar;
        this.b = instant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof feo)) {
            return false;
        }
        feo feoVar = (feo) obj;
        if (ogo.i(this.a, feoVar.a) && ogo.i(this.b, feoVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "InstalledApp(echoAppTarget=" + this.a + ", installationTime=" + this.b + ")";
    }
}
