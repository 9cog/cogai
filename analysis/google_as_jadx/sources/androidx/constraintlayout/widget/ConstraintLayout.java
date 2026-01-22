package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.libraries.barhopper.Barcode;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    final SparseArray a;
    public final ArrayList b;
    protected final rj c;
    protected boolean d;
    public int e;
    public HashMap f;
    final si g;
    private int h;
    private int i;
    private int j;
    private int k;
    private sr l;
    private int m;
    private final SparseArray n;

    public ConstraintLayout(Context context) {
        super(context);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new rj();
        this.h = 0;
        this.i = 0;
        this.j = Integer.MAX_VALUE;
        this.k = Integer.MAX_VALUE;
        this.d = true;
        this.e = 257;
        this.l = null;
        this.m = -1;
        this.f = new HashMap();
        this.n = new SparseArray();
        this.g = new si(this, this);
        d(null, 0, 0);
    }

    private final void d(AttributeSet attributeSet, int i, int i2) {
        rj rjVar = this.c;
        rjVar.ag = this;
        si siVar = this.g;
        rjVar.aG = siVar;
        rjVar.a.g = siVar;
        this.a.put(getId(), this);
        this.l = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, sv.b, i, i2);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == 16) {
                    this.h = obtainStyledAttributes.getDimensionPixelOffset(16, this.h);
                } else if (index == 17) {
                    this.i = obtainStyledAttributes.getDimensionPixelOffset(17, this.i);
                } else if (index == 14) {
                    this.j = obtainStyledAttributes.getDimensionPixelOffset(14, this.j);
                } else if (index == 15) {
                    this.k = obtainStyledAttributes.getDimensionPixelOffset(15, this.k);
                } else if (index == 113) {
                    this.e = obtainStyledAttributes.getInt(113, this.e);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(56, 0);
                    if (resourceId != 0) {
                        try {
                            ta.s(getContext(), resourceId, new SparseArray(), new SparseArray());
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(34, 0);
                    try {
                        sr srVar = new sr();
                        this.l = srVar;
                        srVar.c(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.l = null;
                    }
                    this.m = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.c.U(this.e);
    }

    private final void e() {
        this.d = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0729  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        ri riVar;
        int i4;
        ri riVar2;
        int i5;
        ri riVar3;
        int i6;
        float f2;
        sh shVar;
        float f3;
        float f4;
        int i7;
        int i8;
        int i9;
        float parseFloat;
        int i10;
        Object obj;
        rm rmVar;
        ri b;
        String str;
        int d;
        String str2;
        int i11;
        boolean z2;
        int i12;
        int i13;
        String str3;
        int i14;
        int i15;
        int i16;
        ri riVar4;
        String str4;
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            ri b2 = b(getChildAt(i17));
            if (b2 != null) {
                b2.s();
            }
        }
        int i18 = -1;
        if (isInEditMode) {
            for (int i19 = 0; i19 < childCount; i19++) {
                View childAt = getChildAt(i19);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    int id = childAt.getId();
                    Integer valueOf = Integer.valueOf(id);
                    if (resourceName instanceof String) {
                        if (this.f == null) {
                            this.f = new HashMap();
                        }
                        int indexOf = resourceName.indexOf("/");
                        if (indexOf != -1) {
                            str4 = resourceName.substring(indexOf + 1);
                        } else {
                            str4 = resourceName;
                        }
                        valueOf.getClass();
                        this.f.put(str4, Integer.valueOf(id));
                    }
                    int indexOf2 = resourceName.indexOf(47);
                    if (indexOf2 != -1) {
                        resourceName = resourceName.substring(indexOf2 + 1);
                    }
                    int id2 = childAt.getId();
                    if (id2 == 0) {
                        riVar4 = this.c;
                    } else {
                        View view = (View) this.a.get(id2);
                        if (view == null && (view = findViewById(id2)) != null && view != this && view.getParent() == this) {
                            onViewAdded(view);
                        }
                        if (view == this) {
                            riVar4 = this.c;
                        } else if (view == null) {
                            riVar4 = null;
                        } else {
                            riVar4 = ((sh) view.getLayoutParams()).av;
                        }
                    }
                    riVar4.ai = resourceName;
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.m != -1) {
            for (int i20 = 0; i20 < childCount; i20++) {
                View childAt2 = getChildAt(i20);
                if (childAt2.getId() == this.m && (childAt2 instanceof ss)) {
                    ss ssVar = (ss) childAt2;
                    throw null;
                }
            }
        }
        sr srVar = this.l;
        int i21 = 1;
        if (srVar != null) {
            int childCount2 = getChildCount();
            HashSet hashSet = new HashSet(srVar.b.keySet());
            int i22 = 0;
            while (i22 < childCount2) {
                View childAt3 = getChildAt(i22);
                int id3 = childAt3.getId();
                HashMap hashMap = srVar.b;
                Integer valueOf2 = Integer.valueOf(id3);
                if (!hashMap.containsKey(valueOf2)) {
                    try {
                        str2 = childAt3.getContext().getResources().getResourceEntryName(childAt3.getId());
                    } catch (Exception unused2) {
                        str2 = "UNKNOWN";
                    }
                    Log.w("ConstraintSet", "id unknown ".concat(String.valueOf(str2)));
                } else if (id3 != i18) {
                    if (id3 != i18 && srVar.b.containsKey(valueOf2)) {
                        hashSet.remove(valueOf2);
                        sm smVar = (sm) srVar.b.get(valueOf2);
                        if (smVar != null) {
                            if (childAt3 instanceof sd) {
                                smVar.d.aj = i21;
                                sd sdVar = (sd) childAt3;
                                sdVar.setId(id3);
                                sn snVar = smVar.d;
                                sdVar.a = snVar.ah;
                                sdVar.b(snVar.ai);
                                sn snVar2 = smVar.d;
                                sdVar.b.b = snVar2.ap;
                                int[] iArr = snVar2.ak;
                                if (iArr != null) {
                                    sdVar.e(iArr);
                                } else {
                                    String str5 = snVar2.al;
                                    if (str5 != null) {
                                        snVar2.ak = sr.g(sdVar, str5);
                                        sdVar.e(smVar.d.ak);
                                    }
                                }
                            }
                            sh shVar2 = (sh) childAt3.getLayoutParams();
                            shVar2.a();
                            smVar.a(shVar2);
                            HashMap hashMap2 = smVar.f;
                            Class<?> cls = childAt3.getClass();
                            for (String str6 : hashMap2.keySet()) {
                                boolean z3 = isInEditMode;
                                se seVar = (se) hashMap2.get(str6);
                                HashMap hashMap3 = hashMap2;
                                if (!seVar.a) {
                                    i13 = childCount;
                                    str3 = "set".concat(String.valueOf(str6));
                                } else {
                                    i13 = childCount;
                                    str3 = str6;
                                }
                                try {
                                    i15 = seVar.h;
                                    i16 = i15 - 1;
                                } catch (IllegalAccessException e) {
                                    e = e;
                                    i14 = childCount2;
                                } catch (NoSuchMethodException e2) {
                                    e = e2;
                                    i14 = childCount2;
                                } catch (InvocationTargetException e3) {
                                    e = e3;
                                    i14 = childCount2;
                                }
                                if (i15 != 0) {
                                    switch (i16) {
                                        case 0:
                                            i14 = childCount2;
                                            cls.getMethod(str3, Integer.TYPE).invoke(childAt3, Integer.valueOf(seVar.c));
                                            isInEditMode = z3;
                                            hashMap2 = hashMap3;
                                            childCount = i13;
                                            childCount2 = i14;
                                            break;
                                        case 1:
                                            i14 = childCount2;
                                            cls.getMethod(str3, Float.TYPE).invoke(childAt3, Float.valueOf(seVar.d));
                                            isInEditMode = z3;
                                            hashMap2 = hashMap3;
                                            childCount = i13;
                                            childCount2 = i14;
                                            break;
                                        case 2:
                                            i14 = childCount2;
                                            cls.getMethod(str3, Integer.TYPE).invoke(childAt3, Integer.valueOf(seVar.g));
                                            isInEditMode = z3;
                                            hashMap2 = hashMap3;
                                            childCount = i13;
                                            childCount2 = i14;
                                            break;
                                        case 3:
                                            Method method = cls.getMethod(str3, Drawable.class);
                                            i14 = childCount2;
                                            try {
                                                ColorDrawable colorDrawable = new ColorDrawable();
                                                colorDrawable.setColor(seVar.g);
                                                method.invoke(childAt3, colorDrawable);
                                            } catch (IllegalAccessException e4) {
                                                e = e4;
                                                Log.e("TransitionLayout", " Custom Attribute \"" + str6 + "\" not found on " + cls.getName(), e);
                                                isInEditMode = z3;
                                                hashMap2 = hashMap3;
                                                childCount = i13;
                                                childCount2 = i14;
                                            } catch (NoSuchMethodException e5) {
                                                e = e5;
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + str3, e);
                                                isInEditMode = z3;
                                                hashMap2 = hashMap3;
                                                childCount = i13;
                                                childCount2 = i14;
                                            } catch (InvocationTargetException e6) {
                                                e = e6;
                                                Log.e("TransitionLayout", " Custom Attribute \"" + str6 + "\" not found on " + cls.getName(), e);
                                                isInEditMode = z3;
                                                hashMap2 = hashMap3;
                                                childCount = i13;
                                                childCount2 = i14;
                                            }
                                            isInEditMode = z3;
                                            hashMap2 = hashMap3;
                                            childCount = i13;
                                            childCount2 = i14;
                                        case 4:
                                            cls.getMethod(str3, CharSequence.class).invoke(childAt3, seVar.e);
                                            isInEditMode = z3;
                                            hashMap2 = hashMap3;
                                            childCount = i13;
                                            break;
                                        case Barcode.PRODUCT /* 5 */:
                                            cls.getMethod(str3, Boolean.TYPE).invoke(childAt3, Boolean.valueOf(seVar.f));
                                            isInEditMode = z3;
                                            hashMap2 = hashMap3;
                                            childCount = i13;
                                            break;
                                        case Barcode.SMS /* 6 */:
                                            cls.getMethod(str3, Float.TYPE).invoke(childAt3, Float.valueOf(seVar.d));
                                            isInEditMode = z3;
                                            hashMap2 = hashMap3;
                                            childCount = i13;
                                            break;
                                        case Barcode.TEXT /* 7 */:
                                            cls.getMethod(str3, Integer.TYPE).invoke(childAt3, Integer.valueOf(seVar.c));
                                            isInEditMode = z3;
                                            hashMap2 = hashMap3;
                                            childCount = i13;
                                            break;
                                        default:
                                            isInEditMode = z3;
                                            hashMap2 = hashMap3;
                                            childCount = i13;
                                            break;
                                    }
                                } else {
                                    i14 = childCount2;
                                    throw null;
                                }
                            }
                            i11 = childCount2;
                            z2 = isInEditMode;
                            i12 = childCount;
                            childAt3.setLayoutParams(shVar2);
                            sp spVar = smVar.b;
                            if (spVar.c == 0) {
                                childAt3.setVisibility(spVar.b);
                            }
                            childAt3.setAlpha(smVar.b.d);
                            childAt3.setRotation(smVar.e.c);
                            childAt3.setRotationX(smVar.e.d);
                            childAt3.setRotationY(smVar.e.e);
                            childAt3.setScaleX(smVar.e.f);
                            childAt3.setScaleY(smVar.e.g);
                            sq sqVar = smVar.e;
                            if (sqVar.j != -1) {
                                View findViewById = ((View) childAt3.getParent()).findViewById(smVar.e.j);
                                if (findViewById != null) {
                                    int top = findViewById.getTop() + findViewById.getBottom();
                                    float left = findViewById.getLeft() + findViewById.getRight();
                                    float f5 = top;
                                    if (childAt3.getRight() - childAt3.getLeft() > 0 && childAt3.getBottom() - childAt3.getTop() > 0) {
                                        childAt3.setPivotX((left / 2.0f) - childAt3.getLeft());
                                        childAt3.setPivotY((f5 / 2.0f) - childAt3.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(sqVar.h)) {
                                    childAt3.setPivotX(smVar.e.h);
                                }
                                if (!Float.isNaN(smVar.e.i)) {
                                    childAt3.setPivotY(smVar.e.i);
                                }
                            }
                            childAt3.setTranslationX(smVar.e.k);
                            childAt3.setTranslationY(smVar.e.l);
                            childAt3.setTranslationZ(smVar.e.m);
                            sq sqVar2 = smVar.e;
                            if (sqVar2.n) {
                                childAt3.setElevation(sqVar2.o);
                            }
                            i22++;
                            isInEditMode = z2;
                            childCount = i12;
                            childCount2 = i11;
                            i18 = -1;
                            i21 = 1;
                        }
                    }
                } else {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                i11 = childCount2;
                z2 = isInEditMode;
                i12 = childCount;
                i22++;
                isInEditMode = z2;
                childCount = i12;
                childCount2 = i11;
                i18 = -1;
                i21 = 1;
            }
            int i23 = childCount2;
            z = isInEditMode;
            i = childCount;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                sm smVar2 = (sm) srVar.b.get(num);
                if (smVar2 != null) {
                    if (smVar2.d.aj == 1) {
                        sd sdVar2 = new sd(getContext());
                        sdVar2.setId(num.intValue());
                        sn snVar3 = smVar2.d;
                        int[] iArr2 = snVar3.ak;
                        if (iArr2 != null) {
                            sdVar2.e(iArr2);
                        } else {
                            String str7 = snVar3.al;
                            if (str7 != null) {
                                snVar3.ak = sr.g(sdVar2, str7);
                                sdVar2.e(smVar2.d.ak);
                            }
                        }
                        sn snVar4 = smVar2.d;
                        sdVar2.a = snVar4.ah;
                        sdVar2.b(snVar4.ai);
                        sh shVar3 = new sh();
                        sdVar2.f();
                        smVar2.a(shVar3);
                        addView(sdVar2, shVar3);
                    }
                    if (smVar2.d.b) {
                        Guideline guideline = new Guideline(getContext());
                        guideline.setId(num.intValue());
                        sh shVar4 = new sh();
                        smVar2.a(shVar4);
                        addView(guideline, shVar4);
                    }
                }
            }
            for (int i24 = 0; i24 < i23; i24++) {
                View childAt4 = getChildAt(i24);
                if (childAt4 instanceof sf) {
                    sf sfVar = (sf) childAt4;
                }
            }
        } else {
            z = isInEditMode;
            i = childCount;
        }
        this.c.aI.clear();
        int size = this.b.size();
        if (size > 0) {
            for (int i25 = 0; i25 < size; i25++) {
                sf sfVar2 = (sf) this.b.get(i25);
                if (sfVar2.isInEditMode()) {
                    String str8 = sfVar2.f;
                    obj = null;
                    sfVar2.f = null;
                } else {
                    obj = null;
                }
                rm rmVar2 = sfVar2.h;
                if (rmVar2 != null) {
                    rmVar2.as = 0;
                    Arrays.fill(rmVar2.ar, obj);
                    for (int i26 = 0; i26 < sfVar2.d; i26++) {
                        int i27 = sfVar2.c[i26];
                        View a = a(i27);
                        if (a == null && (d = sfVar2.d(this, (str = (String) sfVar2.g.get(Integer.valueOf(i27))))) != 0) {
                            sfVar2.c[i26] = d;
                            sfVar2.g.put(Integer.valueOf(d), str);
                            a = a(d);
                        }
                        if (a != null && (b = b(a)) != (rmVar = sfVar2.h) && b != null) {
                            int i28 = rmVar.as + 1;
                            ri[] riVarArr = rmVar.ar;
                            int length = riVarArr.length;
                            if (i28 > length) {
                                rmVar.ar = (ri[]) Arrays.copyOf(riVarArr, length + length);
                            }
                            ri[] riVarArr2 = rmVar.ar;
                            int i29 = rmVar.as;
                            riVarArr2[i29] = b;
                            rmVar.as = i29 + 1;
                        }
                    }
                    rm rmVar3 = sfVar2.h;
                }
            }
        }
        int i30 = i;
        for (int i31 = 0; i31 < i30; i31++) {
            View childAt5 = getChildAt(i31);
            if (childAt5 instanceof st) {
                st stVar = (st) childAt5;
                throw null;
            }
        }
        this.n.clear();
        this.n.put(0, this.c);
        this.n.put(getId(), this.c);
        for (int i32 = 0; i32 < i30; i32++) {
            View childAt6 = getChildAt(i32);
            this.n.put(childAt6.getId(), b(childAt6));
        }
        for (int i33 = 0; i33 < i30; i33++) {
            View childAt7 = getChildAt(i33);
            ri b3 = b(childAt7);
            if (b3 != null) {
                sh shVar5 = (sh) childAt7.getLayoutParams();
                rj rjVar = this.c;
                rjVar.aI.add(b3);
                ri riVar5 = b3.U;
                if (riVar5 != null) {
                    ((rp) riVar5).Y(b3);
                }
                b3.U = rjVar;
                SparseArray sparseArray = this.n;
                shVar5.a();
                shVar5.aw = false;
                b3.ah = childAt7.getVisibility();
                boolean z4 = shVar5.aj;
                b3.ag = childAt7;
                if (childAt7 instanceof sf) {
                    ((sf) childAt7).a(b3, this.c.c);
                }
                if (shVar5.ah) {
                    rl rlVar = (rl) b3;
                    int i34 = shVar5.as;
                    int i35 = shVar5.at;
                    float f6 = shVar5.au;
                    int i36 = (f6 > (-1.0f) ? 1 : (f6 == (-1.0f) ? 0 : -1));
                    if (i36 != 0) {
                        if (i36 > 0) {
                            rlVar.a = f6;
                            i10 = -1;
                            rlVar.b = -1;
                            rlVar.c = i10;
                        }
                    } else {
                        i10 = -1;
                        if (i34 != -1) {
                            if (i34 >= 0) {
                                rlVar.a = -1.0f;
                                rlVar.b = i34;
                                rlVar.c = i10;
                            }
                        } else if (i35 != -1 && i35 >= 0) {
                            rlVar.a = -1.0f;
                            rlVar.b = -1;
                            rlVar.c = i35;
                        }
                    }
                } else {
                    int i37 = shVar5.al;
                    int i38 = shVar5.am;
                    int i39 = shVar5.an;
                    int i40 = shVar5.ao;
                    int i41 = shVar5.ap;
                    int i42 = shVar5.aq;
                    float f7 = shVar5.ar;
                    int i43 = shVar5.p;
                    if (i43 != -1) {
                        ri riVar6 = (ri) sparseArray.get(i43);
                        if (riVar6 != null) {
                            float f8 = shVar5.r;
                            b3.O(7, riVar6, 7, shVar5.q, 0);
                            b3.E = f8;
                            f3 = 0.0f;
                            shVar = shVar5;
                        } else {
                            shVar = shVar5;
                            f3 = 0.0f;
                        }
                    } else {
                        if (i37 != -1) {
                            ri riVar7 = (ri) sparseArray.get(i37);
                            if (riVar7 != null) {
                                f = f7;
                                i2 = i42;
                                b3.O(2, riVar7, 2, shVar5.leftMargin, i41);
                            } else {
                                f = f7;
                                i2 = i42;
                            }
                        } else {
                            f = f7;
                            i2 = i42;
                            if (i38 != -1) {
                                ri riVar8 = (ri) sparseArray.get(i38);
                                if (riVar8 != null) {
                                    b3.O(2, riVar8, 4, shVar5.leftMargin, i41);
                                }
                            } else {
                                i3 = -1;
                                if (i39 == i3) {
                                    ri riVar9 = (ri) sparseArray.get(i39);
                                    if (riVar9 != null) {
                                        b3.O(4, riVar9, 2, shVar5.rightMargin, i2);
                                    }
                                } else if (i40 != i3 && (riVar = (ri) sparseArray.get(i40)) != null) {
                                    b3.O(4, riVar, 4, shVar5.rightMargin, i2);
                                }
                                i4 = shVar5.i;
                                if (i4 == -1) {
                                    ri riVar10 = (ri) sparseArray.get(i4);
                                    if (riVar10 != null) {
                                        b3.O(3, riVar10, 3, shVar5.topMargin, shVar5.x);
                                    }
                                } else {
                                    int i44 = shVar5.j;
                                    if (i44 != -1 && (riVar2 = (ri) sparseArray.get(i44)) != null) {
                                        b3.O(3, riVar2, 5, shVar5.topMargin, shVar5.x);
                                    }
                                }
                                i5 = shVar5.k;
                                if (i5 == -1) {
                                    ri riVar11 = (ri) sparseArray.get(i5);
                                    if (riVar11 != null) {
                                        b3.O(5, riVar11, 3, shVar5.bottomMargin, shVar5.z);
                                    }
                                } else {
                                    int i45 = shVar5.l;
                                    if (i45 != -1 && (riVar3 = (ri) sparseArray.get(i45)) != null) {
                                        b3.O(5, riVar3, 5, shVar5.bottomMargin, shVar5.z);
                                    }
                                }
                                i6 = shVar5.m;
                                if (i6 == -1) {
                                    f2 = f;
                                    shVar = shVar5;
                                    g(b3, shVar5, sparseArray, i6, 6);
                                } else {
                                    f2 = f;
                                    shVar = shVar5;
                                    int i46 = shVar.n;
                                    if (i46 != -1) {
                                        g(b3, shVar, sparseArray, i46, 3);
                                    } else {
                                        int i47 = shVar.o;
                                        if (i47 != -1) {
                                            g(b3, shVar, sparseArray, i47, 5);
                                        }
                                    }
                                }
                                f3 = 0.0f;
                                if (f2 >= 0.0f) {
                                    b3.ae = f2;
                                }
                                f4 = shVar.H;
                                if (f4 >= 0.0f) {
                                    b3.af = f4;
                                }
                            }
                        }
                        i3 = -1;
                        if (i39 == i3) {
                        }
                        i4 = shVar5.i;
                        if (i4 == -1) {
                        }
                        i5 = shVar5.k;
                        if (i5 == -1) {
                        }
                        i6 = shVar5.m;
                        if (i6 == -1) {
                        }
                        f3 = 0.0f;
                        if (f2 >= 0.0f) {
                        }
                        f4 = shVar.H;
                        if (f4 >= 0.0f) {
                        }
                    }
                    if (z) {
                        int i48 = shVar.X;
                        if (i48 == -1) {
                            if (shVar.Y != -1) {
                                i48 = -1;
                            }
                        }
                        int i49 = shVar.Y;
                        b3.Z = i48;
                        b3.aa = i49;
                    }
                    if (!shVar.ae) {
                        if (shVar.width == -1) {
                            if (shVar.aa) {
                                b3.P(3);
                            } else {
                                b3.P(4);
                            }
                            b3.K(2).f = shVar.leftMargin;
                            b3.K(4).f = shVar.rightMargin;
                        } else {
                            b3.P(3);
                            b3.C(0);
                        }
                    } else {
                        b3.P(1);
                        b3.C(shVar.width);
                        if (shVar.width == -2) {
                            b3.P(2);
                        }
                    }
                    if (!shVar.af) {
                        i7 = -1;
                        if (shVar.height == -1) {
                            if (shVar.ab) {
                                b3.Q(3);
                            } else {
                                b3.Q(4);
                            }
                            b3.K(3).f = shVar.topMargin;
                            b3.K(5).f = shVar.bottomMargin;
                        } else {
                            b3.Q(3);
                            b3.x(0);
                        }
                    } else {
                        i7 = -1;
                        b3.Q(1);
                        b3.x(shVar.height);
                        if (shVar.height == -2) {
                            b3.Q(2);
                        }
                    }
                    String str9 = shVar.I;
                    if (str9 != null && str9.length() != 0) {
                        int length2 = str9.length();
                        int indexOf3 = str9.indexOf(44);
                        if (indexOf3 > 0 && indexOf3 < length2 - 1) {
                            String substring = str9.substring(0, indexOf3);
                            if (substring.equalsIgnoreCase("W")) {
                                i8 = 0;
                            } else if (substring.equalsIgnoreCase("H")) {
                                i8 = 1;
                            } else {
                                i8 = i7;
                            }
                            i9 = indexOf3 + 1;
                        } else {
                            i8 = i7;
                            i9 = 0;
                        }
                        int indexOf4 = str9.indexOf(58);
                        if (indexOf4 >= 0 && indexOf4 < length2 - 1) {
                            String substring2 = str9.substring(i9, indexOf4);
                            String substring3 = str9.substring(indexOf4 + 1);
                            if (substring2.length() > 0 && substring3.length() > 0) {
                                try {
                                    float parseFloat2 = Float.parseFloat(substring2);
                                    float parseFloat3 = Float.parseFloat(substring3);
                                    if (parseFloat2 > f3 && parseFloat3 > f3) {
                                        if (i8 == 1) {
                                            parseFloat = Math.abs(parseFloat3 / parseFloat2);
                                        } else {
                                            parseFloat = Math.abs(parseFloat2 / parseFloat3);
                                        }
                                    }
                                } catch (NumberFormatException unused3) {
                                }
                            }
                            parseFloat = f3;
                        } else {
                            String substring4 = str9.substring(i9);
                            if (substring4.length() > 0) {
                                parseFloat = Float.parseFloat(substring4);
                            }
                            parseFloat = f3;
                        }
                        if (parseFloat > f3) {
                            b3.X = parseFloat;
                            b3.Y = i8;
                        }
                    } else {
                        b3.X = f3;
                    }
                    float f9 = shVar.L;
                    float[] fArr = b3.al;
                    fArr[0] = f9;
                    fArr[1] = shVar.M;
                    b3.aj = shVar.N;
                    b3.ak = shVar.O;
                    int i50 = shVar.ad;
                    if (i50 >= 0 && i50 <= 3) {
                        b3.r = i50;
                    }
                    int i51 = shVar.P;
                    int i52 = shVar.R;
                    int i53 = shVar.T;
                    float f10 = shVar.V;
                    b3.s = i51;
                    b3.v = i52;
                    if (i53 == Integer.MAX_VALUE) {
                        i53 = 0;
                    }
                    b3.w = i53;
                    b3.x = f10;
                    if (f10 > f3 && f10 < 1.0f && i51 == 0) {
                        b3.s = 2;
                    }
                    int i54 = shVar.Q;
                    int i55 = shVar.S;
                    int i56 = shVar.U;
                    float f11 = shVar.W;
                    b3.t = i54;
                    b3.y = i55;
                    if (i56 == Integer.MAX_VALUE) {
                        i56 = 0;
                    }
                    b3.z = i56;
                    b3.A = f11;
                    if (f11 > f3 && f11 < 1.0f && i54 == 0) {
                        b3.t = 2;
                    }
                }
            }
        }
    }

    private final void g(ri riVar, sh shVar, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.a.get(i);
        ri riVar2 = (ri) sparseArray.get(i);
        if (riVar2 != null && view != null && (view.getLayoutParams() instanceof sh)) {
            shVar.ag = true;
            if (i2 == 6) {
                sh shVar2 = (sh) view.getLayoutParams();
                shVar2.ag = true;
                shVar2.av.F = true;
            }
            riVar.K(6).j(riVar2.K(i2), shVar.D, shVar.C);
            riVar.F = true;
            riVar.K(3).d();
            riVar.K(5).d();
        }
    }

    public final View a(int i) {
        return (View) this.a.get(i);
    }

    public final ri b(View view) {
        if (view == this) {
            return this.c;
        }
        if (view != null) {
            if (view.getLayoutParams() instanceof sh) {
                return ((sh) view.getLayoutParams()).av;
            }
            view.setLayoutParams(new sh(view.getLayoutParams()));
            if (view.getLayoutParams() instanceof sh) {
                return ((sh) view.getLayoutParams()).av;
            }
            return null;
        }
        return null;
    }

    protected final boolean c() {
        if ((getContext().getApplicationInfo().flags & 4194304) != 0 && getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof sh;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                sf sfVar = (sf) this.b.get(i);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        int i3 = (int) ((parseInt2 / 1920.0f) * height);
                        int i4 = (int) ((parseInt / 1080.0f) * width);
                        float f = ((int) ((parseInt3 / 1080.0f) * width)) + i4;
                        float f2 = i4;
                        float f3 = i3;
                        canvas.drawLine(f2, f3, f, f3, paint);
                        float parseInt4 = i3 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f, f3, f, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f2, parseInt4, paint);
                        canvas.drawLine(f2, parseInt4, f2, f3, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f2, f3, f, parseInt4, paint);
                        canvas.drawLine(f2, parseInt4, f, f3, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        e();
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    protected final /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new sh();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new sh(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            sh shVar = (sh) childAt.getLayoutParams();
            ri riVar = shVar.av;
            if (childAt.getVisibility() == 8 && !shVar.ah && !shVar.ai) {
                boolean z2 = shVar.ak;
                if (!isInEditMode) {
                    continue;
                }
            }
            boolean z3 = shVar.aj;
            int k = riVar.k();
            int l = riVar.l();
            childAt.layout(k, l, riVar.j() + k, riVar.h() + l);
            if (childAt instanceof st) {
                st stVar = (st) childAt;
                throw null;
            }
        }
        int size = this.b.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                sf sfVar = (sf) this.b.get(i6);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int size;
        boolean b;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i9;
        int size2;
        int i10;
        rj rjVar;
        int i11;
        rj rjVar2;
        si siVar;
        int i12;
        boolean z6;
        int i13;
        boolean z7;
        rz rzVar;
        sa saVar;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        int i14;
        boolean z12;
        int i15;
        boolean z13;
        boolean z14;
        int i16;
        int i17;
        boolean z15;
        int size3;
        int i18;
        int size4;
        int i19;
        boolean z16;
        ArrayList arrayList;
        boolean z17;
        if (!this.d) {
            int childCount = getChildCount();
            int i20 = 0;
            while (true) {
                if (i20 >= childCount) {
                    break;
                } else if (getChildAt(i20).isLayoutRequested()) {
                    this.d = true;
                    break;
                } else {
                    i20++;
                }
            }
        }
        this.c.c = c();
        if (this.d) {
            this.d = false;
            int childCount2 = getChildCount();
            int i21 = 0;
            while (true) {
                if (i21 >= childCount2) {
                    break;
                } else if (getChildAt(i21).isLayoutRequested()) {
                    f();
                    rj rjVar3 = this.c;
                    rjVar3.aH.Y(rjVar3);
                    break;
                } else {
                    i21++;
                }
            }
        }
        rj rjVar4 = this.c;
        qz qzVar = rjVar4.d;
        int i22 = this.e;
        int mode = View.MeasureSpec.getMode(i);
        int size5 = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size6 = View.MeasureSpec.getSize(i2);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i23 = max + max2;
        int max3 = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int max4 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        if (max4 > 0) {
            max3 = max4;
        }
        si siVar2 = this.g;
        siVar2.b = max;
        siVar2.c = max2;
        siVar2.d = max3;
        siVar2.e = i23;
        siVar2.f = i;
        siVar2.g = i2;
        int max5 = Math.max(0, getPaddingStart());
        int max6 = Math.max(0, getPaddingEnd());
        if (max5 <= 0 && max6 <= 0) {
            max5 = Math.max(0, getPaddingLeft());
        } else if (c()) {
            max5 = max6;
        }
        int i24 = size5 - max3;
        int i25 = size6 - i23;
        si siVar3 = this.g;
        int i26 = siVar3.e;
        int i27 = siVar3.d;
        int childCount3 = getChildCount();
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    i3 = 0;
                } else {
                    i3 = Math.min(this.j - i27, i24);
                }
                i4 = 1;
            } else {
                if (childCount3 == 0) {
                    childCount3 = 0;
                    i3 = Math.max(0, this.h);
                } else {
                    i3 = 0;
                }
                i4 = 2;
            }
        } else if (childCount3 == 0) {
            i3 = Math.max(0, this.h);
            i4 = 2;
            childCount3 = 0;
        } else {
            i3 = i24;
            i4 = 2;
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                if (mode2 != 1073741824) {
                    i6 = 1;
                    i5 = 0;
                } else {
                    i5 = Math.min(this.k - i26, i25);
                    i6 = 1;
                }
                if (i3 != rjVar4.j() && i5 == rjVar4.h()) {
                    i7 = i25;
                    i8 = 0;
                } else {
                    i7 = i25;
                    rjVar4.a.c = true;
                    i8 = 0;
                }
                rjVar4.Z = i8;
                rjVar4.aa = i8;
                int[] iArr = rjVar4.D;
                iArr[i8] = this.j - i27;
                iArr[1] = this.k - i26;
                rjVar4.B(i8);
                rjVar4.A(i8);
                rjVar4.P(i4);
                rjVar4.C(i3);
                rjVar4.Q(i6);
                rjVar4.x(i5);
                rjVar4.B(this.h - i27);
                rjVar4.A(this.i - i26);
                rjVar4.ar = max5;
                rjVar4.as = max;
                nzn nznVar = rjVar4.aH;
                si siVar4 = rjVar4.aG;
                size = rjVar4.aI.size();
                b = rn.b(i22, 128);
                int j = rjVar4.j();
                int h = rjVar4.h();
                if (b && !rn.b(i22, 64)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    for (int i28 = 0; i28 < size; i28++) {
                        ri riVar = (ri) rjVar4.aI.get(i28);
                        int M = riVar.M();
                        int N = riVar.N();
                        if (M == 3 && N == 3 && riVar.X > 0.0f) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (riVar.H()) {
                            if (z17) {
                                z = false;
                                break;
                            }
                            z17 = false;
                        }
                        if ((!riVar.I() || !z17) && !(riVar instanceof ro) && !riVar.H() && !riVar.I()) {
                        }
                        z = false;
                        break;
                    }
                }
                if (mode == 1073741824) {
                    if (mode2 != 1073741824) {
                        mode = 1073741824;
                    } else {
                        mode = 1073741824;
                        mode2 = 1073741824;
                        z2 = true;
                        z3 = z & z2;
                        if (!z3) {
                            int min = Math.min(rjVar4.D[0], i24);
                            int min2 = Math.min(rjVar4.D[1], i7);
                            if (mode == 1073741824) {
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                            if (mode == 1073741824 && rjVar4.j() != min) {
                                rjVar4.C(min);
                                rjVar4.c();
                            }
                            if (mode2 == 1073741824) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            if (mode2 == 1073741824 && rjVar4.h() != min2) {
                                rjVar4.x(min2);
                                rjVar4.c();
                            }
                            if (mode == 1073741824 && mode2 == 1073741824) {
                                rt rtVar = rjVar4.a;
                                if (!rtVar.b && !rtVar.c) {
                                    i15 = 0;
                                } else {
                                    ArrayList arrayList2 = rtVar.a.aI;
                                    int size7 = arrayList2.size();
                                    for (int i29 = 0; i29 < size7; i29++) {
                                        ri riVar2 = (ri) arrayList2.get(i29);
                                        riVar2.r();
                                        riVar2.e = false;
                                        riVar2.h.g();
                                        riVar2.i.g();
                                    }
                                    rtVar.a.r();
                                    rj rjVar5 = rtVar.a;
                                    i15 = 0;
                                    rjVar5.e = false;
                                    rjVar5.h.g();
                                    rtVar.a.i.g();
                                    rtVar.c = false;
                                }
                                rtVar.d(rtVar.d);
                                rj rjVar6 = rtVar.a;
                                rjVar6.Z = i15;
                                rjVar6.aa = i15;
                                int L = rjVar6.L(i15);
                                int L2 = rtVar.a.L(1);
                                if (rtVar.b) {
                                    rtVar.b();
                                }
                                rj rjVar7 = rtVar.a;
                                int k = rjVar7.k();
                                int l = rjVar7.l();
                                rjVar7.h.h.c(k);
                                rtVar.a.i.h.c(l);
                                rtVar.c();
                                if (L != 2) {
                                    if (L2 == 2) {
                                        z13 = true;
                                        z14 = !b;
                                        L2 = 2;
                                    }
                                    rj rjVar8 = rtVar.a;
                                    i16 = rjVar8.aq[0];
                                    if (i16 == 1 && i16 != 4) {
                                        z15 = false;
                                    } else {
                                        int j2 = rjVar8.j() + k;
                                        rjVar8.h.i.c(j2);
                                        rtVar.a.h.e.c(j2 - k);
                                        rtVar.c();
                                        rj rjVar9 = rtVar.a;
                                        i17 = rjVar9.aq[1];
                                        if (i17 != 1 || i17 == 4) {
                                            int h2 = rjVar9.h() + l;
                                            rjVar9.i.i.c(h2);
                                            rtVar.a.i.e.c(h2 - l);
                                        }
                                        rtVar.c();
                                        z15 = true;
                                    }
                                    ArrayList arrayList3 = rtVar.e;
                                    size3 = arrayList3.size();
                                    i18 = 0;
                                    while (i18 < size3) {
                                        sc scVar = (sc) arrayList3.get(i18);
                                        ArrayList arrayList4 = arrayList3;
                                        int i30 = size3;
                                        if (scVar.d != rtVar.a || scVar.g) {
                                            scVar.c();
                                        }
                                        i18++;
                                        arrayList3 = arrayList4;
                                        size3 = i30;
                                    }
                                    ArrayList arrayList5 = rtVar.e;
                                    size4 = arrayList5.size();
                                    i19 = 0;
                                    while (i19 < size4) {
                                        sc scVar2 = (sc) arrayList5.get(i19);
                                        boolean z18 = z15;
                                        if (!z15) {
                                            arrayList = arrayList5;
                                            if (scVar2.d == rtVar.a) {
                                                continue;
                                                i19++;
                                                z15 = z18;
                                                arrayList5 = arrayList;
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                        }
                                        if (!scVar2.h.i || ((!scVar2.i.i && !(scVar2 instanceof rx)) || (!scVar2.e.i && !(scVar2 instanceof rr) && !(scVar2 instanceof rx)))) {
                                            z16 = false;
                                            break;
                                        }
                                        i19++;
                                        z15 = z18;
                                        arrayList5 = arrayList;
                                    }
                                    z16 = true;
                                    rtVar.a.P(L);
                                    rtVar.a.Q(L2);
                                    z5 = z16;
                                    z4 = z3;
                                    i9 = 2;
                                } else {
                                    z13 = true;
                                    if (b) {
                                        z14 = false;
                                    } else {
                                        z14 = true;
                                    }
                                }
                                if (z13 != z14) {
                                    ArrayList arrayList6 = rtVar.e;
                                    int size8 = arrayList6.size();
                                    int i31 = 0;
                                    while (true) {
                                        if (i31 < size8) {
                                            boolean e = ((sc) arrayList6.get(i31)).e();
                                            i31++;
                                            if (!e) {
                                                break;
                                            }
                                        } else {
                                            int i32 = 2;
                                            if (L == 2) {
                                                rtVar.a.P(1);
                                                rj rjVar10 = rtVar.a;
                                                rjVar10.C(rtVar.a(rjVar10, 0));
                                                rj rjVar11 = rtVar.a;
                                                rjVar11.h.e.c(rjVar11.j());
                                                i32 = 2;
                                                L = 2;
                                            }
                                            if (L2 == i32) {
                                                rtVar.a.Q(1);
                                                rj rjVar12 = rtVar.a;
                                                rjVar12.x(rtVar.a(rjVar12, 1));
                                                rj rjVar13 = rtVar.a;
                                                rjVar13.i.e.c(rjVar13.h());
                                            }
                                        }
                                    }
                                }
                                rj rjVar82 = rtVar.a;
                                i16 = rjVar82.aq[0];
                                if (i16 == 1) {
                                }
                                int j22 = rjVar82.j() + k;
                                rjVar82.h.i.c(j22);
                                rtVar.a.h.e.c(j22 - k);
                                rtVar.c();
                                rj rjVar92 = rtVar.a;
                                i17 = rjVar92.aq[1];
                                if (i17 != 1) {
                                }
                                int h22 = rjVar92.h() + l;
                                rjVar92.i.i.c(h22);
                                rtVar.a.i.e.c(h22 - l);
                                rtVar.c();
                                z15 = true;
                                ArrayList arrayList32 = rtVar.e;
                                size3 = arrayList32.size();
                                i18 = 0;
                                while (i18 < size3) {
                                }
                                ArrayList arrayList52 = rtVar.e;
                                size4 = arrayList52.size();
                                i19 = 0;
                                while (i19 < size4) {
                                }
                                z16 = true;
                                rtVar.a.P(L);
                                rtVar.a.Q(L2);
                                z5 = z16;
                                z4 = z3;
                                i9 = 2;
                            } else {
                                rt rtVar2 = rjVar4.a;
                                if (rtVar2.b) {
                                    ArrayList arrayList7 = rtVar2.a.aI;
                                    int size9 = arrayList7.size();
                                    int i33 = 0;
                                    while (i33 < size9) {
                                        ri riVar3 = (ri) arrayList7.get(i33);
                                        riVar3.r();
                                        riVar3.e = false;
                                        int i34 = size9;
                                        rz rzVar2 = riVar3.h;
                                        boolean z19 = z3;
                                        rzVar2.e.i = false;
                                        rzVar2.g = false;
                                        rzVar2.g();
                                        sa saVar2 = riVar3.i;
                                        saVar2.e.i = false;
                                        saVar2.g = false;
                                        saVar2.g();
                                        i33++;
                                        size9 = i34;
                                        arrayList7 = arrayList7;
                                        z3 = z19;
                                    }
                                    z4 = z3;
                                    i14 = 0;
                                    rtVar2.a.r();
                                    rj rjVar14 = rtVar2.a;
                                    rjVar14.e = false;
                                    rz rzVar3 = rjVar14.h;
                                    rzVar3.e.i = false;
                                    rzVar3.g = false;
                                    rzVar3.g();
                                    sa saVar3 = rtVar2.a.i;
                                    saVar3.e.i = false;
                                    saVar3.g = false;
                                    saVar3.g();
                                    rtVar2.b();
                                } else {
                                    z4 = z3;
                                    i14 = 0;
                                }
                                rtVar2.d(rtVar2.d);
                                rj rjVar15 = rtVar2.a;
                                rjVar15.Z = i14;
                                rjVar15.aa = i14;
                                rjVar15.h.h.c(i14);
                                rtVar2.a.i.h.c(i14);
                                if (mode == 1073741824) {
                                    z12 = rjVar4.V(b, i14);
                                    i9 = 1;
                                } else {
                                    i9 = 0;
                                    z12 = true;
                                }
                                if (mode2 == 1073741824) {
                                    z5 = rjVar4.V(b, 1) & z12;
                                    i9++;
                                } else {
                                    z5 = z12;
                                }
                            }
                            if (z5) {
                                rjVar4.D(!z10, !z11);
                            }
                        } else {
                            z4 = z3;
                            z5 = false;
                            i9 = 0;
                        }
                        if (z5 || i9 != 2) {
                            int i35 = rjVar4.ax;
                            if (size > 0) {
                                int size10 = rjVar4.aI.size();
                                boolean W = rjVar4.W(64);
                                si siVar5 = rjVar4.aG;
                                int i36 = 0;
                                while (i36 < size10) {
                                    ri riVar4 = (ri) rjVar4.aI.get(i36);
                                    if (!(riVar4 instanceof rl) && !(riVar4 instanceof rf)) {
                                        boolean z20 = riVar4.G;
                                        if (!W || (rzVar = riVar4.h) == null || (saVar = riVar4.i) == null || !rzVar.e.i || !saVar.e.i) {
                                            int L3 = riVar4.L(0);
                                            int L4 = riVar4.L(1);
                                            if (L3 == 3) {
                                                if (riVar4.s != 1 && L4 == 3) {
                                                    if (riVar4.t != 1) {
                                                        z6 = true;
                                                        L3 = 3;
                                                        L4 = 3;
                                                        if (!z6) {
                                                            if (rjVar4.W(1) && !(riVar4 instanceof ro)) {
                                                                if (L3 == 3 && riVar4.s == 0 && L4 != 3 && !riVar4.H()) {
                                                                    z7 = true;
                                                                } else {
                                                                    z7 = false;
                                                                }
                                                                i13 = size10;
                                                                if (L4 == 3 && riVar4.t == 0 && L3 != 3 && !riVar4.H()) {
                                                                    z7 = true;
                                                                }
                                                                if ((L3 == 3 || L4 == 3) && riVar4.X > 0.0f) {
                                                                    i36++;
                                                                    size10 = i13;
                                                                }
                                                                i36++;
                                                                size10 = i13;
                                                            } else {
                                                                i13 = size10;
                                                            }
                                                            nznVar.Z(siVar5, riVar4, 0);
                                                            i36++;
                                                            size10 = i13;
                                                        }
                                                    } else {
                                                        L3 = 3;
                                                        L4 = 3;
                                                    }
                                                } else {
                                                    L3 = 3;
                                                }
                                            }
                                            z6 = false;
                                            if (!z6) {
                                            }
                                        }
                                    }
                                    i13 = size10;
                                    i36++;
                                    size10 = i13;
                                }
                                int childCount4 = siVar5.a.getChildCount();
                                for (int i37 = 0; i37 < childCount4; i37++) {
                                    View childAt = siVar5.a.getChildAt(i37);
                                    if (childAt instanceof st) {
                                        st stVar = (st) childAt;
                                        ConstraintLayout constraintLayout = siVar5.a;
                                        throw null;
                                    }
                                }
                                int size11 = siVar5.a.b.size();
                                if (size11 > 0) {
                                    for (int i38 = 0; i38 < size11; i38++) {
                                        sf sfVar = (sf) siVar5.a.b.get(i38);
                                        ConstraintLayout constraintLayout2 = siVar5.a;
                                    }
                                }
                            }
                            nznVar.Y(rjVar4);
                            size2 = ((ArrayList) nznVar.a).size();
                            if (size > 0) {
                                nznVar.aa(rjVar4, 0, j, h);
                            }
                            if (size2 <= 0) {
                                int M2 = rjVar4.M();
                                int N2 = rjVar4.N();
                                int max7 = Math.max(rjVar4.j(), ((ri) nznVar.b).ac);
                                int max8 = Math.max(rjVar4.h(), ((ri) nznVar.b).ad);
                                boolean z21 = false;
                                int i39 = 0;
                                while (i39 < size2) {
                                    ri riVar5 = (ri) ((ArrayList) nznVar.a).get(i39);
                                    if (riVar5 instanceof ro) {
                                        int j3 = riVar5.j();
                                        int h3 = riVar5.h();
                                        i12 = i35;
                                        boolean Z = z21 | nznVar.Z(siVar4, riVar5, 1);
                                        int j4 = riVar5.j();
                                        boolean z22 = Z;
                                        int h4 = riVar5.h();
                                        if (j4 != j3) {
                                            riVar5.C(j4);
                                            if (M2 == 2 && riVar5.i() > max7) {
                                                max7 = Math.max(max7, riVar5.i() + riVar5.K(4).b());
                                            }
                                            z22 = true;
                                        }
                                        if (h4 != h3) {
                                            riVar5.x(h4);
                                            if (N2 == 2 && riVar5.g() > max8) {
                                                max8 = Math.max(max8, riVar5.g() + riVar5.K(5).b());
                                            }
                                            z22 = true;
                                        }
                                        ro roVar = (ro) riVar5;
                                        z21 = z22;
                                    } else {
                                        i12 = i35;
                                    }
                                    i39++;
                                    i35 = i12;
                                }
                                i10 = i35;
                                int i40 = 2;
                                int i41 = 0;
                                while (i41 < i40) {
                                    int i42 = 0;
                                    while (i42 < size2) {
                                        ri riVar6 = (ri) ((ArrayList) nznVar.a).get(i42);
                                        if (((riVar6 instanceof rm) && !(riVar6 instanceof ro)) || (riVar6 instanceof rl) || riVar6.ah == 8 || ((z4 && riVar6.h.e.i && riVar6.i.e.i) || (riVar6 instanceof ro))) {
                                            siVar = siVar4;
                                            rjVar2 = rjVar4;
                                            i11 = size2;
                                        } else {
                                            int j5 = riVar6.j();
                                            int h5 = riVar6.h();
                                            i11 = size2;
                                            int i43 = riVar6.ab;
                                            rjVar2 = rjVar4;
                                            int i44 = 1;
                                            if (i41 == 1) {
                                                i44 = 2;
                                            }
                                            boolean Z2 = nznVar.Z(siVar4, riVar6, i44) | z21;
                                            int j6 = riVar6.j();
                                            siVar = siVar4;
                                            int h6 = riVar6.h();
                                            if (j6 != j5) {
                                                riVar6.C(j6);
                                                if (M2 == 2 && riVar6.i() > max7) {
                                                    max7 = Math.max(max7, riVar6.i() + riVar6.K(4).b());
                                                }
                                                Z2 = true;
                                            }
                                            if (h6 != h5) {
                                                riVar6.x(h6);
                                                if (N2 == 2 && riVar6.g() > max8) {
                                                    max8 = Math.max(max8, riVar6.g() + riVar6.K(5).b());
                                                }
                                                Z2 = true;
                                            }
                                            if (riVar6.F && i43 != riVar6.ab) {
                                                z21 = true;
                                            } else {
                                                z21 = Z2;
                                            }
                                        }
                                        i42++;
                                        size2 = i11;
                                        rjVar4 = rjVar2;
                                        siVar4 = siVar;
                                    }
                                    si siVar6 = siVar4;
                                    rj rjVar16 = rjVar4;
                                    int i45 = size2;
                                    if (z21) {
                                        i41++;
                                        nznVar.aa(rjVar16, i41, j, h);
                                        rjVar4 = rjVar16;
                                        i40 = 2;
                                        size2 = i45;
                                        siVar4 = siVar6;
                                        z21 = false;
                                    } else {
                                        rjVar = rjVar16;
                                        break;
                                    }
                                }
                            } else {
                                i10 = i35;
                            }
                            rjVar = rjVar4;
                            rjVar.U(i10);
                        }
                        rj rjVar17 = this.c;
                        si siVar7 = this.g;
                        int j7 = rjVar17.j();
                        int h7 = rjVar17.h();
                        z8 = rjVar17.ay;
                        z9 = rjVar17.az;
                        int i46 = siVar7.e;
                        int min3 = Math.min(this.j, resolveSizeAndState(j7 + siVar7.d, i, 0) & 16777215);
                        int min4 = Math.min(this.k, resolveSizeAndState(h7 + i46, i2, 0) & 16777215);
                        if (z8) {
                            min3 |= 16777216;
                        }
                        if (z9) {
                            min4 |= 16777216;
                        }
                        setMeasuredDimension(min3, min4);
                    }
                }
                if (!b) {
                    z2 = false;
                    z3 = z & z2;
                    if (!z3) {
                    }
                    if (z5) {
                    }
                    int i352 = rjVar4.ax;
                    if (size > 0) {
                    }
                    nznVar.Y(rjVar4);
                    size2 = ((ArrayList) nznVar.a).size();
                    if (size > 0) {
                    }
                    if (size2 <= 0) {
                    }
                    rjVar = rjVar4;
                    rjVar.U(i10);
                    rj rjVar172 = this.c;
                    si siVar72 = this.g;
                    int j72 = rjVar172.j();
                    int h72 = rjVar172.h();
                    z8 = rjVar172.ay;
                    z9 = rjVar172.az;
                    int i462 = siVar72.e;
                    int min32 = Math.min(this.j, resolveSizeAndState(j72 + siVar72.d, i, 0) & 16777215);
                    int min42 = Math.min(this.k, resolveSizeAndState(h72 + i462, i2, 0) & 16777215);
                    if (z8) {
                    }
                    if (z9) {
                    }
                    setMeasuredDimension(min32, min42);
                }
                z2 = true;
                z3 = z & z2;
                if (!z3) {
                }
                if (z5) {
                }
                int i3522 = rjVar4.ax;
                if (size > 0) {
                }
                nznVar.Y(rjVar4);
                size2 = ((ArrayList) nznVar.a).size();
                if (size > 0) {
                }
                if (size2 <= 0) {
                }
                rjVar = rjVar4;
                rjVar.U(i10);
                rj rjVar1722 = this.c;
                si siVar722 = this.g;
                int j722 = rjVar1722.j();
                int h722 = rjVar1722.h();
                z8 = rjVar1722.ay;
                z9 = rjVar1722.az;
                int i4622 = siVar722.e;
                int min322 = Math.min(this.j, resolveSizeAndState(j722 + siVar722.d, i, 0) & 16777215);
                int min422 = Math.min(this.k, resolveSizeAndState(h722 + i4622, i2, 0) & 16777215);
                if (z8) {
                }
                if (z9) {
                }
                setMeasuredDimension(min322, min422);
            } else if (childCount3 == 0) {
                i5 = Math.max(0, this.i);
            } else {
                i5 = 0;
            }
        } else if (childCount3 == 0) {
            i5 = Math.max(0, this.i);
        } else {
            i5 = i25;
        }
        i6 = 2;
        if (i3 != rjVar4.j()) {
        }
        i7 = i25;
        rjVar4.a.c = true;
        i8 = 0;
        rjVar4.Z = i8;
        rjVar4.aa = i8;
        int[] iArr2 = rjVar4.D;
        iArr2[i8] = this.j - i27;
        iArr2[1] = this.k - i26;
        rjVar4.B(i8);
        rjVar4.A(i8);
        rjVar4.P(i4);
        rjVar4.C(i3);
        rjVar4.Q(i6);
        rjVar4.x(i5);
        rjVar4.B(this.h - i27);
        rjVar4.A(this.i - i26);
        rjVar4.ar = max5;
        rjVar4.as = max;
        nzn nznVar2 = rjVar4.aH;
        si siVar42 = rjVar4.aG;
        size = rjVar4.aI.size();
        b = rn.b(i22, 128);
        int j8 = rjVar4.j();
        int h8 = rjVar4.h();
        if (b) {
        }
        z = true;
        if (z) {
        }
        if (mode == 1073741824) {
        }
        if (!b) {
        }
        z2 = true;
        z3 = z & z2;
        if (!z3) {
        }
        if (z5) {
        }
        int i35222 = rjVar4.ax;
        if (size > 0) {
        }
        nznVar2.Y(rjVar4);
        size2 = ((ArrayList) nznVar2.a).size();
        if (size > 0) {
        }
        if (size2 <= 0) {
        }
        rjVar = rjVar4;
        rjVar.U(i10);
        rj rjVar17222 = this.c;
        si siVar7222 = this.g;
        int j7222 = rjVar17222.j();
        int h7222 = rjVar17222.h();
        z8 = rjVar17222.ay;
        z9 = rjVar17222.az;
        int i46222 = siVar7222.e;
        int min3222 = Math.min(this.j, resolveSizeAndState(j7222 + siVar7222.d, i, 0) & 16777215);
        int min4222 = Math.min(this.k, resolveSizeAndState(h7222 + i46222, i2, 0) & 16777215);
        if (z8) {
        }
        if (z9) {
        }
        setMeasuredDimension(min3222, min4222);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        boolean z = view instanceof Guideline;
        ri b = b(view);
        if (z && !(b instanceof rl)) {
            sh shVar = (sh) view.getLayoutParams();
            shVar.av = new rl();
            shVar.ah = true;
            ((rl) shVar.av).c(shVar.Z);
        }
        if (view instanceof sf) {
            sf sfVar = (sf) view;
            sfVar.f();
            ((sh) view.getLayoutParams()).ai = true;
            if (!this.b.contains(sfVar)) {
                this.b.add(sfVar);
            }
        }
        this.a.put(view.getId(), view);
        this.d = true;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.a.remove(view.getId());
        this.c.Y(b(view));
        this.b.remove(view);
        this.d = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        e();
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setId(int i) {
        this.a.remove(getId());
        super.setId(i);
        this.a.put(getId(), this);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new sh(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new rj();
        this.h = 0;
        this.i = 0;
        this.j = Integer.MAX_VALUE;
        this.k = Integer.MAX_VALUE;
        this.d = true;
        this.e = 257;
        this.l = null;
        this.m = -1;
        this.f = new HashMap();
        this.n = new SparseArray();
        this.g = new si(this, this);
        d(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new rj();
        this.h = 0;
        this.i = 0;
        this.j = Integer.MAX_VALUE;
        this.k = Integer.MAX_VALUE;
        this.d = true;
        this.e = 257;
        this.l = null;
        this.m = -1;
        this.f = new HashMap();
        this.n = new SparseArray();
        this.g = new si(this, this);
        d(attributeSet, i, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new rj();
        this.h = 0;
        this.i = 0;
        this.j = Integer.MAX_VALUE;
        this.k = Integer.MAX_VALUE;
        this.d = true;
        this.e = 257;
        this.l = null;
        this.m = -1;
        this.f = new HashMap();
        this.n = new SparseArray();
        this.g = new si(this, this);
        d(attributeSet, i, i2);
    }
}
