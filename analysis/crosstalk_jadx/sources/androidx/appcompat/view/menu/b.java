package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;
/* loaded from: classes.dex */
public abstract class b implements m {

    /* renamed from: e  reason: collision with root package name */
    protected Context f696e;

    /* renamed from: f  reason: collision with root package name */
    protected Context f697f;

    /* renamed from: g  reason: collision with root package name */
    protected g f698g;

    /* renamed from: h  reason: collision with root package name */
    protected LayoutInflater f699h;

    /* renamed from: i  reason: collision with root package name */
    protected LayoutInflater f700i;

    /* renamed from: j  reason: collision with root package name */
    private m.a f701j;

    /* renamed from: k  reason: collision with root package name */
    private int f702k;

    /* renamed from: l  reason: collision with root package name */
    private int f703l;

    /* renamed from: m  reason: collision with root package name */
    protected n f704m;

    /* renamed from: n  reason: collision with root package name */
    private int f705n;

    public b(Context context, int i10, int i11) {
        this.f696e = context;
        this.f699h = LayoutInflater.from(context);
        this.f702k = i10;
        this.f703l = i11;
    }

    protected void a(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f704m).addView(view, i10);
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z9) {
        m.a aVar = this.f701j;
        if (aVar != null) {
            aVar.b(gVar, z9);
        }
    }

    public abstract void c(i iVar, n.a aVar);

    @Override // androidx.appcompat.view.menu.m
    public void d(boolean z9) {
        ViewGroup viewGroup = (ViewGroup) this.f704m;
        if (viewGroup == null) {
            return;
        }
        g gVar = this.f698g;
        int i10 = 0;
        if (gVar != null) {
            gVar.r();
            ArrayList<i> E = this.f698g.E();
            int size = E.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                i iVar = E.get(i12);
                if (q(i11, iVar)) {
                    View childAt = viewGroup.getChildAt(i11);
                    i itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                    View n10 = n(iVar, childAt, viewGroup);
                    if (iVar != itemData) {
                        n10.setPressed(false);
                        n10.jumpDrawablesToCurrentState();
                    }
                    if (n10 != childAt) {
                        a(n10, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean g(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void h(m.a aVar) {
        this.f701j = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void i(Context context, g gVar) {
        this.f697f = context;
        this.f700i = LayoutInflater.from(context);
        this.f698g = gVar;
    }

    public n.a j(ViewGroup viewGroup) {
        return (n.a) this.f699h.inflate(this.f703l, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.g] */
    @Override // androidx.appcompat.view.menu.m
    public boolean k(r rVar) {
        m.a aVar = this.f701j;
        r rVar2 = rVar;
        if (aVar != null) {
            if (rVar == null) {
                rVar2 = this.f698g;
            }
            return aVar.c(rVar2);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean l(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    public m.a m() {
        return this.f701j;
    }

    public View n(i iVar, View view, ViewGroup viewGroup) {
        n.a j10 = view instanceof n.a ? (n.a) view : j(viewGroup);
        c(iVar, j10);
        return (View) j10;
    }

    public n o(ViewGroup viewGroup) {
        if (this.f704m == null) {
            n nVar = (n) this.f699h.inflate(this.f702k, viewGroup, false);
            this.f704m = nVar;
            nVar.b(this.f698g);
            d(true);
        }
        return this.f704m;
    }

    public void p(int i10) {
        this.f705n = i10;
    }

    public abstract boolean q(int i10, i iVar);
}
