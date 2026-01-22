package defpackage;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.google.android.as.R;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.setupcompat.internal.TemplateLayout;
/* compiled from: PG */
/* renamed from: krf  reason: default package */
/* loaded from: classes.dex */
public final class krf implements kqi {
    public final TemplateLayout a;
    public final boolean b;
    private final boolean c;

    public krf(TemplateLayout templateLayout, AttributeSet attributeSet, int i) {
        int i2;
        this.a = templateLayout;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = templateLayout.getContext().obtainStyledAttributes(attributeSet, kqr.m, i, 0);
            r0 = obtainStyledAttributes.hasValue(0) ? obtainStyledAttributes.getBoolean(0, false) : false;
            obtainStyledAttributes.recycle();
            ProgressBar a = a();
            if (a != null) {
                if (true != this.b) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                a.setVisibility(i2);
            }
        }
        this.b = r0;
        this.c = kpz.q(templateLayout.getContext());
    }

    public final ProgressBar a() {
        int i;
        if (this.c) {
            return (LinearProgressIndicator) this.a.g(R.id.sud_layout_progress_indicator);
        }
        TemplateLayout templateLayout = this.a;
        if (true != this.b) {
            i = R.id.sud_layout_progress;
        } else {
            i = R.id.sud_glif_progress_bar;
        }
        return (ProgressBar) templateLayout.g(i);
    }
}
