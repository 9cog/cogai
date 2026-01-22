package defpackage;
/* compiled from: PG */
/* renamed from: feq  reason: default package */
/* loaded from: classes.dex */
final class feq extends ogp implements oft {
    final /* synthetic */ String a;
    final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public feq(String str, int i) {
        super(1);
        this.a = str;
        this.b = i;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        feo feoVar = (feo) obj;
        ogo.e(feoVar, "it");
        boolean z = false;
        if (ogo.i(feoVar.a.b, this.a) && feoVar.a.d == this.b) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
