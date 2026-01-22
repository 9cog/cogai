package defpackage;

import android.os.IBinder;
/* compiled from: PG */
/* renamed from: ckd  reason: default package */
/* loaded from: classes.dex */
public final class ckd {
    public final ckq a;
    public final IBinder.DeathRecipient b;

    public ckd() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ckd) {
            ckd ckdVar = (ckd) obj;
            if (this.a.equals(ckdVar.a) && this.b.equals(ckdVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        IBinder.DeathRecipient deathRecipient = this.b;
        String obj = this.a.toString();
        String obj2 = deathRecipient.toString();
        return "DownloadServiceListenerWithDeathRecipient{listener=" + obj + ", deathRecipient=" + obj2 + "}";
    }

    public ckd(ckq ckqVar, IBinder.DeathRecipient deathRecipient) {
        if (ckqVar == null) {
            throw new NullPointerException("Null listener");
        }
        this.a = ckqVar;
        this.b = deathRecipient;
    }
}
