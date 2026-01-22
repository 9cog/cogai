package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a  reason: collision with root package name */
    private d f7093a;

    /* renamed from: b  reason: collision with root package name */
    private int f7094b;

    /* renamed from: c  reason: collision with root package name */
    private int f7095c;

    public c() {
        this.f7094b = 0;
        this.f7095c = 0;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7094b = 0;
        this.f7095c = 0;
    }

    public int E() {
        d dVar = this.f7093a;
        if (dVar != null) {
            return dVar.b();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void F(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        coordinatorLayout.C(v9, i10);
    }

    public boolean G(int i10) {
        d dVar = this.f7093a;
        if (dVar != null) {
            return dVar.e(i10);
        }
        this.f7094b = i10;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        F(coordinatorLayout, v9, i10);
        if (this.f7093a == null) {
            this.f7093a = new d(v9);
        }
        this.f7093a.c();
        this.f7093a.a();
        int i11 = this.f7094b;
        if (i11 != 0) {
            this.f7093a.e(i11);
            this.f7094b = 0;
        }
        int i12 = this.f7095c;
        if (i12 != 0) {
            this.f7093a.d(i12);
            this.f7095c = 0;
            return true;
        }
        return true;
    }
}
