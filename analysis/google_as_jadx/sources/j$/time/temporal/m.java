package j$.time.temporal;
/* loaded from: classes2.dex */
public final /* synthetic */ class m implements l {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ m(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // j$.time.temporal.l
    public final Temporal J(Temporal temporal) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                int r = temporal.r(a.DAY_OF_WEEK);
                int i3 = this.b;
                if (r != i3) {
                    int i4 = r - i3;
                    if (i4 >= 0) {
                        i = 7 - i4;
                    } else {
                        i = -i4;
                    }
                    return temporal.e(i, ChronoUnit.DAYS);
                }
                return temporal;
            default:
                int r2 = temporal.r(a.DAY_OF_WEEK);
                int i5 = this.b;
                if (r2 != i5) {
                    int i6 = i5 - r2;
                    if (i6 >= 0) {
                        i2 = 7 - i6;
                    } else {
                        i2 = -i6;
                    }
                    return temporal.o(i2, ChronoUnit.DAYS);
                }
                return temporal;
        }
    }
}
