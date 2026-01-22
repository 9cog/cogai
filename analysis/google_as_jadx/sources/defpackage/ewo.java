package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: ewo  reason: default package */
/* loaded from: classes.dex */
public final class ewo implements ewl {
    public static final ewn a = new ewn();
    public final ewi b;
    public final ewv c;
    public final int d;
    public final int e;
    public final ewf f;
    public final Instant g;
    private final ews h;

    public ewo(ewi ewiVar, ewv ewvVar, int i, int i2, ewf ewfVar, Instant instant) {
        ogo.e(ewvVar, "metricsEventType");
        ogo.e(instant, "triggerTime");
        this.b = ewiVar;
        this.c = ewvVar;
        this.d = i;
        this.e = i2;
        this.f = ewfVar;
        this.g = instant;
        this.h = ews.NOTIFICATION;
    }

    @Override // defpackage.ewl
    public final ews a() {
        return this.h;
    }

    @Override // defpackage.ewl
    public final Instant b() {
        return this.g;
    }

    @Override // defpackage.ewl
    public final boolean c(String str, int i) {
        ogo.e(str, "packageName");
        if (ogo.i(str, this.b.b) && i == this.b.d) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ewl
    public final byte[] d() {
        mns createBuilder = fgv.a.createBuilder();
        fgl c = this.b.c();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fgv fgvVar = (fgv) createBuilder.b;
        c.getClass();
        fgvVar.c = c;
        fgvVar.b |= 1;
        long epochMilli = this.g.toEpochMilli();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fgv fgvVar2 = (fgv) mnzVar;
        fgvVar2.b |= 2;
        fgvVar2.d = epochMilli;
        ewv ewvVar = this.c;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        int i = ewvVar.d;
        mnz mnzVar2 = createBuilder.b;
        fgv fgvVar3 = (fgv) mnzVar2;
        fgvVar3.b |= 4;
        fgvVar3.e = i;
        int i2 = this.d;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        fgv fgvVar4 = (fgv) mnzVar3;
        fgvVar4.b |= 8;
        fgvVar4.f = i2;
        int i3 = this.e;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        fgv fgvVar5 = (fgv) createBuilder.b;
        fgvVar5.b |= 16;
        fgvVar5.g = i3;
        ewf ewfVar = this.f;
        if (ewfVar != null && ewfVar.b) {
            mns createBuilder2 = fgu.a.createBuilder();
            String str = ewfVar.a;
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            fgu fguVar = (fgu) createBuilder2.b;
            str.getClass();
            fguVar.b = 1 | fguVar.b;
            fguVar.c = str;
            mnz m = createBuilder2.m();
            ogo.d(m, "build(...)");
            fgu fguVar2 = (fgu) m;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fgv fgvVar6 = (fgv) createBuilder.b;
            fguVar2.getClass();
            fgvVar6.h = fguVar2;
            fgvVar6.b |= 32;
        }
        mnz m2 = createBuilder.m();
        ogo.d(m2, "build(...)");
        return ((fgv) m2).toByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ewo)) {
            return false;
        }
        ewo ewoVar = (ewo) obj;
        if (ogo.i(this.b, ewoVar.b) && this.c == ewoVar.c && this.d == ewoVar.d && this.e == ewoVar.e && ogo.i(this.f, ewoVar.f) && ogo.i(this.g, ewoVar.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.b.hashCode() * 31) + this.c.hashCode();
        ewf ewfVar = this.f;
        if (ewfVar == null) {
            hashCode = 0;
        } else {
            hashCode = ewfVar.hashCode();
        }
        return (((((((hashCode2 * 31) + this.d) * 31) + this.e) * 31) + hashCode) * 31) + this.g.hashCode();
    }

    public final String toString() {
        return "EchoNotificationEvent(echoAppTarget=" + this.b + ", metricsEventType=" + this.c + ", importance=" + this.d + ", reason=" + this.e + ", conversationMetadata=" + this.f + ", triggerTime=" + this.g + ")";
    }
}
