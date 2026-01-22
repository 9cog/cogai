package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
/* compiled from: PG */
/* renamed from: lym  reason: default package */
/* loaded from: classes.dex */
final class lym extends lya {
    static final Unsafe a;
    static final long b;
    static final long c;
    static final long d;
    static final long e;
    static final long f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new lyl());
        }
        try {
            c = unsafe.objectFieldOffset(lyo.class.getDeclaredField("waiters"));
            b = unsafe.objectFieldOffset(lyo.class.getDeclaredField("listeners"));
            d = unsafe.objectFieldOffset(lyo.class.getDeclaredField("value"));
            e = unsafe.objectFieldOffset(lyn.class.getDeclaredField("thread"));
            f = unsafe.objectFieldOffset(lyn.class.getDeclaredField("next"));
            a = unsafe;
        } catch (NoSuchFieldException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // defpackage.lya
    public final lye a(lyo lyoVar, lye lyeVar) {
        lye lyeVar2;
        do {
            lyeVar2 = lyoVar.listeners;
            if (lyeVar == lyeVar2) {
                break;
            }
        } while (!e(lyoVar, lyeVar2, lyeVar));
        return lyeVar2;
    }

    @Override // defpackage.lya
    public final lyn b(lyo lyoVar, lyn lynVar) {
        lyn lynVar2;
        do {
            lynVar2 = lyoVar.waiters;
            if (lynVar == lynVar2) {
                break;
            }
        } while (!g(lyoVar, lynVar2, lynVar));
        return lynVar2;
    }

    @Override // defpackage.lya
    public final void c(lyn lynVar, lyn lynVar2) {
        a.putObject(lynVar, f, lynVar2);
    }

    @Override // defpackage.lya
    public final void d(lyn lynVar, Thread thread) {
        a.putObject(lynVar, e, thread);
    }

    @Override // defpackage.lya
    public final boolean e(lyo lyoVar, lye lyeVar, lye lyeVar2) {
        return lyk.a(a, lyoVar, b, lyeVar, lyeVar2);
    }

    @Override // defpackage.lya
    public final boolean f(lyo lyoVar, Object obj, Object obj2) {
        return lyk.a(a, lyoVar, d, obj, obj2);
    }

    @Override // defpackage.lya
    public final boolean g(lyo lyoVar, lyn lynVar, lyn lynVar2) {
        return lyk.a(a, lyoVar, c, lynVar, lynVar2);
    }
}
