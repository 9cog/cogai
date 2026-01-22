package defpackage;

import android.content.Context;
import android.view.View;
/* compiled from: PG */
/* renamed from: gj  reason: default package */
/* loaded from: classes.dex */
public final class gj extends View {
    public gj(Context context) {
        super(context);
        setWillNotDraw(true);
    }

    @Override // android.view.View
    public final int getWindowSystemUiVisibility() {
        return 0;
    }
}
