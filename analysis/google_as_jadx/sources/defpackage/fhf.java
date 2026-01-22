package defpackage;

import android.net.Uri;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: fhf  reason: default package */
/* loaded from: classes.dex */
public final class fhf implements ewl {
    public static final fhe a = new fhe();
    public final Uri b;
    public final String c;
    public final int d;
    private final Instant e;
    private final ews f;

    public fhf(Uri uri, String str, int i, Instant instant) {
        ogo.e(uri, "screenshotUri");
        ogo.e(str, "packageName");
        ogo.e(instant, "triggerTime");
        this.b = uri;
        this.c = str;
        this.d = i;
        this.e = instant;
        this.f = ews.SCREENSHOT;
    }

    @Override // defpackage.ewl
    public final ews a() {
        return this.f;
    }

    @Override // defpackage.ewl
    public final Instant b() {
        return this.e;
    }

    @Override // defpackage.ewl
    public final boolean c(String str, int i) {
        ogo.e(str, "packageName");
        if (ogo.i(str, this.c) && i == this.d) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ewl
    public final byte[] d() {
        mns createBuilder = fgw.a.createBuilder();
        String uri = this.b.toString();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fgw fgwVar = (fgw) mnzVar;
        uri.getClass();
        fgwVar.b |= 1;
        fgwVar.c = uri;
        String str = this.c;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        fgw fgwVar2 = (fgw) mnzVar2;
        str.getClass();
        fgwVar2.b |= 2;
        fgwVar2.d = str;
        int i = this.d;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        fgw fgwVar3 = (fgw) createBuilder.b;
        fgwVar3.b |= 4;
        fgwVar3.e = i;
        long epochMilli = this.e.toEpochMilli();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fgw fgwVar4 = (fgw) createBuilder.b;
        fgwVar4.b |= 8;
        fgwVar4.f = epochMilli;
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        return ((fgw) m).toByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fhf)) {
            return false;
        }
        fhf fhfVar = (fhf) obj;
        if (ogo.i(this.b, fhfVar.b) && ogo.i(this.c, fhfVar.c) && this.d == fhfVar.d && ogo.i(this.e, fhfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e.hashCode();
    }

    public final String toString() {
        return "EchoScreenshotEvent(screenshotUri=" + this.b + ", packageName=" + this.c + ", userId=" + this.d + ", triggerTime=" + this.e + ")";
    }
}
