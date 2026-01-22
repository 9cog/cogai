package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: fek  reason: default package */
/* loaded from: classes.dex */
final class fek extends ogp implements oft {
    final /* synthetic */ fet a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fek(fet fetVar) {
        super(1);
        this.a = fetVar;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            fet fetVar = this.a;
            Instant now = Instant.now();
            ogo.d(now, "instant(...)");
            fetVar.b = new eyi("", now);
            fetVar.a(fen.c);
        } else {
            fet fetVar2 = this.a;
            Instant now2 = Instant.now();
            ogo.d(now2, "instant(...)");
            fetVar2.b = new eyj(now2);
        }
        return ocn.a;
    }
}
