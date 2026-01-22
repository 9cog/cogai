package defpackage;
/* compiled from: PG */
/* renamed from: asp  reason: default package */
/* loaded from: classes.dex */
final class asp extends ogp implements oft {
    public static final asp a = new asp();

    public asp() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        awp awpVar = (awp) obj;
        ogo.e(awpVar, "spec");
        if (true != awpVar.e()) {
            return "OneTime";
        }
        return "Periodic";
    }
}
