package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import com.google.android.material.button.MaterialButton;
/* compiled from: PG */
/* renamed from: kqh  reason: default package */
/* loaded from: classes.dex */
public final class kqh extends MaterialButton implements kqg {
    kqe g;

    public kqh(Context context, int i) {
        super(context, null, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getAction();
        return super.onTouchEvent(motionEvent);
    }
}
