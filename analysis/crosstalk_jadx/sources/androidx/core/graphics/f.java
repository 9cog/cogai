package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.content.res.e;
import androidx.core.content.res.h;
import v0.i;
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static final l f3396a;

    /* renamed from: b  reason: collision with root package name */
    private static final l0.e<String, Typeface> f3397b;

    /* loaded from: classes.dex */
    public static class a extends i.c {

        /* renamed from: a  reason: collision with root package name */
        private h.e f3398a;

        public a(h.e eVar) {
            this.f3398a = eVar;
        }

        @Override // v0.i.c
        public void a(int i10) {
            h.e eVar = this.f3398a;
            if (eVar != null) {
                eVar.f(i10);
            }
        }

        @Override // v0.i.c
        public void b(Typeface typeface) {
            h.e eVar = this.f3398a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f3396a = i10 >= 29 ? new k() : i10 >= 28 ? new j() : i10 >= 26 ? new i() : (i10 < 24 || !h.j()) ? new g() : new h();
        f3397b = new l0.e<>(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, i.b[] bVarArr, int i10) {
        return f3396a.b(context, cancellationSignal, bVarArr, i10);
    }

    public static Typeface c(Context context, e.b bVar, Resources resources, int i10, String str, int i11, int i12, h.e eVar, Handler handler, boolean z9) {
        Typeface a10;
        if (bVar instanceof e.C0031e) {
            e.C0031e c0031e = (e.C0031e) bVar;
            Typeface g10 = g(c0031e.c());
            if (g10 != null) {
                if (eVar != null) {
                    eVar.d(g10, handler);
                }
                return g10;
            }
            a10 = v0.i.c(context, c0031e.b(), i12, !z9 ? eVar != null : c0031e.a() != 0, z9 ? c0031e.d() : -1, h.e.e(handler), new a(eVar));
        } else {
            a10 = f3396a.a(context, (e.c) bVar, resources, i12);
            if (eVar != null) {
                if (a10 != null) {
                    eVar.d(a10, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (a10 != null) {
            f3397b.d(e(resources, i10, str, i11, i12), a10);
        }
        return a10;
    }

    public static Typeface d(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface d10 = f3396a.d(context, resources, i10, str, i12);
        if (d10 != null) {
            f3397b.d(e(resources, i10, str, i11, i12), d10);
        }
        return d10;
    }

    private static String e(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    public static Typeface f(Resources resources, int i10, String str, int i11, int i12) {
        return f3397b.c(e(resources, i10, str, i11, i12));
    }

    private static Typeface g(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface create = Typeface.create(str, 0);
        Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
        if (create == null || create.equals(create2)) {
            return null;
        }
        return create;
    }
}
