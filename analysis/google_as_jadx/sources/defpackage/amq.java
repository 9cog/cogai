package defpackage;

import android.view.View;
/* compiled from: PG */
/* renamed from: amq  reason: default package */
/* loaded from: classes.dex */
public final class amq {
    public int a;
    public int b;

    public amq() {
        this.a = -1;
        this.b = -16777216;
    }

    public final amr a() {
        return new amr(this.a, this.b);
    }

    public final void b(int i) {
        ams amsVar = ams.a;
        ws.g(i);
        this.b = i;
    }

    public final void c(int i) {
        ams amsVar = ams.a;
        ws.h(i);
        this.a = i;
    }

    public final int d() {
        return this.b | this.a;
    }

    public final void e(int i, int i2) {
        if (i2 == 1) {
            this.b = i;
        } else {
            this.a = i;
        }
    }

    public final void f(int i) {
        if (i == 1) {
            this.b = 0;
        } else {
            this.a = 0;
        }
    }

    public final void g(lk lkVar) {
        View view = lkVar.a;
        this.b = view.getLeft();
        this.a = view.getTop();
        view.getRight();
        view.getBottom();
    }

    public amq(byte[] bArr) {
    }
}
