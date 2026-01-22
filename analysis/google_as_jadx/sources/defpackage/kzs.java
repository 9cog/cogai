package defpackage;
/* compiled from: PG */
/* renamed from: kzs  reason: default package */
/* loaded from: classes.dex */
final class kzs extends kyj {
    final /* synthetic */ kyt g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kzs(mjx mjxVar, CharSequence charSequence, kyt kytVar) {
        super(mjxVar, charSequence);
        this.g = kytVar;
    }

    @Override // defpackage.kyj
    public final int a(int i) {
        return i + 1;
    }

    @Override // defpackage.kyj
    public final int b(int i) {
        return this.g.c(this.b, i);
    }
}
