package defpackage;

import android.database.Cursor;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
/* compiled from: PG */
/* renamed from: ann  reason: default package */
/* loaded from: classes.dex */
public final class ann {
    public static final ActivityEmbeddingComponent b() {
        Object newProxyInstance = Proxy.newProxyInstance(anm.class.getClassLoader(), new Class[]{ame$$ExternalSyntheticApiModelOutline0.m19m()}, new InvocationHandler() { // from class: ank
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return ocn.a;
            }
        });
        ogo.c(newProxyInstance, "null cannot be cast to non-null type androidx.window.extensions.embedding.ActivityEmbeddingComponent");
        return ame$$ExternalSyntheticApiModelOutline0.m(newProxyInstance);
    }

    public static final boolean c() {
        WindowExtensions windowExtensions;
        try {
            ClassLoader classLoader = anm.class.getClassLoader();
            if (classLoader == null) {
                return false;
            }
            amd amdVar = new amd(classLoader);
            windowExtensions = WindowExtensionsProvider.getWindowExtensions();
            ogo.d(windowExtensions, "getWindowExtensions(...)");
            if (new anm(classLoader, amdVar, windowExtensions).b() == null) {
                return false;
            }
            return true;
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return false;
        }
    }

    public static final ama d(ama amaVar, int i, int i2) {
        int i3 = amaVar.e;
        int i4 = amaVar.d;
        return new ama(amaVar.b + i, amaVar.c + i2, i4 + i, i3 + i2);
    }

    public static final amy e(amw amwVar, amx amxVar, amx amxVar2, amx amxVar3) {
        return new amy(amwVar, amxVar, amxVar2, amxVar3);
    }

    public static final long f(boolean z, int i, aor aorVar, long j, long j2, int i2, boolean z2, long j3, long j4, long j5, long j6) {
        long j7;
        int i3;
        long scalb;
        ogo.e(aorVar, "backoffPolicy");
        if (j6 != Long.MAX_VALUE && z2) {
            if (i2 == 0) {
                return j6;
            }
            return ogl.k(j6, 900000 + j2);
        } else if (z) {
            if (aorVar == aor.LINEAR) {
                scalb = i * j;
            } else {
                scalb = Math.scalb((float) j, i - 1);
            }
            return j2 + ogl.l(scalb, 18000000L);
        } else if (z2) {
            if (i2 == 0) {
                j7 = j2 + j3;
                i3 = 0;
            } else {
                j7 = j2 + j5;
                i3 = i2;
            }
            long j8 = j7;
            if (j4 != j5 && i3 == 0) {
                return j8 + (j5 - j4);
            }
            return j8;
        } else if (j2 == -1) {
            return Long.MAX_VALUE;
        } else {
            return j2 + j3;
        }
    }

    public static final avy g(awe aweVar, int i) {
        return new avy(aweVar.a, aweVar.b, i);
    }

    public static avy h(avz avzVar, awe aweVar) {
        avy avyVar;
        ogo.e(aweVar, "id");
        agx a = agx.a("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        a.g(1, aweVar.a);
        a.e(2, aweVar.b);
        awd awdVar = (awd) avzVar;
        awdVar.a.o();
        Cursor p = wl.p(awdVar.a, a, false);
        try {
            int d = abo.d(p, "work_spec_id");
            int d2 = abo.d(p, "generation");
            int d3 = abo.d(p, "system_id");
            if (p.moveToFirst()) {
                avyVar = new avy(p.getString(d), p.getInt(d2), p.getInt(d3));
            } else {
                avyVar = null;
            }
            return avyVar;
        } finally {
            p.close();
            a.j();
        }
    }

    public final ann a(ano anoVar) {
        ogo.e(anoVar, "area");
        return this;
    }
}
