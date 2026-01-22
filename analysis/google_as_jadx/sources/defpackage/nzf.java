package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
/* compiled from: PG */
/* renamed from: nzf  reason: default package */
/* loaded from: classes.dex */
public final class nzf {
    public int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public nzf() {
        new Path();
        Paint paint = new Paint();
        this.c = paint;
        this.b = new Paint();
        e(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.d = paint2;
        paint2.setStyle(Paint.Style.FILL);
        new Paint(paint2);
    }

    public final void a(boolean z, nzc nzcVar, oyj oyjVar, boolean z2) {
        a.x(oyjVar, "source");
        int b = nzcVar.b();
        boolean d = nzcVar.d();
        int i = (int) oyjVar.b;
        if (!d && b >= i) {
            nzcVar.c(oyjVar, i, z);
        } else {
            if (!d && b > 0) {
                nzcVar.c(oyjVar, b, false);
            }
            nzcVar.a.bV(oyjVar, (int) oyjVar.b);
            nzcVar.d = z | nzcVar.d;
        }
        if (z2) {
            b();
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, nzx] */
    public final void b() {
        try {
            this.c.c();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [nzd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [nzd, java.lang.Object] */
    public final void c() {
        nzc[] r;
        nzc[] r2 = this.b.r();
        Collections.shuffle(Arrays.asList(r2));
        int length = r2.length;
        int i = ((nzc) this.d).b;
        while (true) {
            int i2 = 0;
            if (length <= 0 || i <= 0) {
                break;
            }
            int ceil = (int) Math.ceil(i / length);
            for (int i3 = 0; i3 < length && i > 0; i3++) {
                nzc nzcVar = r2[i3];
                int min = Math.min(i, Math.min(nzcVar.a(), ceil));
                if (min > 0) {
                    nzcVar.c += min;
                    i -= min;
                }
                if (nzcVar.a() > 0) {
                    r2[i2] = nzcVar;
                    i2++;
                }
            }
            length = i2;
        }
        nze nzeVar = new nze();
        for (nzc nzcVar2 : this.b.r()) {
            nzcVar2.e(nzcVar2.c, nzeVar);
            nzcVar2.c = 0;
        }
        if (nzeVar.a()) {
            b();
        }
    }

    public final void d(nzc nzcVar, int i) {
        if (nzcVar == null) {
            ((nzc) this.d).f(i);
            c();
            return;
        }
        nzcVar.f(i);
        nze nzeVar = new nze();
        nzcVar.e(nzcVar.b(), nzeVar);
        if (nzeVar.a()) {
            b();
        }
    }

    public final void e(int i) {
        this.a = ul.c(i, 68);
        ul.c(i, 20);
        ul.c(i, 0);
        ((Paint) this.b).setColor(this.a);
    }

    public nzf(nzd nzdVar, nzx nzxVar) {
        this.b = nzdVar;
        a.x(nzxVar, "frameWriter");
        this.c = nzxVar;
        this.a = 65535;
        this.d = new nzc(this, 0, 65535, null);
    }
}
