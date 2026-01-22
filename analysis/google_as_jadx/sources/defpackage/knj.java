package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: knj  reason: default package */
/* loaded from: classes.dex */
public class knj {
    public knj() {
    }

    public static man A(Runnable runnable, Executor executor) {
        return mgb.L(kwy.d(runnable), executor);
    }

    public static man B(lzb lzbVar, Executor executor) {
        return mgb.N(kwy.b(lzbVar), executor);
    }

    public static man C(man manVar, kza kzaVar, Executor executor) {
        return lys.g(manVar, kwy.a(kzaVar), executor);
    }

    public static man D(man manVar, lzc lzcVar, Executor executor) {
        return lys.h(manVar, kwy.c(lzcVar), executor);
    }

    public static void E(man manVar, maa maaVar, Executor executor) {
        long j = kwy.a;
        mgb.Q(manVar, new kww(kvr.b(), maaVar), executor);
    }

    public static kxc F(final Callable callable, Executor executor) {
        return kxc.d(B(new lzb() { // from class: kxd
            @Override // defpackage.lzb
            public final man a() {
                return mgb.I(callable.call());
            }
        }, executor));
    }

    public static void G(kwl kwlVar) {
        String b = kwlVar.b();
        WeakHashMap weakHashMap = kvr.a;
        if (b.length() > 127) {
            b = b.substring(0, 127);
        }
        Trace.beginSection(b);
    }

    public static void H(kwl kwlVar) {
        if (J(kwlVar)) {
            Trace.beginSection("<propagated>");
            G(kwlVar);
            return;
        }
        if (kwlVar.a() != null) {
            H(kwlVar.a());
        }
        G(kwlVar);
    }

    public static void I(kwl kwlVar) {
        if (J(kwlVar)) {
            Trace.endSection();
            Trace.endSection();
            return;
        }
        Trace.endSection();
        if (kwlVar.a() != null) {
            I(kwlVar.a());
        }
    }

    public static boolean J(kwl kwlVar) {
        if (kwlVar.c() != Thread.currentThread()) {
            return true;
        }
        return false;
    }

    public static bdy K(Iterable iterable) {
        return new bdy(mgb.U(iterable), (byte[]) null);
    }

    @SafeVarargs
    public static bdy L(man... manVarArr) {
        return new bdy(mgb.V(manVarArr), (byte[]) null);
    }

    private static int M(char c) {
        return (char) ((c | ' ') - 97);
    }

    public static void b(boolean z, String str) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(str);
    }

    public static void c(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        throw new IllegalStateException(str.concat(" must be called from the UI thread."));
    }

    public static void d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException(str);
    }

    public static void e(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof knm) {
            ((knm) background).l(f);
        }
    }

    public static void f(View view) {
        Drawable background = view.getBackground();
        if (background instanceof knm) {
            g(view, (knm) background);
        }
    }

    public static void g(View view, knm knmVar) {
        kju kjuVar = knmVar.a.b;
        if (kjuVar != null && kjuVar.a) {
            float f = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                int i = wt.a;
                f += wn.a((View) parent);
            }
            knk knkVar = knmVar.a;
            if (knkVar.n != f) {
                knkVar.n = f;
                knmVar.r();
            }
        }
    }

    public static knj h(int i) {
        if (i != 1) {
            return new knp();
        }
        return new kni();
    }

    public static Typeface i(Configuration configuration, Typeface typeface) {
        if (configuration.fontWeightAdjustment != Integer.MAX_VALUE && configuration.fontWeightAdjustment != 0 && typeface != null) {
            return Typeface.create(typeface, ta.D(typeface.getWeight() + configuration.fontWeightAdjustment, 1, 1000), typeface.isItalic());
        }
        return null;
    }

    public static int j(Context context, TypedArray typedArray, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        if (typedArray.getValue(i, typedValue) && typedValue.type == 2) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, i2);
            obtainStyledAttributes.recycle();
            return dimensionPixelSize;
        }
        return typedArray.getDimensionPixelSize(i, i2);
    }

    public static int k(TypedArray typedArray, int i, int i2) {
        if (typedArray.hasValue(i)) {
            return i;
        }
        return i2;
    }

    public static ColorStateList l(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (c = tx.c(context, resourceId)) != null) {
            return c;
        }
        return typedArray.getColorStateList(i);
    }

    public static Drawable m(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable T;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (T = a.T(context, resourceId)) != null) {
            return T;
        }
        return typedArray.getDrawable(i);
    }

    public static int n(Context context, int i, int i2) {
        TypedValue o = o(context, i);
        if (o != null && o.type == 16) {
            return o.data;
        }
        return i2;
    }

    public static TypedValue o(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static TypedValue p(Context context, int i, String str) {
        TypedValue o = o(context, i);
        if (o != null) {
            return o;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    public static boolean q(Context context, int i, boolean z) {
        TypedValue o = o(context, i);
        if (o != null && o.type == 18) {
            if (o.data == 0) {
                return false;
            }
            return true;
        }
        return z;
    }

    public static float r(ContentResolver contentResolver) {
        return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (w(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (w(c)) {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static String t(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (v(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (v(c)) {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static boolean u(CharSequence charSequence, CharSequence charSequence2) {
        int M;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char charAt = charSequence.charAt(i);
            char charAt2 = charSequence2.charAt(i);
            if (charAt != charAt2 && ((M = M(charAt)) >= 26 || M != M(charAt2))) {
                return false;
            }
        }
        return true;
    }

    public static boolean v(char c) {
        if (c >= 'a' && c <= 'z') {
            return true;
        }
        return false;
    }

    public static boolean w(char c) {
        if (c >= 'A' && c <= 'Z') {
            return true;
        }
        return false;
    }

    public static man x(Runnable runnable, long j, long j2, TimeUnit timeUnit, mar marVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() + TimeUnit.MILLISECONDS.convert(j, timeUnit);
        long convert = TimeUnit.MILLISECONDS.convert(j2, timeUnit);
        mbc mbcVar = new mbc();
        final AtomicReference atomicReference = new AtomicReference(null);
        a.r(atomicReference, marVar.d(new kyg(mbcVar, runnable, atomicReference, marVar, elapsedRealtime, convert), j, timeUnit));
        mbcVar.c(new Runnable() { // from class: kyf
            @Override // java.lang.Runnable
            public final void run() {
                ((Future) atomicReference.get()).cancel(false);
            }
        }, lzj.a);
        return mbcVar;
    }

    public static man y(man manVar, Class cls, kza kzaVar, Executor executor) {
        return lxz.g(manVar, cls, kwy.a(kzaVar), executor);
    }

    public static man z(man manVar, Class cls, lzc lzcVar, Executor executor) {
        return lxz.h(manVar, cls, kwy.c(lzcVar), executor);
    }

    public knj(byte[] bArr) {
    }

    public void a(knz knzVar, float f, float f2) {
    }
}
