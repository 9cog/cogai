package defpackage;
/* compiled from: PG */
/* renamed from: ezk  reason: default package */
/* loaded from: classes.dex */
final class ezk extends ogp implements oft {
    final /* synthetic */ ezt a;
    final /* synthetic */ String b;
    final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezk(ezt eztVar, String str, int i) {
        super(1);
        this.a = eztVar;
        this.b = str;
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        boolean c;
        fcs fcsVar = (fcs) obj;
        ogo.e(fcsVar, "it");
        ewl m = this.a.m(fcsVar);
        if (m == null) {
            c = false;
        } else {
            c = m.c(this.b, this.c);
        }
        return Boolean.valueOf(c);
    }
}
