package defpackage;

import j$.time.Instant;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fxo  reason: default package */
/* loaded from: classes.dex */
public final class fxo implements fxd {
    private static final fxo a = new fxo(new fvo(), ode.a, Instant.now());
    private final fvo b;
    private final String c;
    private final String d;
    private final String e;
    private final Set f;
    private final Instant g;

    public fxo(fvo fvoVar, Set set, Instant instant) {
        ogo.e(instant, "lastInteractionTimestamp");
        this.b = fvoVar;
        this.c = "DEVICE_USER";
        this.d = null;
        this.e = null;
        this.f = set;
        this.g = instant;
        ogo.i(this, a);
    }

    @Override // defpackage.fxd
    public final /* synthetic */ fvq a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fxo)) {
            return false;
        }
        fxo fxoVar = (fxo) obj;
        if (!ogo.i(this.b, fxoVar.b) || !ogo.i(this.c, fxoVar.c)) {
            return false;
        }
        String str = fxoVar.d;
        if (!ogo.i(null, null)) {
            return false;
        }
        String str2 = fxoVar.e;
        if (ogo.i(null, null) && ogo.i(this.f, fxoVar.f) && ogo.i(this.g, fxoVar.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.b.hashCode() * 31) + this.c.hashCode()) * 923521) + this.g.hashCode();
    }

    public final String toString() {
        return "Person(id=" + this.b + ", firstName=" + this.c + ", middleName=null, lastName=null, participantIds=" + this.f + ", lastInteractionTimestamp=" + this.g + ")";
    }
}
