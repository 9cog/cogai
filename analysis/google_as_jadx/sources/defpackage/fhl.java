package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: fhl  reason: default package */
/* loaded from: classes.dex */
public final class fhl implements ewl {
    private final Instant a;
    private final String b;
    private final int c;
    private final String d;
    private final fhp e;
    private final int f;
    private final String g;
    private final ews h;

    public fhl(Instant instant, String str, int i, String str2, fhp fhpVar, int i2, String str3) {
        ogo.e(instant, "triggerTime");
        ogo.e(str, "packageName");
        ogo.e(str2, "query");
        ogo.e(fhpVar, "resultType");
        ogo.e(str3, "resultId");
        this.a = instant;
        this.b = str;
        this.c = i;
        this.d = str2;
        this.e = fhpVar;
        this.f = i2;
        this.g = str3;
        this.h = ews.SEARCH;
    }

    @Override // defpackage.ewl
    public final ews a() {
        return this.h;
    }

    @Override // defpackage.ewl
    public final Instant b() {
        return this.a;
    }

    @Override // defpackage.ewl
    public final boolean c(String str, int i) {
        ogo.e(str, "packageName");
        if (ogo.i(str, this.b) && i == this.c) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ewl
    public final byte[] d() {
        mns createBuilder = fgx.a.createBuilder();
        long epochMilli = this.a.toEpochMilli();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fgx fgxVar = (fgx) mnzVar;
        fgxVar.b |= 4;
        fgxVar.e = epochMilli;
        String str = this.b;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        fgx fgxVar2 = (fgx) mnzVar2;
        str.getClass();
        fgxVar2.b |= 32;
        fgxVar2.h = str;
        int i = this.c;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        fgx fgxVar3 = (fgx) mnzVar3;
        fgxVar3.b |= 64;
        fgxVar3.i = i;
        String str2 = this.d;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        fgx fgxVar4 = (fgx) createBuilder.b;
        str2.getClass();
        fgxVar4.b |= 1;
        fgxVar4.c = str2;
        String name = this.e.name();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        fgx fgxVar5 = (fgx) mnzVar4;
        name.getClass();
        fgxVar5.b |= 16;
        fgxVar5.g = name;
        int i2 = this.f;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        fgx fgxVar6 = (fgx) mnzVar5;
        fgxVar6.b |= 2;
        fgxVar6.d = i2;
        String str3 = this.g;
        if (!mnzVar5.isMutable()) {
            createBuilder.o();
        }
        fgx fgxVar7 = (fgx) createBuilder.b;
        str3.getClass();
        fgxVar7.b |= 8;
        fgxVar7.f = str3;
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        return ((fgx) m).toByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fhl)) {
            return false;
        }
        fhl fhlVar = (fhl) obj;
        if (ogo.i(this.a, fhlVar.a) && ogo.i(this.b, fhlVar.b) && this.c == fhlVar.c && ogo.i(this.d, fhlVar.d) && this.e == fhlVar.e && this.f == fhlVar.f && ogo.i(this.g, fhlVar.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g.hashCode();
    }

    public final String toString() {
        return "EchoSearchEvent(triggerTime=" + this.a + ", packageName=" + this.b + ", userId=" + this.c + ", query=" + this.d + ", resultType=" + this.e + ", actionType=" + this.f + ", resultId=" + this.g + ")";
    }
}
