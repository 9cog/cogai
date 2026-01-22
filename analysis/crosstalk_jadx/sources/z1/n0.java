package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import z1.l;
/* loaded from: classes.dex */
public abstract class n0 extends l {
    private static final String[] O = {"android:visibility:visibility", "android:visibility:parent"};
    private int N = 3;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f16733a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f16734b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f16735c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f16733a = viewGroup;
            this.f16734b = view;
            this.f16735c = view2;
        }

        @Override // z1.m, z1.l.f
        public void b(l lVar) {
            if (this.f16734b.getParent() == null) {
                x.a(this.f16733a).c(this.f16734b);
            } else {
                n0.this.i();
            }
        }

        @Override // z1.l.f
        public void c(l lVar) {
            this.f16735c.setTag(i.save_overlay_view, null);
            x.a(this.f16733a).d(this.f16734b);
            lVar.V(this);
        }

        @Override // z1.m, z1.l.f
        public void d(l lVar) {
            x.a(this.f16733a).d(this.f16734b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter implements l.f {

        /* renamed from: a  reason: collision with root package name */
        private final View f16737a;

        /* renamed from: b  reason: collision with root package name */
        private final int f16738b;

        /* renamed from: c  reason: collision with root package name */
        private final ViewGroup f16739c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f16740d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f16741e;

        /* renamed from: f  reason: collision with root package name */
        boolean f16742f = false;

        b(View view, int i10, boolean z9) {
            this.f16737a = view;
            this.f16738b = i10;
            this.f16739c = (ViewGroup) view.getParent();
            this.f16740d = z9;
            g(true);
        }

        private void f() {
            if (!this.f16742f) {
                a0.h(this.f16737a, this.f16738b);
                ViewGroup viewGroup = this.f16739c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z9) {
            ViewGroup viewGroup;
            if (!this.f16740d || this.f16741e == z9 || (viewGroup = this.f16739c) == null) {
                return;
            }
            this.f16741e = z9;
            x.c(viewGroup, z9);
        }

        @Override // z1.l.f
        public void a(l lVar) {
        }

        @Override // z1.l.f
        public void b(l lVar) {
            g(true);
        }

        @Override // z1.l.f
        public void c(l lVar) {
            f();
            lVar.V(this);
        }

        @Override // z1.l.f
        public void d(l lVar) {
            g(false);
        }

        @Override // z1.l.f
        public void e(l lVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f16742f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f16742f) {
                return;
            }
            a0.h(this.f16737a, this.f16738b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f16742f) {
                return;
            }
            a0.h(this.f16737a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        boolean f16743a;

        /* renamed from: b  reason: collision with root package name */
        boolean f16744b;

        /* renamed from: c  reason: collision with root package name */
        int f16745c;

        /* renamed from: d  reason: collision with root package name */
        int f16746d;

        /* renamed from: e  reason: collision with root package name */
        ViewGroup f16747e;

        /* renamed from: f  reason: collision with root package name */
        ViewGroup f16748f;

        c() {
        }
    }

    private void i0(s sVar) {
        sVar.f16756a.put("android:visibility:visibility", Integer.valueOf(sVar.f16757b.getVisibility()));
        sVar.f16756a.put("android:visibility:parent", sVar.f16757b.getParent());
        int[] iArr = new int[2];
        sVar.f16757b.getLocationOnScreen(iArr);
        sVar.f16756a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
        if (r9 == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
        if (r0.f16747e == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
        if (r0.f16745c == 0) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private c j0(s sVar, s sVar2) {
        c cVar = new c();
        cVar.f16743a = false;
        cVar.f16744b = false;
        if (sVar == null || !sVar.f16756a.containsKey("android:visibility:visibility")) {
            cVar.f16745c = -1;
            cVar.f16747e = null;
        } else {
            cVar.f16745c = ((Integer) sVar.f16756a.get("android:visibility:visibility")).intValue();
            cVar.f16747e = (ViewGroup) sVar.f16756a.get("android:visibility:parent");
        }
        if (sVar2 == null || !sVar2.f16756a.containsKey("android:visibility:visibility")) {
            cVar.f16746d = -1;
            cVar.f16748f = null;
        } else {
            cVar.f16746d = ((Integer) sVar2.f16756a.get("android:visibility:visibility")).intValue();
            cVar.f16748f = (ViewGroup) sVar2.f16756a.get("android:visibility:parent");
        }
        if (sVar == null || sVar2 == null) {
            if (sVar != null || cVar.f16746d != 0) {
                if (sVar2 == null) {
                }
                return cVar;
            }
            cVar.f16744b = true;
        } else {
            int i10 = cVar.f16745c;
            int i11 = cVar.f16746d;
            if (i10 == i11 && cVar.f16747e == cVar.f16748f) {
                return cVar;
            }
            if (i10 != i11) {
                if (i10 != 0) {
                }
                cVar.f16744b = false;
            } else {
                if (cVar.f16748f != null) {
                }
                cVar.f16744b = false;
            }
        }
        cVar.f16743a = true;
        return cVar;
    }

    @Override // z1.l
    public String[] J() {
        return O;
    }

    @Override // z1.l
    public boolean L(s sVar, s sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar == null || sVar2 == null || sVar2.f16756a.containsKey("android:visibility:visibility") == sVar.f16756a.containsKey("android:visibility:visibility")) {
            c j02 = j0(sVar, sVar2);
            if (j02.f16743a) {
                return j02.f16745c == 0 || j02.f16746d == 0;
            }
            return false;
        }
        return false;
    }

    @Override // z1.l
    public void j(s sVar) {
        i0(sVar);
    }

    public abstract Animator k0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    public Animator l0(ViewGroup viewGroup, s sVar, int i10, s sVar2, int i11) {
        if ((this.N & 1) != 1 || sVar2 == null) {
            return null;
        }
        if (sVar == null) {
            View view = (View) sVar2.f16757b.getParent();
            if (j0(z(view, false), K(view, false)).f16743a) {
                return null;
            }
        }
        return k0(viewGroup, sVar2.f16757b, sVar, sVar2);
    }

    public abstract Animator m0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    @Override // z1.l
    public void n(s sVar) {
        i0(sVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0089, code lost:
        if (r17.A != false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator n0(ViewGroup viewGroup, s sVar, int i10, s sVar2, int i11) {
        View view;
        boolean z9;
        boolean z10;
        View view2;
        if ((this.N & 2) == 2 && sVar != null) {
            View view3 = sVar.f16757b;
            View view4 = sVar2 != null ? sVar2.f16757b : null;
            int i12 = i.save_overlay_view;
            View view5 = (View) view3.getTag(i12);
            if (view5 != null) {
                view2 = null;
                z10 = true;
            } else if (view4 == null || view4.getParent() == null) {
                if (view4 != null) {
                    view = null;
                    z9 = false;
                    if (z9) {
                        if (view3.getParent() != null) {
                            if (view3.getParent() instanceof View) {
                                View view6 = (View) view3.getParent();
                                if (j0(K(view6, true), z(view6, true)).f16743a) {
                                    int id = view6.getId();
                                    if (view6.getParent() == null) {
                                        if (id != -1) {
                                            if (viewGroup.findViewById(id) != null) {
                                            }
                                        }
                                    }
                                } else {
                                    view4 = r.a(viewGroup, view3, view6);
                                }
                            }
                        }
                        view2 = view;
                        z10 = false;
                        view5 = view3;
                    }
                    z10 = false;
                    View view7 = view;
                    view5 = view4;
                    view2 = view7;
                }
                view4 = null;
                view = null;
                z9 = true;
                if (z9) {
                }
                z10 = false;
                View view72 = view;
                view5 = view4;
                view2 = view72;
            } else {
                if (i11 == 4 || view3 == view4) {
                    view = view4;
                    z9 = false;
                    view4 = null;
                    if (z9) {
                    }
                    z10 = false;
                    View view722 = view;
                    view5 = view4;
                    view2 = view722;
                }
                view4 = null;
                view = null;
                z9 = true;
                if (z9) {
                }
                z10 = false;
                View view7222 = view;
                view5 = view4;
                view2 = view7222;
            }
            if (view5 == null) {
                if (view2 != null) {
                    int visibility = view2.getVisibility();
                    a0.h(view2, 0);
                    Animator m02 = m0(viewGroup, view2, sVar, sVar2);
                    if (m02 != null) {
                        b bVar = new b(view2, i11, true);
                        m02.addListener(bVar);
                        z1.a.a(m02, bVar);
                        c(bVar);
                    } else {
                        a0.h(view2, visibility);
                    }
                    return m02;
                }
                return null;
            }
            if (!z10) {
                int[] iArr = (int[]) sVar.f16756a.get("android:visibility:screenLocation");
                int i13 = iArr[0];
                int i14 = iArr[1];
                int[] iArr2 = new int[2];
                viewGroup.getLocationOnScreen(iArr2);
                view5.offsetLeftAndRight((i13 - iArr2[0]) - view5.getLeft());
                view5.offsetTopAndBottom((i14 - iArr2[1]) - view5.getTop());
                x.a(viewGroup).c(view5);
            }
            Animator m03 = m0(viewGroup, view5, sVar, sVar2);
            if (!z10) {
                if (m03 == null) {
                    x.a(viewGroup).d(view5);
                } else {
                    view3.setTag(i12, view5);
                    c(new a(viewGroup, view5, view3));
                }
            }
            return m03;
        }
        return null;
    }

    public void o0(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.N = i10;
    }

    @Override // z1.l
    public Animator t(ViewGroup viewGroup, s sVar, s sVar2) {
        c j02 = j0(sVar, sVar2);
        if (j02.f16743a) {
            if (j02.f16747e == null && j02.f16748f == null) {
                return null;
            }
            return j02.f16744b ? l0(viewGroup, sVar, j02.f16745c, sVar2, j02.f16746d) : n0(viewGroup, sVar, j02.f16745c, sVar2, j02.f16746d);
        }
        return null;
    }
}
