package defpackage;

import j$.time.Instant;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fxk  reason: default package */
/* loaded from: classes.dex */
public final class fxk implements fxd {
    public static final /* synthetic */ int g = 0;
    public final fvn a;
    public final String b;
    public final fvu c;
    public final boolean d;
    public final Instant e;
    public final Set f;
    private final fvc h;

    static {
        ogo.d(flt.a, "people(...)");
        ogo.d("fxk", "getSimpleName(...)");
    }

    public fxk(fvn fvnVar, String str, fvu fvuVar, boolean z, Instant instant, Set set, fvc fvcVar) {
        ogo.e(fvnVar, "id");
        ogo.e(str, "name");
        ogo.e(fvuVar, "packageName");
        ogo.e(instant, "lastInteractionTimestamp");
        ogo.e(set, "conversationThreadIds");
        ogo.e(fvcVar, "creationSource");
        this.a = fvnVar;
        this.b = str;
        this.c = fvuVar;
        this.d = z;
        this.e = instant;
        this.f = set;
        this.h = fvcVar;
    }

    public static /* synthetic */ fxk b(fxk fxkVar, Instant instant, Set set, int i) {
        fvn fvnVar;
        String str;
        boolean z;
        fvu fvuVar = null;
        if ((i & 1) != 0) {
            fvnVar = fxkVar.a;
        } else {
            fvnVar = null;
        }
        if ((i & 2) != 0) {
            str = fxkVar.b;
        } else {
            str = null;
        }
        if ((i & 4) != 0) {
            fvuVar = fxkVar.c;
        }
        fvu fvuVar2 = fvuVar;
        if ((i & 8) != 0) {
            z = fxkVar.d;
        } else {
            z = false;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            instant = fxkVar.e;
        }
        Instant instant2 = instant;
        if ((i & 32) != 0) {
            set = fxkVar.f;
        }
        Set set2 = set;
        fvc fvcVar = fxkVar.h;
        ogo.e(fvnVar, "id");
        ogo.e(str, "name");
        ogo.e(fvuVar2, "packageName");
        ogo.e(instant2, "lastInteractionTimestamp");
        ogo.e(set2, "conversationThreadIds");
        ogo.e(fvcVar, "creationSource");
        return new fxk(fvnVar, str, fvuVar2, z2, instant2, set2, fvcVar);
    }

    @Override // defpackage.fxd
    public final /* synthetic */ fvq a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fxk)) {
            return false;
        }
        fxk fxkVar = (fxk) obj;
        if (ogo.i(this.a, fxkVar.a) && ogo.i(this.b, fxkVar.b) && ogo.i(this.c, fxkVar.c) && this.d == fxkVar.d && ogo.i(this.e, fxkVar.e) && ogo.i(this.f, fxkVar.f) && this.h == fxkVar.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + a.g(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.h.hashCode();
    }

    public final String toString() {
        return "Participant(id=" + this.a + ", name=" + this.b + ", packageName=" + this.c + ", isDeviceUser=" + this.d + ", lastInteractionTimestamp=" + this.e + ", conversationThreadIds=" + this.f + ", creationSource=" + this.h + ")";
    }

    public /* synthetic */ fxk(String str, fvu fvuVar, boolean z, fvc fvcVar, int i) {
        this((i & 1) != 0 ? new fvn(fye.b("participant_")) : null, str, (i & 4) != 0 ? new fvu("") : fvuVar, ((i & 8) == 0) & z, (i & 16) != 0 ? Instant.now() : null, (i & 32) != 0 ? ode.a : null, (i & 64) != 0 ? fvc.a : fvcVar);
    }
}
