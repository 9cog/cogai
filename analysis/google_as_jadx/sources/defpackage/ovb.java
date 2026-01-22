package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: ovb  reason: default package */
/* loaded from: classes.dex */
public final class ovb {
    public final oum a;
    public final otp b;
    public final int c;
    public final int d;
    public final int e;
    public final oyz f;
    private final List g;
    private final int h;
    private int i;

    public ovb(oum oumVar, List list, int i, oyz oyzVar, otp otpVar, int i2, int i3, int i4) {
        ogo.e(otpVar, "request");
        this.a = oumVar;
        this.g = list;
        this.h = i;
        this.f = oyzVar;
        this.b = otpVar;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public static /* synthetic */ ovb c(ovb ovbVar, int i, oyz oyzVar, otp otpVar, int i2) {
        if ((i2 & 1) != 0) {
            i = ovbVar.h;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            oyzVar = ovbVar.f;
        }
        oyz oyzVar2 = oyzVar;
        if ((i2 & 4) != 0) {
            otpVar = ovbVar.b;
        }
        otp otpVar2 = otpVar;
        int i4 = ovbVar.c;
        int i5 = ovbVar.d;
        int i6 = ovbVar.e;
        ogo.e(otpVar2, "request");
        return new ovb(ovbVar.a, ovbVar.g, i3, oyzVar2, otpVar2, i4, i5, i6);
    }

    public final ots a(otp otpVar) {
        ogo.e(otpVar, "request");
        if (this.h < this.g.size()) {
            this.i++;
            oyz oyzVar = this.f;
            if (oyzVar != null) {
                if (((oui) oyzVar.d).c(otpVar.a)) {
                    if (this.i != 1) {
                        throw new IllegalStateException("network interceptor " + this.g.get(this.h - 1) + " must call proceed() exactly once");
                    }
                } else {
                    throw new IllegalStateException("network interceptor " + this.g.get(this.h - 1) + " must retain the same host and port");
                }
            }
            ovb c = c(this, this.h + 1, null, otpVar, 58);
            otk otkVar = (otk) this.g.get(this.h);
            ots a = otkVar.a(c);
            if (this.f != null && this.h + 1 < this.g.size() && c.i != 1) {
                throw new IllegalStateException(a.al(otkVar, "network interceptor ", " must call proceed() exactly once"));
            }
            if (a.g != null) {
                return a;
            }
            throw new IllegalStateException(a.al(otkVar, "interceptor ", " returned a response with no body"));
        }
        throw new IllegalStateException("Check failed.");
    }

    public final oup b() {
        oyz oyzVar = this.f;
        if (oyzVar != null) {
            return (oup) oyzVar.f;
        }
        return null;
    }
}
