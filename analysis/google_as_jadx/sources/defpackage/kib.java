package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
/* compiled from: PG */
/* renamed from: kib  reason: default package */
/* loaded from: classes.dex */
public class kib extends ta {
    private int a;
    private mnd b;

    public kib() {
        this.a = 0;
    }

    protected void aD(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.j(view, i);
    }

    public final int aq() {
        mnd mndVar = this.b;
        if (mndVar != null) {
            return mndVar.a;
        }
        return 0;
    }

    public final boolean ar(int i) {
        mnd mndVar = this.b;
        if (mndVar != null) {
            return mndVar.S(i);
        }
        this.a = i;
        return false;
    }

    @Override // defpackage.ta
    public boolean e(CoordinatorLayout coordinatorLayout, View view, int i) {
        aD(coordinatorLayout, view, i);
        if (this.b == null) {
            this.b = new mnd(view);
        }
        this.b.R();
        this.b.Q();
        int i2 = this.a;
        if (i2 != 0) {
            this.b.S(i2);
            this.a = 0;
            return true;
        }
        return true;
    }

    public kib(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
    }
}
