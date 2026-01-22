package defpackage;
/* compiled from: PG */
/* renamed from: mdd  reason: default package */
/* loaded from: classes.dex */
final class mdd implements mog {
    private final /* synthetic */ int a;

    public mdd(int i) {
        this.a = i;
    }

    @Override // defpackage.mog
    public final /* synthetic */ Object a(int i) {
        if (this.a != 0) {
            mxu b = mxu.b(i);
            if (b == null) {
                return mxu.UNKNOWN;
            }
            return b;
        }
        msv b2 = msv.b(i);
        if (b2 == null) {
            return msv.FEATURE_UNSPECIFIED;
        }
        return b2;
    }
}
