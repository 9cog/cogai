package defpackage;
/* compiled from: PG */
/* renamed from: mkt  reason: default package */
/* loaded from: classes.dex */
public final class mkt {
    public final CharSequence a;

    public mkt() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mkt) {
            return this.a.equals(((mkt) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "Request{text=" + this.a.toString() + "}";
    }

    public mkt(CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Null text");
        }
        this.a = charSequence;
    }
}
