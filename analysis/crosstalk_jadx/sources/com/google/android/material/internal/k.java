package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<b> f7711a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private b f7712b = null;

    /* renamed from: c  reason: collision with root package name */
    ValueAnimator f7713c = null;

    /* renamed from: d  reason: collision with root package name */
    private final Animator.AnimatorListener f7714d = new a();

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            k kVar = k.this;
            if (kVar.f7713c == animator) {
                kVar.f7713c = null;
            }
        }
    }

    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        final int[] f7716a;

        /* renamed from: b  reason: collision with root package name */
        final ValueAnimator f7717b;

        b(int[] iArr, ValueAnimator valueAnimator) {
            this.f7716a = iArr;
            this.f7717b = valueAnimator;
        }
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f7714d);
        this.f7711a.add(bVar);
    }
}
