package defpackage;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: oag  reason: default package */
/* loaded from: classes.dex */
public final class oag {
    public static final Logger a = Logger.getLogger(oad.class.getName());
    public static final oym b;

    static {
        oym oymVar = oym.a;
        b = obr.bt("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    }

    public static int a(int i, byte b2, short s) {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return i - s;
        }
        throw c("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }

    public static int b(oyl oylVar) {
        return (oylVar.d() & 255) | ((oylVar.d() & 255) << 16) | ((oylVar.d() & 255) << 8);
    }

    public static IOException c(String str, Object... objArr) {
        throw new IOException(String.format(Locale.US, str, objArr));
    }

    public static IllegalArgumentException d(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(Locale.US, str, objArr));
    }
}
