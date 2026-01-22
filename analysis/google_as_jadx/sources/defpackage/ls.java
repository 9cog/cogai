package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
/* compiled from: PG */
/* renamed from: ls  reason: default package */
/* loaded from: classes.dex */
public final class ls extends kx {
    public lw a;
    public boolean b;

    public ls(int i, int i2) {
        super(i, i2);
    }

    public final int d() {
        lw lwVar = this.a;
        if (lwVar == null) {
            return -1;
        }
        return lwVar.e;
    }

    public ls(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ls(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public ls(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }
}
