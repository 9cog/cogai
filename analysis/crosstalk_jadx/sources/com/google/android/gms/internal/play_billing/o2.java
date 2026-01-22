package com.google.android.gms.internal.play_billing;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public final class o2 {

    /* renamed from: a  reason: collision with root package name */
    static final Charset f6862a = Charset.forName("US-ASCII");

    /* renamed from: b  reason: collision with root package name */
    static final Charset f6863b = Charset.forName("UTF-8");

    /* renamed from: c  reason: collision with root package name */
    static final Charset f6864c = Charset.forName("ISO-8859-1");

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f6865d;

    /* renamed from: e  reason: collision with root package name */
    public static final ByteBuffer f6866e;

    /* renamed from: f  reason: collision with root package name */
    public static final j1 f6867f;

    static {
        byte[] bArr = new byte[0];
        f6865d = bArr;
        f6866e = ByteBuffer.wrap(bArr);
        int i10 = j1.f6827a;
        h1 h1Var = new h1(bArr, 0, 0, false, null);
        try {
            h1Var.c(0);
            f6867f = h1Var;
        } catch (q2 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int a(boolean z9) {
        return z9 ? 1231 : 1237;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object c(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("messageType");
    }

    public static String d(byte[] bArr) {
        return new String(bArr, f6863b);
    }
}
