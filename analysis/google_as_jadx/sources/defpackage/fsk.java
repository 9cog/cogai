package defpackage;

import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.animation.Interpolator;
/* compiled from: PG */
/* renamed from: fsk  reason: default package */
/* loaded from: classes.dex */
public final class fsk {
    public int a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;
    public Object g;

    public fsk() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.animation.Interpolator, java.lang.Object] */
    public final void a(RecyclerView recyclerView) {
        int i = this.e;
        if (i >= 0) {
            this.e = -1;
            recyclerView.J(i);
            this.b = false;
        } else if (this.b) {
            ?? r0 = this.g;
            if (r0 != 0 && this.f <= 0) {
                throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
            }
            int i2 = this.f;
            if (i2 > 0) {
                recyclerView.H.c(this.c, this.d, i2, r0);
                int i3 = this.a + 1;
                this.a = i3;
                if (i3 > 10) {
                    Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                }
                this.b = false;
                return;
            }
            throw new IllegalStateException("Scroll duration must be a positive number");
        } else {
            this.a = 0;
        }
    }

    public final void b(int i, int i2, int i3, Interpolator interpolator) {
        this.c = i;
        this.d = i2;
        this.f = i3;
        this.g = interpolator;
        this.b = true;
    }

    public fsk(byte[] bArr) {
        this.e = -1;
        this.b = false;
        this.a = 0;
        this.c = 0;
        this.d = 0;
        this.f = Integer.MIN_VALUE;
        this.g = null;
    }

    public fsk(Bundle bundle) {
        if (bundle.containsKey("displayId")) {
            this.a = bundle.getInt("displayId");
        }
        if (bundle.containsKey("rootViewNode")) {
            this.b = true;
            Bundle bundle2 = bundle.getBundle("rootViewNode");
            if (bundle2 == null) {
                this.g = null;
            } else {
                this.g = new fsj(bundle2);
            }
        } else {
            this.b = false;
        }
        if (bundle.containsKey("left")) {
            this.c = bundle.getInt("left");
        }
        if (bundle.containsKey("top")) {
            this.d = bundle.getInt("top");
        }
        if (bundle.containsKey("width")) {
            this.e = bundle.getInt("width");
        }
        if (bundle.containsKey("height")) {
            this.f = bundle.getInt("height");
        }
    }
}
