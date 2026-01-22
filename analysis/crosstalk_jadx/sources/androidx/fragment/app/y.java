package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class y implements LayoutInflater.Factory2 {

    /* renamed from: e  reason: collision with root package name */
    final f0 f4536e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ m0 f4537e;

        a(m0 m0Var) {
            this.f4537e = m0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment k10 = this.f4537e.k();
            this.f4537e.m();
            w0.r((ViewGroup) k10.M.getParent(), y.this.f4536e).n();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(f0 f0Var) {
        this.f4536e = f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016d  */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        m0 w9;
        StringBuilder sb;
        String str2;
        View view2;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f4536e);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l1.c.f11544a);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(l1.c.f11545b);
        }
        int resourceId = obtainStyledAttributes.getResourceId(l1.c.f11546c, -1);
        String string = obtainStyledAttributes.getString(l1.c.f11547d);
        obtainStyledAttributes.recycle();
        if (attributeValue == null || !w.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment i02 = resourceId != -1 ? this.f4536e.i0(resourceId) : null;
        if (i02 == null && string != null) {
            i02 = this.f4536e.j0(string);
        }
        if (i02 == null && id != -1) {
            i02 = this.f4536e.i0(id);
        }
        if (i02 == null) {
            i02 = this.f4536e.u0().a(context.getClassLoader(), attributeValue);
            i02.f4216s = true;
            i02.B = resourceId != 0 ? resourceId : id;
            i02.C = id;
            i02.D = string;
            i02.f4217t = true;
            f0 f0Var = this.f4536e;
            i02.f4221x = f0Var;
            i02.f4222y = f0Var.w0();
            i02.X0(this.f4536e.w0().f(), attributeSet, i02.f4202f);
            w9 = this.f4536e.j(i02);
            if (f0.J0(2)) {
                sb = new StringBuilder();
                sb.append("Fragment ");
                sb.append(i02);
                str2 = " has been inflated via the <fragment> tag: id=0x";
                sb.append(str2);
                sb.append(Integer.toHexString(resourceId));
                Log.v("FragmentManager", sb.toString());
            }
            ViewGroup viewGroup = (ViewGroup) view;
            m1.d.i(i02, viewGroup);
            i02.L = viewGroup;
            w9.m();
            w9.j();
            view2 = i02.M;
            if (view2 != null) {
                throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
            }
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (i02.M.getTag() == null) {
                i02.M.setTag(string);
            }
            i02.M.addOnAttachStateChangeListener(new a(w9));
            return i02.M;
        } else if (i02.f4217t) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
        } else {
            i02.f4217t = true;
            f0 f0Var2 = this.f4536e;
            i02.f4221x = f0Var2;
            i02.f4222y = f0Var2.w0();
            i02.X0(this.f4536e.w0().f(), attributeSet, i02.f4202f);
            w9 = this.f4536e.w(i02);
            if (f0.J0(2)) {
                sb = new StringBuilder();
                sb.append("Retained Fragment ");
                sb.append(i02);
                str2 = " has been re-attached via the <fragment> tag: id=0x";
                sb.append(str2);
                sb.append(Integer.toHexString(resourceId));
                Log.v("FragmentManager", sb.toString());
            }
            ViewGroup viewGroup2 = (ViewGroup) view;
            m1.d.i(i02, viewGroup2);
            i02.L = viewGroup2;
            w9.m();
            w9.j();
            view2 = i02.M;
            if (view2 != null) {
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
