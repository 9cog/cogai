package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Path;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimation;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.work.impl.WorkDatabase;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: PG */
/* renamed from: bdx  reason: default package */
/* loaded from: classes.dex */
public final class bdx {
    public final Object a;

    public bdx(ajr ajrVar) {
        ogo.e(ajrVar, "openHelper");
        this.a = ajrVar;
    }

    public static bdx I(int i, int i2, int i3, int i4) {
        return new bdx(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, false, false));
    }

    public static String c(String str, bdw bdwVar, boolean z) {
        String replaceAll = str.replaceAll("\\W+", "");
        String str2 = bdwVar.c;
        if (z) {
            str2 = ".temp".concat(String.valueOf(str2));
        }
        return "lottie_cache_" + replaceAll + str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
        if (r5 == null) goto L29;
     */
    /* JADX WARN: Type inference failed for: r10v2, types: [anb, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final bdx o(Context context) {
        ClassLoader classLoader;
        ActivityEmbeddingComponent b;
        WindowExtensions windowExtensions;
        ogo.e(context, "context");
        ogo.e(context, "context");
        oft oftVar = ana.a;
        ans ansVar = ans.a;
        ogo.e(context, "context");
        if (ans.a == null) {
            ReentrantLock reentrantLock = ans.b;
            reentrantLock.lock();
            try {
                if (ans.a == null) {
                    Context applicationContext = context.getApplicationContext();
                    ogo.b(applicationContext);
                    int i = new aly().a;
                    anm anmVar = null;
                    Integer.valueOf(i).getClass();
                    if (i > 0 && ann.c() && (classLoader = anb.class.getClassLoader()) != null) {
                        if (ann.c()) {
                            ClassLoader classLoader2 = anm.class.getClassLoader();
                            if (classLoader2 != null) {
                                amd amdVar = new amd(classLoader2);
                                windowExtensions = WindowExtensionsProvider.getWindowExtensions();
                                ogo.d(windowExtensions, "getWindowExtensions(...)");
                                b = new anm(classLoader2, amdVar, windowExtensions).b();
                            }
                            b = ann.b();
                        } else {
                            b = ann.b();
                        }
                        amt amtVar = new amt();
                        amd amdVar2 = new amd(classLoader);
                        if (i >= 8) {
                            new anx(b, amtVar);
                        }
                        if (i >= 6) {
                            ogo.e(b, "embeddingExtension");
                            new ReentrantLock();
                            new ArrayMap();
                            new aly().a(6);
                        }
                        anmVar = new anm(b, amtVar, amdVar2, applicationContext);
                    }
                    ans.a = new ans(applicationContext, anmVar);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        ans ansVar2 = ans.a;
        ogo.b(ansVar2);
        return new bdx((anb) oftVar.a(ansVar2));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [wh, java.lang.Object] */
    public final void A(int i, int i2, int i3, boolean z) {
        this.a.a(i, i2, i3, z);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [wh, java.lang.Object] */
    public final void B(int i, int i2, int i3, int i4) {
        this.a.b(i, i2, i3, i4);
    }

    public final Object C(Object obj) {
        ogo.e(obj, "key");
        return ((LinkedHashMap) this.a).remove(obj);
    }

    public final boolean D() {
        return ((LinkedHashMap) this.a).isEmpty();
    }

    public final Bundle E() {
        Bundle bundle = new Bundle();
        Object obj = this.a;
        if (obj != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", ((Integer) obj).intValue());
        }
        return bundle;
    }

    public final bd F() {
        return ((am) this.a).e;
    }

    public final void G() {
        ((am) this.a).e.noteStateNotSaved();
    }

    public final void H() {
        ((am) this.a).e.ag(true);
    }

    public final void J(final pac pacVar) {
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
        View view = (View) ((WeakReference) this.a).get();
        if (view != null) {
            if (pacVar != null) {
                animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: wx
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) ((ec) pac.this.a).c.getParent()).invalidate();
                    }
                };
            } else {
                animatorUpdateListener = null;
            }
            view.animate().setUpdateListener(animatorUpdateListener);
        }
    }

    public final File a() {
        File file = new File(((Context) ((pac) this.a).a).getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final File b(String str, InputStream inputStream, bdw bdwVar) {
        File file = new File(a(), c(str, bdwVar, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return file;
                }
            }
        } finally {
            inputStream.close();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    public final void d(bbb bbbVar) {
        this.a.add(bbbVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    public final void e(Path path) {
        int size = this.a.size();
        while (true) {
            size--;
            if (size >= 0) {
                bbb bbbVar = (bbb) this.a.get(size);
                ThreadLocal threadLocal = bfx.a;
                if (bbbVar != null && !bbbVar.a) {
                    bfx.d(path, ((bbl) bbbVar.b).k() / 100.0f, ((bbl) bbbVar.c).k() / 100.0f, ((bbl) bbbVar.d).k() / 360.0f);
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.lang.Iterable] */
    public final ooa f(awp awpVar) {
        ogo.e(awpVar, "spec");
        ArrayList<aus> arrayList = new ArrayList();
        for (Object obj : this.a) {
            if (((aus) obj).b(awpVar)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
        for (aus ausVar : arrayList) {
            arrayList2.add(ausVar.a(awpVar.j));
        }
        return ooi.a(new aui((ooa[]) obr.as(arrayList2).toArray(new ooa[0])));
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.lang.Iterable] */
    public final boolean g(awp awpVar) {
        ogo.e(awpVar, "workSpec");
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            if (((aus) obj).c(awpVar)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            apt.b();
            long j = aul.a;
            String str = awpVar.a;
            obr.aE(arrayList, null, null, null, 0, null, auf.a, 31);
        }
        return arrayList.isEmpty();
    }

    public final void h(Runnable runnable) {
        ((Handler) this.a).removeCallbacks(runnable);
    }

    public final void i(long j, Runnable runnable) {
        ((Handler) this.a).postDelayed(runnable, j);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [anb, java.lang.Object] */
    public final boolean j(Activity activity) {
        ogo.e(activity, "activity");
        return this.a.a(activity);
    }

    public final Class k() {
        Class<?> loadClass = ((ClassLoader) this.a).loadClass("androidx.window.extensions.WindowExtensions");
        ogo.d(loadClass, "loadClass(...)");
        return loadClass;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [ajm, java.lang.Object] */
    public final aih l(String str) {
        String obj = ogy.p(str).toString();
        int length = obj.length();
        ?? r3 = this.a;
        if (length >= 3) {
            String substring = obj.substring(0, 3);
            ogo.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            String upperCase = substring.toUpperCase(Locale.ROOT);
            ogo.d(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            int hashCode = upperCase.hashCode();
            if (hashCode == 79487 ? upperCase.equals("PRA") : !(hashCode == 81978 ? !upperCase.equals("SEL") : !(hashCode == 85954 && upperCase.equals("WIT")))) {
                return new aif(r3, str);
            }
        }
        return new aig(r3, str);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map, java.lang.Object] */
    public final void m(aij aijVar) {
        ogo.e(aijVar, "migration");
        int i = aijVar.a;
        int i2 = aijVar.b;
        Integer valueOf = Integer.valueOf(i);
        ?? r3 = this.a;
        Object obj = r3.get(valueOf);
        if (obj == null) {
            obj = new TreeMap();
            r3.put(valueOf, obj);
        }
        TreeMap treeMap = (TreeMap) obj;
        Integer valueOf2 = Integer.valueOf(i2);
        if (treeMap.containsKey(valueOf2)) {
            Log.w("ROOM", "Overriding migration " + treeMap.get(valueOf2) + " with " + aijVar);
        }
        treeMap.put(valueOf2, aijVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(oob oobVar, oei oeiVar) {
        agg aggVar;
        int i;
        if (oeiVar instanceof agg) {
            aggVar = (agg) oeiVar;
            int i2 = aggVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aggVar.b = i2 - Integer.MIN_VALUE;
                Object obj = aggVar.a;
                oeq oeqVar = oeq.a;
                i = aggVar.b;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    Object obj2 = this.a;
                    aggVar.b = 1;
                    if (((ope) obj2).bU(oobVar, aggVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                throw new obw();
            }
        }
        aggVar = new agg(this, oeiVar);
        Object obj3 = aggVar.a;
        oeq oeqVar2 = oeq.a;
        i = aggVar.b;
        if (i == 0) {
        }
        throw new obw();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map, java.lang.Object] */
    public final ace p(String str) {
        ogo.e(str, "key");
        return (ace) this.a.get(str);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map, java.lang.Object] */
    public final Set q() {
        return new HashSet(this.a.keySet());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
    public final void r() {
        for (ace aceVar : this.a.values()) {
            aceVar.f();
        }
        this.a.clear();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List, java.lang.Object] */
    public final void s() {
        for (int O = obr.O(this.a); O >= 0; O--) {
            ((yl) ((ArrayList) this.a).get(O)).a();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.WindowInsetsController, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.WindowInsetsController, java.lang.Object] */
    public final void t(boolean z) {
        Object obj = this.a;
        if (z) {
            chy chyVar = (chy) obj;
            if (chyVar.a != null) {
                chyVar.f(16);
            }
            chyVar.b.setSystemBarsAppearance(16, 16);
            return;
        }
        chy chyVar2 = (chy) obj;
        if (chyVar2.a != null) {
            chyVar2.g(16);
        }
        chyVar2.b.setSystemBarsAppearance(0, 16);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.WindowInsetsController, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.WindowInsetsController, java.lang.Object] */
    public final void u(boolean z) {
        Object obj = this.a;
        if (z) {
            chy chyVar = (chy) obj;
            if (chyVar.a != null) {
                chyVar.f(8192);
            }
            chyVar.b.setSystemBarsAppearance(8, 8);
            return;
        }
        chy chyVar2 = (chy) obj;
        if (chyVar2.a != null) {
            chyVar2.g(8192);
        }
        chyVar2.b.setSystemBarsAppearance(0, 8);
    }

    public final void v() {
        View view = (View) ((WeakReference) this.a).get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void w(float f) {
        View view = (View) ((WeakReference) this.a).get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void x(long j) {
        View view = (View) ((WeakReference) this.a).get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final void y(wz wzVar) {
        View view = (View) ((WeakReference) this.a).get();
        if (view != null) {
            if (wzVar != null) {
                view.animate().setListener(new wy(wzVar));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void z(float f) {
        View view = (View) ((WeakReference) this.a).get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }

    public bdx(anb anbVar) {
        ogo.e(anbVar, "backend");
        this.a = anbVar;
    }

    public bdx(WindowInsetsAnimation windowInsetsAnimation) {
        this((char[]) null, (byte[]) null);
        this.a = windowInsetsAnimation;
    }

    public bdx(TextView textView) {
        this.a = new zt(textView);
    }

    public bdx(WorkDatabase workDatabase, byte[] bArr) {
        ogo.e(workDatabase, "workDatabase");
        this.a = workDatabase;
    }

    public bdx(awe aweVar) {
        ogo.e(aweVar, "id");
        this.a = aweVar;
    }

    public bdx(Object obj) {
        this.a = obj;
    }

    public bdx(Object obj, byte[] bArr) {
        this.a = obj;
    }

    public bdx(char[] cArr, byte[] bArr) {
    }

    public bdx(char[] cArr, byte[] bArr, byte[] bArr2) {
        this.a = new kr((char[]) null);
    }

    public bdx() {
        this.a = new ArrayList();
    }

    public bdx(int i, byte[] bArr) {
        this.a = new LinkedHashMap(i, 0.75f, true);
    }

    public bdx(View view, byte[] bArr) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new wf(view);
        } else {
            this.a = new wg();
        }
    }

    public bdx(Window window) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new chy(window);
        } else {
            this.a = new chy(window);
        }
    }

    public bdx(osh oshVar) {
        avg avgVar = (avg) oshVar.c;
        Object obj = oshVar.d;
        long j = aul.a;
        ogo.e(obj, "context");
        Object systemService = ((Context) obj).getSystemService("connectivity");
        ogo.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.a = obr.aT(new aus[]{new auq((avg) oshVar.a), new aur((ava) oshVar.e), new aux((avg) oshVar.b), new aut(avgVar), new auw(avgVar), new auv((avg) oshVar.c), new auu((avg) oshVar.c), new auc((ConnectivityManager) systemService, aul.a)});
    }

    public bdx(byte[] bArr) {
        this.a = Handler.createAsync(Looper.getMainLooper());
    }

    public bdx(char[] cArr) {
        this.a = new LinkedHashMap();
    }

    public bdx(int i) {
        this.a = opf.a(new int[i]);
    }

    public bdx(View view) {
        this.a = new WeakReference(view);
    }

    public bdx(byte[] bArr, byte[] bArr2) {
        this.a = new LinkedHashMap();
    }

    public bdx(byte[] bArr, char[] cArr) {
        this.a = new ArrayList();
    }
}
