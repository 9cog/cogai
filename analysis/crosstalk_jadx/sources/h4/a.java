package h4;

import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
/* loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* renamed from: e  reason: collision with root package name */
    private final Dialog f9583e;

    /* renamed from: f  reason: collision with root package name */
    private final int f9584f;

    /* renamed from: g  reason: collision with root package name */
    private final int f9585g;

    /* renamed from: h  reason: collision with root package name */
    private final int f9586h;

    public a(Dialog dialog, Rect rect) {
        this.f9583e = dialog;
        this.f9584f = rect.left;
        this.f9585g = rect.top;
        this.f9586h = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(16908290);
        int left = this.f9584f + findViewById.getLeft();
        int width = findViewById.getWidth() + left;
        int top = this.f9585g + findViewById.getTop();
        if (new RectF(left, top, width, findViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i10 = this.f9586h;
            obtain.setLocation((-i10) - 1, (-i10) - 1);
        }
        view.performClick();
        return this.f9583e.onTouchEvent(obtain);
    }
}
