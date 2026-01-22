package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.q;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.Iterator;
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: e  reason: collision with root package name */
    static q.a f403e = new q.a(new q.b());

    /* renamed from: f  reason: collision with root package name */
    private static int f404f = -100;

    /* renamed from: g  reason: collision with root package name */
    private static androidx.core.os.j f405g = null;

    /* renamed from: h  reason: collision with root package name */
    private static androidx.core.os.j f406h = null;

    /* renamed from: i  reason: collision with root package name */
    private static Boolean f407i = null;

    /* renamed from: j  reason: collision with root package name */
    private static boolean f408j = false;

    /* renamed from: k  reason: collision with root package name */
    private static final l0.b<WeakReference<g>> f409k = new l0.b<>();

    /* renamed from: l  reason: collision with root package name */
    private static final Object f410l = new Object();

    /* renamed from: m  reason: collision with root package name */
    private static final Object f411m = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void F(g gVar) {
        synchronized (f410l) {
            G(gVar);
        }
    }

    private static void G(g gVar) {
        synchronized (f410l) {
            Iterator<WeakReference<g>> it = f409k.iterator();
            while (it.hasNext()) {
                g gVar2 = it.next().get();
                if (gVar2 == gVar || gVar2 == null) {
                    it.remove();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void Q(final Context context) {
        if (v(context)) {
            if (androidx.core.os.a.b()) {
                if (f408j) {
                    return;
                }
                f403e.execute(new Runnable() { // from class: androidx.appcompat.app.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.w(context);
                    }
                });
                return;
            }
            synchronized (f411m) {
                androidx.core.os.j jVar = f405g;
                if (jVar == null) {
                    if (f406h == null) {
                        f406h = androidx.core.os.j.c(q.b(context));
                    }
                    if (f406h.f()) {
                        return;
                    }
                    f405g = f406h;
                } else if (!jVar.equals(f406h)) {
                    androidx.core.os.j jVar2 = f405g;
                    f406h = jVar2;
                    q.a(context, jVar2.h());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(g gVar) {
        synchronized (f410l) {
            G(gVar);
            f409k.add(new WeakReference<>(gVar));
        }
    }

    public static g h(Activity activity, e eVar) {
        return new h(activity, eVar);
    }

    public static g i(Dialog dialog, e eVar) {
        return new h(dialog, eVar);
    }

    public static androidx.core.os.j k() {
        if (androidx.core.os.a.b()) {
            Object p10 = p();
            if (p10 != null) {
                return androidx.core.os.j.j(b.a(p10));
            }
        } else {
            androidx.core.os.j jVar = f405g;
            if (jVar != null) {
                return jVar;
            }
        }
        return androidx.core.os.j.e();
    }

    public static int m() {
        return f404f;
    }

    static Object p() {
        Context l10;
        Iterator<WeakReference<g>> it = f409k.iterator();
        while (it.hasNext()) {
            g gVar = it.next().get();
            if (gVar != null && (l10 = gVar.l()) != null) {
                return l10.getSystemService("locale");
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static androidx.core.os.j r() {
        return f405g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean v(Context context) {
        if (f407i == null) {
            try {
                Bundle bundle = o.a(context).metaData;
                if (bundle != null) {
                    f407i = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f407i = Boolean.FALSE;
            }
        }
        return f407i.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w(Context context) {
        q.c(context);
        f408j = true;
    }

    public abstract void A(Bundle bundle);

    public abstract void B();

    public abstract void C(Bundle bundle);

    public abstract void D();

    public abstract void E();

    public abstract boolean H(int i10);

    public abstract void I(int i10);

    public abstract void J(View view);

    public abstract void K(View view, ViewGroup.LayoutParams layoutParams);

    public void L(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void M(Toolbar toolbar);

    public void N(int i10) {
    }

    public abstract void O(CharSequence charSequence);

    public abstract androidx.appcompat.view.b P(b.a aVar);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    @Deprecated
    public void f(Context context) {
    }

    public Context g(Context context) {
        f(context);
        return context;
    }

    public abstract <T extends View> T j(int i10);

    public Context l() {
        return null;
    }

    public abstract androidx.appcompat.app.b n();

    public int o() {
        return -100;
    }

    public abstract MenuInflater q();

    public abstract androidx.appcompat.app.a s();

    public abstract void t();

    public abstract void u();

    public abstract void x(Configuration configuration);

    public abstract void y(Bundle bundle);

    public abstract void z();
}
