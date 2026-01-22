package defpackage;
/* compiled from: PG */
/* renamed from: ewf  reason: default package */
/* loaded from: classes.dex */
public final class ewf {
    public final String a;
    public final boolean b;

    public ewf() {
        this("");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ewf) && ogo.i(this.a, ((ewf) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ConversationMetadata(shortcutId=" + this.a + ")";
    }

    public ewf(String str) {
        ogo.e(str, "shortcutId");
        this.a = str;
        this.b = str.length() > 0;
    }
}
