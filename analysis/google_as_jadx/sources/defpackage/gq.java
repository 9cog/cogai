package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.support.v7.view.menu.ActionMenuItemView;
import android.support.v7.widget.ActionMenuView;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.as.R;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: gq  reason: default package */
/* loaded from: classes.dex */
public final class gq extends eu {
    gn g;
    public int h;
    go i;
    public gk j;
    public gl k;
    final gp l;
    private boolean m;
    private boolean n;
    private int o;
    private int p;
    private boolean q;
    private final SparseBooleanArray r;
    private pac s;

    public gq(Context context) {
        super(context);
        this.r = new SparseBooleanArray();
        this.l = new gp(this);
    }

    @Override // defpackage.eu
    public final View a(fi fiVar, View view, ViewGroup viewGroup) {
        ft ftVar;
        View actionView = fiVar.getActionView();
        int i = 0;
        if (actionView == null || fiVar.m()) {
            if (view instanceof ft) {
                ftVar = (ft) view;
            } else {
                ftVar = (ft) this.d.inflate(R.layout.abc_action_menu_item_layout, viewGroup, false);
            }
            ftVar.f(fiVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) ftVar;
            actionMenuItemView.b = (ActionMenuView) this.f;
            if (this.s == null) {
                this.s = new pac(this, null);
            }
            actionMenuItemView.c = this.s;
            actionView = (View) ftVar;
        }
        if (true == fiVar.o) {
            i = 8;
        }
        actionView.setVisibility(i);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!(layoutParams instanceof gt)) {
            actionView.setLayoutParams(ActionMenuView.n(layoutParams));
        }
        return actionView;
    }

    @Override // defpackage.eu, defpackage.fs
    public final void b(Context context, fg fgVar) {
        this.b = context;
        LayoutInflater.from(this.b);
        this.c = fgVar;
        Resources resources = context.getResources();
        if (!this.n) {
            this.m = true;
        }
        this.o = context.getResources().getDisplayMetrics().widthPixels / 2;
        this.h = a.R(context);
        int i = this.o;
        if (this.m) {
            if (this.g == null) {
                this.g = new gn(this, this.a);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.g.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i -= this.g.getMeasuredWidth();
        } else {
            this.g = null;
        }
        this.p = i;
        float f = resources.getDisplayMetrics().density;
    }

    @Override // defpackage.eu, defpackage.fs
    public final void c(fg fgVar, boolean z) {
        n();
        fr frVar = this.e;
        if (frVar != null) {
            frVar.a(fgVar, z);
        }
    }

    @Override // defpackage.eu, defpackage.fs
    public final boolean e() {
        ArrayList arrayList;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        fg fgVar = this.c;
        View view = null;
        boolean z4 = false;
        if (fgVar != null) {
            arrayList = fgVar.f();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i2 = this.h;
        int i3 = this.p;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.f;
        int i4 = 0;
        boolean z5 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            z = true;
            if (i4 >= i) {
                break;
            }
            fi fiVar = (fi) arrayList.get(i4);
            if (fiVar.r()) {
                i5++;
            } else if (fiVar.q()) {
                i6++;
            } else {
                z5 = true;
            }
            if (this.q && fiVar.o) {
                i2 = 0;
            }
            i4++;
        }
        if (this.m && (z5 || i6 + i5 > i2)) {
            i2--;
        }
        int i7 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = this.r;
        sparseBooleanArray.clear();
        int i8 = 0;
        int i9 = 0;
        while (i8 < i) {
            fi fiVar2 = (fi) arrayList.get(i8);
            if (fiVar2.r()) {
                View a = a(fiVar2, view, viewGroup);
                a.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = a.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i9 == 0) {
                    i9 = measuredWidth;
                }
                int i10 = fiVar2.b;
                if (i10 != 0) {
                    sparseBooleanArray.put(i10, z);
                }
                fiVar2.k(z);
                z2 = z4;
            } else if (fiVar2.q()) {
                int i11 = fiVar2.b;
                boolean z6 = sparseBooleanArray.get(i11);
                if ((i7 > 0 || z6) && i3 > 0) {
                    z3 = z;
                } else {
                    z3 = z4;
                }
                if (z3) {
                    View a2 = a(fiVar2, view, viewGroup);
                    a2.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = a2.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i9 == 0) {
                        i9 = measuredWidth2;
                    }
                    if (i3 + i9 > 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                }
                boolean z7 = z3;
                if (z7 && i11 != 0) {
                    sparseBooleanArray.put(i11, z);
                } else if (z6) {
                    sparseBooleanArray.put(i11, false);
                    for (int i12 = 0; i12 < i8; i12++) {
                        fi fiVar3 = (fi) arrayList.get(i12);
                        if (fiVar3.b == i11) {
                            if (fiVar3.o()) {
                                i7++;
                            }
                            fiVar3.k(false);
                        }
                    }
                }
                if (z7) {
                    i7--;
                }
                fiVar2.k(z7);
                z2 = false;
            } else {
                z2 = z4;
                fiVar2.k(z2);
            }
            i8++;
            z4 = z2;
            view = null;
            z = true;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [fg] */
    @Override // defpackage.eu, defpackage.fs
    public final boolean f(ga gaVar) {
        boolean z = false;
        if (!gaVar.hasVisibleItems()) {
            return false;
        }
        ga gaVar2 = gaVar;
        while (true) {
            fg fgVar = gaVar2.k;
            if (fgVar == this.c) {
                break;
            }
            gaVar2 = (ga) fgVar;
        }
        fi fiVar = gaVar2.l;
        ViewGroup viewGroup = (ViewGroup) this.f;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof ft) && ((ft) childAt).a() == fiVar) {
                    view = childAt;
                    break;
                }
                i++;
            }
        }
        if (view == null) {
            return false;
        }
        fi fiVar2 = gaVar.l;
        int size = gaVar.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            MenuItem item = gaVar.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i2++;
        }
        gk gkVar = new gk(this, this.b, gaVar, view);
        this.j = gkVar;
        gkVar.d(z);
        if (this.j.h()) {
            fr frVar = this.e;
            ga gaVar3 = gaVar;
            if (frVar != null) {
                if (gaVar == null) {
                    gaVar3 = this.c;
                }
                frVar.b(gaVar3);
            }
            return true;
        }
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    }

    @Override // defpackage.eu, defpackage.fs
    public final void i() {
        int i;
        fi fiVar;
        ViewGroup viewGroup = (ViewGroup) this.f;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            fg fgVar = this.c;
            if (fgVar != null) {
                fgVar.k();
                ArrayList f = this.c.f();
                int size = f.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    fi fiVar2 = (fi) f.get(i2);
                    if (fiVar2.o()) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt instanceof ft) {
                            fiVar = ((ft) childAt).a();
                        } else {
                            fiVar = null;
                        }
                        View a = a(fiVar2, childAt, viewGroup);
                        if (fiVar2 != fiVar) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a);
                            }
                            ((ViewGroup) this.f).addView(a, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.g) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.f).requestLayout();
        fg fgVar2 = this.c;
        if (fgVar2 != null) {
            fgVar2.k();
            ArrayList arrayList2 = fgVar2.d;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                wl wlVar = ((fi) arrayList2.get(i3)).p;
            }
        }
        fg fgVar3 = this.c;
        if (fgVar3 != null) {
            arrayList = fgVar3.e();
        }
        if (this.m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((fi) arrayList.get(0)).o;
            } else if (size3 > 0) {
                z = true;
            }
            if (z) {
                if (this.g == null) {
                    this.g = new gn(this, this.a);
                }
                ViewGroup viewGroup3 = (ViewGroup) this.g.getParent();
                if (viewGroup3 != this.f) {
                    if (viewGroup3 != null) {
                        viewGroup3.removeView(this.g);
                    }
                    gn gnVar = this.g;
                    gt m = ActionMenuView.m();
                    m.a = true;
                    ((ActionMenuView) this.f).addView(gnVar, m);
                }
                ((ActionMenuView) this.f).b = this.m;
            }
        }
        gn gnVar2 = this.g;
        if (gnVar2 != null) {
            ViewParent parent = gnVar2.getParent();
            fu fuVar = this.f;
            if (parent == fuVar) {
                ((ViewGroup) fuVar).removeView(this.g);
            }
        }
        ((ActionMenuView) this.f).b = this.m;
    }

    public final void j(ActionMenuView actionMenuView) {
        this.f = actionMenuView;
        actionMenuView.a = this.c;
    }

    public final boolean k() {
        fu fuVar;
        gl glVar = this.k;
        if (glVar != null && (fuVar = this.f) != null) {
            ((View) fuVar).removeCallbacks(glVar);
            this.k = null;
            return true;
        }
        go goVar = this.i;
        if (goVar != null) {
            goVar.b();
            return true;
        }
        return false;
    }

    public final boolean l() {
        go goVar = this.i;
        if (goVar != null && goVar.g()) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        fg fgVar;
        if (this.m && !l() && (fgVar = this.c) != null && this.f != null && this.k == null && !fgVar.e().isEmpty()) {
            this.k = new gl(this, new go(this, this.b, this.c, this.g));
            ((View) this.f).post(this.k);
            return true;
        }
        return false;
    }

    public final void n() {
        k();
        q();
    }

    public final void o() {
        this.q = true;
    }

    public final void p() {
        this.m = true;
        this.n = true;
    }

    public final void q() {
        gk gkVar = this.j;
        if (gkVar != null) {
            gkVar.b();
        }
    }
}
