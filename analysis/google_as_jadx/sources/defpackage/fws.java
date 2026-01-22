package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: fws  reason: default package */
/* loaded from: classes.dex */
public final class fws {
    public final String a;
    public final String b;
    public final boolean c;
    public final Set d;

    static {
        new fws("", "", false, ode.a);
    }

    public fws(String str, String str2, boolean z, Set set) {
        ogo.e(str, "contactName");
        ogo.e(str2, "packageName");
        ogo.e(set, "conversationThreadIds");
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fws)) {
            return false;
        }
        fws fwsVar = (fws) obj;
        if (ogo.i(this.a, fwsVar.a) && ogo.i(this.b, fwsVar.b) && this.c == fwsVar.c && ogo.i(this.d, fwsVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + a.g(this.c)) * 31) + this.d.hashCode();
    }

    public final String toString() {
        return "SenderIdentity(contactName=" + this.a + ", packageName=" + this.b + ", isSender=" + this.c + ", conversationThreadIds=" + this.d + ")";
    }
}
