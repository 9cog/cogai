package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: fwn  reason: default package */
/* loaded from: classes.dex */
final class fwn {
    public final String a;
    public final List b;

    public fwn(String str, List list) {
        ogo.e(list, "messageSignatures");
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fwn)) {
            return false;
        }
        fwn fwnVar = (fwn) obj;
        if (ogo.i(this.a, fwnVar.a) && ogo.i(this.b, fwnVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "ConversationIndexCache(conversationFragmentSignature=" + this.a + ", messageSignatures=" + this.b + ")";
    }
}
