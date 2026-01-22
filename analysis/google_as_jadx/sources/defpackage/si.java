package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
/* compiled from: PG */
/* renamed from: si  reason: default package */
/* loaded from: classes.dex */
public final class si {
    public final ConstraintLayout a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    final /* synthetic */ ConstraintLayout h;

    public si(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.a = constraintLayout2;
    }

    private static final boolean b(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            if ((mode == Integer.MIN_VALUE || mode == 0) && i3 == size) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(ri riVar, rq rqVar) {
        int makeMeasureSpec;
        int makeMeasureSpec2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int baseline;
        int i;
        int i2;
        int i3;
        boolean z7;
        boolean z8;
        int i4;
        int i5;
        int i6;
        if (riVar != null) {
            if (riVar.ah != 8) {
                if (riVar.U != null) {
                    int i7 = rqVar.i;
                    int i8 = rqVar.j;
                    int i9 = rqVar.a;
                    int i10 = rqVar.b;
                    int i11 = this.b + this.c;
                    int i12 = this.d;
                    Object obj = riVar.ag;
                    int i13 = i7 - 1;
                    if (i7 != 0) {
                        if (i13 != 0) {
                            if (i13 != 1) {
                                if (i13 != 2) {
                                    if (i13 != 3) {
                                        makeMeasureSpec = 0;
                                    } else {
                                        int i14 = this.f;
                                        rh rhVar = riVar.J;
                                        if (rhVar != null) {
                                            i6 = rhVar.f;
                                        } else {
                                            i6 = 0;
                                        }
                                        rh rhVar2 = riVar.L;
                                        if (rhVar2 != null) {
                                            i6 += rhVar2.f;
                                        }
                                        makeMeasureSpec = ViewGroup.getChildMeasureSpec(i14, i12 + i6, -1);
                                    }
                                } else {
                                    makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i12, -2);
                                    int i15 = riVar.s;
                                    int i16 = rqVar.h;
                                    if (i16 == 1 || i16 == 2) {
                                        int measuredHeight = ((View) obj).getMeasuredHeight();
                                        int h = riVar.h();
                                        if (rqVar.h == 2 || i15 != 1 || measuredHeight == h || (obj instanceof st) || riVar.e()) {
                                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(riVar.j(), 1073741824);
                                        }
                                    }
                                }
                            } else {
                                makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i12, -2);
                            }
                        } else {
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
                        }
                        int i17 = i8 - 1;
                        if (i8 != 0) {
                            if (i17 != 0) {
                                if (i17 != 1) {
                                    if (i17 != 2) {
                                        if (i17 != 3) {
                                            makeMeasureSpec2 = 0;
                                        } else {
                                            int i18 = this.g;
                                            if (riVar.J != null) {
                                                i5 = riVar.K.f;
                                            } else {
                                                i5 = 0;
                                            }
                                            if (riVar.L != null) {
                                                i5 += riVar.M.f;
                                            }
                                            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i18, i11 + i5, -1);
                                        }
                                    } else {
                                        makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i11, -2);
                                        int i19 = riVar.t;
                                        int i20 = rqVar.h;
                                        if (i20 == 1 || i20 == 2) {
                                            int measuredWidth = ((View) obj).getMeasuredWidth();
                                            int j = riVar.j();
                                            if (rqVar.h == 2 || i19 != 1 || measuredWidth == j || (obj instanceof st) || riVar.f()) {
                                                makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(riVar.h(), 1073741824);
                                            }
                                        }
                                    }
                                } else {
                                    makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i11, -2);
                                }
                            } else {
                                makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                            }
                            ri riVar2 = riVar.U;
                            if (riVar2 != null && rn.b(this.h.e, 256)) {
                                View view = (View) obj;
                                if (view.getMeasuredWidth() == riVar.j() && view.getMeasuredWidth() < riVar2.j() && view.getMeasuredHeight() == riVar.h() && view.getMeasuredHeight() < riVar2.h() && view.getBaseline() == riVar.ab && !riVar.J() && b(riVar.H, makeMeasureSpec, riVar.j()) && b(riVar.I, makeMeasureSpec2, riVar.h())) {
                                    rqVar.c = riVar.j();
                                    rqVar.d = riVar.h();
                                    rqVar.e = riVar.ab;
                                    return;
                                }
                            }
                            if (i7 == 3) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (i8 == 3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i8 != 4 && i8 != 1) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (i7 != 4 && i7 != 1) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (z && riVar.X > 0.0f) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z2 && riVar.X > 0.0f) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (obj != null) {
                                View view2 = (View) obj;
                                sh shVar = (sh) view2.getLayoutParams();
                                int i21 = rqVar.h;
                                if (i21 != 1 && i21 != 2 && z && riVar.s == 0 && z2 && riVar.t == 0) {
                                    i3 = -1;
                                    baseline = 0;
                                    i = 0;
                                    i2 = 0;
                                } else if ((obj instanceof sw) && (riVar instanceof ro)) {
                                    ro roVar = (ro) riVar;
                                    sw swVar = (sw) obj;
                                    throw null;
                                } else {
                                    view2.measure(makeMeasureSpec, makeMeasureSpec2);
                                    riVar.z(makeMeasureSpec, makeMeasureSpec2);
                                    int measuredWidth2 = view2.getMeasuredWidth();
                                    int measuredHeight2 = view2.getMeasuredHeight();
                                    baseline = view2.getBaseline();
                                    int i22 = riVar.v;
                                    if (i22 > 0) {
                                        i = Math.max(i22, measuredWidth2);
                                    } else {
                                        i = measuredWidth2;
                                    }
                                    int i23 = riVar.w;
                                    if (i23 > 0) {
                                        i = Math.min(i23, i);
                                    }
                                    int i24 = riVar.y;
                                    if (i24 > 0) {
                                        i2 = Math.max(i24, measuredHeight2);
                                    } else {
                                        i2 = measuredHeight2;
                                    }
                                    int i25 = riVar.z;
                                    if (i25 > 0) {
                                        i2 = Math.min(i25, i2);
                                    }
                                    if (!rn.b(this.h.e, 1)) {
                                        if (z5 && z3) {
                                            i = (int) ((i2 * riVar.X) + 0.5f);
                                        } else if (z6 && z4) {
                                            i2 = (int) ((i / riVar.X) + 0.5f);
                                        }
                                    }
                                    if (measuredWidth2 != i || measuredHeight2 != i2) {
                                        if (measuredWidth2 != i) {
                                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
                                        }
                                        if (measuredHeight2 != i2) {
                                            makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
                                        }
                                        view2.measure(makeMeasureSpec, makeMeasureSpec2);
                                        riVar.z(makeMeasureSpec, makeMeasureSpec2);
                                        i = view2.getMeasuredWidth();
                                        i2 = view2.getMeasuredHeight();
                                        baseline = view2.getBaseline();
                                    }
                                    i3 = -1;
                                }
                                if (baseline == i3) {
                                    z7 = false;
                                } else {
                                    z7 = true;
                                }
                                if (i == rqVar.a && i2 == rqVar.b) {
                                    z8 = false;
                                } else {
                                    z8 = true;
                                }
                                rqVar.g = z8;
                                boolean z9 = shVar.ag | z7;
                                if (z9) {
                                    if (baseline != -1) {
                                        if (riVar.ab != baseline) {
                                            rqVar.g = true;
                                        }
                                    } else {
                                        i4 = -1;
                                        rqVar.c = i;
                                        rqVar.d = i2;
                                        rqVar.f = z9;
                                        rqVar.e = i4;
                                        return;
                                    }
                                }
                                i4 = baseline;
                                rqVar.c = i;
                                rqVar.d = i2;
                                rqVar.f = z9;
                                rqVar.e = i4;
                                return;
                            }
                            return;
                        }
                        throw null;
                    }
                    throw null;
                }
                return;
            }
            rqVar.c = 0;
            rqVar.d = 0;
            rqVar.e = 0;
        }
    }
}
