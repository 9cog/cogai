package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.core.view.l;
import androidx.core.view.v0;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.p;
import com.google.android.material.internal.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import r4.k;
import x0.n;
import x3.j;
import x3.k;
/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: o  reason: collision with root package name */
    private static final int f7266o = j.Widget_MaterialComponents_MaterialButtonToggleGroup;

    /* renamed from: e  reason: collision with root package name */
    private final List<c> f7267e;

    /* renamed from: f  reason: collision with root package name */
    private final e f7268f;

    /* renamed from: g  reason: collision with root package name */
    private final LinkedHashSet<d> f7269g;

    /* renamed from: h  reason: collision with root package name */
    private final Comparator<MaterialButton> f7270h;

    /* renamed from: i  reason: collision with root package name */
    private Integer[] f7271i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f7272j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f7273k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f7274l;

    /* renamed from: m  reason: collision with root package name */
    private final int f7275m;

    /* renamed from: n  reason: collision with root package name */
    private Set<Integer> f7276n;

    /* loaded from: classes.dex */
    class a implements Comparator<MaterialButton> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (compareTo != 0) {
                return compareTo;
            }
            int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return compareTo2 != 0 ? compareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    /* loaded from: classes.dex */
    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void g(View view, n nVar) {
            super.g(view, nVar);
            nVar.m0(n.f.a(0, 1, MaterialButtonToggleGroup.this.i(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: e  reason: collision with root package name */
        private static final r4.c f7279e = new r4.a(0.0f);

        /* renamed from: a  reason: collision with root package name */
        r4.c f7280a;

        /* renamed from: b  reason: collision with root package name */
        r4.c f7281b;

        /* renamed from: c  reason: collision with root package name */
        r4.c f7282c;

        /* renamed from: d  reason: collision with root package name */
        r4.c f7283d;

        c(r4.c cVar, r4.c cVar2, r4.c cVar3, r4.c cVar4) {
            this.f7280a = cVar;
            this.f7281b = cVar3;
            this.f7282c = cVar4;
            this.f7283d = cVar2;
        }

        public static c a(c cVar) {
            r4.c cVar2 = f7279e;
            return new c(cVar2, cVar.f7283d, cVar2, cVar.f7282c);
        }

        public static c b(c cVar, View view) {
            return s.g(view) ? c(cVar) : d(cVar);
        }

        public static c c(c cVar) {
            r4.c cVar2 = cVar.f7280a;
            r4.c cVar3 = cVar.f7283d;
            r4.c cVar4 = f7279e;
            return new c(cVar2, cVar3, cVar4, cVar4);
        }

        public static c d(c cVar) {
            r4.c cVar2 = f7279e;
            return new c(cVar2, cVar2, cVar.f7281b, cVar.f7282c);
        }

        public static c e(c cVar, View view) {
            return s.g(view) ? d(cVar) : c(cVar);
        }

        public static c f(c cVar) {
            r4.c cVar2 = cVar.f7280a;
            r4.c cVar3 = f7279e;
            return new c(cVar2, cVar3, cVar.f7281b, cVar3);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e implements MaterialButton.b {
        private e() {
        }

        /* synthetic */ e(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }

        @Override // com.google.android.material.button.MaterialButton.b
        public void a(MaterialButton materialButton, boolean z9) {
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, x3.b.materialButtonToggleGroupStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i10) {
        super(v4.a.c(context, attributeSet, i10, r4), attributeSet, i10);
        int i11 = f7266o;
        this.f7267e = new ArrayList();
        this.f7268f = new e(this, null);
        this.f7269g = new LinkedHashSet<>();
        this.f7270h = new a();
        this.f7272j = false;
        this.f7276n = new HashSet();
        TypedArray i12 = p.i(getContext(), attributeSet, k.f16327z2, i10, i11, new int[0]);
        setSingleSelection(i12.getBoolean(k.D2, false));
        this.f7275m = i12.getResourceId(k.B2, -1);
        this.f7274l = i12.getBoolean(k.C2, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(i12.getBoolean(k.A2, true));
        i12.recycle();
        v0.B0(this, 1);
    }

    private void c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i10 = firstVisibleChildIndex + 1; i10 < getChildCount(); i10++) {
            MaterialButton h10 = h(i10);
            int min = Math.min(h10.getStrokeWidth(), h(i10 - 1).getStrokeWidth());
            LinearLayout.LayoutParams d10 = d(h10);
            if (getOrientation() == 0) {
                l.c(d10, 0);
                l.d(d10, -min);
                d10.topMargin = 0;
            } else {
                d10.bottomMargin = 0;
                d10.topMargin = -min;
                l.d(d10, 0);
            }
            h10.setLayoutParams(d10);
        }
        n(firstVisibleChildIndex);
    }

    private LinearLayout.LayoutParams d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    private void e(int i10, boolean z9) {
        if (i10 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i10);
            return;
        }
        HashSet hashSet = new HashSet(this.f7276n);
        if (z9 && !hashSet.contains(Integer.valueOf(i10))) {
            if (this.f7273k && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i10));
        } else if (z9 || !hashSet.contains(Integer.valueOf(i10))) {
            return;
        } else {
            if (!this.f7274l || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i10));
            }
        }
        q(hashSet);
    }

    private void g(int i10, boolean z9) {
        Iterator<d> it = this.f7269g.iterator();
        while (it.hasNext()) {
            it.next().a(this, i10, z9);
        }
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (k(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (k(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && k(i11)) {
                i10++;
            }
        }
        return i10;
    }

    private MaterialButton h(int i10) {
        return (MaterialButton) getChildAt(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int i(View view) {
        if (view instanceof MaterialButton) {
            int i10 = 0;
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                if (getChildAt(i11) == view) {
                    return i10;
                }
                if ((getChildAt(i11) instanceof MaterialButton) && k(i11)) {
                    i10++;
                }
            }
            return -1;
        }
        return -1;
    }

    private c j(int i10, int i11, int i12) {
        c cVar = this.f7267e.get(i10);
        if (i11 == i12) {
            return cVar;
        }
        boolean z9 = getOrientation() == 0;
        if (i10 == i11) {
            return z9 ? c.e(cVar, this) : c.f(cVar);
        } else if (i10 == i12) {
            return z9 ? c.b(cVar, this) : c.a(cVar);
        } else {
            return null;
        }
    }

    private boolean k(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    private void n(int i10) {
        if (getChildCount() == 0 || i10 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) h(i10).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
            return;
        }
        l.c(layoutParams, 0);
        l.d(layoutParams, 0);
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
    }

    private void o(int i10, boolean z9) {
        View findViewById = findViewById(i10);
        if (findViewById instanceof MaterialButton) {
            this.f7272j = true;
            ((MaterialButton) findViewById).setChecked(z9);
            this.f7272j = false;
        }
    }

    private static void p(k.b bVar, c cVar) {
        if (cVar == null) {
            bVar.o(0.0f);
        } else {
            bVar.B(cVar.f7280a).t(cVar.f7283d).F(cVar.f7281b).x(cVar.f7282c);
        }
    }

    private void q(Set<Integer> set) {
        Set<Integer> set2 = this.f7276n;
        this.f7276n = new HashSet(set);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id = h(i10).getId();
            o(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                g(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    private void r() {
        TreeMap treeMap = new TreeMap(this.f7270h);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put(h(i10), Integer.valueOf(i10));
        }
        this.f7271i = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(v0.m());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f7268f);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    private void t() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            h(i10).setA11yClassName((this.f7273k ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i10, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        e(materialButton.getId(), materialButton.isChecked());
        r4.k shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f7267e.add(new c(shapeAppearanceModel.r(), shapeAppearanceModel.j(), shapeAppearanceModel.t(), shapeAppearanceModel.l()));
        materialButton.setEnabled(isEnabled());
        v0.r0(materialButton, new b());
    }

    public void b(d dVar) {
        this.f7269g.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        r();
        super.dispatchDraw(canvas);
    }

    public void f() {
        q(new HashSet());
    }

    public int getCheckedButtonId() {
        if (!this.f7273k || this.f7276n.isEmpty()) {
            return -1;
        }
        return this.f7276n.iterator().next().intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id = h(i10).getId();
            if (this.f7276n.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.f7271i;
        if (numArr == null || i11 >= numArr.length) {
            Log.w("MButtonToggleGroup", "Child order wasn't updated");
            return i11;
        }
        return numArr[i11].intValue();
    }

    public boolean l() {
        return this.f7273k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(MaterialButton materialButton, boolean z9) {
        if (this.f7272j) {
            return;
        }
        e(materialButton.getId(), z9);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f7275m;
        if (i10 != -1) {
            q(Collections.singleton(Integer.valueOf(i10)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        n.J0(accessibilityNodeInfo).l0(n.e.a(1, getVisibleButtonCount(), false, l() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        s();
        c();
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f7267e.remove(indexOfChild);
        }
        s();
        c();
    }

    void s() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i10 = 0; i10 < childCount; i10++) {
            MaterialButton h10 = h(i10);
            if (h10.getVisibility() != 8) {
                k.b v9 = h10.getShapeAppearanceModel().v();
                p(v9, j(i10, firstVisibleChildIndex, lastVisibleChildIndex));
                h10.setShapeAppearanceModel(v9.m());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z9) {
        super.setEnabled(z9);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            h(i10).setEnabled(z9);
        }
    }

    public void setSelectionRequired(boolean z9) {
        this.f7274l = z9;
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }

    public void setSingleSelection(boolean z9) {
        if (this.f7273k != z9) {
            this.f7273k = z9;
            f();
        }
        t();
    }
}
