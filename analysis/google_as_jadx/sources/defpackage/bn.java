package defpackage;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: bn  reason: default package */
/* loaded from: classes.dex */
public final class bn {
    public final ac a;
    public final csx c;
    private final bcc e;
    private boolean d = false;
    public int b = -1;

    public bn(csx csxVar, bcc bccVar, ac acVar) {
        this.c = csxVar;
        this.e = bccVar;
        this.a = acVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        ac acVar;
        View view;
        View view2;
        View view3 = this.a.O;
        while (true) {
            acVar = null;
            if (view3 == null) {
                break;
            }
            ac f = bd.f(view3);
            if (f != null) {
                acVar = f;
                break;
            }
            ViewParent parent = view3.getParent();
            if (parent instanceof View) {
                view3 = (View) parent;
            } else {
                view3 = null;
            }
        }
        ac acVar2 = this.a.D;
        if (acVar != null && !acVar.equals(acVar2)) {
            ac acVar3 = this.a;
            int i = acVar3.F;
            int i2 = zz.a;
            ogo.e(acVar3, "fragment");
            aah aahVar = new aah(acVar3, acVar, i);
            zz.d(aahVar);
            zy b = zz.b(acVar3);
            if (b.b.contains(zx.DETECT_WRONG_NESTED_HIERARCHY) && zz.e(b, acVar3.getClass(), aahVar.getClass())) {
                zz.c(b, aahVar);
            }
        }
        bcc bccVar = this.e;
        ac acVar4 = this.a;
        ViewGroup viewGroup = acVar4.O;
        int i3 = -1;
        if (viewGroup != null) {
            int indexOf = ((ArrayList) bccVar.a).indexOf(acVar4);
            int i4 = indexOf - 1;
            while (true) {
                if (i4 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= ((ArrayList) bccVar.a).size()) {
                            break;
                        }
                        ac acVar5 = (ac) ((ArrayList) bccVar.a).get(indexOf);
                        if (acVar5.O == viewGroup && (view = acVar5.P) != null) {
                            i3 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    ac acVar6 = (ac) ((ArrayList) bccVar.a).get(i4);
                    if (acVar6.O == viewGroup && (view2 = acVar6.P) != null) {
                        i3 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i4--;
                }
            }
        }
        ac acVar7 = this.a;
        acVar7.O.addView(acVar7.P, i3);
    }

    final void b() {
        Bundle bundle;
        String str;
        if (this.a.u) {
            return;
        }
        if (bd.V(3)) {
            Objects.toString(this.a);
        }
        Bundle bundle2 = this.a.g;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        ac acVar = this.a;
        LayoutInflater G = acVar.G(bundle);
        ViewGroup viewGroup2 = acVar.O;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = acVar.F;
            if (i != 0) {
                if (i != -1) {
                    viewGroup = (ViewGroup) acVar.A.m.a(i);
                    if (viewGroup == null) {
                        ac acVar2 = this.a;
                        if (!acVar2.x && !acVar2.w) {
                            try {
                                str = acVar2.w().getResourceName(this.a.F);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.a.F) + " (" + str + ") for fragment " + this.a);
                        }
                    } else if (!(viewGroup instanceof ak)) {
                        ac acVar3 = this.a;
                        int i2 = zz.a;
                        ogo.e(acVar3, "fragment");
                        aag aagVar = new aag(acVar3, viewGroup);
                        zz.d(aagVar);
                        zy b = zz.b(acVar3);
                        if (b.b.contains(zx.DETECT_WRONG_FRAGMENT_CONTAINER) && zz.e(b, acVar3.getClass(), aagVar.getClass())) {
                            zz.c(b, aagVar);
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + this.a + " for a container view with no id");
                }
            }
        }
        ac acVar4 = this.a;
        acVar4.O = viewGroup;
        acVar4.n(G, viewGroup, bundle);
        if (this.a.P != null) {
            if (bd.V(3)) {
                Objects.toString(this.a);
            }
            this.a.P.setSaveFromParentEnabled(false);
            ac acVar5 = this.a;
            acVar5.P.setTag(R.id.fragment_container_view_tag, acVar5);
            if (viewGroup != null) {
                a();
            }
            ac acVar6 = this.a;
            if (acVar6.H) {
                acVar6.P.setVisibility(8);
            }
            if (this.a.P.isAttachedToWindow()) {
                View view = this.a.P;
                int i3 = wt.a;
                wl.i(view);
            } else {
                View view2 = this.a.P;
                view2.addOnAttachStateChangeListener(new bm(view2));
            }
            this.a.X();
            csx csxVar = this.c;
            ac acVar7 = this.a;
            csxVar.z(acVar7, acVar7.P, bundle, false);
            int visibility = this.a.P.getVisibility();
            this.a.y().l = this.a.P.getAlpha();
            ac acVar8 = this.a;
            if (acVar8.O != null && visibility == 0) {
                View findFocus = acVar8.P.findFocus();
                if (findFocus != null) {
                    this.a.ab(findFocus);
                    if (bd.V(2)) {
                        Objects.toString(findFocus);
                        Objects.toString(this.a);
                    }
                }
                this.a.P.setAlpha(0.0f);
            }
        }
        this.a.f = 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        Bundle bundle;
        ac acVar = this.a;
        if (acVar.u && acVar.v && !acVar.y) {
            if (bd.V(3)) {
                Objects.toString(this.a);
            }
            Bundle bundle2 = this.a.g;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            ac acVar2 = this.a;
            acVar2.n(acVar2.G(bundle), null, bundle);
            View view = this.a.P;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                ac acVar3 = this.a;
                acVar3.P.setTag(R.id.fragment_container_view_tag, acVar3);
                ac acVar4 = this.a;
                if (acVar4.H) {
                    acVar4.P.setVisibility(8);
                }
                this.a.X();
                csx csxVar = this.c;
                ac acVar5 = this.a;
                csxVar.z(acVar5, acVar5.P, bundle, false);
                this.a.f = 2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x03c4, code lost:
        r11.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0625, code lost:
        if (r5 != false) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x044c, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x044c, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        cc ccVar;
        int i;
        cc ccVar2;
        ViewGroup viewGroup;
        Object[] objArr;
        ac b;
        View view;
        ViewGroup viewGroup2;
        Bundle bundle;
        Bundle bundle2;
        ViewGroup viewGroup3;
        View view2;
        if (this.d) {
            if (bd.V(2)) {
                Objects.toString(this.a);
                return;
            }
            return;
        }
        try {
            this.d = true;
            Object[] objArr2 = null;
            while (true) {
                ac acVar = this.a;
                bn bnVar = null;
                Bundle bundle3 = null;
                if (acVar.A == null) {
                    i = acVar.f;
                } else {
                    int i2 = this.b;
                    int ordinal = acVar.X.ordinal();
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal != 3) {
                                if (ordinal != 4) {
                                    i2 = Math.min(i2, -1);
                                }
                            } else {
                                i2 = Math.min(i2, 5);
                            }
                        } else {
                            i2 = Math.min(i2, 1);
                        }
                    } else {
                        i2 = Math.min(i2, 0);
                    }
                    ac acVar2 = this.a;
                    if (acVar2.u) {
                        if (acVar2.v) {
                            i2 = Math.max(this.b, 2);
                            View view3 = this.a.P;
                            if (view3 != null && view3.getParent() == null) {
                                i2 = Math.min(i2, 2);
                            }
                        } else {
                            i2 = this.b < 4 ? Math.min(i2, acVar2.f) : Math.min(i2, 1);
                        }
                    }
                    ac acVar3 = this.a;
                    if (acVar3.w && acVar3.O == null) {
                        i2 = Math.min(i2, 4);
                    }
                    if (!this.a.q) {
                        i2 = Math.min(i2, 1);
                    }
                    ac acVar4 = this.a;
                    ViewGroup viewGroup4 = acVar4.O;
                    if (viewGroup4 != null) {
                        cf c = cf.c(viewGroup4, acVar4.F());
                        ac acVar5 = this.a;
                        ogo.d(acVar5, "fragmentStateManager.fragment");
                        ce a = c.a(acVar5);
                        if (a != null) {
                            ccVar = a.b;
                        } else {
                            ccVar = null;
                        }
                        ce b2 = c.b(acVar5);
                        if (b2 != null) {
                            ccVar2 = b2.b;
                        } else {
                            ccVar2 = null;
                        }
                        if (ccVar == null || ccVar.ordinal() == 0) {
                            ccVar = ccVar2;
                        }
                    } else {
                        ccVar = null;
                    }
                    if (ccVar == cc.ADDING) {
                        i2 = Math.min(i2, 6);
                    } else if (ccVar == cc.REMOVING) {
                        i2 = Math.max(i2, 3);
                    } else {
                        ac acVar6 = this.a;
                        if (acVar6.r) {
                            if (acVar6.al()) {
                                i2 = Math.min(i2, 1);
                            } else {
                                i2 = Math.min(i2, -1);
                            }
                        }
                    }
                    ac acVar7 = this.a;
                    if (acVar7.Q && acVar7.f < 5) {
                        i2 = Math.min(i2, 4);
                    }
                    if (this.a.s) {
                        i = Math.max(i2, 3);
                    } else {
                        i = i2;
                    }
                    if (bd.V(2)) {
                        Objects.toString(this.a);
                    }
                }
                ac acVar8 = this.a;
                int i3 = acVar8.f;
                if (i != i3) {
                    if (i > i3) {
                        switch (i3 + 1) {
                            case 0:
                                if (bd.V(3)) {
                                    Objects.toString(this.a);
                                }
                                ac acVar9 = this.a;
                                ac acVar10 = acVar9.m;
                                if (acVar10 != null) {
                                    bn d = this.e.d(acVar10.k);
                                    if (d != null) {
                                        ac acVar11 = this.a;
                                        acVar11.n = acVar11.m.k;
                                        acVar11.m = null;
                                        bnVar = d;
                                        break;
                                    } else {
                                        throw new IllegalStateException("Fragment " + this.a + " declared target fragment " + this.a.m + " that does not belong to this FragmentManager!");
                                    }
                                } else {
                                    String str = acVar9.n;
                                    if (str != null && (bnVar = this.e.d(str)) == null) {
                                        throw new IllegalStateException("Fragment " + this.a + " declared target fragment " + this.a.n + " that does not belong to this FragmentManager!");
                                    }
                                }
                                ac acVar12 = this.a;
                                bd bdVar = acVar12.A;
                                acVar12.B = bdVar.l;
                                acVar12.D = bdVar.n;
                                this.c.t(acVar12, false);
                                ac acVar13 = this.a;
                                ArrayList arrayList = acVar13.ab;
                                int size = arrayList.size();
                                for (int i4 = 0; i4 < size; i4++) {
                                    ((pac) arrayList.get(i4)).P();
                                }
                                acVar13.ab.clear();
                                acVar13.C.m(acVar13.B, acVar13.aW(), acVar13);
                                acVar13.f = 0;
                                acVar13.N = false;
                                acVar13.f(acVar13.B.c);
                                if (acVar13.N) {
                                    Iterator it = acVar13.A.j.iterator();
                                    while (it.hasNext()) {
                                        ((bi) it.next()).d();
                                    }
                                    bd bdVar2 = acVar13.C;
                                    bdVar2.r = false;
                                    bdVar2.s = false;
                                    bdVar2.u.g = false;
                                    bdVar2.C(0);
                                    this.c.o(this.a, false);
                                    continue;
                                } else {
                                    throw new cg(a.al(acVar13, "Fragment ", " did not call through to super.onAttach()"));
                                }
                            case 1:
                                if (bd.V(3)) {
                                    Objects.toString(this.a);
                                }
                                Bundle bundle4 = this.a.g;
                                if (bundle4 != null) {
                                    bundle3 = bundle4.getBundle("savedInstanceState");
                                }
                                ac acVar14 = this.a;
                                if (!acVar14.V) {
                                    this.c.u(acVar14, bundle3, false);
                                    ac acVar15 = this.a;
                                    acVar15.C.noteStateNotSaved();
                                    acVar15.f = 1;
                                    acVar15.N = false;
                                    acVar15.ac.a(new z(acVar15));
                                    acVar15.g(bundle3);
                                    acVar15.V = true;
                                    if (acVar15.N) {
                                        acVar15.ac.b(aax.ON_CREATE);
                                        this.c.p(this.a, bundle3, false);
                                        continue;
                                    } else {
                                        throw new cg(a.al(acVar15, "Fragment ", " did not call through to super.onCreate()"));
                                    }
                                } else {
                                    acVar14.f = 1;
                                    acVar14.Y();
                                    break;
                                }
                            case 2:
                                c();
                                b();
                                continue;
                            case 3:
                                if (bd.V(3)) {
                                    Objects.toString(this.a);
                                }
                                Bundle bundle5 = this.a.g;
                                if (bundle5 != null) {
                                    bundle = bundle5.getBundle("savedInstanceState");
                                } else {
                                    bundle = null;
                                }
                                ac acVar16 = this.a;
                                acVar16.C.noteStateNotSaved();
                                acVar16.f = 3;
                                acVar16.N = false;
                                acVar16.P(bundle);
                                if (acVar16.N) {
                                    if (bd.V(3)) {
                                        Objects.toString(acVar16);
                                    }
                                    if (acVar16.P != null) {
                                        Bundle bundle6 = acVar16.g;
                                        if (bundle6 != null) {
                                            bundle2 = bundle6.getBundle("savedInstanceState");
                                        } else {
                                            bundle2 = null;
                                        }
                                        SparseArray<Parcelable> sparseArray = acVar16.h;
                                        if (sparseArray != null) {
                                            acVar16.P.restoreHierarchyState(sparseArray);
                                            acVar16.h = null;
                                        }
                                        acVar16.N = false;
                                        acVar16.m(bundle2);
                                        if (acVar16.N) {
                                            if (acVar16.P != null) {
                                                acVar16.Y.a(aax.ON_CREATE);
                                            }
                                        } else {
                                            throw new cg(a.al(acVar16, "Fragment ", " did not call through to super.onViewStateRestored()"));
                                        }
                                    }
                                    acVar16.g = null;
                                    acVar16.C.p();
                                    this.c.n(this.a, bundle, false);
                                    continue;
                                } else {
                                    throw new cg(a.al(acVar16, "Fragment ", " did not call through to super.onActivityCreated()"));
                                }
                            case 4:
                                if (acVar8.P != null && (viewGroup3 = acVar8.O) != null) {
                                    cf c2 = cf.c(viewGroup3, acVar8.F());
                                    cd U = a.U(this.a.P.getVisibility());
                                    ogo.e(U, "finalState");
                                    if (bd.V(2)) {
                                        Objects.toString(this.a);
                                    }
                                    c2.f(U, cc.ADDING, this);
                                }
                                this.a.f = 4;
                                continue;
                            case Barcode.PRODUCT /* 5 */:
                                if (bd.V(3)) {
                                    Objects.toString(this.a);
                                }
                                ac acVar17 = this.a;
                                acVar17.C.noteStateNotSaved();
                                acVar17.C.ag(true);
                                acVar17.f = 5;
                                acVar17.N = false;
                                acVar17.k();
                                if (acVar17.N) {
                                    acVar17.ac.b(aax.ON_START);
                                    if (acVar17.P != null) {
                                        acVar17.Y.a(aax.ON_START);
                                    }
                                    acVar17.C.B();
                                    this.c.x(this.a, false);
                                    continue;
                                } else {
                                    throw new cg(a.al(acVar17, "Fragment ", " did not call through to super.onStart()"));
                                }
                            case Barcode.SMS /* 6 */:
                                acVar8.f = 6;
                                continue;
                            case Barcode.TEXT /* 7 */:
                                if (bd.V(3)) {
                                    Objects.toString(this.a);
                                }
                                ac acVar18 = this.a;
                                aa aaVar = acVar18.S;
                                if (aaVar == null) {
                                    view2 = null;
                                } else {
                                    view2 = aaVar.m;
                                }
                                if (view2 != null) {
                                    if (view2 != acVar18.P) {
                                        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
                                            if (parent != this.a.P) {
                                            }
                                        }
                                    }
                                    view2.requestFocus();
                                    if (bd.V(2)) {
                                        Objects.toString(view2);
                                        Objects.toString(this.a);
                                        Objects.toString(this.a.P.findFocus());
                                    }
                                }
                                this.a.ab(null);
                                ac acVar19 = this.a;
                                acVar19.C.noteStateNotSaved();
                                acVar19.C.ag(true);
                                acVar19.f = 7;
                                acVar19.N = false;
                                acVar19.V();
                                if (acVar19.N) {
                                    acVar19.ac.b(aax.ON_RESUME);
                                    if (acVar19.P != null) {
                                        acVar19.Y.a(aax.ON_RESUME);
                                    }
                                    acVar19.C.A();
                                    this.c.v(this.a, false);
                                    this.e.a(this.a.k, null);
                                    ac acVar20 = this.a;
                                    acVar20.g = null;
                                    acVar20.h = null;
                                    acVar20.i = null;
                                    continue;
                                } else {
                                    throw new cg(a.al(acVar19, "Fragment ", " did not call through to super.onResume()"));
                                }
                        }
                    } else {
                        switch (i3 - 1) {
                            case -1:
                                if (bd.V(3)) {
                                    Objects.toString(this.a);
                                }
                                ac acVar21 = this.a;
                                acVar21.f = -1;
                                acVar21.N = false;
                                acVar21.i();
                                acVar21.U = null;
                                if (acVar21.N) {
                                    bd bdVar3 = acVar21.C;
                                    if (!bdVar3.t) {
                                        bdVar3.s();
                                        acVar21.C = new bd();
                                    }
                                    this.c.r(this.a, false);
                                    ac acVar22 = this.a;
                                    acVar22.f = -1;
                                    acVar22.B = null;
                                    acVar22.D = null;
                                    acVar22.A = null;
                                    if (!acVar22.r || acVar22.al()) {
                                        if (!((bh) this.e.d).e(this.a)) {
                                            continue;
                                        }
                                    }
                                    if (bd.V(3)) {
                                        Objects.toString(this.a);
                                    }
                                    this.a.O();
                                    break;
                                } else {
                                    throw new cg(a.al(acVar21, "Fragment ", " did not call through to super.onDetach()"));
                                }
                            case 0:
                                boolean z = acVar8.t;
                                if (bd.V(3)) {
                                    Objects.toString(this.a);
                                }
                                ac acVar23 = this.a;
                                if (acVar23.r && !acVar23.al()) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                if (objArr != null) {
                                    ac acVar24 = this.a;
                                    boolean z2 = acVar24.t;
                                    this.e.a(acVar24.k, null);
                                }
                                if (objArr == null) {
                                    if (!((bh) this.e.d).e(this.a)) {
                                        String str2 = this.a.n;
                                        if (str2 != null && (b = this.e.b(str2)) != null && b.J) {
                                            this.a.m = b;
                                        }
                                        this.a.f = 0;
                                        continue;
                                    }
                                }
                                am amVar = this.a.B;
                                boolean z3 = amVar instanceof ack ? ((bh) this.e.d).f : !((Activity) amVar.c).isChangingConfigurations();
                                if (objArr != null) {
                                    boolean z4 = this.a.t;
                                }
                                ((bh) this.e.d).a(this.a, false);
                                ac acVar25 = this.a;
                                acVar25.C.s();
                                acVar25.ac.b(aax.ON_DESTROY);
                                acVar25.f = 0;
                                acVar25.N = false;
                                acVar25.V = false;
                                acVar25.T();
                                if (acVar25.N) {
                                    this.c.q(this.a, false);
                                    for (bn bnVar2 : this.e.e()) {
                                        if (bnVar2 != null) {
                                            ac acVar26 = bnVar2.a;
                                            if (this.a.k.equals(acVar26.n)) {
                                                acVar26.m = this.a;
                                                acVar26.n = null;
                                            }
                                        }
                                    }
                                    ac acVar27 = this.a;
                                    String str3 = acVar27.n;
                                    if (str3 != null) {
                                        acVar27.m = this.e.b(str3);
                                    }
                                    this.e.k(this);
                                    break;
                                } else {
                                    throw new cg(a.al(acVar25, "Fragment ", " did not call through to super.onDestroy()"));
                                }
                                break;
                            case 1:
                                if (bd.V(3)) {
                                    Objects.toString(this.a);
                                }
                                ac acVar28 = this.a;
                                ViewGroup viewGroup5 = acVar28.O;
                                if (viewGroup5 != null && (view = acVar28.P) != null) {
                                    viewGroup5.removeView(view);
                                }
                                ac acVar29 = this.a;
                                acVar29.C.C(1);
                                if (acVar29.P != null && acVar29.Y.J().a.a(aay.CREATED)) {
                                    acVar29.Y.a(aax.ON_DESTROY);
                                }
                                acVar29.f = 1;
                                acVar29.N = false;
                                acVar29.h();
                                if (acVar29.N) {
                                    acw acwVar = acs.a(acVar29).b;
                                    int b3 = acwVar.b.b();
                                    for (int i5 = 0; i5 < b3; i5++) {
                                        ((act) acwVar.b.c(i5)).j();
                                    }
                                    acVar29.y = false;
                                    this.c.A(this.a, false);
                                    ac acVar30 = this.a;
                                    acVar30.O = null;
                                    acVar30.P = null;
                                    acVar30.Y = null;
                                    acVar30.Z.h(null);
                                    ac acVar31 = this.a;
                                    acVar31.v = false;
                                    acVar31.f = 1;
                                    continue;
                                } else {
                                    throw new cg(a.al(acVar29, "Fragment ", " did not call through to super.onDestroyView()"));
                                }
                            case 2:
                                acVar8.v = false;
                                acVar8.f = 2;
                                continue;
                            case 3:
                                if (bd.V(3)) {
                                    Objects.toString(this.a);
                                }
                                ac acVar32 = this.a;
                                boolean z5 = acVar32.t;
                                if (acVar32.P != null && acVar32.h == null) {
                                    f();
                                }
                                ac acVar33 = this.a;
                                if (acVar33.P != null && (viewGroup2 = acVar33.O) != null) {
                                    cf c3 = cf.c(viewGroup2, acVar33.F());
                                    if (bd.V(2)) {
                                        Objects.toString(this.a);
                                    }
                                    c3.f(cd.REMOVED, cc.REMOVING, this);
                                }
                                this.a.f = 3;
                                continue;
                            case 4:
                                if (bd.V(3)) {
                                    Objects.toString(this.a);
                                }
                                ac acVar34 = this.a;
                                acVar34.C.D();
                                if (acVar34.P != null) {
                                    acVar34.Y.a(aax.ON_STOP);
                                }
                                acVar34.ac.b(aax.ON_STOP);
                                acVar34.f = 4;
                                acVar34.N = false;
                                acVar34.l();
                                if (acVar34.N) {
                                    this.c.y(this.a, false);
                                    continue;
                                } else {
                                    throw new cg(a.al(acVar34, "Fragment ", " did not call through to super.onStop()"));
                                }
                            case Barcode.PRODUCT /* 5 */:
                                acVar8.f = 5;
                                continue;
                            case Barcode.SMS /* 6 */:
                                if (bd.V(3)) {
                                    Objects.toString(this.a);
                                }
                                ac acVar35 = this.a;
                                acVar35.C.y();
                                if (acVar35.P != null) {
                                    acVar35.Y.a(aax.ON_PAUSE);
                                }
                                acVar35.ac.b(aax.ON_PAUSE);
                                acVar35.f = 6;
                                acVar35.N = false;
                                acVar35.U();
                                if (acVar35.N) {
                                    this.c.s(this.a, false);
                                    continue;
                                } else {
                                    throw new cg(a.al(acVar35, "Fragment ", " did not call through to super.onPause()"));
                                }
                        }
                    }
                    objArr2 = 1;
                } else {
                    if (objArr2 == null && i3 == -1 && acVar8.r && !acVar8.al()) {
                        boolean z6 = this.a.t;
                        if (bd.V(3)) {
                            Objects.toString(this.a);
                        }
                        ((bh) this.e.d).a(this.a, true);
                        this.e.k(this);
                        if (bd.V(3)) {
                            Objects.toString(this.a);
                        }
                        this.a.O();
                    }
                    ac acVar36 = this.a;
                    if (acVar36.T) {
                        if (acVar36.P != null && (viewGroup = acVar36.O) != null) {
                            cf c4 = cf.c(viewGroup, acVar36.F());
                            if (this.a.H) {
                                if (bd.V(2)) {
                                    Objects.toString(this.a);
                                }
                                c4.f(cd.GONE, cc.NONE, this);
                            } else {
                                if (bd.V(2)) {
                                    Objects.toString(this.a);
                                }
                                c4.f(cd.VISIBLE, cc.NONE, this);
                            }
                        }
                        ac acVar37 = this.a;
                        bd bdVar4 = acVar37.A;
                        if (bdVar4 != null && acVar37.q && bd.ac(acVar37)) {
                            bdVar4.q = true;
                        }
                        ac acVar38 = this.a;
                        acVar38.T = false;
                        boolean z7 = acVar38.H;
                        acVar38.C.v();
                    }
                    return;
                }
            }
        } finally {
            this.d = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e(ClassLoader classLoader) {
        Bundle bundle = this.a.g;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (this.a.g.getBundle("savedInstanceState") == null) {
                this.a.g.putBundle("savedInstanceState", new Bundle());
            }
            try {
                ac acVar = this.a;
                acVar.h = acVar.g.getSparseParcelableArray("viewState");
                ac acVar2 = this.a;
                acVar2.i = acVar2.g.getBundle("viewRegistryState");
                bl blVar = (bl) this.a.g.getParcelable("state");
                if (blVar != null) {
                    ac acVar3 = this.a;
                    acVar3.n = blVar.m;
                    acVar3.o = blVar.n;
                    Boolean bool = acVar3.j;
                    if (bool != null) {
                        acVar3.R = bool.booleanValue();
                        this.a.j = null;
                    } else {
                        acVar3.R = blVar.o;
                    }
                }
                ac acVar4 = this.a;
                if (!acVar4.R) {
                    acVar4.Q = true;
                }
            } catch (BadParcelableException e) {
                ac acVar5 = this.a;
                Objects.toString(acVar5);
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment ".concat(String.valueOf(acVar5)), e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f() {
        if (this.a.P != null) {
            if (bd.V(2)) {
                Objects.toString(this.a);
                Objects.toString(this.a.P);
            }
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.a.P.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                this.a.h = sparseArray;
            }
            Bundle bundle = new Bundle();
            this.a.Y.b.d(bundle);
            if (!bundle.isEmpty()) {
                this.a.i = bundle;
            }
        }
    }

    public bn(csx csxVar, bcc bccVar, ac acVar, Bundle bundle) {
        this.c = csxVar;
        this.e = bccVar;
        this.a = acVar;
        acVar.h = null;
        acVar.i = null;
        acVar.z = 0;
        acVar.v = false;
        acVar.q = false;
        ac acVar2 = acVar.m;
        acVar.n = acVar2 != null ? acVar2.k : null;
        acVar.m = null;
        acVar.g = bundle;
        acVar.l = bundle.getBundle("arguments");
    }

    public bn(csx csxVar, bcc bccVar, ClassLoader classLoader, al alVar, Bundle bundle) {
        this.c = csxVar;
        this.e = bccVar;
        bl blVar = (bl) bundle.getParcelable("state");
        ac b = alVar.b(blVar.a);
        b.k = blVar.b;
        b.u = blVar.c;
        b.w = blVar.d;
        b.x = true;
        b.E = blVar.e;
        b.F = blVar.f;
        b.G = blVar.g;
        b.J = blVar.h;
        b.r = blVar.i;
        b.I = blVar.j;
        b.H = blVar.k;
        b.X = aay.values()[blVar.l];
        b.n = blVar.m;
        b.o = blVar.n;
        b.R = blVar.o;
        this.a = b;
        b.g = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        b.aa(bundle2);
        if (bd.V(2)) {
            Objects.toString(b);
        }
    }
}
