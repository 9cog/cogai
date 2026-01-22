package defpackage;
/* compiled from: PG */
/* renamed from: fxu  reason: default package */
/* loaded from: classes.dex */
public final class fxu extends ogp implements oft {
    final /* synthetic */ lph a;
    final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxu(lph lphVar, String str) {
        super(1);
        this.a = lphVar;
        this.b = str;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        jaj jajVar = (jaj) obj;
        ogo.e(jajVar, "error");
        this.a.l().G("*****[Chronicle Connection Error] Failed to get %s: %s", this.b, jajVar.getMessage());
        return ocn.a;
    }
}
