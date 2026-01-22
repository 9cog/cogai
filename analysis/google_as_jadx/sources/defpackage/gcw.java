package defpackage;
/* compiled from: PG */
/* renamed from: gcw  reason: default package */
/* loaded from: classes.dex */
public final class gcw {
    public static final gcw a = a().a();
    public final long b;
    public final boolean c;
    private final boolean d;

    public gcw() {
        throw null;
    }

    public static gcv a() {
        gcv gcvVar = new gcv();
        gcvVar.c(false);
        gcvVar.d(0L);
        gcvVar.b(false);
        return gcvVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gcw) {
            gcw gcwVar = (gcw) obj;
            if (this.d == gcwVar.d && this.b == gcwVar.b && this.c == gcwVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 1237;
        if (true != this.d) {
            i = 1237;
        } else {
            i = 1231;
        }
        long j = this.b;
        if (true == this.c) {
            i2 = 1231;
        }
        return ((((i ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ i2;
    }

    public final String toString() {
        return "LensScreenshotFeatures{killSwitchEnabled=" + this.d + ", minLensScreenshotsAgsaAppVersion=" + this.b + ", enableLensScreenshotsTranslateAction=" + this.c + "}";
    }

    public gcw(boolean z, long j, boolean z2) {
        this.d = z;
        this.b = j;
        this.c = z2;
    }
}
