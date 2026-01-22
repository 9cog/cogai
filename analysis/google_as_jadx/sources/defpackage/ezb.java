package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: ezb  reason: default package */
/* loaded from: classes.dex */
final class ezb extends ogp implements oft {
    final /* synthetic */ long a;
    final /* synthetic */ long b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezb(long j, long j2) {
        super(1);
        this.a = j;
        this.b = j2;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ewl ewlVar = (ewl) obj;
        ogo.e(ewlVar, "it");
        boolean z = false;
        if (ewlVar.b().isAfter(Instant.ofEpochMilli(this.a)) && ewlVar.b().isBefore(Instant.ofEpochMilli(this.b))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
