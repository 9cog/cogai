package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class n {

    /* renamed from: c  reason: collision with root package name */
    private float f7738c;

    /* renamed from: d  reason: collision with root package name */
    private float f7739d;

    /* renamed from: g  reason: collision with root package name */
    private o4.d f7742g;

    /* renamed from: a  reason: collision with root package name */
    private final TextPaint f7736a = new TextPaint(1);

    /* renamed from: b  reason: collision with root package name */
    private final o4.f f7737b = new a();

    /* renamed from: e  reason: collision with root package name */
    private boolean f7740e = true;

    /* renamed from: f  reason: collision with root package name */
    private WeakReference<b> f7741f = new WeakReference<>(null);

    /* loaded from: classes.dex */
    class a extends o4.f {
        a() {
        }

        @Override // o4.f
        public void a(int i10) {
            n.this.f7740e = true;
            b bVar = (b) n.this.f7741f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // o4.f
        public void b(Typeface typeface, boolean z9) {
            if (z9) {
                return;
            }
            n.this.f7740e = true;
            b bVar = (b) n.this.f7741f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public n(b bVar) {
        i(bVar);
    }

    private float c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f7736a.getFontMetrics().ascent);
    }

    private float d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f7736a.measureText(charSequence, 0, charSequence.length());
    }

    private void h(String str) {
        this.f7738c = d(str);
        this.f7739d = c(str);
        this.f7740e = false;
    }

    public o4.d e() {
        return this.f7742g;
    }

    public TextPaint f() {
        return this.f7736a;
    }

    public float g(String str) {
        if (this.f7740e) {
            h(str);
            return this.f7738c;
        }
        return this.f7738c;
    }

    public void i(b bVar) {
        this.f7741f = new WeakReference<>(bVar);
    }

    public void j(o4.d dVar, Context context) {
        if (this.f7742g != dVar) {
            this.f7742g = dVar;
            if (dVar != null) {
                dVar.o(context, this.f7736a, this.f7737b);
                b bVar = this.f7741f.get();
                if (bVar != null) {
                    this.f7736a.drawableState = bVar.getState();
                }
                dVar.n(context, this.f7736a, this.f7737b);
                this.f7740e = true;
            }
            b bVar2 = this.f7741f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void k(boolean z9) {
        this.f7740e = z9;
    }

    public void l(Context context) {
        this.f7742g.n(context, this.f7736a, this.f7737b);
    }
}
