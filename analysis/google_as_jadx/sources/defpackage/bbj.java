package defpackage;
/* compiled from: PG */
/* renamed from: bbj  reason: default package */
/* loaded from: classes.dex */
final class bbj extends bga {
    final /* synthetic */ bga a;

    public bbj(bga bgaVar) {
        this.a = bgaVar;
    }

    @Override // defpackage.bga
    public final /* bridge */ /* synthetic */ Object a(bfz bfzVar) {
        Float f = (Float) this.a.a(bfzVar);
        if (f == null) {
            return null;
        }
        return Float.valueOf(f.floatValue() * 2.55f);
    }
}
