package defpackage;

import java.util.EnumSet;
/* compiled from: PG */
/* renamed from: hxp  reason: default package */
/* loaded from: classes.dex */
public final class hxp {
    public static final hxp a;
    public static final hxp b;
    public static final hxp c;
    private final boolean d;
    private final lhz e;

    static {
        img a2 = a();
        a2.e(EnumSet.noneOf(hxo.class));
        a2.d(false);
        a = a2.c();
        img a3 = a();
        a3.e(EnumSet.of(hxo.ANY));
        a3.d(true);
        b = a3.c();
        img a4 = a();
        a4.e(EnumSet.of(hxo.ANY));
        a4.d(false);
        c = a4.c();
    }

    public hxp() {
        throw null;
    }

    public static img a() {
        img imgVar = new img();
        imgVar.d(false);
        return imgVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hxp) {
            hxp hxpVar = (hxp) obj;
            if (this.d == hxpVar.d && this.e.equals(hxpVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        if (true != this.d) {
            i = 1237;
        } else {
            i = 1231;
        }
        return this.e.hashCode() ^ ((i ^ 1000003) * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.e);
        return "DownloadConstraints{requireUnmeteredNetwork=" + this.d + ", requiredNetworkTypes=" + valueOf + "}";
    }

    public hxp(boolean z, lhz lhzVar) {
        this.d = z;
        this.e = lhzVar;
    }
}
