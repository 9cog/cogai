package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: gah  reason: default package */
/* loaded from: classes.dex */
public final class gah implements ewl {
    private final String a;
    private final String b;
    private final gaj c;
    private final Instant d;
    private final String e;
    private final ews f;
    private final byte[] g;

    public gah(String str, String str2, gaj gajVar, Instant instant, String str3) {
        ogo.e(str, "packageName");
        ogo.e(str2, "conversationTitle");
        ogo.e(gajVar, "chatEventType");
        ogo.e(instant, "triggerTime");
        ogo.e(str3, "pecanConversationThreadId");
        this.a = str;
        this.b = str2;
        this.c = gajVar;
        this.d = instant;
        this.e = str3;
        this.f = ews.IN_APP_INTERACTION;
        this.g = new byte[0];
    }

    @Override // defpackage.ewl
    public final ews a() {
        return this.f;
    }

    @Override // defpackage.ewl
    public final Instant b() {
        return this.d;
    }

    @Override // defpackage.ewl
    public final boolean c(String str, int i) {
        ogo.e(str, "packageName");
        return ogo.i(str, str);
    }

    @Override // defpackage.ewl
    public final byte[] d() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gah)) {
            return false;
        }
        gah gahVar = (gah) obj;
        if (ogo.i(this.a, gahVar.a) && ogo.i(this.b, gahVar.b) && this.c == gahVar.c && ogo.i(this.d, gahVar.d) && ogo.i(this.e, gahVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final String toString() {
        return "EchoInAppInteractionEvent(packageName=" + this.a + ", conversationTitle=" + this.b + ", chatEventType=" + this.c + ", triggerTime=" + this.d + ", pecanConversationThreadId=" + this.e + ")";
    }
}
