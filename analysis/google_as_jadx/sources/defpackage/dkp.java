package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import j$.util.Objects;
import j$.util.Optional;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: dkp  reason: default package */
/* loaded from: classes.dex */
public final class dkp implements View.OnTouchListener {
    private static final lph k = flc.a;
    public final dkf a;
    public final dkk b;
    public final dld c;
    public final dlt d;
    public final Runnable e;
    public final mar f;
    public boolean g;
    public final cji h;
    public final dig j;
    private final cnt l;
    public boolean i = false;
    private final dko m = new dko(this);

    public dkp(Context context, dig digVar, dkf dkfVar, dkk dkkVar, mar marVar, cji cjiVar, cnt cntVar) {
        this.j = digVar;
        this.a = dkfVar;
        this.b = dkkVar;
        this.c = new dld(ViewConfiguration.get(context), dkfVar);
        this.d = new dlt(context);
        this.f = marVar;
        Objects.requireNonNull(dkkVar);
        this.e = new dkm(dkkVar, 1);
        this.h = cjiVar;
        this.l = cntVar;
    }

    public final void a() {
        dig digVar = this.j;
        djx djxVar = digVar.a;
        djxVar.a(djxVar.a, 1.0f);
        digVar.d.p.setElevation(digVar.c);
        digVar.d.g.o();
        if (digVar.d.g.y()) {
            digVar.d.y.d();
        }
        if (this.i) {
            dkf dkfVar = this.a;
            if (dkfVar.e.getTranslationY() < dkfVar.e.getHeight() / 4.0f) {
                this.a.e.animate().translationY(0.0f).start();
            } else {
                final dkf dkfVar2 = this.a;
                dig digVar2 = this.j;
                Objects.requireNonNull(digVar2);
                final dkm dkmVar = new dkm(digVar2, 0);
                dkfVar2.e.animate().translationYBy(dkfVar2.e.getHeight()).setDuration(200L).withEndAction(new Runnable() { // from class: dke
                    @Override // java.lang.Runnable
                    public final void run() {
                        dkf dkfVar3 = dkf.this;
                        dkfVar3.e.setVisibility(8);
                        dkfVar3.e.setTranslationY(0.0f);
                        dkmVar.run();
                    }
                }).start();
                this.l.h(3);
                return;
            }
        }
        dig digVar3 = this.j;
        int i = ((WindowManager.LayoutParams) digVar3.d.n.getLayoutParams()).x;
        int i2 = ((WindowManager.LayoutParams) digVar3.d.n.getLayoutParams()).y;
        if (digVar3.d.am()) {
            dkd dkdVar = digVar3.d.e;
            HashMap hashMap = dkdVar.r.a;
            Integer valueOf = Integer.valueOf(i);
            hashMap.put("xPositionLandscape", valueOf);
            dkdVar.l.i(valueOf);
            dkd dkdVar2 = digVar3.d.e;
            HashMap hashMap2 = dkdVar2.r.a;
            Integer valueOf2 = Integer.valueOf(i2);
            hashMap2.put("yPositionLandscape", valueOf2);
            dkdVar2.n.i(valueOf2);
            return;
        }
        dkd dkdVar3 = digVar3.d.e;
        HashMap hashMap3 = dkdVar3.r.a;
        Integer valueOf3 = Integer.valueOf(i);
        hashMap3.put("xPositionPortrait", valueOf3);
        dkdVar3.k.i(valueOf3);
        dkd dkdVar4 = digVar3.d.e;
        HashMap hashMap4 = dkdVar4.r.a;
        Integer valueOf4 = Integer.valueOf(i2);
        hashMap4.put("yPositionPortrait", valueOf4);
        dkdVar4.m.i(valueOf4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0162  */
    /* JADX WARN: Type inference failed for: r3v35, types: [android.animation.TimeInterpolator, java.lang.Object] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        Interpolator interpolator;
        boolean z4;
        boolean z5;
        boolean z6;
        VelocityTracker velocityTracker;
        int i;
        dld dldVar = this.c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 6 && dldVar.n) {
                            dldVar.a(motionEvent);
                            int actionIndex = motionEvent.getActionIndex();
                            if (motionEvent.getPointerId(actionIndex) == dldVar.t) {
                                if (actionIndex == 0) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                dldVar.t = motionEvent.getPointerId(i);
                                dldVar.j.set(motionEvent.getRawX(), motionEvent.getRawY());
                            }
                        }
                    }
                    velocityTracker = dldVar.d;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        dldVar.d = null;
                    }
                } else if (dldVar.n) {
                    dldVar.a(motionEvent);
                    if (motionEvent.findPointerIndex(dldVar.t) == -1) {
                        ((lpe) ((lpe) dld.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsTouchState", "onTouchEvent", 96, "CaptionsTouchState.java")).t("Invalid active pointer id on MOVE: %d", dldVar.t);
                    } else {
                        float rawX = motionEvent.getRawX();
                        float rawY = motionEvent.getRawY();
                        dldVar.k.set(rawX - dldVar.j.x, rawY - dldVar.j.y);
                        dldVar.i.set(rawX - dldVar.h.x, rawY - dldVar.h.y);
                        float length = dldVar.i.length();
                        float scaledTouchSlop = dldVar.b.getScaledTouchSlop();
                        if (!dldVar.q) {
                            if (!dldVar.p) {
                                if (length > scaledTouchSlop) {
                                    dldVar.p = true;
                                    dldVar.s = true;
                                }
                            } else {
                                dldVar.s = false;
                            }
                        }
                        dldVar.j.set(rawX, rawY);
                    }
                }
            } else if (dldVar.n) {
                dldVar.a(motionEvent);
                VelocityTracker velocityTracker2 = dldVar.d;
                if (velocityTracker2 != null) {
                    velocityTracker2.computeCurrentVelocity(1000, dldVar.b.getScaledMaximumFlingVelocity());
                    dldVar.l.set(dldVar.d.getXVelocity(), dldVar.d.getYVelocity());
                }
                if (motionEvent.findPointerIndex(dldVar.t) == -1) {
                    ((lpe) ((lpe) dld.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsTouchState", "onTouchEvent", 154, "CaptionsTouchState.java")).t("Invalid active pointer id on UP: %d", dldVar.t);
                } else {
                    dldVar.g = motionEvent.getEventTime();
                    dldVar.j.set(motionEvent.getRawX(), motionEvent.getRawY());
                    if (!dldVar.p && !dldVar.q) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    dldVar.r = z5;
                    if (!z5) {
                        long j = dldVar.f;
                        if (j > 0 && dldVar.g - j < ViewConfiguration.getDoubleTapTimeout()) {
                            z6 = true;
                            dldVar.o = z6;
                            if (!z6 && !dldVar.p && !dldVar.q) {
                                ViewConfiguration.getDoubleTapTimeout();
                            }
                            dldVar.f = dldVar.g;
                            velocityTracker = dldVar.d;
                            if (velocityTracker != null) {
                            }
                        }
                    }
                    z6 = false;
                    dldVar.o = z6;
                    if (!z6) {
                        ViewConfiguration.getDoubleTapTimeout();
                    }
                    dldVar.f = dldVar.g;
                    velocityTracker = dldVar.d;
                    if (velocityTracker != null) {
                    }
                }
            }
        } else {
            boolean z7 = dldVar.m;
            VelocityTracker velocityTracker3 = dldVar.d;
            if (velocityTracker3 == null) {
                dldVar.d = VelocityTracker.obtain();
            } else {
                velocityTracker3.clear();
            }
            dldVar.a(motionEvent);
            dldVar.t = motionEvent.getPointerId(0);
            dldVar.j.set(motionEvent.getRawX(), motionEvent.getRawY());
            dldVar.h.set(dldVar.j);
            dldVar.n = true;
            dldVar.e = motionEvent.getEventTime();
            dkf dkfVar = dldVar.c;
            PointF pointF = dldVar.h;
            if (dkfVar.f.isPresent()) {
                View view2 = (View) dkfVar.f.get();
                int i2 = dkfVar.g;
                Rect q = ws.q(view2);
                int i3 = i2 / 2;
                q.top -= i3;
                q.bottom += i3;
                if (view2.getVisibility() == 0 && q.contains((int) pointF.x, (int) pointF.y)) {
                    z = true;
                    dldVar.q = z;
                }
            }
            z = false;
            dldVar.q = z;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        ((lpe) ((lpe) k.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsGestureListener", "onTouch", 99, "CaptionsGestureListener.java")).t("Unexpected action: %d", motionEvent.getAction());
                        this.c.b();
                        return false;
                    }
                } else {
                    if (this.c.s) {
                        dig digVar = this.j;
                        djx djxVar = digVar.a;
                        djxVar.a(1.0f, djxVar.a);
                        digVar.d.p.setElevation(digVar.b);
                        digVar.d.g.k();
                    }
                    dko dkoVar = this.m;
                    dld dldVar2 = this.c;
                    if (dldVar2.n) {
                        if (dldVar2.s) {
                            map mapVar = dkoVar.a;
                            if (mapVar != null) {
                                mapVar.cancel(false);
                            }
                            dkoVar.g.b.a();
                        }
                        PointF pointF2 = dldVar2.i;
                        int i4 = (int) pointF2.x;
                        int i5 = (int) pointF2.y;
                        if (dldVar2.q) {
                            dkoVar.g.j.a(i5);
                        } else if (dldVar2.p) {
                            int c = dkoVar.g.a.c();
                            dkoVar.e = c;
                            int max = Math.max(0, c - dkoVar.d);
                            dkoVar.f = max;
                            if (i5 >= max) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            dkp dkpVar = dkoVar.g;
                            if (dkpVar.g) {
                                dkpVar.g = z4;
                            }
                            if (z4 && !dkpVar.i) {
                                dkpVar.i = true;
                            }
                            if (dkpVar.h.H()) {
                                dkf dkfVar2 = dkoVar.g.a;
                                int i6 = dkoVar.c + i4;
                                if (!dkfVar2.c.isAttachedToWindow()) {
                                    ((lpe) ((lpe) dkf.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionViewPositionManager", "setXPosition", 70, "CaptionViewPositionManager.java")).s("Tried to set X position of a detached view, ignoring");
                                } else {
                                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) dkfVar2.c.getLayoutParams();
                                    layoutParams.x = dkf.i(i6, dkfVar2.b());
                                    dkfVar2.d.updateViewLayout(dkfVar2.c, layoutParams);
                                }
                            }
                            if (z4) {
                                dkoVar.g.a.h(dkoVar.e);
                                dkoVar.g.a.g(i5 - dkoVar.f);
                            } else {
                                dkoVar.g.a.h(dkoVar.d + i5);
                                dkoVar.g.a.g(0);
                            }
                        }
                    }
                }
            } else {
                if (!this.c.p) {
                    view.performClick();
                }
                dko dkoVar2 = this.m;
                dld dldVar3 = this.c;
                dkk dkkVar = dkoVar2.g.b;
                View view3 = dkkVar.e;
                if (view3 != null) {
                    view3.animate().alpha(0.0f).setInterpolator(dkk.b).setStartDelay(0L).setDuration(225L).withEndAction(new dkj(dkkVar, 0)).start();
                }
                if (dldVar3.n) {
                    if (dldVar3.o) {
                        dkoVar2.g.j.d.H();
                        dkoVar2.g.a();
                    } else {
                        if (!dldVar3.q && !dldVar3.p) {
                            dkp dkpVar2 = dkoVar2.g;
                            dld dldVar4 = dkpVar2.c;
                            if (dldVar4.g - dldVar4.e < 500) {
                                dkoVar2.b = dkpVar2.f.d(new dkm(dkoVar2, 2), 200L, TimeUnit.MILLISECONDS);
                            }
                        }
                        PointF pointF3 = dldVar3.l;
                        float length2 = PointF.length(pointF3.x, pointF3.y);
                        int i7 = (int) dldVar3.i.y;
                        final dkp dkpVar3 = dkoVar2.g;
                        if (!dkpVar3.i && length2 > dkpVar3.d.b) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (dldVar3.q) {
                            dkpVar3.j.a(i7);
                        } else if (dldVar3.p && z3) {
                            Interpolator interpolator2 = dlu.a;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(dkpVar3.a.e(), dkoVar2.g.a.e() + i7);
                            ofFloat.setDuration(0L);
                            ofFloat.setInterpolator(interpolator2);
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dkl
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    dkp.this.a.h((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                                }
                            });
                            dlt dltVar = dkoVar2.g.d;
                            double sqrt = Math.sqrt(Math.abs(f) / Math.abs(f)) * 2.5d;
                            float abs = Math.abs(i7 + 0.0f);
                            float abs2 = Math.abs(length2);
                            float a = dlt.a(0.75f, 1.0f / dltVar.c, 1.0f);
                            float f2 = (a * abs) / abs2;
                            if (Float.isNaN(1.0f)) {
                                ((lpe) ((lpe) dlt.a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/FlingAnimationUtils", "getInterpolator", 139, "FlingAnimationUtils.java")).s("Invalid velocity factor");
                                interpolator = dlu.b;
                            } else {
                                if (a != dltVar.e || dltVar.f != 1.0f) {
                                    float f3 = a * 0.0f;
                                    float f4 = dltVar.c;
                                    try {
                                        dltVar.d = new PathInterpolator(0.0f, f3, f4, 1.0f);
                                        dltVar.e = a;
                                        dltVar.f = 1.0f;
                                    } catch (IllegalArgumentException e) {
                                        throw new IllegalArgumentException("Illegal path with x1=0.0 y1=" + f3 + " x2=" + f4 + " y2=1.0", e);
                                    }
                                }
                                interpolator = dltVar.d;
                            }
                            float f5 = (float) sqrt;
                            if (f2 <= f5) {
                                dltVar.g.a = interpolator;
                            } else {
                                if (abs2 >= dltVar.b) {
                                    dltVar.g.a = new dlr(new dls(f5, abs2, abs), interpolator, dlu.b);
                                } else {
                                    dltVar.g.a = dlu.a;
                                }
                                f2 = f5;
                            }
                            ndp ndpVar = dltVar.g;
                            ofFloat.setDuration(f2 * 1000.0f);
                            ofFloat.setInterpolator(ndpVar.a);
                            ofFloat.addListener(new dkn(dkoVar2));
                            ofFloat.start();
                        }
                        dkoVar2.g.a();
                    }
                }
            }
            this.c.b();
        } else {
            dig digVar2 = this.j;
            digVar2.d.K();
            digVar2.d.I();
            digVar2.d.g.p();
            if (digVar2.d.g.y()) {
                digVar2.d.y.c();
            }
            dko dkoVar3 = this.m;
            dld dldVar5 = this.c;
            if (dldVar5.n) {
                map mapVar2 = dkoVar3.b;
                if (mapVar2 != null) {
                    mapVar2.cancel(false);
                }
                dkoVar3.e = dkoVar3.g.a.c();
                dkoVar3.d = dkoVar3.g.a.e();
                dkoVar3.c = dkoVar3.g.a.d();
                dkoVar3.f = Math.max(0, dkoVar3.e - dkoVar3.d);
                dkp dkpVar4 = dkoVar3.g;
                if (dldVar5.h.y >= dkoVar3.e) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dkpVar4.g = z2;
                dkp dkpVar5 = dkoVar3.g;
                dkpVar5.i = false;
                if (!dldVar5.q) {
                    if (dkpVar5.g) {
                        dkpVar5.b.a();
                    } else {
                        dkoVar3.a = dkpVar5.f.d(dkpVar5.e, 225L, TimeUnit.MILLISECONDS);
                    }
                } else {
                    dig digVar3 = dkpVar5.j;
                    dit ditVar = digVar3.d;
                    int r = ditVar.r();
                    ditVar.r = Optional.of(new dio(ditVar.t() - r, (ditVar.z.i() - ws.q(ditVar.n).bottom) + ditVar.g.c(ditVar.H), r));
                    digVar3.d.h.c(1);
                }
            }
        }
        return true;
    }
}
