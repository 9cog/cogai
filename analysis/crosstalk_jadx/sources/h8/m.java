package h8;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m extends l {
    public static Long f(String str) {
        kotlin.jvm.internal.k.e(str, "<this>");
        return g(str, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Long g(String str, int i10) {
        kotlin.jvm.internal.k.e(str, "<this>");
        a.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char charAt = str.charAt(0);
        long j10 = -9223372036854775807L;
        boolean z9 = true;
        if (kotlin.jvm.internal.k.f(charAt, 48) < 0) {
            if (length == 1) {
                return null;
            }
            if (charAt == '-') {
                j10 = Long.MIN_VALUE;
                i11 = 1;
                long j11 = -256204778801521550L;
                long j12 = 0;
                long j13 = -256204778801521550L;
                while (i11 < length) {
                    int b10 = a.b(str.charAt(i11), i10);
                    if (b10 < 0) {
                        return null;
                    }
                    if (j12 < j13) {
                        if (j13 == j11) {
                            j13 = j10 / i10;
                            if (j12 < j13) {
                            }
                        }
                        return null;
                    }
                    long j14 = j12 * i10;
                    long j15 = b10;
                    if (j14 < j10 + j15) {
                        return null;
                    }
                    j12 = j14 - j15;
                    i11++;
                    j11 = -256204778801521550L;
                }
                return !z9 ? Long.valueOf(j12) : Long.valueOf(-j12);
            } else if (charAt != '+') {
                return null;
            } else {
                i11 = 1;
            }
        }
        z9 = false;
        long j112 = -256204778801521550L;
        long j122 = 0;
        long j132 = -256204778801521550L;
        while (i11 < length) {
        }
        if (!z9) {
        }
    }
}
