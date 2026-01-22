package defpackage;
/* compiled from: PG */
/* renamed from: fii  reason: default package */
/* loaded from: classes.dex */
final class fii extends ogp implements ofi {
    final /* synthetic */ fil a;
    final /* synthetic */ fij b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fii(fil filVar, fij fijVar) {
        super(0);
        this.a = filVar;
        this.b = fijVar;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        this.a.a.getContentResolver().unregisterContentObserver(this.b);
        return ocn.a;
    }
}
