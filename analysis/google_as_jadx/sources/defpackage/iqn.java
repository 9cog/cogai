package defpackage;
/* compiled from: PG */
/* renamed from: iqn  reason: default package */
/* loaded from: classes.dex */
public final class iqn implements ilc {
    public final nzn a;

    public iqn(maq maqVar) {
        this.a = new nzn(maqVar, "ChecksumValidator");
    }

    public static String b(String str) {
        return str.concat("_checksum");
    }

    @Override // defpackage.ilo
    public final String a() {
        return "ChecksumValidator";
    }

    @Override // defpackage.ilc
    public final man c(ily ilyVar) {
        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/packs/ChecksumValidator", "cancel", 122, "ChecksumValidator.java")).v("Canceling checksum validation of %s", ilyVar);
        return this.a.u(ilyVar);
    }
}
