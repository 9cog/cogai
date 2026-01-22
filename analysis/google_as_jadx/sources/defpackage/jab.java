package defpackage;

import j$.time.Duration;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jab  reason: default package */
/* loaded from: classes.dex */
public final class jab extends hie {
    public final jag c;
    public final Duration d;
    public final Set e;
    private final boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jab(jag jagVar, Duration duration, Set set) {
        super(null);
        ogo.e(jagVar, "media");
        this.f = false;
        this.c = jagVar;
        this.d = duration;
        this.e = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jab)) {
            return false;
        }
        jab jabVar = (jab) obj;
        boolean z = jabVar.f;
        if (this.c == jabVar.c && ogo.i(this.d, jabVar.d) && ogo.i(this.e, jabVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.c.hashCode() + 38347;
        Duration duration = this.d;
        if (duration == null) {
            hashCode = 0;
        } else {
            hashCode = duration.hashCode();
        }
        return ((hashCode2 * 31) + hashCode) * 31;
    }

    public final String toString() {
        return "Stored(encrypted=false, media=" + this.c + ", ttl=" + this.d + ", deletionTriggers=" + this.e + ")";
    }
}
