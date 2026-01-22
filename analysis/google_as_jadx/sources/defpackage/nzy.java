package defpackage;
/* compiled from: PG */
/* renamed from: nzy  reason: default package */
/* loaded from: classes.dex */
public final class nzy {
    public static final oym a;
    public static final oym b;
    public static final oym c;
    public static final oym d;
    public static final oym e;
    public final oym f;
    public final oym g;
    final int h;

    static {
        oym oymVar = oym.a;
        a = obr.bt(":status");
        b = obr.bt(":method");
        c = obr.bt(":path");
        d = obr.bt(":scheme");
        e = obr.bt(":authority");
        obr.bt(":host");
        obr.bt(":version");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nzy(String str, String str2) {
        this(obr.bt(str), obr.bt(str2));
        oym oymVar = oym.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nzy) {
            nzy nzyVar = (nzy) obj;
            if (this.f.equals(nzyVar.f) && this.g.equals(nzyVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f.hashCode() + 527) * 31) + this.g.hashCode();
    }

    public final String toString() {
        return String.format("%s: %s", this.f.e(), this.g.e());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nzy(oym oymVar, String str) {
        this(oymVar, obr.bt(str));
        oym oymVar2 = oym.a;
    }

    public nzy(oym oymVar, oym oymVar2) {
        this.f = oymVar;
        this.g = oymVar2;
        this.h = oymVar.b() + 32 + oymVar2.b();
    }
}
