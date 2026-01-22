package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import java.util.List;
/* compiled from: PG */
/* renamed from: kcv  reason: default package */
/* loaded from: classes.dex */
public final class kcv extends yq {
    private final TextView f;

    public kcv(TextView textView) {
        super(textView);
        this.f = textView;
    }

    private final CharSequence u(ClickableSpan clickableSpan) {
        CharSequence text = this.f.getText();
        if (text instanceof Spanned) {
            Spanned spanned = (Spanned) text;
            return spanned.subSequence(spanned.getSpanStart(clickableSpan), spanned.getSpanEnd(clickableSpan));
        }
        return text;
    }

    @Override // defpackage.vu
    public final void c(View view, xq xqVar) {
        super.c(view, xqVar);
        xqVar.a.removeAction((AccessibilityNodeInfo.AccessibilityAction) xp.a.k);
        xqVar.p(false);
    }

    @Override // defpackage.yq
    protected final void k(List list) {
        CharSequence text = this.f.getText();
        if (text instanceof Spanned) {
            Spanned spanned = (Spanned) text;
            for (ClickableSpan clickableSpan : (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class)) {
                list.add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
            }
        }
    }

    @Override // defpackage.yq
    protected final void m(int i, AccessibilityEvent accessibilityEvent) {
        ClickableSpan s = s(i);
        if (s != null) {
            accessibilityEvent.setContentDescription(u(s));
            return;
        }
        Log.w("TvLinksAccessibilityHelper", a.ak(i, "LinkSpan is null for offset: "));
        accessibilityEvent.setContentDescription(this.f.getText());
    }

    @Override // defpackage.yq
    protected final void n(int i, xq xqVar) {
        ClickableSpan s = s(i);
        Rect rect = new Rect();
        if (s != null) {
            xqVar.r(u(s));
        } else {
            Log.w("TvLinksAccessibilityHelper", a.ak(i, "LinkSpan is null for offset: "));
            xqVar.r(this.f.getText());
        }
        xqVar.A();
        xqVar.p(true);
        t(s, rect);
        if (!rect.isEmpty()) {
            t(s, rect);
            xqVar.l(rect);
        } else {
            Log.w("TvLinksAccessibilityHelper", a.ak(i, "LinkSpan bounds is empty for: "));
            rect.set(0, 0, 1, 1);
            xqVar.l(rect);
        }
        xqVar.g(16);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.yq
    public final boolean q(int i, int i2) {
        if (i2 == 16) {
            ClickableSpan s = s(i);
            if (s != null) {
                s.onClick(this.f);
                return true;
            }
            Log.e("TvLinksAccessibilityHelper", a.ak(i, "LinkSpan is null for offset: "));
            return false;
        }
        return false;
    }

    final ClickableSpan s(int i) {
        CharSequence text = this.f.getText();
        if (text instanceof Spanned) {
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(i, i, ClickableSpan.class);
            if (clickableSpanArr.length == 1) {
                return clickableSpanArr[0];
            }
            return null;
        }
        return null;
    }

    final void t(ClickableSpan clickableSpan, Rect rect) {
        Layout layout;
        CharSequence text = this.f.getText();
        if ((text instanceof Spanned) && (layout = this.f.getLayout()) != null) {
            Spanned spanned = (Spanned) text;
            int spanStart = spanned.getSpanStart(clickableSpan);
            int spanEnd = spanned.getSpanEnd(clickableSpan);
            float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
            float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
            int lineForOffset = layout.getLineForOffset(spanStart);
            int lineForOffset2 = layout.getLineForOffset(spanEnd);
            layout.getLineBounds(lineForOffset, rect);
            rect.right = (int) primaryHorizontal2;
            if (lineForOffset == lineForOffset2) {
                rect.left = (int) primaryHorizontal;
            } else {
                rect.left = 0;
            }
            rect.top = layout.getLineTop(lineForOffset2);
            rect.bottom = layout.getLineBottom(lineForOffset2);
            TextView textView = this.f;
            rect.offset(textView.getTotalPaddingLeft(), textView.getTotalPaddingTop());
        }
    }
}
