package defpackage;
/* compiled from: PG */
/* renamed from: fah  reason: default package */
/* loaded from: classes.dex */
final class fah extends ogp implements oft {
    final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fah(int i) {
        super(1);
        this.a = i;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ewl ewlVar = (ewl) obj;
        ogo.e(ewlVar, "it");
        boolean z = false;
        if ((ewlVar instanceof ewk) && ((ewk) ewlVar).c.d == this.a) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
