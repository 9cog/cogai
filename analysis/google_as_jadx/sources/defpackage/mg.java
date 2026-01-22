package defpackage;

import android.content.Context;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: mg  reason: default package */
/* loaded from: classes.dex */
public final class mg implements fs {
    fg a;
    public fi b;
    final /* synthetic */ Toolbar c;

    public mg(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // defpackage.fs
    public final void b(Context context, fg fgVar) {
        fi fiVar;
        fg fgVar2 = this.a;
        if (fgVar2 != null && (fiVar = this.b) != null) {
            fgVar2.t(fiVar);
        }
        this.a = fgVar;
    }

    @Override // defpackage.fs
    public final void d(fr frVar) {
        throw null;
    }

    @Override // defpackage.fs
    public final boolean e() {
        return false;
    }

    @Override // defpackage.fs
    public final boolean f(ga gaVar) {
        return false;
    }

    @Override // defpackage.fs
    public final boolean g(fi fiVar) {
        View view = this.c.i;
        if (view instanceof fk) {
            ((fk) view).a.onActionViewCollapsed();
        }
        Toolbar toolbar = this.c;
        toolbar.removeView(toolbar.i);
        Toolbar toolbar2 = this.c;
        toolbar2.removeView(toolbar2.h);
        Toolbar toolbar3 = this.c;
        toolbar3.i = null;
        int size = toolbar3.v.size();
        while (true) {
            size--;
            if (size >= 0) {
                toolbar3.addView((View) toolbar3.v.get(size));
            } else {
                toolbar3.v.clear();
                this.b = null;
                this.c.requestLayout();
                fiVar.h(false);
                this.c.u();
                return true;
            }
        }
    }

    @Override // defpackage.fs
    public final boolean h(fi fiVar) {
        Toolbar toolbar = this.c;
        if (toolbar.h == null) {
            toolbar.h = new hf(toolbar.getContext(), null, R.attr.toolbarNavigationButtonStyle);
            toolbar.h.setImageDrawable(toolbar.f);
            toolbar.h.setContentDescription(toolbar.g);
            mh mhVar = new mh();
            mhVar.a = (toolbar.n & 112) | 8388611;
            mhVar.b = 2;
            toolbar.h.setLayoutParams(mhVar);
            toolbar.h.setOnClickListener(new mf(toolbar));
        }
        ViewParent parent = this.c.h.getParent();
        Toolbar toolbar2 = this.c;
        if (parent != toolbar2) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar2.h);
            }
            Toolbar toolbar3 = this.c;
            toolbar3.addView(toolbar3.h);
        }
        this.c.i = fiVar.getActionView();
        this.b = fiVar;
        ViewParent parent2 = this.c.i.getParent();
        Toolbar toolbar4 = this.c;
        if (parent2 != toolbar4) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar4.i);
            }
            mh mhVar2 = new mh();
            Toolbar toolbar5 = this.c;
            mhVar2.a = 8388611 | (toolbar5.n & 112);
            mhVar2.b = 2;
            toolbar5.i.setLayoutParams(mhVar2);
            Toolbar toolbar6 = this.c;
            toolbar6.addView(toolbar6.i);
        }
        Toolbar toolbar7 = this.c;
        int childCount = toolbar7.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            View childAt = toolbar7.getChildAt(childCount);
            if (((mh) childAt.getLayoutParams()).b != 2 && childAt != toolbar7.a) {
                toolbar7.removeViewAt(childCount);
                toolbar7.v.add(childAt);
            }
        }
        this.c.requestLayout();
        fiVar.h(true);
        View view = this.c.i;
        if (view instanceof fk) {
            ((fk) view).a.onActionViewExpanded();
        }
        this.c.u();
        return true;
    }

    @Override // defpackage.fs
    public final void i() {
        if (this.b != null) {
            fg fgVar = this.a;
            if (fgVar != null) {
                int size = fgVar.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            g(this.b);
        }
    }

    @Override // defpackage.fs
    public final void c(fg fgVar, boolean z) {
    }
}
