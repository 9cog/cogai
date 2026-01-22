package defpackage;

import j$.time.Instant;
import java.util.List;
/* compiled from: PG */
/* renamed from: fvs  reason: default package */
/* loaded from: classes.dex */
public final class fvs {
    public final fvv a;
    public final fvk b;
    public final fvl c;
    private final fvc d;
    private final boolean e;
    private final fvn f;
    private final List g;
    private final Instant h;

    public fvs(fvc fvcVar, boolean z, fvv fvvVar, fvk fvkVar, fvl fvlVar, fvn fvnVar, List list, Instant instant) {
        ogo.e(fvcVar, "dataSource");
        ogo.e(fvvVar, "userActivity");
        ogo.e(fvkVar, "conversationFragmentId");
        ogo.e(fvlVar, "conversationThreadId");
        ogo.e(instant, "processingTimestamp");
        this.d = fvcVar;
        this.e = z;
        this.a = fvvVar;
        this.b = fvkVar;
        this.c = fvlVar;
        this.f = fvnVar;
        this.g = list;
        this.h = instant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fvs)) {
            return false;
        }
        fvs fvsVar = (fvs) obj;
        if (this.d == fvsVar.d && this.e == fvsVar.e && this.a == fvsVar.a && ogo.i(this.b, fvsVar.b) && ogo.i(this.c, fvsVar.c) && ogo.i(this.f, fvsVar.f) && ogo.i(this.g, fvsVar.g) && ogo.i(this.h, fvsVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((((((this.d.hashCode() * 31) + a.g(this.e)) * 31) + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public final String toString() {
        return "ConversationProcessedEvent(dataSource=" + this.d + ", hasNewMessage=" + this.e + ", userActivity=" + this.a + ", conversationFragmentId=" + this.b + ", conversationThreadId=" + this.c + ", deviceUserId=" + this.f + ", participantIds=" + this.g + ", processingTimestamp=" + this.h + ")";
    }
}
