package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    final l0.g<RecyclerView.d0, a> f5148a = new l0.g<>();

    /* renamed from: b  reason: collision with root package name */
    final l0.d<RecyclerView.d0> f5149b = new l0.d<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: d  reason: collision with root package name */
        static w0.e<a> f5150d = new w0.f(20);

        /* renamed from: a  reason: collision with root package name */
        int f5151a;

        /* renamed from: b  reason: collision with root package name */
        RecyclerView.l.c f5152b;

        /* renamed from: c  reason: collision with root package name */
        RecyclerView.l.c f5153c;

        private a() {
        }

        static void a() {
            do {
            } while (f5150d.b() != null);
        }

        static a b() {
            a b10 = f5150d.b();
            return b10 == null ? new a() : b10;
        }

        static void c(a aVar) {
            aVar.f5151a = 0;
            aVar.f5152b = null;
            aVar.f5153c = null;
            f5150d.a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        void a(RecyclerView.d0 d0Var);

        void b(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void c(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void d(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);
    }

    private RecyclerView.l.c l(RecyclerView.d0 d0Var, int i10) {
        a m10;
        RecyclerView.l.c cVar;
        int f10 = this.f5148a.f(d0Var);
        if (f10 >= 0 && (m10 = this.f5148a.m(f10)) != null) {
            int i11 = m10.f5151a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                m10.f5151a = i12;
                if (i10 == 4) {
                    cVar = m10.f5152b;
                } else if (i10 != 8) {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                } else {
                    cVar = m10.f5153c;
                }
                if ((i12 & 12) == 0) {
                    this.f5148a.k(f10);
                    a.c(m10);
                }
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVar = this.f5148a.get(d0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f5148a.put(d0Var, aVar);
        }
        aVar.f5151a |= 2;
        aVar.f5152b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(RecyclerView.d0 d0Var) {
        a aVar = this.f5148a.get(d0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f5148a.put(d0Var, aVar);
        }
        aVar.f5151a |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(long j10, RecyclerView.d0 d0Var) {
        this.f5149b.l(j10, d0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVar = this.f5148a.get(d0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f5148a.put(d0Var, aVar);
        }
        aVar.f5153c = cVar;
        aVar.f5151a |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVar = this.f5148a.get(d0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f5148a.put(d0Var, aVar);
        }
        aVar.f5152b = cVar;
        aVar.f5151a |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f5148a.clear();
        this.f5149b.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.d0 g(long j10) {
        return this.f5149b.h(j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(RecyclerView.d0 d0Var) {
        a aVar = this.f5148a.get(d0Var);
        return (aVar == null || (aVar.f5151a & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i(RecyclerView.d0 d0Var) {
        a aVar = this.f5148a.get(d0Var);
        return (aVar == null || (aVar.f5151a & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        a.a();
    }

    public void k(RecyclerView.d0 d0Var) {
        p(d0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.l.c m(RecyclerView.d0 d0Var) {
        return l(d0Var, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.l.c n(RecyclerView.d0 d0Var) {
        return l(d0Var, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(b bVar) {
        RecyclerView.l.c cVar;
        RecyclerView.l.c cVar2;
        for (int size = this.f5148a.size() - 1; size >= 0; size--) {
            RecyclerView.d0 i10 = this.f5148a.i(size);
            a k10 = this.f5148a.k(size);
            int i11 = k10.f5151a;
            if ((i11 & 3) != 3) {
                if ((i11 & 1) != 0) {
                    cVar = k10.f5152b;
                    cVar2 = cVar != null ? k10.f5153c : null;
                } else {
                    if ((i11 & 14) != 14) {
                        if ((i11 & 12) == 12) {
                            bVar.d(i10, k10.f5152b, k10.f5153c);
                        } else if ((i11 & 4) != 0) {
                            cVar = k10.f5152b;
                        } else if ((i11 & 8) == 0) {
                        }
                        a.c(k10);
                    }
                    bVar.b(i10, k10.f5152b, k10.f5153c);
                    a.c(k10);
                }
                bVar.c(i10, cVar, cVar2);
                a.c(k10);
            }
            bVar.a(i10);
            a.c(k10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(RecyclerView.d0 d0Var) {
        a aVar = this.f5148a.get(d0Var);
        if (aVar == null) {
            return;
        }
        aVar.f5151a &= -2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(RecyclerView.d0 d0Var) {
        int q10 = this.f5149b.q() - 1;
        while (true) {
            if (q10 < 0) {
                break;
            } else if (d0Var == this.f5149b.r(q10)) {
                this.f5149b.p(q10);
                break;
            } else {
                q10--;
            }
        }
        a remove = this.f5148a.remove(d0Var);
        if (remove != null) {
            a.c(remove);
        }
    }
}
