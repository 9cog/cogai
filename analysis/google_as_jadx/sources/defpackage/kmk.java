package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.util.List;
/* compiled from: PG */
/* renamed from: kmk  reason: default package */
/* loaded from: classes.dex */
public final class kmk extends kmg {
    public final kmi a;
    public final kmj b;
    public Drawable c;

    public kmk(Context context, klm klmVar, kmi kmiVar, kmj kmjVar) {
        super(context, klmVar);
        this.a = kmiVar;
        this.b = kmjVar;
        kmjVar.j = this;
    }

    private final boolean c() {
        if (this.o == null || knj.r(this.h.getContentResolver()) != 0.0f) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        boolean z2;
        List list;
        Drawable drawable;
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.n)) {
            if (c() && (drawable = this.c) != null) {
                drawable.setBounds(getBounds());
                this.c.setTint(this.i.c[0]);
                this.c.draw(canvas);
                return;
            }
            canvas.save();
            this.a.h(canvas, getBounds(), h(), l(), k());
            klm klmVar = this.i;
            int i = klmVar.g;
            int i2 = this.m;
            if (!(klmVar instanceof kmt) && (!(klmVar instanceof kly) || !((kly) klmVar).q)) {
                z = false;
            } else {
                z = true;
            }
            if (z && i == 0) {
                if (!klmVar.b(false)) {
                    i = 0;
                    z2 = true;
                } else {
                    z2 = false;
                    i = 0;
                }
            } else {
                z2 = false;
            }
            if (z2) {
                this.a.f(canvas, this.l, 0.0f, 1.0f, this.i.d, i2, 0);
            } else if (z) {
                kmh kmhVar = (kmh) this.b.k.get(0);
                kmh kmhVar2 = (kmh) this.b.k.get(list.size() - 1);
                kmi kmiVar = this.a;
                if (kmiVar instanceof kml) {
                    int i3 = i;
                    kmiVar.f(canvas, this.l, 0.0f, kmhVar.a, this.i.d, i2, i3);
                    this.a.f(canvas, this.l, kmhVar2.b, 1.0f, this.i.d, i2, i3);
                } else {
                    canvas.save();
                    canvas.rotate(kmhVar2.g);
                    this.a.f(canvas, this.l, kmhVar2.b, 1.0f + kmhVar.a, this.i.d, i2, i);
                    canvas.restore();
                }
            }
            for (int i4 = 0; i4 < this.b.k.size(); i4++) {
                kmh kmhVar3 = (kmh) this.b.k.get(i4);
                kmhVar3.f = i();
                this.a.e(canvas, this.l, kmhVar3, this.m);
                if (i4 > 0 && !z2 && z) {
                    this.a.f(canvas, this.l, ((kmh) this.b.k.get(i4 - 1)).b, kmhVar3.a, this.i.d, i2, i);
                }
            }
            canvas.restore();
        }
    }

    @Override // defpackage.kmg
    public final boolean g(boolean z, boolean z2, boolean z3) {
        Drawable drawable;
        boolean g = super.g(z, z2, z3);
        if (c() && (drawable = this.c) != null) {
            return drawable.setVisible(z, z2);
        }
        if (!isRunning()) {
            this.b.a();
        }
        if (z && z3) {
            this.b.d();
        }
        return g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.a.a();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.a.b();
    }

    @Override // defpackage.kmg, android.graphics.drawable.Drawable
    public final /* bridge */ /* synthetic */ int getOpacity() {
        return -3;
    }
}
