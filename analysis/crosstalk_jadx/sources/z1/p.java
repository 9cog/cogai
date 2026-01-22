package z1;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import z1.l;
/* loaded from: classes.dex */
public class p extends l {
    int P;
    private ArrayList<l> N = new ArrayList<>();
    private boolean O = true;
    boolean Q = false;
    private int R = 0;

    /* loaded from: classes.dex */
    class a extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f16750a;

        a(l lVar) {
            this.f16750a = lVar;
        }

        @Override // z1.l.f
        public void c(l lVar) {
            this.f16750a.Z();
            lVar.V(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends m {

        /* renamed from: a  reason: collision with root package name */
        p f16752a;

        b(p pVar) {
            this.f16752a = pVar;
        }

        @Override // z1.m, z1.l.f
        public void a(l lVar) {
            p pVar = this.f16752a;
            if (pVar.Q) {
                return;
            }
            pVar.g0();
            this.f16752a.Q = true;
        }

        @Override // z1.l.f
        public void c(l lVar) {
            p pVar = this.f16752a;
            int i10 = pVar.P - 1;
            pVar.P = i10;
            if (i10 == 0) {
                pVar.Q = false;
                pVar.v();
            }
            lVar.V(this);
        }
    }

    private void l0(l lVar) {
        this.N.add(lVar);
        lVar.f16709v = this;
    }

    private void u0() {
        b bVar = new b(this);
        Iterator<l> it = this.N.iterator();
        while (it.hasNext()) {
            it.next().c(bVar);
        }
        this.P = this.N.size();
    }

    @Override // z1.l
    public void T(View view) {
        super.T(view);
        int size = this.N.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.N.get(i10).T(view);
        }
    }

    @Override // z1.l
    public void X(View view) {
        super.X(view);
        int size = this.N.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.N.get(i10).X(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z1.l
    public void Z() {
        if (this.N.isEmpty()) {
            g0();
            v();
            return;
        }
        u0();
        if (this.O) {
            Iterator<l> it = this.N.iterator();
            while (it.hasNext()) {
                it.next().Z();
            }
            return;
        }
        for (int i10 = 1; i10 < this.N.size(); i10++) {
            this.N.get(i10 - 1).c(new a(this.N.get(i10)));
        }
        l lVar = this.N.get(0);
        if (lVar != null) {
            lVar.Z();
        }
    }

    @Override // z1.l
    public void b0(l.e eVar) {
        super.b0(eVar);
        this.R |= 8;
        int size = this.N.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.N.get(i10).b0(eVar);
        }
    }

    @Override // z1.l
    public void d0(g gVar) {
        super.d0(gVar);
        this.R |= 4;
        if (this.N != null) {
            for (int i10 = 0; i10 < this.N.size(); i10++) {
                this.N.get(i10).d0(gVar);
            }
        }
    }

    @Override // z1.l
    public void e0(o oVar) {
        super.e0(oVar);
        this.R |= 2;
        int size = this.N.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.N.get(i10).e0(oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // z1.l
    public String h0(String str) {
        String h02 = super.h0(str);
        for (int i10 = 0; i10 < this.N.size(); i10++) {
            StringBuilder sb = new StringBuilder();
            sb.append(h02);
            sb.append("\n");
            sb.append(this.N.get(i10).h0(str + "  "));
            h02 = sb.toString();
        }
        return h02;
    }

    @Override // z1.l
    /* renamed from: i0 */
    public p c(l.f fVar) {
        return (p) super.c(fVar);
    }

    @Override // z1.l
    public void j(s sVar) {
        if (M(sVar.f16757b)) {
            Iterator<l> it = this.N.iterator();
            while (it.hasNext()) {
                l next = it.next();
                if (next.M(sVar.f16757b)) {
                    next.j(sVar);
                    sVar.f16758c.add(next);
                }
            }
        }
    }

    @Override // z1.l
    /* renamed from: j0 */
    public p d(View view) {
        for (int i10 = 0; i10 < this.N.size(); i10++) {
            this.N.get(i10).d(view);
        }
        return (p) super.d(view);
    }

    public p k0(l lVar) {
        l0(lVar);
        long j10 = this.f16694g;
        if (j10 >= 0) {
            lVar.a0(j10);
        }
        if ((this.R & 1) != 0) {
            lVar.c0(y());
        }
        if ((this.R & 2) != 0) {
            C();
            lVar.e0(null);
        }
        if ((this.R & 4) != 0) {
            lVar.d0(B());
        }
        if ((this.R & 8) != 0) {
            lVar.b0(x());
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // z1.l
    public void l(s sVar) {
        super.l(sVar);
        int size = this.N.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.N.get(i10).l(sVar);
        }
    }

    public l m0(int i10) {
        if (i10 < 0 || i10 >= this.N.size()) {
            return null;
        }
        return this.N.get(i10);
    }

    @Override // z1.l
    public void n(s sVar) {
        if (M(sVar.f16757b)) {
            Iterator<l> it = this.N.iterator();
            while (it.hasNext()) {
                l next = it.next();
                if (next.M(sVar.f16757b)) {
                    next.n(sVar);
                    sVar.f16758c.add(next);
                }
            }
        }
    }

    public int n0() {
        return this.N.size();
    }

    @Override // z1.l
    /* renamed from: o0 */
    public p V(l.f fVar) {
        return (p) super.V(fVar);
    }

    @Override // z1.l
    /* renamed from: p0 */
    public p W(View view) {
        for (int i10 = 0; i10 < this.N.size(); i10++) {
            this.N.get(i10).W(view);
        }
        return (p) super.W(view);
    }

    @Override // z1.l
    /* renamed from: q0 */
    public p a0(long j10) {
        ArrayList<l> arrayList;
        super.a0(j10);
        if (this.f16694g >= 0 && (arrayList = this.N) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.N.get(i10).a0(j10);
            }
        }
        return this;
    }

    @Override // z1.l
    /* renamed from: r */
    public l clone() {
        p pVar = (p) super.clone();
        pVar.N = new ArrayList<>();
        int size = this.N.size();
        for (int i10 = 0; i10 < size; i10++) {
            pVar.l0(this.N.get(i10).clone());
        }
        return pVar;
    }

    @Override // z1.l
    /* renamed from: r0 */
    public p c0(TimeInterpolator timeInterpolator) {
        this.R |= 1;
        ArrayList<l> arrayList = this.N;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.N.get(i10).c0(timeInterpolator);
            }
        }
        return (p) super.c0(timeInterpolator);
    }

    public p s0(int i10) {
        if (i10 == 0) {
            this.O = true;
        } else if (i10 != 1) {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
        } else {
            this.O = false;
        }
        return this;
    }

    @Override // z1.l
    /* renamed from: t0 */
    public p f0(long j10) {
        return (p) super.f0(j10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z1.l
    public void u(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        long E = E();
        int size = this.N.size();
        for (int i10 = 0; i10 < size; i10++) {
            l lVar = this.N.get(i10);
            if (E > 0 && (this.O || i10 == 0)) {
                long E2 = lVar.E();
                if (E2 > 0) {
                    lVar.f0(E2 + E);
                } else {
                    lVar.f0(E);
                }
            }
            lVar.u(viewGroup, tVar, tVar2, arrayList, arrayList2);
        }
    }
}
