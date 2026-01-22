package defpackage;

import j$.time.Instant;
import java.util.Collection;
/* compiled from: PG */
/* renamed from: eyw  reason: default package */
/* loaded from: classes.dex */
public final class eyw {
    public final Collection a;
    public final Instant b;

    public eyw(Collection collection, Instant instant) {
        ogo.e(instant, "until");
        this.a = collection;
        this.b = instant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyw)) {
            return false;
        }
        eyw eywVar = (eyw) obj;
        if (ogo.i(this.a, eywVar.a) && ogo.i(this.b, eywVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "ProbableFalseClicks(events=" + this.a + ", until=" + this.b + ")";
    }
}
