package defpackage;
/* compiled from: PG */
/* renamed from: ovp  reason: default package */
/* loaded from: classes.dex */
public final class ovp {
    public static final oym a;
    public static final oym b;
    public static final oym c;
    public static final oym d;
    public static final oym e;
    public static final oym f;
    public final oym g;
    public final oym h;
    public final int i;

    static {
        oym oymVar = oym.a;
        a = obr.bt(":");
        b = obr.bt(":status");
        c = obr.bt(":method");
        d = obr.bt(":path");
        e = obr.bt(":scheme");
        f = obr.bt(":authority");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ovp(String str, String str2) {
        this(obr.bt(str), obr.bt(str2));
        ogo.e(str, "name");
        ogo.e(str2, "value");
        oym oymVar = oym.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ovp)) {
            return false;
        }
        ovp ovpVar = (ovp) obj;
        if (ogo.i(this.g, ovpVar.g) && ogo.i(this.h, ovpVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.g.hashCode() * 31) + this.h.hashCode();
    }

    public final String toString() {
        oym oymVar = this.h;
        String e2 = this.g.e();
        String e3 = oymVar.e();
        return e2 + ": " + e3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ovp(oym oymVar, String str) {
        this(oymVar, obr.bt(str));
        ogo.e(oymVar, "name");
        ogo.e(str, "value");
        oym oymVar2 = oym.a;
    }

    public ovp(oym oymVar, oym oymVar2) {
        ogo.e(oymVar, "name");
        ogo.e(oymVar2, "value");
        this.g = oymVar;
        this.h = oymVar2;
        this.i = oymVar.b() + 32 + oymVar2.b();
    }
}
