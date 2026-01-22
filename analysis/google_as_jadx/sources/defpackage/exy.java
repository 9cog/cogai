package defpackage;
/* compiled from: PG */
/* renamed from: exy  reason: default package */
/* loaded from: classes.dex */
public final class exy extends ogp implements oft {
    final /* synthetic */ eya a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exy(eya eyaVar) {
        super(1);
        this.a = eyaVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        String str = (String) obj;
        ogo.e(str, "uiSurface");
        eya eyaVar = this.a;
        return ogl.s(eyaVar.d, null, null, new exx(eyaVar, str, null), 3);
    }
}
