package defpackage;
/* compiled from: PG */
/* renamed from: eox  reason: default package */
/* loaded from: classes.dex */
public final class eox {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    private final boolean h;

    public eox() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eox) {
            eox eoxVar = (eox) obj;
            if (this.a == eoxVar.a && this.b == eoxVar.b && this.c == eoxVar.c && this.d == eoxVar.d && this.e == eoxVar.e && this.h == eoxVar.h && this.f == eoxVar.f && this.g == eoxVar.g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 1237;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        if (true != this.b) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i9 = i ^ 1000003;
        if (true != this.c) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i10 = ((((i9 * 1000003) ^ i2) * 1000003) ^ i3) * 1000003;
        if (true != this.d) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        int i11 = (i10 ^ i4) * 1000003;
        if (true != this.e) {
            i5 = 1237;
        } else {
            i5 = 1231;
        }
        int i12 = (i11 ^ i5) * 1000003;
        if (true != this.h) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int i13 = (i12 ^ i6) * 1000003;
        if (true != this.f) {
            i7 = 1237;
        } else {
            i7 = 1231;
        }
        int i14 = (i13 ^ i7) * 1000003;
        if (true == this.g) {
            i8 = 1231;
        }
        return i14 ^ i8;
    }

    public final String toString() {
        return "SuperpacksConfig{downloadJobEnabled=" + this.a + ", requireWifiByDefault=" + this.b + ", requireChargingByDefault=" + this.c + ", requireIdleByDefault=" + this.d + ", requireBatteryNotLowByDefault=" + this.e + ", useAstreaHttpDownloaderTransport=" + this.h + ", useAstreaPirDownloaderTransport=" + this.f + ", useLoggingListener=" + this.g + "}";
    }

    public eox(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.h = z6;
        this.f = z7;
        this.g = z8;
    }
}
