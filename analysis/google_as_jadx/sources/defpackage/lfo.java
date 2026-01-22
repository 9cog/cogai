package defpackage;
/* compiled from: PG */
/* renamed from: lfo  reason: default package */
/* loaded from: classes.dex */
final class lfo extends lnr {
    final /* synthetic */ Iterable[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lfo(Iterable[] iterableArr) {
        super(3, 0);
        this.a = iterableArr;
    }

    @Override // defpackage.lnr
    public final /* bridge */ /* synthetic */ Object a(int i) {
        return this.a[i].iterator();
    }
}
