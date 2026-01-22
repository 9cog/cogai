package defpackage;
/* compiled from: PG */
/* renamed from: ehz  reason: default package */
/* loaded from: classes.dex */
public final class ehz implements egq {
    private static final double a = Math.log(1.1d);

    @Override // defpackage.egq
    public final long a(int i) {
        if (i != 0) {
            return Math.round(Math.pow(Math.exp((i - 1) + 23.0d), a) - 10.0d);
        }
        throw null;
    }

    @Override // defpackage.egq
    public final int b(long j) {
        if (j < 0) {
            return 1;
        }
        int round = (int) Math.round((Math.log(j + 10.0d) / a) - 23.0d);
        if (round > 200) {
            round = 200;
        }
        return dor.A(round);
    }
}
