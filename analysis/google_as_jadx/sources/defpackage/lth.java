package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;
/* compiled from: PG */
/* renamed from: lth  reason: default package */
/* loaded from: classes.dex */
enum lth implements ltf {
    UNSAFE_LITTLE_ENDIAN,
    UNSAFE_BIG_ENDIAN;
    
    private static final Unsafe c;
    private static final int d;

    static {
        Unsafe b = b();
        c = b;
        d = b.arrayBaseOffset(byte[].class);
        if (b.arrayIndexScale(byte[].class) == 1) {
            return;
        }
        throw new AssertionError();
    }

    private static Unsafe b() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: ltg
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() {
                    lth lthVar = lth.UNSAFE_LITTLE_ENDIAN;
                    return hnd.Q();
                }
            });
        }
    }

    @Override // defpackage.ltf
    public final /* synthetic */ long a(byte[] bArr, int i) {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return Long.reverseBytes(c.getLong(bArr, i + d));
            }
            throw null;
        }
        return c.getLong(bArr, i + d);
    }
}
