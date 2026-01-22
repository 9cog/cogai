package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: mio  reason: default package */
/* loaded from: classes.dex */
public final class mio {
    public final lgq a;
    public final String b;
    private final boolean c;

    public mio() {
        throw null;
    }

    public static mij a(List list) {
        mij mijVar = new mij();
        mijVar.a = lgq.j(list);
        mijVar.b(false);
        return mijVar;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof mio) {
            mio mioVar = (mio) obj;
            if (hie.T(this.a, mioVar.a) && ((str = this.b) != null ? str.equals(mioVar.b) : mioVar.b == null) && this.c == mioVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i;
        int hashCode2 = this.a.hashCode() ^ 1000003;
        String str = this.b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = ((hashCode2 * 1000003) ^ hashCode) * 1000003;
        if (true != this.c) {
            i = 1237;
        } else {
            i = 1231;
        }
        return i ^ i2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return "ConversationActions{conversationActions=" + valueOf + ", id=" + this.b + ", sensitive=" + this.c + "}";
    }

    public mio(lgq lgqVar, String str, boolean z) {
        this.a = lgqVar;
        this.b = str;
        this.c = z;
    }
}
