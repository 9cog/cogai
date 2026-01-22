package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: ewk  reason: default package */
/* loaded from: classes.dex */
public final class ewk implements ewl {
    public static final ewj a = new ewj();
    public final int b;
    public final ewi c;
    public final String d;
    public final Instant e;
    public final eww f;
    public final ews g;

    public ewk(int i, ewi ewiVar, String str, Instant instant, eww ewwVar) {
        ogo.e(ewiVar, "echoAppTarget");
        ogo.e(str, "launchLocation");
        ogo.e(instant, "triggerTime");
        ogo.e(ewwVar, "posture");
        this.b = i;
        this.c = ewiVar;
        this.d = str;
        this.e = instant;
        this.f = ewwVar;
        this.g = ews.APP_TARGET;
    }

    public static /* synthetic */ ewk e(ewk ewkVar) {
        int i = ewkVar.b;
        ewi ewiVar = ewkVar.c;
        String str = ewkVar.d;
        Instant instant = ewkVar.e;
        eww ewwVar = ewkVar.f;
        ogo.e(ewiVar, "echoAppTarget");
        ogo.e(str, "launchLocation");
        ogo.e(instant, "triggerTime");
        ogo.e(ewwVar, "posture");
        return new ewk(i, ewiVar, str, instant, ewwVar);
    }

    @Override // defpackage.ewl
    public final ews a() {
        return this.g;
    }

    @Override // defpackage.ewl
    public final Instant b() {
        return this.e;
    }

    @Override // defpackage.ewl
    public final boolean c(String str, int i) {
        ogo.e(str, "packageName");
        if (ogo.i(str, this.c.b) && i == this.c.d) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ewl
    public final byte[] d() {
        mns createBuilder = fgk.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        int i = this.b;
        mnz mnzVar = createBuilder.b;
        fgk fgkVar = (fgk) mnzVar;
        fgkVar.b |= 1;
        fgkVar.c = i;
        String str = this.d;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        fgk fgkVar2 = (fgk) createBuilder.b;
        str.getClass();
        fgkVar2.b |= 4;
        fgkVar2.e = str;
        long epochMilli = this.e.toEpochMilli();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fgk fgkVar3 = (fgk) createBuilder.b;
        fgkVar3.b |= 8;
        fgkVar3.f = epochMilli;
        fgl c = this.c.c();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        fgk fgkVar4 = (fgk) mnzVar2;
        c.getClass();
        fgkVar4.d = c;
        fgkVar4.b |= 2;
        eww ewwVar = this.f;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        int i2 = ewwVar.d;
        fgk fgkVar5 = (fgk) createBuilder.b;
        fgkVar5.b |= 16;
        fgkVar5.g = i2;
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        return ((fgk) m).toByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ewk)) {
            return false;
        }
        ewk ewkVar = (ewk) obj;
        if (this.b == ewkVar.b && ogo.i(this.c, ewkVar.c) && ogo.i(this.d, ewkVar.d) && ogo.i(this.e, ewkVar.e) && this.f == ewkVar.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.b * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    public final String toString() {
        return "EchoAppTargetEvent(actionType=" + this.b + ", echoAppTarget=" + this.c + ", launchLocation=" + this.d + ", triggerTime=" + this.e + ", posture=" + this.f + ")";
    }

    public /* synthetic */ ewk(int i, ewi ewiVar, String str, Instant instant) {
        this(i, ewiVar, str, instant, eww.a);
    }
}
