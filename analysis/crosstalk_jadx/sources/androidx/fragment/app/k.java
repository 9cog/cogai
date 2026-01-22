package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.app.x1;
import androidx.core.os.e;
import androidx.core.view.v2;
import androidx.fragment.app.k;
import androidx.fragment.app.t;
import androidx.fragment.app.w0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class k extends w0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a extends b {

        /* renamed from: c  reason: collision with root package name */
        private final boolean f4364c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f4365d;

        /* renamed from: e  reason: collision with root package name */
        private t.a f4366e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(w0.c operation, androidx.core.os.e signal, boolean z9) {
            super(operation, signal);
            kotlin.jvm.internal.k.e(operation, "operation");
            kotlin.jvm.internal.k.e(signal, "signal");
            this.f4364c = z9;
        }

        public final t.a e(Context context) {
            kotlin.jvm.internal.k.e(context, "context");
            if (this.f4365d) {
                return this.f4366e;
            }
            t.a b10 = t.b(context, b().h(), b().g() == w0.c.b.VISIBLE, this.f4364c);
            this.f4366e = b10;
            this.f4365d = true;
            return b10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final w0.c f4367a;

        /* renamed from: b  reason: collision with root package name */
        private final androidx.core.os.e f4368b;

        public b(w0.c operation, androidx.core.os.e signal) {
            kotlin.jvm.internal.k.e(operation, "operation");
            kotlin.jvm.internal.k.e(signal, "signal");
            this.f4367a = operation;
            this.f4368b = signal;
        }

        public final void a() {
            this.f4367a.f(this.f4368b);
        }

        public final w0.c b() {
            return this.f4367a;
        }

        public final androidx.core.os.e c() {
            return this.f4368b;
        }

        public final boolean d() {
            w0.c.b bVar;
            w0.c.b.a aVar = w0.c.b.Companion;
            View view = this.f4367a.h().M;
            kotlin.jvm.internal.k.d(view, "operation.fragment.mView");
            w0.c.b a10 = aVar.a(view);
            w0.c.b g10 = this.f4367a.g();
            return a10 == g10 || !(a10 == (bVar = w0.c.b.VISIBLE) || g10 == bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c extends b {

        /* renamed from: c  reason: collision with root package name */
        private final Object f4369c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f4370d;

        /* renamed from: e  reason: collision with root package name */
        private final Object f4371e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(w0.c operation, androidx.core.os.e signal, boolean z9, boolean z10) {
            super(operation, signal);
            Object k02;
            boolean z11;
            Object obj;
            kotlin.jvm.internal.k.e(operation, "operation");
            kotlin.jvm.internal.k.e(signal, "signal");
            w0.c.b g10 = operation.g();
            w0.c.b bVar = w0.c.b.VISIBLE;
            if (g10 == bVar) {
                Fragment h10 = operation.h();
                k02 = z9 ? h10.i0() : h10.S();
            } else {
                Fragment h11 = operation.h();
                k02 = z9 ? h11.k0() : h11.V();
            }
            this.f4369c = k02;
            if (operation.g() == bVar) {
                Fragment h12 = operation.h();
                z11 = z9 ? h12.N() : h12.M();
            } else {
                z11 = true;
            }
            this.f4370d = z11;
            if (z10) {
                Fragment h13 = operation.h();
                obj = z9 ? h13.m0() : h13.l0();
            } else {
                obj = null;
            }
            this.f4371e = obj;
        }

        private final r0 f(Object obj) {
            if (obj == null) {
                return null;
            }
            r0 r0Var = p0.f4465b;
            if (r0Var == null || !r0Var.e(obj)) {
                r0 r0Var2 = p0.f4466c;
                if (r0Var2 == null || !r0Var2.e(obj)) {
                    throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().h() + " is not a valid framework Transition or AndroidX Transition");
                }
                return r0Var2;
            }
            return r0Var;
        }

        public final r0 e() {
            r0 f10 = f(this.f4369c);
            r0 f11 = f(this.f4371e);
            if (f10 == null || f11 == null || f10 == f11) {
                return f10 == null ? f11 : f10;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().h() + " returned Transition " + this.f4369c + " which uses a different Transition  type than its shared element transition " + this.f4371e).toString());
        }

        public final Object g() {
            return this.f4371e;
        }

        public final Object h() {
            return this.f4369c;
        }

        public final boolean i() {
            return this.f4371e != null;
        }

        public final boolean j() {
            return this.f4370d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class d extends kotlin.jvm.internal.l implements y7.l<Map.Entry<String, View>, Boolean> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Collection<String> f4372e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Collection<String> collection) {
            super(1);
            this.f4372e = collection;
        }

        @Override // y7.l
        /* renamed from: a */
        public final Boolean invoke(Map.Entry<String, View> entry) {
            boolean n10;
            kotlin.jvm.internal.k.e(entry, "entry");
            n10 = p7.v.n(this.f4372e, androidx.core.view.v0.L(entry.getValue()));
            return Boolean.valueOf(n10);
        }
    }

    /* loaded from: classes.dex */
    public static final class e extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f4374b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f4375c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ w0.c f4376d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ a f4377e;

        e(View view, boolean z9, w0.c cVar, a aVar) {
            this.f4374b = view;
            this.f4375c = z9;
            this.f4376d = cVar;
            this.f4377e = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator anim) {
            kotlin.jvm.internal.k.e(anim, "anim");
            k.this.q().endViewTransition(this.f4374b);
            if (this.f4375c) {
                w0.c.b g10 = this.f4376d.g();
                View viewToAnimate = this.f4374b;
                kotlin.jvm.internal.k.d(viewToAnimate, "viewToAnimate");
                g10.i(viewToAnimate);
            }
            this.f4377e.a();
            if (f0.J0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f4376d + " has ended.");
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class f implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w0.c f4378a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f4379b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f4380c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ a f4381d;

        f(w0.c cVar, k kVar, View view, a aVar) {
            this.f4378a = cVar;
            this.f4379b = kVar;
            this.f4380c = view;
            this.f4381d = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(k this$0, View view, a animationInfo) {
            kotlin.jvm.internal.k.e(this$0, "this$0");
            kotlin.jvm.internal.k.e(animationInfo, "$animationInfo");
            this$0.q().endViewTransition(view);
            animationInfo.a();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            kotlin.jvm.internal.k.e(animation, "animation");
            ViewGroup q10 = this.f4379b.q();
            final k kVar = this.f4379b;
            final View view = this.f4380c;
            final a aVar = this.f4381d;
            q10.post(new Runnable() { // from class: androidx.fragment.app.l
                @Override // java.lang.Runnable
                public final void run() {
                    k.f.b(k.this, view, aVar);
                }
            });
            if (f0.J0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f4378a + " has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            kotlin.jvm.internal.k.e(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            kotlin.jvm.internal.k.e(animation, "animation");
            if (f0.J0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f4378a + " has reached onAnimationStart.");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ViewGroup container) {
        super(container);
        kotlin.jvm.internal.k.e(container, "container");
    }

    private final void D(w0.c cVar) {
        View view = cVar.h().M;
        w0.c.b g10 = cVar.g();
        kotlin.jvm.internal.k.d(view, "view");
        g10.i(view);
    }

    private final void E(ArrayList<View> arrayList, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!v2.a(viewGroup)) {
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View child = viewGroup.getChildAt(i10);
                    if (child.getVisibility() == 0) {
                        kotlin.jvm.internal.k.d(child, "child");
                        E(arrayList, child);
                    }
                }
                return;
            } else if (arrayList.contains(view)) {
                return;
            }
        } else if (arrayList.contains(view)) {
            return;
        }
        arrayList.add(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(List awaitingContainerChanges, w0.c operation, k this$0) {
        kotlin.jvm.internal.k.e(awaitingContainerChanges, "$awaitingContainerChanges");
        kotlin.jvm.internal.k.e(operation, "$operation");
        kotlin.jvm.internal.k.e(this$0, "this$0");
        if (awaitingContainerChanges.contains(operation)) {
            awaitingContainerChanges.remove(operation);
            this$0.D(operation);
        }
    }

    private final void G(Map<String, View> map, View view) {
        String L = androidx.core.view.v0.L(view);
        if (L != null) {
            map.put(L, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = viewGroup.getChildAt(i10);
                if (child.getVisibility() == 0) {
                    kotlin.jvm.internal.k.d(child, "child");
                    G(map, child);
                }
            }
        }
    }

    private final void H(l0.a<String, View> aVar, Collection<String> collection) {
        Set<Map.Entry<String, View>> entries = aVar.entrySet();
        kotlin.jvm.internal.k.d(entries, "entries");
        p7.s.m(entries, new d(collection));
    }

    private final void I(List<a> list, List<w0.c> list2, boolean z9, Map<w0.c, Boolean> map) {
        StringBuilder sb;
        String str;
        Context context = q().getContext();
        ArrayList<a> arrayList = new ArrayList();
        boolean z10 = false;
        for (a aVar : list) {
            if (!aVar.d()) {
                kotlin.jvm.internal.k.d(context, "context");
                t.a e10 = aVar.e(context);
                if (e10 != null) {
                    final Animator animator = e10.f4499b;
                    if (animator == null) {
                        arrayList.add(aVar);
                    } else {
                        final w0.c b10 = aVar.b();
                        Fragment h10 = b10.h();
                        if (kotlin.jvm.internal.k.a(map.get(b10), Boolean.TRUE)) {
                            if (f0.J0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + h10 + " as this Fragment was involved in a Transition.");
                            }
                            aVar.a();
                        } else {
                            boolean z11 = b10.g() == w0.c.b.GONE;
                            if (z11) {
                                list2.remove(b10);
                            }
                            View view = h10.M;
                            q().startViewTransition(view);
                            animator.addListener(new e(view, z11, b10, aVar));
                            animator.setTarget(view);
                            animator.start();
                            if (f0.J0(2)) {
                                Log.v("FragmentManager", "Animator from operation " + b10 + " has started.");
                            }
                            aVar.c().c(new e.a() { // from class: androidx.fragment.app.i
                                @Override // androidx.core.os.e.a
                                public final void onCancel() {
                                    k.J(animator, b10);
                                }
                            });
                            z10 = true;
                        }
                    }
                }
            }
            aVar.a();
        }
        for (final a aVar2 : arrayList) {
            final w0.c b11 = aVar2.b();
            Fragment h11 = b11.h();
            if (z9) {
                if (f0.J0(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(h11);
                    str = " as Animations cannot run alongside Transitions.";
                    sb.append(str);
                    Log.v("FragmentManager", sb.toString());
                }
                aVar2.a();
            } else if (z10) {
                if (f0.J0(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(h11);
                    str = " as Animations cannot run alongside Animators.";
                    sb.append(str);
                    Log.v("FragmentManager", sb.toString());
                }
                aVar2.a();
            } else {
                final View view2 = h11.M;
                kotlin.jvm.internal.k.d(context, "context");
                t.a e11 = aVar2.e(context);
                if (e11 == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                Animation animation = e11.f4498a;
                if (animation == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                if (b11.g() != w0.c.b.REMOVED) {
                    view2.startAnimation(animation);
                    aVar2.a();
                } else {
                    q().startViewTransition(view2);
                    t.b bVar = new t.b(animation, q(), view2);
                    bVar.setAnimationListener(new f(b11, this, view2, aVar2));
                    view2.startAnimation(bVar);
                    if (f0.J0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + b11 + " has started.");
                    }
                }
                aVar2.c().c(new e.a() { // from class: androidx.fragment.app.j
                    @Override // androidx.core.os.e.a
                    public final void onCancel() {
                        k.K(view2, this, aVar2, b11);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(Animator animator, w0.c operation) {
        kotlin.jvm.internal.k.e(operation, "$operation");
        animator.end();
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Animator from operation " + operation + " has been canceled.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(View view, k this$0, a animationInfo, w0.c operation) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        kotlin.jvm.internal.k.e(animationInfo, "$animationInfo");
        kotlin.jvm.internal.k.e(operation, "$operation");
        view.clearAnimation();
        this$0.q().endViewTransition(view);
        animationInfo.a();
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Animation from operation " + operation + " has been cancelled.");
        }
    }

    private final Map<w0.c, Boolean> L(List<c> list, List<w0.c> list2, final boolean z9, final w0.c cVar, final w0.c cVar2) {
        View view;
        View view2;
        w0.c b10;
        View view3;
        Object obj;
        Object obj2;
        View view4;
        Object obj3;
        LinkedHashMap linkedHashMap;
        Object obj4;
        w0.c cVar3;
        final ArrayList<View> arrayList;
        Rect rect;
        View view5;
        Rect rect2;
        x1 T;
        x1 W;
        Object obj5;
        Object obj6;
        View view6;
        final Rect rect3;
        View view7;
        final View view8;
        k kVar = this;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj7 : list) {
            if (!((c) obj7).d()) {
                arrayList2.add(obj7);
            }
        }
        ArrayList<c> arrayList3 = new ArrayList();
        for (Object obj8 : arrayList2) {
            if (((c) obj8).e() != null) {
                arrayList3.add(obj8);
            }
        }
        final r0 r0Var = null;
        for (c cVar4 : arrayList3) {
            r0 e10 = cVar4.e();
            if (!(r0Var == null || e10 == r0Var)) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + cVar4.b().h() + " returned Transition " + cVar4.h() + " which uses a different Transition type than other Fragments.").toString());
            }
            r0Var = e10;
        }
        if (r0Var == null) {
            for (c cVar5 : list) {
                linkedHashMap2.put(cVar5.b(), Boolean.FALSE);
                cVar5.a();
            }
            return linkedHashMap2;
        }
        View view9 = new View(q().getContext());
        Rect rect4 = new Rect();
        ArrayList<View> arrayList4 = new ArrayList<>();
        ArrayList<View> arrayList5 = new ArrayList<>();
        l0.a aVar = new l0.a();
        View view10 = null;
        Object obj9 = null;
        boolean z10 = false;
        for (c cVar6 : list) {
            if (!cVar6.i() || cVar == null || cVar2 == null) {
                rect2 = rect4;
                view9 = view9;
                arrayList5 = arrayList5;
                arrayList4 = arrayList4;
                linkedHashMap2 = linkedHashMap2;
                view10 = view10;
                aVar = aVar;
            } else {
                Object u9 = r0Var.u(r0Var.f(cVar6.g()));
                ArrayList<String> n02 = cVar2.h().n0();
                kotlin.jvm.internal.k.d(n02, "lastIn.fragment.sharedElementSourceNames");
                ArrayList<String> n03 = cVar.h().n0();
                View view11 = view10;
                kotlin.jvm.internal.k.d(n03, "firstOut.fragment.sharedElementSourceNames");
                ArrayList<String> o02 = cVar.h().o0();
                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                kotlin.jvm.internal.k.d(o02, "firstOut.fragment.sharedElementTargetNames");
                int size = o02.size();
                View view12 = view9;
                Rect rect5 = rect4;
                int i10 = 0;
                while (i10 < size) {
                    int i11 = size;
                    int indexOf = n02.indexOf(o02.get(i10));
                    if (indexOf != -1) {
                        n02.set(indexOf, n03.get(i10));
                    }
                    i10++;
                    size = i11;
                }
                ArrayList<String> o03 = cVar2.h().o0();
                kotlin.jvm.internal.k.d(o03, "lastIn.fragment.sharedElementTargetNames");
                Fragment h10 = cVar.h();
                if (z9) {
                    T = h10.T();
                    W = cVar2.h().W();
                } else {
                    T = h10.W();
                    W = cVar2.h().T();
                }
                o7.j a10 = o7.o.a(T, W);
                x1 x1Var = (x1) a10.a();
                x1 x1Var2 = (x1) a10.b();
                int size2 = n02.size();
                int i12 = 0;
                while (i12 < size2) {
                    aVar.put(n02.get(i12), o03.get(i12));
                    i12++;
                    size2 = size2;
                    r0Var = r0Var;
                }
                r0 r0Var2 = r0Var;
                if (f0.J0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    for (Iterator<String> it = o03.iterator(); it.hasNext(); it = it) {
                        Log.v("FragmentManager", "Name: " + it.next());
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator<String> it2 = n02.iterator(); it2.hasNext(); it2 = it2) {
                        Log.v("FragmentManager", "Name: " + it2.next());
                    }
                }
                l0.a aVar2 = new l0.a();
                View view13 = cVar.h().M;
                kotlin.jvm.internal.k.d(view13, "firstOut.fragment.mView");
                kVar.G(aVar2, view13);
                aVar2.o(n02);
                if (x1Var != null) {
                    if (f0.J0(2)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + cVar);
                    }
                    x1Var.d(n02, aVar2);
                    int size3 = n02.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i13 = size3 - 1;
                            String str = n02.get(size3);
                            View view14 = (View) aVar2.get(str);
                            if (view14 == null) {
                                aVar.remove(str);
                                obj5 = u9;
                            } else {
                                obj5 = u9;
                                if (!kotlin.jvm.internal.k.a(str, androidx.core.view.v0.L(view14))) {
                                    aVar.put(androidx.core.view.v0.L(view14), (String) aVar.remove(str));
                                }
                            }
                            if (i13 < 0) {
                                break;
                            }
                            size3 = i13;
                            u9 = obj5;
                        }
                    } else {
                        obj5 = u9;
                    }
                } else {
                    obj5 = u9;
                    aVar.o(aVar2.keySet());
                }
                final l0.a aVar3 = new l0.a();
                View view15 = cVar2.h().M;
                kotlin.jvm.internal.k.d(view15, "lastIn.fragment.mView");
                kVar.G(aVar3, view15);
                aVar3.o(o03);
                aVar3.o(aVar.values());
                if (x1Var2 != null) {
                    if (f0.J0(2)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + cVar2);
                    }
                    x1Var2.d(o03, aVar3);
                    int size4 = o03.size() - 1;
                    if (size4 >= 0) {
                        while (true) {
                            int i14 = size4 - 1;
                            String name = o03.get(size4);
                            View view16 = (View) aVar3.get(name);
                            if (view16 == null) {
                                kotlin.jvm.internal.k.d(name, "name");
                                String b11 = p0.b(aVar, name);
                                if (b11 != null) {
                                    aVar.remove(b11);
                                }
                            } else if (!kotlin.jvm.internal.k.a(name, androidx.core.view.v0.L(view16))) {
                                kotlin.jvm.internal.k.d(name, "name");
                                String b12 = p0.b(aVar, name);
                                if (b12 != null) {
                                    aVar.put(b12, androidx.core.view.v0.L(view16));
                                }
                            }
                            if (i14 < 0) {
                                break;
                            }
                            size4 = i14;
                        }
                    }
                } else {
                    p0.d(aVar, aVar3);
                }
                Set keySet = aVar.keySet();
                kotlin.jvm.internal.k.d(keySet, "sharedElementNameMapping.keys");
                kVar.H(aVar2, keySet);
                Collection values = aVar.values();
                kotlin.jvm.internal.k.d(values, "sharedElementNameMapping.values");
                kVar.H(aVar3, values);
                if (aVar.isEmpty()) {
                    arrayList4.clear();
                    arrayList5.clear();
                    view10 = view11;
                    rect4 = rect5;
                    linkedHashMap2 = linkedHashMap3;
                    view9 = view12;
                    r0Var = r0Var2;
                    obj9 = null;
                } else {
                    p0.a(cVar2.h(), cVar.h(), z9, aVar2, true);
                    androidx.core.view.o0.a(q(), new Runnable() { // from class: androidx.fragment.app.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            k.P(w0.c.this, cVar, z9, aVar3);
                        }
                    });
                    arrayList4.addAll(aVar2.values());
                    if (!n02.isEmpty()) {
                        view6 = (View) aVar2.get(n02.get(0));
                        obj6 = obj5;
                        r0Var = r0Var2;
                        r0Var.p(obj6, view6);
                    } else {
                        obj6 = obj5;
                        r0Var = r0Var2;
                        view6 = view11;
                    }
                    arrayList5.addAll(aVar3.values());
                    if (!(!o03.isEmpty()) || (view8 = (View) aVar3.get(o03.get(0))) == null) {
                        rect3 = rect5;
                        view7 = view12;
                    } else {
                        rect3 = rect5;
                        androidx.core.view.o0.a(q(), new Runnable() { // from class: androidx.fragment.app.f
                            @Override // java.lang.Runnable
                            public final void run() {
                                k.M(r0.this, view8, rect3);
                            }
                        });
                        view7 = view12;
                        z10 = true;
                    }
                    r0Var.s(obj6, view7, arrayList4);
                    obj9 = obj6;
                    ArrayList<View> arrayList6 = arrayList5;
                    rect2 = rect3;
                    r0Var.n(obj9, null, null, null, null, obj6, arrayList6);
                    Boolean bool = Boolean.TRUE;
                    linkedHashMap3.put(cVar, bool);
                    linkedHashMap3.put(cVar2, bool);
                    view10 = view6;
                    arrayList5 = arrayList6;
                    arrayList4 = arrayList4;
                    aVar = aVar;
                    view9 = view7;
                    linkedHashMap2 = linkedHashMap3;
                }
            }
            rect4 = rect2;
        }
        View view17 = view10;
        l0.a aVar4 = aVar;
        ArrayList<View> arrayList7 = arrayList5;
        ArrayList<View> arrayList8 = arrayList4;
        Rect rect6 = rect4;
        LinkedHashMap linkedHashMap4 = linkedHashMap2;
        View view18 = view9;
        ArrayList arrayList9 = new ArrayList();
        Iterator<c> it3 = list.iterator();
        Object obj10 = null;
        Object obj11 = null;
        while (it3.hasNext()) {
            c next = it3.next();
            if (next.d()) {
                b10 = next.b();
            } else {
                Object f10 = r0Var.f(next.h());
                b10 = next.b();
                boolean z11 = obj9 != null && (b10 == cVar || b10 == cVar2);
                if (f10 != null) {
                    LinkedHashMap linkedHashMap5 = linkedHashMap4;
                    ArrayList<View> arrayList10 = new ArrayList<>();
                    Iterator<c> it4 = it3;
                    View view19 = b10.h().M;
                    Object obj12 = obj9;
                    kotlin.jvm.internal.k.d(view19, "operation.fragment.mView");
                    kVar.E(arrayList10, view19);
                    if (z11) {
                        arrayList10.removeAll(b10 == cVar ? p7.v.J(arrayList8) : p7.v.J(arrayList7));
                    }
                    if (arrayList10.isEmpty()) {
                        r0Var.a(f10, view18);
                        view4 = view18;
                        cVar3 = b10;
                        obj2 = obj10;
                        obj3 = obj11;
                        arrayList = arrayList10;
                        view3 = view17;
                        linkedHashMap = linkedHashMap5;
                        obj = obj12;
                        obj4 = f10;
                    } else {
                        r0Var.b(f10, arrayList10);
                        view3 = view17;
                        obj = obj12;
                        obj2 = obj10;
                        view4 = view18;
                        obj3 = obj11;
                        linkedHashMap = linkedHashMap5;
                        r0Var.n(f10, f10, arrayList10, null, null, null, null);
                        if (b10.g() == w0.c.b.GONE) {
                            cVar3 = b10;
                            list2.remove(cVar3);
                            arrayList = arrayList10;
                            ArrayList<View> arrayList11 = new ArrayList<>(arrayList);
                            arrayList11.remove(cVar3.h().M);
                            obj4 = f10;
                            r0Var.m(obj4, cVar3.h().M, arrayList11);
                            androidx.core.view.o0.a(q(), new Runnable() { // from class: androidx.fragment.app.g
                                @Override // java.lang.Runnable
                                public final void run() {
                                    k.N(arrayList);
                                }
                            });
                        } else {
                            obj4 = f10;
                            cVar3 = b10;
                            arrayList = arrayList10;
                        }
                    }
                    if (cVar3.g() == w0.c.b.VISIBLE) {
                        arrayList9.addAll(arrayList);
                        rect = rect6;
                        if (z10) {
                            r0Var.o(obj4, rect);
                        }
                        view5 = view3;
                    } else {
                        rect = rect6;
                        view5 = view3;
                        r0Var.p(obj4, view5);
                    }
                    linkedHashMap.put(cVar3, Boolean.TRUE);
                    if (next.j()) {
                        obj11 = r0Var.k(obj3, obj4, null);
                    } else {
                        obj2 = r0Var.k(obj2, obj4, null);
                        obj11 = obj3;
                    }
                    linkedHashMap4 = linkedHashMap;
                    rect6 = rect;
                    view17 = view5;
                    obj9 = obj;
                    view18 = view4;
                    it3 = it4;
                    obj10 = obj2;
                    kVar = this;
                } else if (!z11) {
                }
            }
            linkedHashMap4.put(b10, Boolean.FALSE);
            next.a();
        }
        LinkedHashMap linkedHashMap6 = linkedHashMap4;
        Object obj13 = obj9;
        Object j10 = r0Var.j(obj11, obj10, obj13);
        if (j10 == null) {
            return linkedHashMap6;
        }
        ArrayList<c> arrayList12 = new ArrayList();
        for (Object obj14 : list) {
            if (!((c) obj14).d()) {
                arrayList12.add(obj14);
            }
        }
        for (final c cVar7 : arrayList12) {
            Object h11 = cVar7.h();
            final w0.c b13 = cVar7.b();
            boolean z12 = obj13 != null && (b13 == cVar || b13 == cVar2);
            if (h11 != null || z12) {
                if (androidx.core.view.v0.V(q())) {
                    r0Var.q(cVar7.b().h(), j10, cVar7.c(), new Runnable() { // from class: androidx.fragment.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            k.O(k.c.this, b13);
                        }
                    });
                } else {
                    if (f0.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + q() + " has not been laid out. Completing operation " + b13);
                    }
                    cVar7.a();
                }
            }
        }
        if (androidx.core.view.v0.V(q())) {
            p0.e(arrayList9, 4);
            ArrayList<String> l10 = r0Var.l(arrayList7);
            if (f0.J0(2)) {
                Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
                Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
                Iterator<View> it5 = arrayList8.iterator();
                while (it5.hasNext()) {
                    View sharedElementFirstOutViews = it5.next();
                    kotlin.jvm.internal.k.d(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                    Log.v("FragmentManager", "View: " + sharedElementFirstOutViews + " Name: " + androidx.core.view.v0.L(view2));
                }
                Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
                Iterator<View> it6 = arrayList7.iterator();
                while (it6.hasNext()) {
                    View sharedElementLastInViews = it6.next();
                    kotlin.jvm.internal.k.d(sharedElementLastInViews, "sharedElementLastInViews");
                    Log.v("FragmentManager", "View: " + sharedElementLastInViews + " Name: " + androidx.core.view.v0.L(view));
                }
            }
            r0Var.c(q(), j10);
            r0Var.r(q(), arrayList8, arrayList7, l10, aVar4);
            p0.e(arrayList9, 0);
            r0Var.t(obj13, arrayList8, arrayList7);
            return linkedHashMap6;
        }
        return linkedHashMap6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(r0 impl, View view, Rect lastInEpicenterRect) {
        kotlin.jvm.internal.k.e(impl, "$impl");
        kotlin.jvm.internal.k.e(lastInEpicenterRect, "$lastInEpicenterRect");
        impl.h(view, lastInEpicenterRect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(ArrayList transitioningViews) {
        kotlin.jvm.internal.k.e(transitioningViews, "$transitioningViews");
        p0.e(transitioningViews, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(c transitionInfo, w0.c operation) {
        kotlin.jvm.internal.k.e(transitionInfo, "$transitionInfo");
        kotlin.jvm.internal.k.e(operation, "$operation");
        transitionInfo.a();
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(w0.c cVar, w0.c cVar2, boolean z9, l0.a lastInViews) {
        kotlin.jvm.internal.k.e(lastInViews, "$lastInViews");
        p0.a(cVar.h(), cVar2.h(), z9, lastInViews, false);
    }

    private final void Q(List<? extends w0.c> list) {
        Object w9;
        w9 = p7.v.w(list);
        Fragment h10 = ((w0.c) w9).h();
        for (w0.c cVar : list) {
            cVar.h().P.f4233c = h10.P.f4233c;
            cVar.h().P.f4234d = h10.P.f4234d;
            cVar.h().P.f4235e = h10.P.f4235e;
            cVar.h().P.f4236f = h10.P.f4236f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    @Override // androidx.fragment.app.w0
    public void j(List<? extends w0.c> operations, boolean z9) {
        w0.c cVar;
        ?? r22;
        final List<w0.c> H;
        boolean z10;
        boolean z11;
        kotlin.jvm.internal.k.e(operations, "operations");
        Iterator it = operations.iterator();
        while (true) {
            cVar = null;
            if (!it.hasNext()) {
                r22 = 0;
                break;
            }
            r22 = it.next();
            w0.c cVar2 = (w0.c) r22;
            w0.c.b.a aVar = w0.c.b.Companion;
            View view = cVar2.h().M;
            kotlin.jvm.internal.k.d(view, "operation.fragment.mView");
            w0.c.b a10 = aVar.a(view);
            w0.c.b bVar = w0.c.b.VISIBLE;
            if (a10 != bVar || cVar2.g() == bVar) {
                z11 = false;
                continue;
            } else {
                z11 = true;
                continue;
            }
            if (z11) {
                break;
            }
        }
        w0.c cVar3 = r22;
        ListIterator<? extends w0.c> listIterator = operations.listIterator(operations.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            w0.c previous = listIterator.previous();
            w0.c cVar4 = previous;
            w0.c.b.a aVar2 = w0.c.b.Companion;
            View view2 = cVar4.h().M;
            kotlin.jvm.internal.k.d(view2, "operation.fragment.mView");
            w0.c.b a11 = aVar2.a(view2);
            w0.c.b bVar2 = w0.c.b.VISIBLE;
            if (a11 == bVar2 || cVar4.g() != bVar2) {
                z10 = false;
                continue;
            } else {
                z10 = true;
                continue;
            }
            if (z10) {
                cVar = previous;
                break;
            }
        }
        w0.c cVar5 = cVar;
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Executing operations from " + cVar3 + " to " + cVar5);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        H = p7.v.H(operations);
        Q(operations);
        Iterator<? extends w0.c> it2 = operations.iterator();
        while (it2.hasNext()) {
            final w0.c next = it2.next();
            androidx.core.os.e eVar = new androidx.core.os.e();
            next.l(eVar);
            arrayList.add(new a(next, eVar, z9));
            androidx.core.os.e eVar2 = new androidx.core.os.e();
            next.l(eVar2);
            arrayList2.add(new c(next, eVar2, z9, !z9 ? next != cVar5 : next != cVar3));
            next.c(new Runnable() { // from class: androidx.fragment.app.d
                @Override // java.lang.Runnable
                public final void run() {
                    k.F(H, next, this);
                }
            });
        }
        Map<w0.c, Boolean> L = L(arrayList2, H, z9, cVar3, cVar5);
        I(arrayList, H, L.containsValue(Boolean.TRUE), L);
        for (w0.c cVar6 : H) {
            D(cVar6);
        }
        H.clear();
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + cVar3 + " to " + cVar5);
        }
    }
}
