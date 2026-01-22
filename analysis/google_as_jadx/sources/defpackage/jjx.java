package defpackage;

import java.util.ListIterator;
/* compiled from: PG */
/* renamed from: jjx  reason: default package */
/* loaded from: classes.dex */
final class jjx {
    public final ListIterator a;
    public final kzi b;
    public final int c;

    public jjx() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jjx) {
            jjx jjxVar = (jjx) obj;
            if (this.a.equals(jjxVar.a) && this.c == jjxVar.c && this.b.equals(jjxVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.c;
        a.J(i);
        return this.b.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ i) * 1000003);
    }

    public final String toString() {
        String str;
        int i = this.c;
        String obj = this.a.toString();
        if (i != 1) {
            str = "INVALID_START";
        } else {
            str = "VALID";
        }
        String obj2 = this.b.toString();
        return "StoreInsertionStatus{iterator=" + obj + ", status=" + str + ", endEvent=" + obj2 + "}";
    }

    public jjx(ListIterator listIterator, int i, kzi kziVar) {
        if (listIterator == null) {
            throw new NullPointerException("Null iterator");
        }
        this.a = listIterator;
        this.c = i;
        this.b = kziVar;
    }
}
