package defpackage;

import java.util.Set;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: aqh  reason: default package */
/* loaded from: classes.dex */
public final class aqh {
    public final aqg a;
    private final UUID b;
    private final Set c;
    private final apa d;
    private final apa e;
    private final int f;
    private final int g;
    private final aow h;
    private final long i;
    private final aqf j;
    private final long k;
    private final int l;

    public aqh(UUID uuid, aqg aqgVar, Set set, apa apaVar, apa apaVar2, int i, int i2, aow aowVar, long j, aqf aqfVar, long j2, int i3) {
        ogo.e(uuid, "id");
        ogo.e(aqgVar, "state");
        ogo.e(apaVar, "outputData");
        ogo.e(apaVar2, "progress");
        this.b = uuid;
        this.a = aqgVar;
        this.c = set;
        this.d = apaVar;
        this.e = apaVar2;
        this.f = i;
        this.g = i2;
        this.h = aowVar;
        this.i = j;
        this.j = aqfVar;
        this.k = j2;
        this.l = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !ogo.i(getClass(), obj.getClass())) {
            return false;
        }
        aqh aqhVar = (aqh) obj;
        if (this.f != aqhVar.f || this.g != aqhVar.g || !ogo.i(this.b, aqhVar.b) || this.a != aqhVar.a || !ogo.i(this.d, aqhVar.d) || !ogo.i(this.h, aqhVar.h) || this.i != aqhVar.i || !ogo.i(this.j, aqhVar.j) || this.k != aqhVar.k || this.l != aqhVar.l || !ogo.i(this.c, aqhVar.c)) {
            return false;
        }
        return ogo.i(this.e, aqhVar.e);
    }

    public final int hashCode() {
        int i;
        int hashCode = (((((((((((((this.b.hashCode() * 31) + this.a.hashCode()) * 31) + this.d.hashCode()) * 31) + this.c.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g) * 31) + this.h.hashCode();
        aqf aqfVar = this.j;
        if (aqfVar != null) {
            i = aqfVar.hashCode();
        } else {
            i = 0;
        }
        return (((((((hashCode * 31) + a.l(this.i)) * 31) + i) * 31) + a.l(this.k)) * 31) + this.l;
    }

    public final String toString() {
        return "WorkInfo{id='" + this.b + "', state=" + this.a + ", outputData=" + this.d + ", tags=" + this.c + ", progress=" + this.e + ", runAttemptCount=" + this.f + ", generation=" + this.g + ", constraints=" + this.h + ", initialDelayMillis=" + this.i + ", periodicityInfo=" + this.j + ", nextScheduleTimeMillis=" + this.k + "}, stopReason=" + this.l;
    }
}
