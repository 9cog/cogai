package z1;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.v0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private static l f16726a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static ThreadLocal<WeakReference<l0.a<ViewGroup, ArrayList<l>>>> f16727b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    static ArrayList<ViewGroup> f16728c = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: e  reason: collision with root package name */
        l f16729e;

        /* renamed from: f  reason: collision with root package name */
        ViewGroup f16730f;

        /* renamed from: z1.n$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0230a extends m {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ l0.a f16731a;

            C0230a(l0.a aVar) {
                this.f16731a = aVar;
            }

            @Override // z1.l.f
            public void c(l lVar) {
                ((ArrayList) this.f16731a.get(a.this.f16730f)).remove(lVar);
                lVar.V(this);
            }
        }

        a(l lVar, ViewGroup viewGroup) {
            this.f16729e = lVar;
            this.f16730f = viewGroup;
        }

        private void a() {
            this.f16730f.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f16730f.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (n.f16728c.remove(this.f16730f)) {
                l0.a<ViewGroup, ArrayList<l>> b10 = n.b();
                ArrayList<l> arrayList = b10.get(this.f16730f);
                ArrayList arrayList2 = null;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    b10.put(this.f16730f, arrayList);
                } else if (arrayList.size() > 0) {
                    arrayList2 = new ArrayList(arrayList);
                }
                arrayList.add(this.f16729e);
                this.f16729e.c(new C0230a(b10));
                this.f16729e.p(this.f16730f, false);
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((l) it.next()).X(this.f16730f);
                    }
                }
                this.f16729e.U(this.f16730f);
                return true;
            }
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            n.f16728c.remove(this.f16730f);
            ArrayList<l> arrayList = n.b().get(this.f16730f);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<l> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().X(this.f16730f);
                }
            }
            this.f16729e.q(true);
        }
    }

    public static void a(ViewGroup viewGroup, l lVar) {
        if (f16728c.contains(viewGroup) || !v0.V(viewGroup)) {
            return;
        }
        f16728c.add(viewGroup);
        if (lVar == null) {
            lVar = f16726a;
        }
        l clone = lVar.clone();
        d(viewGroup, clone);
        k.c(viewGroup, null);
        c(viewGroup, clone);
    }

    static l0.a<ViewGroup, ArrayList<l>> b() {
        l0.a<ViewGroup, ArrayList<l>> aVar;
        WeakReference<l0.a<ViewGroup, ArrayList<l>>> weakReference = f16727b.get();
        if (weakReference == null || (aVar = weakReference.get()) == null) {
            l0.a<ViewGroup, ArrayList<l>> aVar2 = new l0.a<>();
            f16727b.set(new WeakReference<>(aVar2));
            return aVar2;
        }
        return aVar;
    }

    private static void c(ViewGroup viewGroup, l lVar) {
        if (lVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(lVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(ViewGroup viewGroup, l lVar) {
        ArrayList<l> arrayList = b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<l> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().T(viewGroup);
            }
        }
        if (lVar != null) {
            lVar.p(viewGroup, true);
        }
        k b10 = k.b(viewGroup);
        if (b10 != null) {
            b10.a();
        }
    }
}
