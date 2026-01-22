package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.TextView;
import com.google.android.as.R;
import com.google.android.setupcompat.internal.TemplateLayout;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: kra  reason: default package */
/* loaded from: classes.dex */
public final class kra implements kqi {
    public final TemplateLayout a;
    public float c;
    public float d;
    public int e;
    private float g;
    public boolean b = false;
    final ArrayList f = new ArrayList();

    public kra(TemplateLayout templateLayout, AttributeSet attributeSet, int i) {
        TextView a;
        TextView a2;
        this.a = templateLayout;
        TypedArray obtainStyledAttributes = templateLayout.getContext().obtainStyledAttributes(attributeSet, kpg.c, i, 0);
        CharSequence text = obtainStyledAttributes.getText(4);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(5);
        obtainStyledAttributes.recycle();
        if (a() != null) {
            a().getTextSize();
            a().getLineHeight();
        }
        c();
        if (text != null && (a2 = a()) != null) {
            if (this.b) {
                b(a2);
            }
            a2.setText(text);
        }
        if (colorStateList != null && (a = a()) != null) {
            a.setTextColor(colorStateList);
        }
    }

    public final TextView a() {
        return (TextView) this.a.g(R.id.suc_layout_title);
    }

    public final void b(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setTextSize(0, this.g);
        textView.getTextSize();
        textView.setLineHeight(Math.round(this.d + this.g));
        textView.getLineHeight();
        textView.setMaxLines(6);
        kqz kqzVar = new kqz(this, textView);
        textView.getViewTreeObserver().addOnPreDrawListener(kqzVar);
        this.f.add(kqzVar);
    }

    public final void c() {
        TemplateLayout templateLayout = this.a;
        Context context = templateLayout.getContext();
        if (!kjt.x(templateLayout)) {
            this.b = false;
            return;
        }
        if (kpz.h(context).s(kpx.CONFIG_HEADER_AUTO_SIZE_ENABLED)) {
            this.b = kpz.h(context).l(context, kpx.CONFIG_HEADER_AUTO_SIZE_ENABLED, this.b);
        }
        if (this.b) {
            Context context2 = this.a.getContext();
            if (kpz.h(context2).s(kpx.CONFIG_HEADER_AUTO_SIZE_MAX_TEXT_SIZE)) {
                this.g = kpz.h(context2).a(context2, kpx.CONFIG_HEADER_AUTO_SIZE_MAX_TEXT_SIZE);
            }
            if (kpz.h(context2).s(kpx.CONFIG_HEADER_AUTO_SIZE_MIN_TEXT_SIZE)) {
                this.c = kpz.h(context2).a(context2, kpx.CONFIG_HEADER_AUTO_SIZE_MIN_TEXT_SIZE);
            }
            if (kpz.h(context2).s(kpx.CONFIG_HEADER_AUTO_SIZE_LINE_SPACING_EXTRA)) {
                this.d = kpz.h(context2).a(context2, kpx.CONFIG_HEADER_AUTO_SIZE_LINE_SPACING_EXTRA);
            }
            if (kpz.h(context2).s(kpx.CONFIG_HEADER_AUTO_SIZE_MAX_LINE_OF_MAX_SIZE)) {
                this.e = kpz.h(context2).d(context2, kpx.CONFIG_HEADER_AUTO_SIZE_MAX_LINE_OF_MAX_SIZE, 0);
            }
            if (this.e > 0) {
                float f = this.c;
                if (f > 0.0f && this.g >= f) {
                    return;
                }
            }
            Log.w("HeaderMixin", "Invalid configs, disable auto text size.");
            this.b = false;
        }
    }
}
