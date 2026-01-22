package defpackage;

import android.net.Uri;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ewq  reason: default package */
/* loaded from: classes.dex */
public final class ewq implements ewl {
    public static final ewp a = new ewp();
    public final ewi b;
    public final String c;
    public final List d;
    public final List e;
    public final ewz f;
    public final Instant g;
    private final ews h;

    public ewq(ewi ewiVar, String str, List list, List list2, ewz ewzVar, Instant instant) {
        ogo.e(ewiVar, "destinationAppTarget");
        ogo.e(list, "contentUris");
        ogo.e(list2, "surfacedDirectShareAppTargetIds");
        ogo.e(ewzVar, "sharesheetEventType");
        ogo.e(instant, "triggerTime");
        this.b = ewiVar;
        this.c = str;
        this.d = list;
        this.e = list2;
        this.f = ewzVar;
        this.g = instant;
        this.h = ews.SHARESHEET;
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
        mns createBuilder = fgy.a.createBuilder();
        fgl c = this.b.c();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fgy fgyVar = (fgy) mnzVar;
        c.getClass();
        fgyVar.c = c;
        fgyVar.b |= 1;
        ewz ewzVar = this.f;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        int i = ewzVar.d;
        fgy fgyVar2 = (fgy) createBuilder.b;
        fgyVar2.b |= 2;
        fgyVar2.d = i;
        long epochMilli = this.g.toEpochMilli();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        fgy fgyVar3 = (fgy) mnzVar2;
        fgyVar3.b |= 4;
        fgyVar3.e = epochMilli;
        String str = this.c;
        if (str != null) {
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            fgy fgyVar4 = (fgy) createBuilder.b;
            fgyVar4.b |= 8;
            fgyVar4.f = str;
        }
        List list = this.e;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fgy fgyVar5 = (fgy) createBuilder.b;
        moo mooVar = fgyVar5.h;
        if (!mooVar.c()) {
            fgyVar5.h = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(list, fgyVar5.h);
        List<Uri> list2 = this.d;
        ArrayList arrayList = new ArrayList(obr.aC(list2));
        for (Uri uri : list2) {
            arrayList.add(uri.toString());
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fgy fgyVar6 = (fgy) createBuilder.b;
        moo mooVar2 = fgyVar6.g;
        if (!mooVar2.c()) {
            fgyVar6.g = mnz.mutableCopy(mooVar2);
        }
        mmh.addAll(arrayList, fgyVar6.g);
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        return ((fgy) m).toByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ewq)) {
            return false;
        }
        ewq ewqVar = (ewq) obj;
        if (ogo.i(this.b, ewqVar.b) && ogo.i(this.c, ewqVar.c) && ogo.i(this.d, ewqVar.d) && ogo.i(this.e, ewqVar.e) && this.f == ewqVar.f && ogo.i(this.g, ewqVar.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.b.hashCode() * 31;
        String str = this.c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return ((((((((hashCode2 + hashCode) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    public final String toString() {
        return "EchoSharesheetEvent(destinationAppTarget=" + this.b + ", mimeType=" + this.c + ", contentUris=" + this.d + ", surfacedDirectShareAppTargetIds=" + this.e + ", sharesheetEventType=" + this.f + ", triggerTime=" + this.g + ")";
    }
}
