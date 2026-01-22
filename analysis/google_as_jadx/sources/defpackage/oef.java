package defpackage;
/* compiled from: PG */
/* renamed from: oef  reason: default package */
/* loaded from: classes.dex */
final class oef extends ogp implements ofx {
    public static final oef a = new oef();

    public oef() {
        super(2);
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        String str = (String) obj;
        oel oelVar = (oel) obj2;
        ogo.e(str, "acc");
        ogo.e(oelVar, "element");
        if (str.length() == 0) {
            return oelVar.toString();
        }
        return str + ", " + oelVar;
    }
}
