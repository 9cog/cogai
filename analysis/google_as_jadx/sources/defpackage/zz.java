package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Set;
/* compiled from: PG */
/* renamed from: zz  reason: default package */
/* loaded from: classes.dex */
public final class zz {
    public static final /* synthetic */ int a = 0;
    private static final zy b = zy.a;

    public static final void a(ac acVar, String str) {
        ogo.e(acVar, "fragment");
        zv zvVar = new zv(acVar, str);
        d(zvVar);
        zy b2 = b(acVar);
        if (b2.b.contains(zx.DETECT_FRAGMENT_REUSE) && e(b2, acVar.getClass(), zvVar.getClass())) {
            c(b2, zvVar);
        }
    }

    public static final zy b(ac acVar) {
        while (acVar != null) {
            if (acVar.aj()) {
                acVar.F();
            }
            acVar = acVar.D;
        }
        return b;
    }

    public static final void c(zy zyVar, final aaf aafVar) {
        ac acVar = aafVar.a;
        final String name = acVar.getClass().getName();
        zyVar.b.contains(zx.PENALTY_LOG);
        if (zyVar.b.contains(zx.PENALTY_DEATH)) {
            Runnable runnable = new Runnable() { // from class: zw
                @Override // java.lang.Runnable
                public final void run() {
                    int i = zz.a;
                    String concat = "Policy violation with PENALTY_DEATH in ".concat(String.valueOf(name));
                    aaf aafVar2 = aafVar;
                    Log.e("FragmentStrictMode", concat, aafVar2);
                    throw aafVar2;
                }
            };
            if (acVar.aj()) {
                Handler handler = acVar.F().l.d;
                if (ogo.i(handler.getLooper(), Looper.myLooper())) {
                    runnable.run();
                    return;
                } else {
                    handler.post(runnable);
                    return;
                }
            }
            runnable.run();
        }
    }

    public static final void d(aaf aafVar) {
        if (bd.V(3)) {
            aafVar.a.getClass().getName();
        }
    }

    public static final boolean e(zy zyVar, Class cls, Class cls2) {
        Set set = (Set) zyVar.c.get(cls.getName());
        if (set == null) {
            return true;
        }
        if ((ogo.i(cls2.getSuperclass(), aaf.class) || !obr.az(set, cls2.getSuperclass())) && !set.contains(cls2)) {
            return true;
        }
        return false;
    }
}
