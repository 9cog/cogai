package defpackage;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
/* compiled from: PG */
/* renamed from: dld  reason: default package */
/* loaded from: classes.dex */
public final class dld {
    public static final lph a = flc.a;
    public final ViewConfiguration b;
    public final dkf c;
    public VelocityTracker d;
    public long e = 0;
    public long f = 0;
    public long g = 0;
    public final PointF h = new PointF();
    public final PointF i = new PointF();
    public final PointF j = new PointF();
    public final PointF k = new PointF();
    public final PointF l = new PointF();
    public final boolean m = true;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public int t;

    public dld(ViewConfiguration viewConfiguration, dkf dkfVar) {
        this.b = viewConfiguration;
        this.c = dkfVar;
    }

    public final void a(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        VelocityTracker velocityTracker = this.d;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    public final void b() {
        this.p = false;
        this.s = false;
        this.q = false;
        this.n = false;
        this.r = false;
        this.o = false;
    }
}
