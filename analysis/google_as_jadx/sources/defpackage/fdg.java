package defpackage;
/* compiled from: PG */
/* renamed from: fdg  reason: default package */
/* loaded from: classes.dex */
final class fdg extends ogp implements oft {
    public static final fdg a = new fdg();

    public fdg() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ewi ewiVar = (ewi) obj;
        ogo.e(ewiVar, "it");
        boolean z = false;
        if ((ewiVar instanceof ewi) && ogo.i(ewiVar.b, "com.android.settings")) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
