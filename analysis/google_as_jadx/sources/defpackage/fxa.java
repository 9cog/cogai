package defpackage;

import j$.time.Instant;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fxa  reason: default package */
/* loaded from: classes.dex */
public final class fxa implements fxd {
    public final fvl a;
    public final fvu b;
    public final Set c;
    public final Set d;
    public final Instant e;
    private final String f;

    public fxa(fvl fvlVar, String str, fvu fvuVar, Set set, Set set2, Instant instant) {
        ogo.e(fvlVar, "id");
        ogo.e(str, "title");
        ogo.e(fvuVar, "packageName");
        ogo.e(set, "conversationScopedIds");
        ogo.e(set2, "participantIds");
        ogo.e(instant, "lastUpdateTimestamp");
        this.a = fvlVar;
        this.f = str;
        this.b = fvuVar;
        this.c = set;
        this.d = set2;
        this.e = instant;
    }

    public static /* synthetic */ fxa b(fxa fxaVar, Set set, Set set2, Instant instant, int i) {
        fvl fvlVar;
        String str;
        fvu fvuVar = null;
        if ((i & 1) != 0) {
            fvlVar = fxaVar.a;
        } else {
            fvlVar = null;
        }
        if ((i & 2) != 0) {
            str = fxaVar.f;
        } else {
            str = null;
        }
        if ((i & 4) != 0) {
            fvuVar = fxaVar.b;
        }
        fvu fvuVar2 = fvuVar;
        if ((i & 8) != 0) {
            set = fxaVar.c;
        }
        Set set3 = set;
        if ((i & 16) != 0) {
            set2 = fxaVar.d;
        }
        Set set4 = set2;
        if ((i & 32) != 0) {
            instant = fxaVar.e;
        }
        Instant instant2 = instant;
        ogo.e(fvlVar, "id");
        ogo.e(str, "title");
        ogo.e(fvuVar2, "packageName");
        ogo.e(set3, "conversationScopedIds");
        ogo.e(set4, "participantIds");
        ogo.e(instant2, "lastUpdateTimestamp");
        return new fxa(fvlVar, str, fvuVar2, set3, set4, instant2);
    }

    @Override // defpackage.fxd
    public final /* synthetic */ fvq a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fxa)) {
            return false;
        }
        fxa fxaVar = (fxa) obj;
        if (ogo.i(this.a, fxaVar.a) && ogo.i(this.f, fxaVar.f) && ogo.i(this.b, fxaVar.b) && ogo.i(this.c, fxaVar.c) && ogo.i(this.d, fxaVar.d) && ogo.i(this.e, fxaVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.f.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final String toString() {
        return "ConversationThread(id=" + this.a + ", title=" + this.f + ", packageName=" + this.b + ", conversationScopedIds=" + this.c + ", participantIds=" + this.d + ", lastUpdateTimestamp=" + this.e + ")";
    }
}
