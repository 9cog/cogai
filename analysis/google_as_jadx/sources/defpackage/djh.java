package defpackage;

import j$.util.Objects;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: djh  reason: default package */
/* loaded from: classes.dex */
public final class djh {
    public final CharSequence a;
    public final Optional b;
    public final int c;
    public final Optional d;
    public final Optional e;

    public djh() {
        throw null;
    }

    public static djg a() {
        djg djgVar = new djg((byte[]) null);
        djgVar.b(Optional.empty());
        return djgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djh)) {
            return false;
        }
        djh djhVar = (djh) obj;
        CharSequence charSequence = this.a;
        if (charSequence.toString().contentEquals(djhVar.a) && this.c == djhVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a.toString(), Integer.valueOf(this.c));
    }

    public final String toString() {
        Optional optional = this.e;
        Optional optional2 = this.d;
        Optional optional3 = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(optional3);
        String valueOf3 = String.valueOf(optional2);
        String valueOf4 = String.valueOf(optional);
        return "CallCaptionsDisplayComponent{text=" + valueOf + ", language=" + valueOf2 + ", textGravity=" + this.c + ", playbackProgress=" + valueOf3 + ", timestamp=" + valueOf4 + "}";
    }

    public djh(CharSequence charSequence, Optional optional, int i, Optional optional2, Optional optional3) {
        this.a = charSequence;
        this.b = optional;
        this.c = i;
        this.d = optional2;
        this.e = optional3;
    }
}
