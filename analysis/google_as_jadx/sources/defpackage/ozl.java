package defpackage;
/* compiled from: PG */
/* renamed from: ozl  reason: default package */
/* loaded from: classes.dex */
public final class ozl {
    public static final byte[] a = obr.bp("0123456789abcdef");

    public static final String a(oyj oyjVar, long j) {
        if (j > 0) {
            long j2 = (-1) + j;
            if (oyjVar.c(j2) == 13) {
                String m = oyjVar.m(j2);
                oyjVar.y(2L);
                return m;
            }
        }
        String m2 = oyjVar.m(j);
        oyjVar.y(1L);
        return m2;
    }

    public static final boolean b(ozd ozdVar, int i, byte[] bArr, int i2) {
        ogo.e(ozdVar, "segment");
        ogo.e(bArr, "bytes");
        int i3 = ozdVar.c;
        byte[] bArr2 = ozdVar.a;
        for (int i4 = 1; i4 < i2; i4++) {
            if (i == i3) {
                ozdVar = ozdVar.f;
                ogo.b(ozdVar);
                bArr2 = ozdVar.a;
                i = ozdVar.b;
                i3 = ozdVar.c;
            }
            if (bArr2[i] != bArr[i4]) {
                return false;
            }
            i++;
        }
        return true;
    }
}
