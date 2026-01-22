package defpackage;
/* compiled from: PG */
/* renamed from: jew  reason: default package */
/* loaded from: classes.dex */
final class jew extends ogp implements oft {
    final /* synthetic */ String a = "\n    DELETE FROM blobs\n    WHERE createdTimestampMillis >= ?\n      AND createdTimestampMillis < ?\n    ";
    final /* synthetic */ long b;
    final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jew(long j, long j2) {
        super(1);
        this.b = j;
        this.c = j2;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        bdx bdxVar = (bdx) obj;
        ogo.e(bdxVar, "_connection");
        aih l = bdxVar.l(this.a);
        try {
            l.g(1, this.b);
            l.g(2, this.c);
            l.m();
            int R = wn.R(bdxVar);
            l.j();
            return Integer.valueOf(R);
        } catch (Throwable th) {
            l.j();
            throw th;
        }
    }
}
