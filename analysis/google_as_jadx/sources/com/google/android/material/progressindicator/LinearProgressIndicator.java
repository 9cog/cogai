package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class LinearProgressIndicator extends kll {
    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // defpackage.kll
    public final /* synthetic */ klm a(Context context, AttributeSet attributeSet) {
        return new kmt(context, attributeSet);
    }

    @Override // defpackage.kll
    public final void h(int i) {
        klm klmVar = this.a;
        if (klmVar != null && ((kmt) klmVar).m == 0 && isIndeterminate()) {
            return;
        }
        super.h(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.kll, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        kmt kmtVar = (kmt) this.a;
        boolean z2 = true;
        if (kmtVar.n != 1 && ((getLayoutDirection() != 1 || ((kmt) this.a).n != 2) && (getLayoutDirection() != 0 || ((kmt) this.a).n != 3))) {
            z2 = false;
        }
        kmtVar.o = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        kmk indeterminateDrawable = getIndeterminateDrawable();
        int i5 = i - paddingLeft;
        int i6 = i2 - paddingTop;
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, i5, i6);
        }
        kmc progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, i5, i6);
        }
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 2132019581);
        kmj kmsVar;
        kml kmlVar = new kml((kmt) this.a);
        Context context2 = getContext();
        kmt kmtVar = (kmt) this.a;
        if (kmtVar.m == 0) {
            kmsVar = new kmo(kmtVar);
        } else {
            kmsVar = new kms(context2, kmtVar);
        }
        setIndeterminateDrawable(new kmk(context2, kmtVar, kmlVar, kmsVar));
        setProgressDrawable(new kmc(getContext(), (kmt) this.a, kmlVar));
    }
}
