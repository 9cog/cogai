package defpackage;
/* compiled from: PG */
/* renamed from: gem  reason: default package */
/* loaded from: classes.dex */
public abstract class gem implements dyk {
    public final boolean a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final gcw f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;

    public gem() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gem) {
            gem gemVar = (gem) obj;
            if (this.a == gemVar.a && this.b.equals(gemVar.b) && this.c == gemVar.c && this.d == gemVar.d && this.e == gemVar.e && this.f.equals(gemVar.f) && this.k == gemVar.k && this.l == gemVar.l && this.g == gemVar.g && this.h == gemVar.h && this.m == gemVar.m && this.i == gemVar.i && this.j == gemVar.j) {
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
        int i8;
        int i9;
        int i10;
        int i11 = 1237;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        int hashCode = ((i ^ 1000003) * 1000003) ^ this.b.hashCode();
        if (true != this.c) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i12 = ((hashCode * 1000003) ^ i2) * 1000003;
        if (true != this.d) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i13 = (i12 ^ i3) * 1000003;
        if (true != this.e) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        int hashCode2 = (((i13 ^ i4) * 1000003) ^ this.f.hashCode()) * 1000003;
        if (true != this.k) {
            i5 = 1237;
        } else {
            i5 = 1231;
        }
        int i14 = (hashCode2 ^ i5) * 1000003;
        if (true != this.l) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int i15 = (i14 ^ i6) * 1000003;
        if (true != this.g) {
            i7 = 1237;
        } else {
            i7 = 1231;
        }
        int i16 = (i15 ^ i7) * 1000003;
        if (true != this.h) {
            i8 = 1237;
        } else {
            i8 = 1231;
        }
        int i17 = (i16 ^ i8) * 1000003;
        if (true != this.m) {
            i9 = 1237;
        } else {
            i9 = 1231;
        }
        int i18 = (i17 ^ i9) * 1000003;
        if (true != this.i) {
            i10 = 1237;
        } else {
            i10 = 1231;
        }
        int i19 = (i18 ^ i10) * 1000003;
        if (true == this.j) {
            i11 = 1231;
        }
        return i19 ^ i11;
    }

    public final String toString() {
        String obj = this.f.toString();
        return "ScreenshotConfig{enableScreenshotNotificationSmartActions=" + this.a + ", screenshotBoardingPassTsaPrecheckUrl=" + this.b + ", canUseGPayToSaveBoardingPass=" + this.c + ", canUseGmsCoreToSaveBoardingPass=" + this.d + ", enableInWorkProfile=" + this.e + ", lensScreenshotFeatures=" + obj + ", enableQuickShareSmartAction=" + this.k + ", enableCovidCardAction=" + this.l + ", enableAddToWalletTitle=" + this.g + ", enableBarhopperLateLoading=" + this.h + ", enableCovidCardInflateBuffer=" + this.m + ", enableJwtPrivateKeyEarlyLoading=" + this.i + ", enableWalletableResourceIntent=" + this.j + "}";
    }

    public gem(boolean z, String str, boolean z2, boolean z3, boolean z4, gcw gcwVar, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.a = z;
        if (str == null) {
            throw new NullPointerException("Null screenshotBoardingPassTsaPrecheckUrl");
        }
        this.b = str;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        if (gcwVar != null) {
            this.f = gcwVar;
            this.k = z5;
            this.l = z6;
            this.g = z7;
            this.h = z8;
            this.m = z9;
            this.i = z10;
            this.j = z11;
            return;
        }
        throw new NullPointerException("Null lensScreenshotFeatures");
    }
}
