package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
/* compiled from: PG */
/* renamed from: fk  reason: default package */
/* loaded from: classes.dex */
public final class fk extends FrameLayout {
    public final CollapsibleActionView a;

    public fk(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }
}
