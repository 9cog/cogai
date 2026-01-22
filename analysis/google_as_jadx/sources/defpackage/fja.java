package defpackage;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.method.Touch;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
/* compiled from: PG */
/* renamed from: fja  reason: default package */
/* loaded from: classes.dex */
public final class fja extends LinkMovementMethod {
    public static final /* synthetic */ int a = 0;
    private final MovementMethod b;

    public fja(MovementMethod movementMethod) {
        this.b = movementMethod;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        ogo.e(textView, "widget");
        ogo.e(spannable, "buffer");
        ogo.e(motionEvent, "event");
        int action = motionEvent.getAction();
        if (action != 0 && action != 1) {
            return Touch.onTouchEvent(textView, spannable, motionEvent);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float totalPaddingLeft = x - textView.getTotalPaddingLeft();
        float totalPaddingTop = y - textView.getTotalPaddingTop();
        Layout layout = textView.getLayout();
        ogo.d(layout, "getLayout(...)");
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((int) (totalPaddingTop + textView.getScrollY())), totalPaddingLeft + textView.getScrollX());
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        ogo.b(clickableSpanArr);
        if (clickableSpanArr.length != 0) {
            ClickableSpan clickableSpan = clickableSpanArr[0];
            int spanStart = spannable.getSpanStart(clickableSpan);
            int spanEnd = spannable.getSpanEnd(clickableSpan);
            if (spanStart <= offsetForHorizontal && offsetForHorizontal < spanEnd) {
                if (action == 1) {
                    clickableSpan.onClick(textView);
                } else {
                    Selection.setSelection(spannable, spanStart, spanEnd);
                }
                return true;
            }
        }
        Selection.removeSelection(spannable);
        MovementMethod movementMethod = this.b;
        if (movementMethod != null) {
            return movementMethod.onTouchEvent(textView, spannable, motionEvent);
        }
        Touch.onTouchEvent(textView, spannable, motionEvent);
        return false;
    }
}
