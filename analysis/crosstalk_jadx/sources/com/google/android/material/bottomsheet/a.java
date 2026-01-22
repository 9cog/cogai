package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.e3;
import androidx.core.view.g3;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
class a extends e3.b {

    /* renamed from: c  reason: collision with root package name */
    private final View f7244c;

    /* renamed from: d  reason: collision with root package name */
    private int f7245d;

    /* renamed from: e  reason: collision with root package name */
    private int f7246e;

    /* renamed from: f  reason: collision with root package name */
    private final int[] f7247f;

    public a(View view) {
        super(0);
        this.f7247f = new int[2];
        this.f7244c = view;
    }

    @Override // androidx.core.view.e3.b
    public void b(e3 e3Var) {
        this.f7244c.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.e3.b
    public void c(e3 e3Var) {
        this.f7244c.getLocationOnScreen(this.f7247f);
        this.f7245d = this.f7247f[1];
    }

    @Override // androidx.core.view.e3.b
    public g3 d(g3 g3Var, List<e3> list) {
        Iterator<e3> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            e3 next = it.next();
            if ((next.c() & g3.m.a()) != 0) {
                this.f7244c.setTranslationY(y3.a.c(this.f7246e, 0, next.b()));
                break;
            }
        }
        return g3Var;
    }

    @Override // androidx.core.view.e3.b
    public e3.a e(e3 e3Var, e3.a aVar) {
        this.f7244c.getLocationOnScreen(this.f7247f);
        int i10 = this.f7245d - this.f7247f[1];
        this.f7246e = i10;
        this.f7244c.setTranslationY(i10);
        return aVar;
    }
}
