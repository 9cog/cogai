package defpackage;

import j$.time.Instant;
import java.util.List;
/* compiled from: PG */
/* renamed from: fwc  reason: default package */
/* loaded from: classes.dex */
final class fwc {
    public final String a;
    public final fvl b;
    public final fwd c;
    public final fww d;
    public final Instant e;
    public final List f;
    public final fvu g;

    public fwc(String str, fvl fvlVar, fwd fwdVar, fww fwwVar, Instant instant, List list) {
        ogo.e(str, "vcSessionId");
        ogo.e(fwdVar, "conversationState");
        ogo.e(fwwVar, "lastConversationTurn");
        ogo.e(instant, "captureTimestamp");
        ogo.e(list, "backgroundEventBuffer");
        this.a = str;
        this.b = fvlVar;
        this.c = fwdVar;
        this.d = fwwVar;
        this.e = instant;
        this.f = list;
        this.g = fwwVar.b;
    }

    public static /* synthetic */ fwc b(fwc fwcVar, fww fwwVar, List list, int i) {
        String str;
        fvl fvlVar;
        fwd fwdVar;
        Instant instant = null;
        if ((i & 1) != 0) {
            str = fwcVar.a;
        } else {
            str = null;
        }
        if ((i & 2) != 0) {
            fvlVar = fwcVar.b;
        } else {
            fvlVar = null;
        }
        if ((i & 4) != 0) {
            fwdVar = fwcVar.c;
        } else {
            fwdVar = null;
        }
        if ((i & 8) != 0) {
            fwwVar = fwcVar.d;
        }
        fww fwwVar2 = fwwVar;
        if ((i & 16) != 0) {
            instant = fwcVar.e;
        }
        Instant instant2 = instant;
        if ((i & 32) != 0) {
            list = fwcVar.f;
        }
        List list2 = list;
        ogo.e(str, "vcSessionId");
        ogo.e(fwdVar, "conversationState");
        ogo.e(fwwVar2, "lastConversationTurn");
        ogo.e(instant2, "captureTimestamp");
        ogo.e(list2, "backgroundEventBuffer");
        return new fwc(str, fvlVar, fwdVar, fwwVar2, instant2, list2);
    }

    public final boolean a() {
        fwd fwdVar = this.c;
        if (fwdVar != fwd.b && fwdVar != fwd.c) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fwc)) {
            return false;
        }
        fwc fwcVar = (fwc) obj;
        if (ogo.i(this.a, fwcVar.a) && ogo.i(this.b, fwcVar.b) && this.c == fwcVar.c && ogo.i(this.d, fwcVar.d) && ogo.i(this.e, fwcVar.e) && ogo.i(this.f, fwcVar.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        fvl fvlVar = this.b;
        if (fvlVar == null) {
            hashCode = 0;
        } else {
            hashCode = fvlVar.hashCode();
        }
        return ((((((((hashCode2 + hashCode) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    public final String toString() {
        return "ConversationSessionState(vcSessionId=" + this.a + ", conversationEnterThreadId=" + this.b + ", conversationState=" + this.c + ", lastConversationTurn=" + this.d + ", captureTimestamp=" + this.e + ", backgroundEventBuffer=" + this.f + ")";
    }

    public /* synthetic */ fwc(String str, fvl fvlVar, fwd fwdVar, fww fwwVar, Instant instant) {
        this(str, fvlVar, fwdVar, fwwVar, instant, odc.a);
    }
}
