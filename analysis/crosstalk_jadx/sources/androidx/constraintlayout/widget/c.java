package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
/* loaded from: classes.dex */
public abstract class c extends View {

    /* renamed from: e  reason: collision with root package name */
    protected int[] f2743e;

    /* renamed from: f  reason: collision with root package name */
    protected int f2744f;

    /* renamed from: g  reason: collision with root package name */
    protected Context f2745g;

    /* renamed from: h  reason: collision with root package name */
    protected p0.i f2746h;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f2747i;

    /* renamed from: j  reason: collision with root package name */
    protected String f2748j;

    /* renamed from: k  reason: collision with root package name */
    private View[] f2749k;

    /* renamed from: l  reason: collision with root package name */
    private HashMap<Integer, String> f2750l;

    public c(Context context) {
        super(context);
        this.f2743e = new int[32];
        this.f2747i = false;
        this.f2749k = null;
        this.f2750l = new HashMap<>();
        this.f2745g = context;
        g(null);
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2743e = new int[32];
        this.f2747i = false;
        this.f2749k = null;
        this.f2750l = new HashMap<>();
        this.f2745g = context;
        g(attributeSet);
    }

    private void a(String str) {
        if (str == null || str.length() == 0 || this.f2745g == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
            ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
        }
        int f10 = f(trim);
        if (f10 != 0) {
            this.f2750l.put(Integer.valueOf(f10), trim);
            b(f10);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
    }

    private void b(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f2744f + 1;
        int[] iArr = this.f2743e;
        if (i11 > iArr.length) {
            this.f2743e = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f2743e;
        int i12 = this.f2744f;
        iArr2[i12] = i10;
        this.f2744f = i12 + 1;
    }

    private int e(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        if (str == null || constraintLayout == null || (resources = this.f2745g.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                String str2 = null;
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int f(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i10 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object f10 = constraintLayout.f(0, str);
            if (f10 instanceof Integer) {
                i10 = ((Integer) f10).intValue();
            }
        }
        if (i10 == 0 && constraintLayout != null) {
            i10 = e(constraintLayout, str);
        }
        if (i10 == 0) {
            try {
                i10 = j.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i10 == 0 ? this.f2745g.getResources().getIdentifier(str, "id", this.f2745g.getPackageName()) : i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        d((ConstraintLayout) parent);
    }

    protected void d(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f2744f; i10++) {
            View h10 = constraintLayout.h(this.f2743e[i10]);
            if (h10 != null) {
                h10.setVisibility(visibility);
                if (elevation > 0.0f) {
                    h10.setTranslationZ(h10.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, k.f2858a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == k.f2991t1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f2748j = string;
                    setIds(string);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f2743e, this.f2744f);
    }

    public void h(p0.e eVar, boolean z9) {
    }

    public void i(ConstraintLayout constraintLayout) {
    }

    public void j(ConstraintLayout constraintLayout) {
    }

    public void k(ConstraintLayout constraintLayout) {
    }

    public void l(ConstraintLayout constraintLayout) {
        String str;
        int e10;
        if (isInEditMode()) {
            setIds(this.f2748j);
        }
        p0.i iVar = this.f2746h;
        if (iVar == null) {
            return;
        }
        iVar.b();
        for (int i10 = 0; i10 < this.f2744f; i10++) {
            int i11 = this.f2743e[i10];
            View h10 = constraintLayout.h(i11);
            if (h10 == null && (e10 = e(constraintLayout, (str = this.f2750l.get(Integer.valueOf(i11))))) != 0) {
                this.f2743e[i10] = e10;
                this.f2750l.put(Integer.valueOf(e10), str);
                h10 = constraintLayout.h(e10);
            }
            if (h10 != null) {
                this.f2746h.a(constraintLayout.i(h10));
            }
        }
        this.f2746h.c(constraintLayout.f2661g);
    }

    public void m() {
        if (this.f2746h == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f2709n0 = (p0.e) this.f2746h;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f2748j;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f2747i) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setIds(String str) {
        this.f2748j = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f2744f = 0;
        while (true) {
            int indexOf = str.indexOf(44, i10);
            if (indexOf == -1) {
                a(str.substring(i10));
                return;
            } else {
                a(str.substring(i10, indexOf));
                i10 = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f2748j = null;
        this.f2744f = 0;
        for (int i10 : iArr) {
            b(i10);
        }
    }
}
