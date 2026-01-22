package defpackage;
/* compiled from: PG */
/* renamed from: hds  reason: default package */
/* loaded from: classes.dex */
public final class hds {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    private final boolean d;
    private final Cfor e;
    private final boolean f;

    public hds() {
        throw null;
    }

    public static hdr a() {
        hdr hdrVar = new hdr();
        hdrVar.f(true);
        hdrVar.e(false);
        hdrVar.d(false);
        hdrVar.c(false);
        mns createBuilder = Cfor.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        Cfor cfor = (Cfor) mnzVar;
        cfor.b |= 16;
        cfor.h = "a.b";
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        Cfor cfor2 = (Cfor) createBuilder.b;
        cfor2.b |= 32;
        cfor2.i = "a.b.c.d";
        mns createBuilder2 = fot.a.createBuilder();
        mns createBuilder3 = fos.a.createBuilder();
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        fos fosVar = (fos) createBuilder3.b;
        fosVar.b |= 128;
        fosVar.l = "1600 Amphitheater Parkway, Mountain View, California";
        fos fosVar2 = (fos) createBuilder3.m();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        fot fotVar = (fot) createBuilder2.b;
        fosVar2.getClass();
        fotVar.d = fosVar2;
        fotVar.b |= 2;
        createBuilder.y((fot) createBuilder2.m());
        Cfor cfor3 = (Cfor) createBuilder.m();
        if (cfor3 != null) {
            hdrVar.a = cfor3;
            hdrVar.b(false);
            return hdrVar;
        }
        throw new NullPointerException("Null fakeScreenContents");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hds) {
            hds hdsVar = (hds) obj;
            if (this.a == hdsVar.a && this.b == hdsVar.b && this.c == hdsVar.c && this.d == hdsVar.d && this.e.equals(hdsVar.e) && this.f == hdsVar.f) {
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
        int i5 = 1237;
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
        int i6 = i ^ 1000003;
        if (true != this.c) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i7 = ((((i6 * 1000003) ^ i2) * 1000003) ^ i3) * 1000003;
        if (true != this.d) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        int hashCode = (((i7 ^ i4) * 1000003) ^ this.e.hashCode()) * 1000003;
        if (true == this.f) {
            i5 = 1231;
        }
        return hashCode ^ i5;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.e);
        return "VisualCortexSettings{visualCortexEnabled=" + this.a + ", shouldTrackViewHierarchy=" + this.b + ", shouldProvideFakeContents=" + this.c + ", screenContentRelaxedMatchingEnabled=" + this.d + ", fakeScreenContents=" + valueOf + ", allowlistAllApps=" + this.f + "}";
    }

    public hds(boolean z, boolean z2, boolean z3, boolean z4, Cfor cfor, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = cfor;
        this.f = z5;
    }
}
