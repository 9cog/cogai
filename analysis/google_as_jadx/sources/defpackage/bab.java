package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: bab  reason: default package */
/* loaded from: classes.dex */
public final class bab {
    public final Object a;
    public final Throwable b;

    public bab(Object obj) {
        this.a = obj;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bab)) {
            return false;
        }
        bab babVar = (bab) obj;
        Object obj2 = this.a;
        if (obj2 != null && obj2.equals(babVar.a)) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || babVar.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public bab(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
