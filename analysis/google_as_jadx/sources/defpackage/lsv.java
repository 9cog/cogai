package defpackage;
/* compiled from: PG */
/* renamed from: lsv  reason: default package */
/* loaded from: classes.dex */
public final class lsv extends lsq {
    public static final lta a = new lsv();

    public lsv() {
        super(null);
    }

    private static long d(long j, long j2, long j3) {
        long j4 = (j ^ j2) * j3;
        long j5 = ((j4 ^ (j4 >>> 47)) ^ j2) * j3;
        return (j5 ^ (j5 >>> 47)) * j3;
    }

    private static long e(long j) {
        return j ^ (j >>> 47);
    }

    private static void f(byte[] bArr, int i, long j, long j2, long[] jArr) {
        long b = j + lti.b(bArr, i);
        long b2 = lti.b(bArr, i + 8);
        long b3 = lti.b(bArr, i + 16);
        long b4 = lti.b(bArr, i + 24);
        long j3 = b2 + b + b3;
        jArr[0] = j3 + b4;
        jArr[1] = Long.rotateRight(j2 + b + b4, 21) + Long.rotateRight(j3, 44) + b;
    }

    @Override // defpackage.lsq
    public final lsz b(byte[] bArr, int i) {
        int i2;
        int i3;
        long rotateRight;
        long rotateRight2;
        long[] jArr;
        long[] jArr2;
        long rotateRight3;
        hgz.al(0, i, bArr.length);
        long j = -7286425919675154353L;
        if (i <= 32) {
            if (i <= 16) {
                if (i >= 8) {
                    long j2 = i;
                    long j3 = (j2 + j2) - 7286425919675154353L;
                    long b = lti.b(bArr, 0) - 7286425919675154353L;
                    long b2 = lti.b(bArr, i - 8);
                    j = d(b + (Long.rotateRight(b2, 37) * j3), (Long.rotateRight(b, 25) + b2) * j3, j3);
                } else if (i >= 4) {
                    j = d(((lti.a(bArr, 0) & 4294967295L) << 3) + i, lti.a(bArr, i - 4) & 4294967295L, (i + i) - 7286425919675154353L);
                } else if (i > 0) {
                    j = (-7286425919675154353L) * e((((bArr[0] & 255) + ((bArr[i >> 1] & 255) << 8)) * (-7286425919675154353L)) ^ ((((bArr[i - 1] & 255) << 2) + i) * (-4348849565147123417L)));
                }
            } else {
                long b3 = lti.b(bArr, 0) * (-5435081209227447693L);
                long b4 = lti.b(bArr, 8);
                long j4 = i;
                long j5 = (j4 + j4) - 7286425919675154353L;
                long b5 = lti.b(bArr, i - 8) * j5;
                j = d(Long.rotateRight(b3 + b4, 43) + Long.rotateRight(b5, 30) + (lti.b(bArr, i - 16) * (-7286425919675154353L)), b3 + Long.rotateRight(b4 - 7286425919675154353L, 18) + b5, j5);
            }
        } else {
            char c = '@';
            if (i <= 64) {
                long b6 = lti.b(bArr, 0) * (-7286425919675154353L);
                long b7 = lti.b(bArr, 8);
                long j6 = i;
                long j7 = (j6 + j6) - 7286425919675154353L;
                long b8 = lti.b(bArr, i - 8) * j7;
                long rotateRight4 = Long.rotateRight(b6 + b7, 43) + Long.rotateRight(b8, 30);
                long b9 = lti.b(bArr, 16) * j7;
                long b10 = lti.b(bArr, 24);
                long b11 = rotateRight4 + (lti.b(bArr, i - 16) * (-7286425919675154353L));
                long b12 = b11 + lti.b(bArr, i - 32);
                long d = d(b11, Long.rotateRight(b7 - 7286425919675154353L, 18) + b6 + b8, j7) + lti.b(bArr, i - 24);
                long j8 = b12 * j7;
                j = d(Long.rotateRight(b9 + b10, 43) + Long.rotateRight(j8, 30) + (d * j7), b9 + Long.rotateRight(b10 + b6, 18) + j8, j7);
            } else {
                long[] jArr3 = new long[2];
                long[] jArr4 = new long[2];
                long b13 = lti.b(bArr, 0) + 95310865018149119L;
                long e = e(-7956866745689871395L) * (-7286425919675154353L);
                long j9 = 2480279821605975764L;
                int i4 = 0;
                while (true) {
                    i2 = i - 1;
                    i3 = (i2 >> 6) * 64;
                    rotateRight = (Long.rotateRight(((b13 + j9) + jArr3[0]) + lti.b(bArr, i4 + 8), 37) * (-5435081209227447693L)) ^ jArr4[1];
                    long b14 = jArr3[0] + lti.b(bArr, i4 + 40);
                    rotateRight2 = Long.rotateRight(e + jArr4[0], 33) * (-5435081209227447693L);
                    char c2 = c;
                    jArr = jArr4;
                    jArr2 = jArr3;
                    f(bArr, i4, jArr3[1] * (-5435081209227447693L), rotateRight + jArr4[0], jArr3);
                    rotateRight3 = (Long.rotateRight(j9 + jArr3[1] + lti.b(bArr, i4 + 48), 42) * (-5435081209227447693L)) + b14;
                    f(bArr, i4 + 32, rotateRight2 + jArr[1], lti.b(bArr, i4 + 16) + rotateRight3, jArr);
                    int i5 = i4 + 64;
                    if (i5 == i3) {
                        break;
                    }
                    i4 = i5;
                    b13 = rotateRight2;
                    c = c2;
                    e = rotateRight;
                    jArr4 = jArr;
                    jArr3 = jArr2;
                    j9 = rotateRight3;
                }
                int i6 = i2 & 63;
                int i7 = i3 + i6;
                long j10 = rotateRight & 255;
                long j11 = (-5435081209227447693L) + j10 + j10;
                long j12 = jArr[0] + i6;
                long j13 = jArr2[0] + j12;
                jArr2[0] = j13;
                jArr[0] = j12 + j13;
                long j14 = rotateRight2 + rotateRight3 + j13;
                long rotateRight5 = Long.rotateRight(rotateRight3 + jArr2[1] + lti.b(bArr, i7 - 15), 42) * j11;
                long b15 = (jArr2[0] * 9) + lti.b(bArr, i7 - 23);
                long rotateRight6 = Long.rotateRight(rotateRight + jArr[0], 33) * j11;
                long rotateRight7 = (Long.rotateRight(j14 + lti.b(bArr, i7 - 55), 37) * j11) ^ (jArr[1] * 9);
                f(bArr, i7 - 63, jArr2[1] * j11, rotateRight7 + jArr[0], jArr2);
                long j15 = rotateRight5 + b15;
                f(bArr, i7 - 31, jArr[1] + rotateRight6, lti.b(bArr, i7 - 47) + j15, jArr);
                j = d(d(jArr2[0], jArr[0], j11) + (e(j15) * (-4348849565147123417L)) + rotateRight7, d(jArr2[1], jArr[1], j11) + rotateRight6, j11);
            }
        }
        long j16 = j;
        int i8 = lsz.b;
        return new lsy(j16);
    }

    public final String toString() {
        return "Hashing.farmHashFingerprint64()";
    }
}
