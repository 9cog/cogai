package defpackage;
/* compiled from: PG */
/* renamed from: ezj  reason: default package */
/* loaded from: classes.dex */
final class ezj extends ogp implements oft {
    final /* synthetic */ String a;
    final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezj(String str, int i) {
        super(1);
        this.a = str;
        this.b = i;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ewl ewlVar = (ewl) obj;
        ogo.e(ewlVar, "it");
        return Boolean.valueOf(ewlVar.c(this.a, this.b));
    }
}
