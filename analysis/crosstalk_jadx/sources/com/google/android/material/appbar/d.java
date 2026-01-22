package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.v0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final View f7096a;

    /* renamed from: b  reason: collision with root package name */
    private int f7097b;

    /* renamed from: c  reason: collision with root package name */
    private int f7098c;

    /* renamed from: d  reason: collision with root package name */
    private int f7099d;

    /* renamed from: e  reason: collision with root package name */
    private int f7100e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f7101f = true;

    /* renamed from: g  reason: collision with root package name */
    private boolean f7102g = true;

    public d(View view) {
        this.f7096a = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        View view = this.f7096a;
        v0.c0(view, this.f7099d - (view.getTop() - this.f7097b));
        View view2 = this.f7096a;
        v0.b0(view2, this.f7100e - (view2.getLeft() - this.f7098c));
    }

    public int b() {
        return this.f7099d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f7097b = this.f7096a.getTop();
        this.f7098c = this.f7096a.getLeft();
    }

    public boolean d(int i10) {
        if (!this.f7102g || this.f7100e == i10) {
            return false;
        }
        this.f7100e = i10;
        a();
        return true;
    }

    public boolean e(int i10) {
        if (!this.f7101f || this.f7099d == i10) {
            return false;
        }
        this.f7099d = i10;
        a();
        return true;
    }
}
