package defpackage;
/* compiled from: PG */
/* renamed from: oju */
/* loaded from: classes.dex */
public final class oju {
    public final Object a;
    public final ojn b;
    public final ofy c;
    public final Object d;
    public final Throwable e;

    public oju(Object obj, ojn ojnVar, Throwable th) {
        this.a = obj;
        this.b = ojnVar;
        this.c = null;
        this.d = null;
        this.e = th;
    }

    public static /* synthetic */ oju b(oju ojuVar, ojn ojnVar, Throwable th, int i) {
        Object obj;
        if ((i & 1) != 0) {
            obj = ojuVar.a;
        } else {
            obj = null;
        }
        if ((i & 2) != 0) {
            ojnVar = ojuVar.b;
        }
        if ((i & 4) != 0) {
            ofy ofyVar = ojuVar.c;
        }
        if ((i & 8) != 0) {
            Object obj2 = ojuVar.d;
        }
        if ((i & 16) != 0) {
            th = ojuVar.e;
        }
        return new oju(obj, ojnVar, th);
    }

    public final boolean a() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oju)) {
            return false;
        }
        oju ojuVar = (oju) obj;
        if (!ogo.i(this.a, ojuVar.a) || !ogo.i(this.b, ojuVar.b)) {
            return false;
        }
        ofy ofyVar = ojuVar.c;
        if (!ogo.i(null, null)) {
            return false;
        }
        Object obj2 = ojuVar.d;
        if (ogo.i(null, null) && ogo.i(this.e, ojuVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        Object obj = this.a;
        int i = 0;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        ojn ojnVar = this.b;
        if (ojnVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ojnVar.hashCode();
        }
        int i2 = hashCode * 31;
        Throwable th = this.e;
        if (th != null) {
            i = th.hashCode();
        }
        return ((i2 + hashCode2) * 29791) + i;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=null, idempotentResume=null, cancelCause=" + this.e + ")";
    }

    public /* synthetic */ oju(Object obj, ojn ojnVar, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : ojnVar, (i & 16) != 0 ? null : th);
    }
}
