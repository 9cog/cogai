package defpackage;
/* compiled from: PG */
/* renamed from: fee  reason: default package */
/* loaded from: classes.dex */
final class fee extends ogp implements oft {
    final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fee(int i) {
        super(1);
        this.a = i;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ewi ewiVar = (ewi) obj;
        ogo.e(ewiVar, "it");
        boolean z = false;
        if ((ewiVar instanceof ewi) && ewiVar.d != this.a) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
