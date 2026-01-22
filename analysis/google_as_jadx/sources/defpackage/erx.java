package defpackage;

import j$.time.Instant;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: erx  reason: default package */
/* loaded from: classes.dex */
public final class erx extends ogp implements oft {
    final /* synthetic */ Instant a;
    final /* synthetic */ Instant b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erx(Instant instant, Instant instant2) {
        super(1);
        this.a = instant;
        this.b = instant2;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ewl ewlVar = (ewl) obj;
        ogo.e(ewlVar, "it");
        boolean z = false;
        if (ewlVar.b().isAfter(Instant.ofEpochMilli(this.a.toEpochMilli())) && ewlVar.b().isBefore(Instant.ofEpochMilli(this.b.toEpochMilli()))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
