package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CircularProgressIndicator extends kll {
    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // defpackage.kll
    public final /* synthetic */ klm a(Context context, AttributeSet attributeSet) {
        return new kly(context, attributeSet);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 2132019569);
        kmj klsVar;
        kln klnVar = new kln((kly) this.a);
        Context context2 = getContext();
        kly klyVar = (kly) this.a;
        if (klyVar.m == 1) {
            klsVar = new klx(context2, klyVar);
        } else {
            klsVar = new kls(klyVar);
        }
        kmk kmkVar = new kmk(context2, klyVar, klnVar, klsVar);
        kmkVar.c = alg.b(context2.getResources(), R.drawable.indeterminate_static, null);
        setIndeterminateDrawable(kmkVar);
        setProgressDrawable(new kmc(getContext(), (kly) this.a, klnVar));
    }
}
