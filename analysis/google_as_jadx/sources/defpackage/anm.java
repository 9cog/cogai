package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.reflection.Consumer2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: anm  reason: default package */
/* loaded from: classes.dex */
public final class anm {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;

    public anm(bci bciVar, bci bciVar2, bcj bcjVar, bcj bcjVar2) {
        this.b = bciVar;
        this.d = bciVar2;
        this.a = bcjVar;
        this.c = bcjVar2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, androidx.window.extensions.embedding.ActivityEmbeddingComponent] */
    public final void a(final anp anpVar) {
        this.a.setSplitInfoCallback(new Consumer2() { // from class: anj
            @Override // androidx.window.reflection.Consumer2, androidx.window.extensions.core.util.function.Consumer
            public final void accept(Object obj) {
                List list = (List) obj;
                ogo.e(list, "splitInfoList");
                ((amt) this.b).a(list);
                anp.this.b();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, androidx.window.extensions.WindowExtensions] */
    public final ActivityEmbeddingComponent b() {
        ActivityEmbeddingComponent activityEmbeddingComponent;
        bdx bdxVar = (bdx) this.c;
        if (!xf.h(new alx(bdxVar, 1))) {
            return null;
        }
        boolean z = false;
        if (!xf.g("WindowExtensionsProvider#getWindowExtensions is not valid", new alx(bdxVar, 0)) || !xf.g("WindowExtensions#getActivityEmbeddingComponent is not valid", new aob(this, 1))) {
            return null;
        }
        int i = new aly().a;
        if (i == 1) {
            z = d();
        } else if (i == 2) {
            z = e();
        } else if (i >= 3 && i < 5) {
            z = f();
        } else if (i == 5) {
            z = g();
        } else if (i == 6) {
            z = h();
        } else if (i == 7) {
            z = i();
        } else if (i >= 8) {
            z = i();
        }
        if (z) {
            try {
                activityEmbeddingComponent = this.b.getActivityEmbeddingComponent();
                return activityEmbeddingComponent;
            } catch (UnsupportedOperationException unused) {
                return null;
            }
        }
        return null;
    }

    public final Class c() {
        Class<?> loadClass = ((ClassLoader) this.a).loadClass("androidx.window.extensions.embedding.ActivityEmbeddingComponent");
        ogo.d(loadClass, "loadClass(...)");
        return loadClass;
    }

    public final boolean d() {
        if (xf.g("ActivityEmbeddingComponent#setEmbeddingRules is not valid", new aob(this, 9)) && xf.g("ActivityEmbeddingComponent#isActivityEmbedded is not valid", new aob(this, 5)) && xf.g("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new aob(this, 10)) && xf.g("SplitRule#getSplitRatio is not valid", aoa.l) && xf.g("SplitRule#getLayoutDirection is not valid", aoa.i) && xf.g("Class ActivityRule is not valid", anz.d) && xf.g("Class ActivityRule.Builder is not valid", anz.a) && xf.g("Class SplitInfo is not valid", anz.q) && xf.g("Class SplitPairRule is not valid", anz.t) && xf.g("Class SplitPairRule.Builder is not valid", anz.r) && xf.g("Class SplitPlaceholderRule is not valid", aoa.a) && xf.g("Class SplitPlaceholderRule.Builder is not valid", anz.u)) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (d() && xf.g("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new aob(this, 11)) && xf.g("ActivityEmbeddingComponent#clearSplitInfoCallback is not valid", new aob(this, 2)) && xf.g("ActivityEmbeddingComponent#setSplitAttributesCalculator is not valid", new aob(this, 12)) && xf.g("SplitInfo#getSplitAttributes is not valid", aoa.j) && xf.g("SplitPlaceholderRule#getFinishPrimaryWithPlaceholder is not valid", aoa.h) && xf.g("SplitRule#getDefaultSplitAttributes is not valid", aoa.f) && xf.g("Class ActivityRule.Builder is not valid", anz.c) && xf.g("Class EmbeddingRule is not valid", anz.m) && xf.g("Class SplitAttributes is not valid", anz.o) && xf.g("Class SplitAttributesCalculatorParams is not valid", anz.n) && xf.g("Class SplitAttributes.SplitType is not valid", aoa.c) && xf.g("Class SplitPairRule.Builder is not valid", anz.s) && xf.g("Class SplitPlaceholderRule.Builder is not valid", aoa.b)) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (e() && xf.g("#invalidateTopVisibleSplitAttributes is not valid", new aob(this, 4)) && xf.g("#updateSplitAttributes is not valid", new aob(this, 14)) && xf.g("SplitInfo#getToken is not valid", aoa.q)) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        if (f() && xf.g("ActivityStack#getActivityToken is not valid", anz.b) && xf.g("registerActivityStackCallback is not valid", new aob(this, 7)) && xf.g("unregisterActivityStackCallback is not valid", new aob(this, 13)) && xf.g("#pin(unPin)TopActivityStack is not valid", new aob(this, 6)) && xf.g("updateSplitAttributes is not valid", new aob(this, 15)) && xf.g("SplitInfo#getSplitInfoToken is not valid", aoa.k) && xf.g("Class AnimationBackground is not valid", anz.f) && xf.g("Class ActivityStack.Token is not valid", anz.e) && xf.g("Class WindowAttributes is not valid", aoa.d) && xf.g("SplitInfo.Token is not valid", anz.p) && xf.g("Class EmbeddingConfiguration.Builder is not valid", anz.l)) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        if (!g() || !xf.g("ActivityEmbeddingComponent#getEmbeddedActivityWindowInfo is not valid", new aob(this, 3)) || !xf.g("ActivityEmbeddingComponent#setEmbeddedActivityWindowInfoCallback is not valid", new aob(this, 8)) || !xf.g("ActivityEmbeddingComponent#clearEmbeddedActivityWindowInfoCallback is not valid", new aob(this, 0)) || !xf.g("SplitAttributes#getDividerAttributes is not valid", aoa.g) || !xf.g("SplitAttributes#setDividerAttributes is not valid", aoa.o) || !xf.g("Class EmbeddedActivityWindowInfo is not valid", anz.k) || !xf.g("Class DividerAttributes is not valid", anz.j) || !xf.g("Class DividerAttributes.Builder is not valid", anz.i)) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        if (h() && xf.g("SplitAttributes#getAnimationParams is not valid", aoa.e) && xf.g("SplitAttributes#setAnimationParams is not valid", aoa.n) && xf.g("DividerAttributes#isDraggingToFullscreenAllowed is not valid", aoa.m) && xf.g("DividerAttributes.Builder#setDraggingToFullscreenAllowed is not valid", aoa.p) && xf.g("Class AnimationParams is not valid", anz.h) && xf.g("Class AnimationParams.Builder is not valid", anz.g)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [acg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Map, java.lang.Object] */
    public final ace j(ohn ohnVar, String str) {
        ace p;
        synchronized (this.a) {
            p = ((bdx) this.c).p(str);
            if (ohnVar.d(p)) {
                Object obj = this.b;
                if (obj instanceof aci) {
                    ogo.b(p);
                    ((aci) obj).e(p);
                }
                ogo.c(p, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            } else {
                acp acpVar = new acp((aco) this.d);
                acpVar.b(acj.a, str);
                p = wp.c(this.b, ohnVar, acpVar);
                Object obj2 = this.c;
                ogo.e(p, "viewModel");
                ace aceVar = (ace) ((bdx) obj2).a.put(str, p);
                if (aceVar != null) {
                    aceVar.f();
                }
            }
        }
        return p;
    }

    public final ArrayList k(Object obj) {
        return (ArrayList) ((qa) this.b).get(obj);
    }

    public final void l(Object obj) {
        if (!((qa) this.b).containsKey(obj)) {
            ((qa) this.b).put(obj, null);
        }
    }

    public final void m(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (!hashSet.contains(obj)) {
            hashSet.add(obj);
            ArrayList arrayList2 = (ArrayList) ((qa) this.b).get(obj);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    m(arrayList2.get(i), arrayList, hashSet);
                }
            }
            hashSet.remove(obj);
            arrayList.add(obj);
            return;
        }
        throw new RuntimeException("This graph contains cyclic dependencies");
    }

    public final /* synthetic */ void n(Runnable runnable) {
        ((axz) this.d).execute(runnable);
    }

    public anm(bdx bdxVar, acg acgVar, aco acoVar) {
        ogo.e(bdxVar, "store");
        ogo.e(acgVar, "factory");
        ogo.e(acoVar, "defaultExtras");
        this.c = bdxVar;
        this.b = acgVar;
        this.d = acoVar;
        this.a = new wq();
    }

    public anm(ClassLoader classLoader, amd amdVar, WindowExtensions windowExtensions) {
        ogo.e(windowExtensions, "windowExtensions");
        this.a = classLoader;
        this.d = amdVar;
        this.b = windowExtensions;
        this.c = new bdx(classLoader, (byte[]) null);
    }

    public anm() {
        this.c = new vr(10);
        this.b = new qa();
        this.d = new ArrayList();
        this.a = new HashSet();
    }

    public anm(ActivityEmbeddingComponent activityEmbeddingComponent, amt amtVar, amd amdVar, Context context) {
        ogo.e(activityEmbeddingComponent, "embeddingExtension");
        ogo.e(context, "applicationContext");
        this.a = activityEmbeddingComponent;
        this.b = amtVar;
        this.d = amdVar;
        this.c = new aly();
    }

    public anm(Executor executor) {
        this.b = new Handler(Looper.getMainLooper());
        this.a = new ayl(this);
        axz axzVar = new axz(executor);
        this.d = axzVar;
        this.c = okl.p(axzVar);
    }
}
