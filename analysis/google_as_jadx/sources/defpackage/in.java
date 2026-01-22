package defpackage;

import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.ViewGroup;
import j$.util.DesugarCollections;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: in  reason: default package */
/* loaded from: classes.dex */
public final class in extends kp {
    private final ip d;

    @SafeVarargs
    public in(im imVar, kp... kpVarArr) {
        jjw jjwVar;
        List<kp> asList = Arrays.asList(kpVarArr);
        this.d = new ip(this, imVar);
        for (kp kpVar : asList) {
            ip ipVar = this.d;
            int size = ipVar.e.size();
            if (size >= 0 && size <= ipVar.e.size()) {
                if (ipVar.d()) {
                    if (!kpVar.b) {
                        throw new IllegalArgumentException("All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
                    }
                } else if (kpVar.b) {
                    Log.w("ConcatAdapter", "Stable ids in the adapter will be ignored as the ConcatAdapter is configured not to have stable ids");
                }
                int size2 = ipVar.e.size();
                int i = 0;
                while (true) {
                    if (i < size2) {
                        if (((jjw) ipVar.e.get(i)).a == kpVar) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (i == -1) {
                    jjwVar = null;
                } else {
                    jjwVar = (jjw) ipVar.e.get(i);
                }
                if (jjwVar == null) {
                    jjw jjwVar2 = new jjw(kpVar, ipVar, ipVar.b, (kr) ipVar.f.a);
                    ipVar.e.add(size, jjwVar2);
                    for (WeakReference weakReference : ipVar.c) {
                        RecyclerView recyclerView = (RecyclerView) weakReference.get();
                        if (recyclerView != null) {
                            kpVar.bc(recyclerView);
                        }
                    }
                    if (jjwVar2.b > 0) {
                        ipVar.a.q(ipVar.e(jjwVar2), jjwVar2.b);
                    }
                    ipVar.b();
                }
            } else {
                throw new IndexOutOfBoundsException("Index must be between 0 and " + ipVar.e.size() + ". Given:" + size);
            }
        }
        super.s(this.d.d());
    }

    @Override // defpackage.kp
    public final void aX(lk lkVar) {
        ip ipVar = this.d;
        jjw jjwVar = (jjw) ipVar.d.get(lkVar);
        if (jjwVar != null) {
            ((kp) jjwVar.a).aX(lkVar);
            ipVar.d.remove(lkVar);
            return;
        }
        throw new IllegalStateException(a.ao(ipVar, lkVar, "Cannot find wrapper for ", ", seems like it is not bound by this adapter: "));
    }

    @Override // defpackage.kp
    public final int aZ(kp kpVar, lk lkVar, int i) {
        ip ipVar = this.d;
        jjw jjwVar = (jjw) ipVar.d.get(lkVar);
        if (jjwVar == null) {
            return -1;
        }
        int e = i - ipVar.e(jjwVar);
        int b = ((kp) jjwVar.a).b();
        if (e >= 0 && e < b) {
            return ((kp) jjwVar.a).aZ(kpVar, lkVar, e);
        }
        throw new IllegalStateException("Detected inconsistent adapter updates. The local position of the view holder maps to " + e + " which is out of bounds for the adapter with size " + b + ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:" + lkVar + "adapter:" + kpVar);
    }

    @Override // defpackage.kp
    public final int b() {
        int i = 0;
        for (jjw jjwVar : this.d.e) {
            i += jjwVar.b;
        }
        return i;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [mu, java.lang.Object] */
    @Override // defpackage.kp
    public final int ba(int i) {
        ip ipVar = this.d;
        io a = ipVar.a(i);
        jjw jjwVar = a.c;
        int b = jjwVar.d.b(((kp) jjwVar.a).ba(a.a));
        ipVar.c(a);
        return b;
    }

    @Override // defpackage.kp
    public final long bb(int i) {
        ip ipVar = this.d;
        io a = ipVar.a(i);
        jjw jjwVar = a.c;
        ((kp) jjwVar.a).bb(a.a);
        Object obj = jjwVar.e;
        ipVar.c(a);
        return -1L;
    }

    @Override // defpackage.kp
    public final void bc(RecyclerView recyclerView) {
        ip ipVar = this.d;
        for (WeakReference weakReference : ipVar.c) {
            if (weakReference.get() == recyclerView) {
                return;
            }
        }
        ipVar.c.add(new WeakReference(recyclerView));
        for (jjw jjwVar : ipVar.e) {
            ((kp) jjwVar.a).bc(recyclerView);
        }
    }

    @Override // defpackage.kp
    public final void bd(RecyclerView recyclerView) {
        ip ipVar = this.d;
        int size = ipVar.c.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            WeakReference weakReference = (WeakReference) ipVar.c.get(size);
            if (weakReference.get() == null) {
                ipVar.c.remove(size);
            } else if (weakReference.get() == recyclerView) {
                ipVar.c.remove(size);
                break;
            }
        }
        for (jjw jjwVar : ipVar.e) {
            ((kp) jjwVar.a).bd(recyclerView);
        }
    }

    @Override // defpackage.kp
    public final void be(lk lkVar) {
        ((kp) this.d.f(lkVar).a).be(lkVar);
    }

    @Override // defpackage.kp
    public final void bf(lk lkVar) {
        ((kp) this.d.f(lkVar).a).bf(lkVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [mu, java.lang.Object] */
    @Override // defpackage.kp
    public final lk e(ViewGroup viewGroup, int i) {
        jjw a = this.d.b.a(i);
        return ((kp) a.a).e(viewGroup, a.d.a(i));
    }

    public final List f() {
        List list;
        ip ipVar = this.d;
        if (ipVar.e.isEmpty()) {
            list = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList(ipVar.e.size());
            for (jjw jjwVar : ipVar.e) {
                arrayList.add(jjwVar.a);
            }
            list = arrayList;
        }
        return DesugarCollections.unmodifiableList(list);
    }

    @Override // defpackage.kp
    public final void h(lk lkVar, int i) {
        ip ipVar = this.d;
        io a = ipVar.a(i);
        ipVar.d.put(lkVar, a.c);
        jjw jjwVar = a.c;
        ((kp) jjwVar.a).n(lkVar, a.a);
        ipVar.c(a);
    }

    @Override // defpackage.kp
    public final void m(lk lkVar) {
        ip ipVar = this.d;
        jjw jjwVar = (jjw) ipVar.d.get(lkVar);
        if (jjwVar != null) {
            ((kp) jjwVar.a).m(lkVar);
            ipVar.d.remove(lkVar);
            return;
        }
        throw new IllegalStateException(a.ao(ipVar, lkVar, "Cannot find wrapper for ", ", seems like it is not bound by this adapter: "));
    }
}
