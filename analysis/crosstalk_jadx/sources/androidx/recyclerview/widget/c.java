package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.v0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class c extends m {

    /* renamed from: s  reason: collision with root package name */
    private static TimeInterpolator f5010s;

    /* renamed from: h  reason: collision with root package name */
    private ArrayList<RecyclerView.d0> f5011h = new ArrayList<>();

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<RecyclerView.d0> f5012i = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<j> f5013j = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    private ArrayList<i> f5014k = new ArrayList<>();

    /* renamed from: l  reason: collision with root package name */
    ArrayList<ArrayList<RecyclerView.d0>> f5015l = new ArrayList<>();

    /* renamed from: m  reason: collision with root package name */
    ArrayList<ArrayList<j>> f5016m = new ArrayList<>();

    /* renamed from: n  reason: collision with root package name */
    ArrayList<ArrayList<i>> f5017n = new ArrayList<>();

    /* renamed from: o  reason: collision with root package name */
    ArrayList<RecyclerView.d0> f5018o = new ArrayList<>();

    /* renamed from: p  reason: collision with root package name */
    ArrayList<RecyclerView.d0> f5019p = new ArrayList<>();

    /* renamed from: q  reason: collision with root package name */
    ArrayList<RecyclerView.d0> f5020q = new ArrayList<>();

    /* renamed from: r  reason: collision with root package name */
    ArrayList<RecyclerView.d0> f5021r = new ArrayList<>();

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ArrayList f5022e;

        a(ArrayList arrayList) {
            this.f5022e = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f5022e.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                c.this.S(jVar.f5056a, jVar.f5057b, jVar.f5058c, jVar.f5059d, jVar.f5060e);
            }
            this.f5022e.clear();
            c.this.f5016m.remove(this.f5022e);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ArrayList f5024e;

        b(ArrayList arrayList) {
            this.f5024e = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f5024e.iterator();
            while (it.hasNext()) {
                c.this.R((i) it.next());
            }
            this.f5024e.clear();
            c.this.f5017n.remove(this.f5024e);
        }
    }

    /* renamed from: androidx.recyclerview.widget.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0065c implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ArrayList f5026e;

        RunnableC0065c(ArrayList arrayList) {
            this.f5026e = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f5026e.iterator();
            while (it.hasNext()) {
                c.this.Q((RecyclerView.d0) it.next());
            }
            this.f5026e.clear();
            c.this.f5015l.remove(this.f5026e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.d0 f5028a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f5029b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f5030c;

        d(RecyclerView.d0 d0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5028a = d0Var;
            this.f5029b = viewPropertyAnimator;
            this.f5030c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5029b.setListener(null);
            this.f5030c.setAlpha(1.0f);
            c.this.G(this.f5028a);
            c.this.f5020q.remove(this.f5028a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.H(this.f5028a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.d0 f5032a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f5033b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f5034c;

        e(RecyclerView.d0 d0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f5032a = d0Var;
            this.f5033b = view;
            this.f5034c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5033b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5034c.setListener(null);
            c.this.A(this.f5032a);
            c.this.f5018o.remove(this.f5032a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.B(this.f5032a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.d0 f5036a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5037b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f5038c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f5039d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f5040e;

        f(RecyclerView.d0 d0Var, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f5036a = d0Var;
            this.f5037b = i10;
            this.f5038c = view;
            this.f5039d = i11;
            this.f5040e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f5037b != 0) {
                this.f5038c.setTranslationX(0.0f);
            }
            if (this.f5039d != 0) {
                this.f5038c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5040e.setListener(null);
            c.this.E(this.f5036a);
            c.this.f5019p.remove(this.f5036a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.F(this.f5036a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f5042a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f5043b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f5044c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5042a = iVar;
            this.f5043b = viewPropertyAnimator;
            this.f5044c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5043b.setListener(null);
            this.f5044c.setAlpha(1.0f);
            this.f5044c.setTranslationX(0.0f);
            this.f5044c.setTranslationY(0.0f);
            c.this.C(this.f5042a.f5050a, true);
            c.this.f5021r.remove(this.f5042a.f5050a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f5042a.f5050a, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f5046a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f5047b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f5048c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5046a = iVar;
            this.f5047b = viewPropertyAnimator;
            this.f5048c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5047b.setListener(null);
            this.f5048c.setAlpha(1.0f);
            this.f5048c.setTranslationX(0.0f);
            this.f5048c.setTranslationY(0.0f);
            c.this.C(this.f5046a.f5051b, false);
            c.this.f5021r.remove(this.f5046a.f5051b);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f5046a.f5051b, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.d0 f5050a;

        /* renamed from: b  reason: collision with root package name */
        public RecyclerView.d0 f5051b;

        /* renamed from: c  reason: collision with root package name */
        public int f5052c;

        /* renamed from: d  reason: collision with root package name */
        public int f5053d;

        /* renamed from: e  reason: collision with root package name */
        public int f5054e;

        /* renamed from: f  reason: collision with root package name */
        public int f5055f;

        private i(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2) {
            this.f5050a = d0Var;
            this.f5051b = d0Var2;
        }

        i(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2, int i10, int i11, int i12, int i13) {
            this(d0Var, d0Var2);
            this.f5052c = i10;
            this.f5053d = i11;
            this.f5054e = i12;
            this.f5055f = i13;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f5050a + ", newHolder=" + this.f5051b + ", fromX=" + this.f5052c + ", fromY=" + this.f5053d + ", toX=" + this.f5054e + ", toY=" + this.f5055f + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public RecyclerView.d0 f5056a;

        /* renamed from: b  reason: collision with root package name */
        public int f5057b;

        /* renamed from: c  reason: collision with root package name */
        public int f5058c;

        /* renamed from: d  reason: collision with root package name */
        public int f5059d;

        /* renamed from: e  reason: collision with root package name */
        public int f5060e;

        j(RecyclerView.d0 d0Var, int i10, int i11, int i12, int i13) {
            this.f5056a = d0Var;
            this.f5057b = i10;
            this.f5058c = i11;
            this.f5059d = i12;
            this.f5060e = i13;
        }
    }

    private void T(RecyclerView.d0 d0Var) {
        View view = d0Var.f4861a;
        ViewPropertyAnimator animate = view.animate();
        this.f5020q.add(d0Var);
        animate.setDuration(o()).alpha(0.0f).setListener(new d(d0Var, animate, view)).start();
    }

    private void W(List<i> list, RecyclerView.d0 d0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (Y(iVar, d0Var) && iVar.f5050a == null && iVar.f5051b == null) {
                list.remove(iVar);
            }
        }
    }

    private void X(i iVar) {
        RecyclerView.d0 d0Var = iVar.f5050a;
        if (d0Var != null) {
            Y(iVar, d0Var);
        }
        RecyclerView.d0 d0Var2 = iVar.f5051b;
        if (d0Var2 != null) {
            Y(iVar, d0Var2);
        }
    }

    private boolean Y(i iVar, RecyclerView.d0 d0Var) {
        boolean z9 = false;
        if (iVar.f5051b == d0Var) {
            iVar.f5051b = null;
        } else if (iVar.f5050a != d0Var) {
            return false;
        } else {
            iVar.f5050a = null;
            z9 = true;
        }
        d0Var.f4861a.setAlpha(1.0f);
        d0Var.f4861a.setTranslationX(0.0f);
        d0Var.f4861a.setTranslationY(0.0f);
        C(d0Var, z9);
        return true;
    }

    private void Z(RecyclerView.d0 d0Var) {
        if (f5010s == null) {
            f5010s = new ValueAnimator().getInterpolator();
        }
        d0Var.f4861a.animate().setInterpolator(f5010s);
        j(d0Var);
    }

    void Q(RecyclerView.d0 d0Var) {
        View view = d0Var.f4861a;
        ViewPropertyAnimator animate = view.animate();
        this.f5018o.add(d0Var);
        animate.alpha(1.0f).setDuration(l()).setListener(new e(d0Var, view, animate)).start();
    }

    void R(i iVar) {
        RecyclerView.d0 d0Var = iVar.f5050a;
        View view = d0Var == null ? null : d0Var.f4861a;
        RecyclerView.d0 d0Var2 = iVar.f5051b;
        View view2 = d0Var2 != null ? d0Var2.f4861a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f5021r.add(iVar.f5050a);
            duration.translationX(iVar.f5054e - iVar.f5052c);
            duration.translationY(iVar.f5055f - iVar.f5053d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            this.f5021r.add(iVar.f5051b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, animate, view2)).start();
        }
    }

    void S(RecyclerView.d0 d0Var, int i10, int i11, int i12, int i13) {
        View view = d0Var.f4861a;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.f5019p.add(d0Var);
        animate.setDuration(n()).setListener(new f(d0Var, i14, view, i15, animate)).start();
    }

    void U(List<RecyclerView.d0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).f4861a.animate().cancel();
        }
    }

    void V() {
        if (p()) {
            return;
        }
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean g(RecyclerView.d0 d0Var, List<Object> list) {
        return !list.isEmpty() || super.g(d0Var, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void j(RecyclerView.d0 d0Var) {
        View view = d0Var.f4861a;
        view.animate().cancel();
        int size = this.f5013j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.f5013j.get(size).f5056a == d0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(d0Var);
                this.f5013j.remove(size);
            }
        }
        W(this.f5014k, d0Var);
        if (this.f5011h.remove(d0Var)) {
            view.setAlpha(1.0f);
            G(d0Var);
        }
        if (this.f5012i.remove(d0Var)) {
            view.setAlpha(1.0f);
            A(d0Var);
        }
        for (int size2 = this.f5017n.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.f5017n.get(size2);
            W(arrayList, d0Var);
            if (arrayList.isEmpty()) {
                this.f5017n.remove(size2);
            }
        }
        for (int size3 = this.f5016m.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.f5016m.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (arrayList2.get(size4).f5056a == d0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(d0Var);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f5016m.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f5015l.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.d0> arrayList3 = this.f5015l.get(size5);
            if (arrayList3.remove(d0Var)) {
                view.setAlpha(1.0f);
                A(d0Var);
                if (arrayList3.isEmpty()) {
                    this.f5015l.remove(size5);
                }
            }
        }
        this.f5020q.remove(d0Var);
        this.f5018o.remove(d0Var);
        this.f5021r.remove(d0Var);
        this.f5019p.remove(d0Var);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void k() {
        int size = this.f5013j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f5013j.get(size);
            View view = jVar.f5056a.f4861a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f5056a);
            this.f5013j.remove(size);
        }
        for (int size2 = this.f5011h.size() - 1; size2 >= 0; size2--) {
            G(this.f5011h.get(size2));
            this.f5011h.remove(size2);
        }
        int size3 = this.f5012i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.d0 d0Var = this.f5012i.get(size3);
            d0Var.f4861a.setAlpha(1.0f);
            A(d0Var);
            this.f5012i.remove(size3);
        }
        for (int size4 = this.f5014k.size() - 1; size4 >= 0; size4--) {
            X(this.f5014k.get(size4));
        }
        this.f5014k.clear();
        if (p()) {
            for (int size5 = this.f5016m.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList = this.f5016m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList.get(size6);
                    View view2 = jVar2.f5056a.f4861a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f5056a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f5016m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f5015l.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.d0> arrayList2 = this.f5015l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.d0 d0Var2 = arrayList2.get(size8);
                    d0Var2.f4861a.setAlpha(1.0f);
                    A(d0Var2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f5015l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f5017n.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList3 = this.f5017n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    X(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f5017n.remove(arrayList3);
                    }
                }
            }
            U(this.f5020q);
            U(this.f5019p);
            U(this.f5018o);
            U(this.f5021r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean p() {
        return (this.f5012i.isEmpty() && this.f5014k.isEmpty() && this.f5013j.isEmpty() && this.f5011h.isEmpty() && this.f5019p.isEmpty() && this.f5020q.isEmpty() && this.f5018o.isEmpty() && this.f5021r.isEmpty() && this.f5016m.isEmpty() && this.f5015l.isEmpty() && this.f5017n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void u() {
        boolean z9 = !this.f5011h.isEmpty();
        boolean z10 = !this.f5013j.isEmpty();
        boolean z11 = !this.f5014k.isEmpty();
        boolean z12 = !this.f5012i.isEmpty();
        if (z9 || z10 || z12 || z11) {
            Iterator<RecyclerView.d0> it = this.f5011h.iterator();
            while (it.hasNext()) {
                T(it.next());
            }
            this.f5011h.clear();
            if (z10) {
                ArrayList<j> arrayList = new ArrayList<>();
                arrayList.addAll(this.f5013j);
                this.f5016m.add(arrayList);
                this.f5013j.clear();
                a aVar = new a(arrayList);
                if (z9) {
                    v0.k0(arrayList.get(0).f5056a.f4861a, aVar, o());
                } else {
                    aVar.run();
                }
            }
            if (z11) {
                ArrayList<i> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f5014k);
                this.f5017n.add(arrayList2);
                this.f5014k.clear();
                b bVar = new b(arrayList2);
                if (z9) {
                    v0.k0(arrayList2.get(0).f5050a.f4861a, bVar, o());
                } else {
                    bVar.run();
                }
            }
            if (z12) {
                ArrayList<RecyclerView.d0> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.f5012i);
                this.f5015l.add(arrayList3);
                this.f5012i.clear();
                RunnableC0065c runnableC0065c = new RunnableC0065c(arrayList3);
                if (z9 || z10 || z11) {
                    v0.k0(arrayList3.get(0).f4861a, runnableC0065c, (z9 ? o() : 0L) + Math.max(z10 ? n() : 0L, z11 ? m() : 0L));
                } else {
                    runnableC0065c.run();
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.m
    public boolean w(RecyclerView.d0 d0Var) {
        Z(d0Var);
        d0Var.f4861a.setAlpha(0.0f);
        this.f5012i.add(d0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean x(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2, int i10, int i11, int i12, int i13) {
        if (d0Var == d0Var2) {
            return y(d0Var, i10, i11, i12, i13);
        }
        float translationX = d0Var.f4861a.getTranslationX();
        float translationY = d0Var.f4861a.getTranslationY();
        float alpha = d0Var.f4861a.getAlpha();
        Z(d0Var);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        d0Var.f4861a.setTranslationX(translationX);
        d0Var.f4861a.setTranslationY(translationY);
        d0Var.f4861a.setAlpha(alpha);
        if (d0Var2 != null) {
            Z(d0Var2);
            d0Var2.f4861a.setTranslationX(-i14);
            d0Var2.f4861a.setTranslationY(-i15);
            d0Var2.f4861a.setAlpha(0.0f);
        }
        this.f5014k.add(new i(d0Var, d0Var2, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean y(RecyclerView.d0 d0Var, int i10, int i11, int i12, int i13) {
        View view = d0Var.f4861a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) d0Var.f4861a.getTranslationY());
        Z(d0Var);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            E(d0Var);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f5013j.add(new j(d0Var, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean z(RecyclerView.d0 d0Var) {
        Z(d0Var);
        this.f5011h.add(d0Var);
        return true;
    }
}
