package defpackage;

import java.nio.ByteOrder;
/* compiled from: PG */
/* renamed from: lti  reason: default package */
/* loaded from: classes.dex */
final class lti {
    private static final ltf a;

    static {
        ltf ltfVar = lte.a;
        try {
            if ("amd64".equals(System.getProperty("os.arch"))) {
                if (ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN)) {
                    ltfVar = lth.UNSAFE_LITTLE_ENDIAN;
                } else {
                    ltfVar = lth.UNSAFE_BIG_ENDIAN;
                }
            }
        } catch (Throwable unused) {
        }
        a = ltfVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(byte[] bArr, int i) {
        int i2 = (bArr[i + 1] & 255) << 8;
        return ((bArr[i + 3] & 255) << 24) | i2 | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long b(byte[] bArr, int i) {
        return a.a(bArr, i);
    }
}
