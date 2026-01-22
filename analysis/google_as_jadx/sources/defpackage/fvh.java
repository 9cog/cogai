package defpackage;

import android.os.IBinder;
/* compiled from: PG */
/* renamed from: fvh  reason: default package */
/* loaded from: classes.dex */
public final class fvh extends fvj {
    private final String a;
    private final IBinder b;

    public fvh(String str, IBinder iBinder) {
        ogo.e(str, "id");
        this.a = str;
        this.b = iBinder;
    }

    @Override // defpackage.fvj
    public final String a() {
        return this.a;
    }

    @Override // defpackage.fvj
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fvh)) {
            return false;
        }
        fvh fvhVar = (fvh) obj;
        if (ogo.i(this.a, fvhVar.a) && ogo.i(this.b, fvhVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "ConversationWindowToken(id=" + this.a + ", windowToken=" + this.b + ")";
    }
}
