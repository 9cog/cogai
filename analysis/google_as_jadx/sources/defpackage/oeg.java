package defpackage;
/* compiled from: PG */
/* renamed from: oeg  reason: default package */
/* loaded from: classes.dex */
final class oeg extends ogp implements ofx {
    final /* synthetic */ oeo[] a;
    final /* synthetic */ ogu b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oeg(oeo[] oeoVarArr, ogu oguVar) {
        super(2);
        this.a = oeoVarArr;
        this.b = oguVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        oel oelVar = (oel) obj2;
        ogo.e((ocn) obj, "<unused var>");
        ogo.e(oelVar, "element");
        ogu oguVar = this.b;
        int i = oguVar.a;
        oguVar.a = i + 1;
        this.a[i] = oelVar;
        return ocn.a;
    }
}
