package defpackage;

import j$.util.Optional;
import java.util.Collection;
/* compiled from: PG */
/* renamed from: cee  reason: default package */
/* loaded from: classes.dex */
public final class cee {
    public final lgq a;
    public final Optional b;

    public cee() {
        throw null;
    }

    public static cee a(Collection collection, Optional optional) {
        return new cee(lgq.x(collection).bv(), optional);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cee) {
            cee ceeVar = (cee) obj;
            if (hie.T(this.a, ceeVar.a) && this.b.equals(ceeVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        Optional optional = this.b;
        String obj = this.a.toString();
        String obj2 = optional.toString();
        return "SoundRecognitionResult{suggestions=" + obj + ", audioData=" + obj2 + "}";
    }

    public cee(lgq lgqVar, Optional optional) {
        this.a = lgqVar;
        if (optional == null) {
            throw new NullPointerException("Null audioData");
        }
        this.b = optional;
    }
}
