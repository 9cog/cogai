package defpackage;
/* compiled from: PG */
/* renamed from: cbc  reason: default package */
/* loaded from: classes.dex */
final class cbc implements cam {
    static {
        lhz.J(cak.FUZZY_LCS_LEN_OVER_PREDICTION_LEN, cak.FUZZY_LCS_LEN_OVER_LABEL_LEN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
        r8 = r12;
        r16 = r7;
        r7 = r6;
        r6 = r16;
     */
    @Override // defpackage.cam
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cal a(bnz bnzVar, String str) {
        String str2;
        int i;
        int i2;
        String s = wr.s(bnzVar.a);
        String s2 = wr.s(str);
        boolean z = true;
        if (!s.isEmpty() && !s2.isEmpty()) {
            int length = s.length();
            int length2 = s2.length();
            int i3 = length2 + 1;
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            loop0: while (i4 < length) {
                int i7 = 0;
                while (true) {
                    i = i4 + 1;
                    if (i7 < length2) {
                        int i8 = i7 + 1;
                        if (s.charAt(i4) == s2.charAt(i7)) {
                            i2 = iArr[i7] + 1;
                            iArr2[i8] = i2;
                            if (i2 <= i6) {
                                continue;
                            } else if (i2 == length || i2 == length2) {
                                break loop0;
                            } else {
                                i6 = i2;
                                i5 = i;
                            }
                        } else {
                            iArr2[i8] = 0;
                        }
                        i7 = i8;
                    }
                }
                str2 = s.substring(i - i2, i);
                break loop0;
            }
            str2 = s.substring(i5 - i6, i5);
        } else {
            str2 = "";
        }
        int length3 = str2.length();
        int length4 = s.length();
        int length5 = s2.length();
        if (length4 != 0 && length5 != 0) {
            double d = length3;
            double d2 = length4;
            if (d < 0.9d * d2) {
                z = false;
            }
            img imgVar = new img();
            imgVar.h(lgy.k(cak.FUZZY_LCS_LEN_OVER_PREDICTION_LEN, Double.valueOf(d / d2), cak.FUZZY_LCS_LEN_OVER_LABEL_LEN, Double.valueOf(d / length5)));
            imgVar.g(z);
            return imgVar.f();
        }
        img imgVar2 = new img();
        cak cakVar = cak.FUZZY_LCS_LEN_OVER_PREDICTION_LEN;
        Double valueOf = Double.valueOf(0.0d);
        imgVar2.h(lgy.k(cakVar, valueOf, cak.FUZZY_LCS_LEN_OVER_LABEL_LEN, valueOf));
        imgVar2.g(false);
        return imgVar2.f();
    }
}
