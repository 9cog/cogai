package defpackage;

import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
/* compiled from: PG */
/* renamed from: lj  reason: default package */
/* loaded from: classes.dex */
public final class lj implements Runnable {
    public OverScroller a;
    final /* synthetic */ RecyclerView c;
    private int d;
    private int e;
    Interpolator b = RecyclerView.c;
    private boolean f = false;
    private boolean g = false;

    public lj(RecyclerView recyclerView) {
        this.c = recyclerView;
        this.a = new OverScroller(recyclerView.getContext(), RecyclerView.c);
    }

    private final void e() {
        this.c.removeCallbacks(this);
        int i = wt.a;
        this.c.postOnAnimation(this);
    }

    public final void a(int i, int i2) {
        this.c.W(2);
        this.e = 0;
        this.d = 0;
        Interpolator interpolator = this.b;
        Interpolator interpolator2 = RecyclerView.c;
        if (interpolator != interpolator2) {
            this.b = interpolator2;
            this.a = new OverScroller(this.c.getContext(), RecyclerView.c);
        }
        this.a.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        if (this.f) {
            this.g = true;
        } else {
            e();
        }
    }

    public final void c(int i, int i2, int i3, Interpolator interpolator) {
        boolean z;
        int height;
        if (i3 == Integer.MIN_VALUE) {
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            if (abs > abs2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                height = this.c.getWidth();
            } else {
                height = this.c.getHeight();
            }
            if (true != z) {
                abs = abs2;
            }
            i3 = Math.min((int) (((abs / height) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.c;
        }
        if (this.b != interpolator) {
            this.b = interpolator;
            this.a = new OverScroller(this.c.getContext(), interpolator);
        }
        this.e = 0;
        this.d = 0;
        this.c.W(2);
        this.a.startScroll(0, 0, i, i2, i4);
        b();
    }

    public final void d() {
        this.c.removeCallbacks(this);
        this.a.abortAnimation();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01af  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        boolean awakenScrollBars;
        boolean z;
        RecyclerView recyclerView;
        lg lgVar;
        int i3;
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2.n == null) {
            d();
            return;
        }
        this.g = false;
        this.f = true;
        recyclerView2.v();
        OverScroller overScroller = this.a;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i4 = currX - this.d;
            int i5 = currY - this.e;
            this.d = currX;
            this.e = currY;
            RecyclerView recyclerView3 = this.c;
            int aj = RecyclerView.aj(i4, recyclerView3.A, recyclerView3.C, recyclerView3.getWidth());
            RecyclerView recyclerView4 = this.c;
            int aj2 = RecyclerView.aj(i5, recyclerView4.B, recyclerView4.D, recyclerView4.getHeight());
            RecyclerView recyclerView5 = this.c;
            int[] iArr = recyclerView5.Q;
            iArr[0] = 0;
            iArr[1] = 0;
            if (recyclerView5.ad(aj, aj2, iArr, null, 1)) {
                int[] iArr2 = this.c.Q;
                aj -= iArr2[0];
                aj2 -= iArr2[1];
            }
            if (this.c.getOverScrollMode() != 2) {
                this.c.u(aj, aj2);
            }
            RecyclerView recyclerView6 = this.c;
            if (recyclerView6.m != null) {
                int[] iArr3 = recyclerView6.Q;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView6.S(aj, aj2, iArr3);
                RecyclerView recyclerView7 = this.c;
                int[] iArr4 = recyclerView7.Q;
                i2 = iArr4[0];
                i = iArr4[1];
                aj -= i2;
                aj2 -= i;
                lg lgVar2 = recyclerView7.n.t;
                if (lgVar2 != null && !lgVar2.d && lgVar2.e) {
                    int a = recyclerView7.K.a();
                    if (a == 0) {
                        lgVar2.c();
                    } else if (lgVar2.a >= a) {
                        lgVar2.a = a - 1;
                        lgVar2.b(i2, i);
                    } else {
                        lgVar2.b(i2, i);
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (!this.c.p.isEmpty()) {
                this.c.invalidate();
            }
            RecyclerView recyclerView8 = this.c;
            int[] iArr5 = recyclerView8.Q;
            iArr5[0] = 0;
            iArr5[1] = 0;
            recyclerView8.z(i2, i, aj, aj2, null, 1, iArr5);
            RecyclerView recyclerView9 = this.c;
            int[] iArr6 = recyclerView9.Q;
            int i6 = aj - iArr6[0];
            int i7 = aj2 - iArr6[1];
            if (i2 == 0) {
                if (i != 0) {
                    i2 = 0;
                } else {
                    i = 0;
                    i2 = 0;
                    awakenScrollBars = this.c.awakenScrollBars();
                    if (!awakenScrollBars) {
                        this.c.invalidate();
                    }
                    int currX2 = overScroller.getCurrX();
                    int finalX = overScroller.getFinalX();
                    int currY2 = overScroller.getCurrY();
                    int finalY = overScroller.getFinalY();
                    if (!overScroller.isFinished()) {
                        if (currX2 != finalX && i6 == 0) {
                            i6 = 0;
                            z = false;
                        } else if (currY2 != finalY && i7 == 0) {
                            i7 = 0;
                            z = false;
                        }
                        recyclerView = this.c;
                        lgVar = recyclerView.n.t;
                        if ((lgVar != null || !lgVar.d) && z) {
                            if (recyclerView.getOverScrollMode() != 2) {
                                int currVelocity = (int) overScroller.getCurrVelocity();
                                if (i6 < 0) {
                                    i3 = -currVelocity;
                                } else if (i6 > 0) {
                                    i3 = currVelocity;
                                } else {
                                    i3 = 0;
                                }
                                if (i7 < 0) {
                                    currVelocity = -currVelocity;
                                } else if (i7 <= 0) {
                                    currVelocity = 0;
                                }
                                RecyclerView recyclerView10 = this.c;
                                if (i3 < 0) {
                                    recyclerView10.C();
                                    if (recyclerView10.A.isFinished()) {
                                        recyclerView10.A.onAbsorb(-i3);
                                    }
                                } else if (i3 > 0) {
                                    recyclerView10.D();
                                    if (recyclerView10.C.isFinished()) {
                                        recyclerView10.C.onAbsorb(i3);
                                    }
                                }
                                if (currVelocity < 0) {
                                    recyclerView10.E();
                                    if (recyclerView10.B.isFinished()) {
                                        recyclerView10.B.onAbsorb(-currVelocity);
                                    }
                                } else if (currVelocity > 0) {
                                    recyclerView10.B();
                                    if (recyclerView10.D.isFinished()) {
                                        recyclerView10.D.onAbsorb(currVelocity);
                                    }
                                }
                                if (i3 != 0 || currVelocity != 0) {
                                    recyclerView10.postInvalidateOnAnimation();
                                }
                            }
                            if (RecyclerView.b) {
                                this.c.J.b();
                            }
                        } else {
                            b();
                            RecyclerView recyclerView11 = this.c;
                            jp jpVar = recyclerView11.I;
                            if (jpVar != null) {
                                jpVar.a(recyclerView11, i2, i);
                            }
                        }
                        if (Build.VERSION.SDK_INT >= 35) {
                            kr.m(this.c, Math.abs(overScroller.getCurrVelocity()));
                        }
                    }
                    z = true;
                    recyclerView = this.c;
                    lgVar = recyclerView.n.t;
                    if (lgVar != null) {
                    }
                    if (recyclerView.getOverScrollMode() != 2) {
                    }
                    if (RecyclerView.b) {
                    }
                    if (Build.VERSION.SDK_INT >= 35) {
                    }
                }
            }
            recyclerView9.A(i2, i);
            awakenScrollBars = this.c.awakenScrollBars();
            if (!awakenScrollBars) {
            }
            int currX22 = overScroller.getCurrX();
            int finalX2 = overScroller.getFinalX();
            int currY22 = overScroller.getCurrY();
            int finalY2 = overScroller.getFinalY();
            if (!overScroller.isFinished()) {
            }
            z = true;
            recyclerView = this.c;
            lgVar = recyclerView.n.t;
            if (lgVar != null) {
            }
            if (recyclerView.getOverScrollMode() != 2) {
            }
            if (RecyclerView.b) {
            }
            if (Build.VERSION.SDK_INT >= 35) {
            }
        }
        lg lgVar3 = this.c.n.t;
        if (lgVar3 != null && lgVar3.d) {
            lgVar3.b(0, 0);
        }
        this.f = false;
        if (this.g) {
            e();
            return;
        }
        this.c.W(0);
        this.c.aa(1);
    }
}
