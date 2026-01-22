package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
/* compiled from: PG */
/* renamed from: mop  reason: default package */
/* loaded from: classes.dex */
public final class mop {
    static final Charset a;
    public static final byte[] b;
    public static final ByteBuffer c;

    static {
        Charset.forName("US-ASCII");
        a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        c = ByteBuffer.wrap(bArr);
        mnc.I(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Object obj) {
        obj.getClass();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Object obj) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException("messageType");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(mpk mpkVar) {
        if (!(mpkVar instanceof mmi)) {
            return;
        }
        mmi mmiVar = (mmi) mpkVar;
        throw null;
    }
}
