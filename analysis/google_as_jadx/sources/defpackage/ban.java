package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
/* compiled from: PG */
/* renamed from: ban  reason: default package */
/* loaded from: classes.dex */
public final class ban implements bau, bbc, bas {
    private final String b;
    private final azw c;
    private final bbh d;
    private final bbh e;
    private final bcv f;
    private boolean g;
    private final Path a = new Path();
    private final bdx h = new bdx();

    public ban(azw azwVar, bdl bdlVar, bcv bcvVar) {
        this.b = bcvVar.a;
        this.c = azwVar;
        bbh a = bcvVar.c.a();
        this.d = a;
        bbh a2 = bcvVar.b.a();
        this.e = a2;
        this.f = bcvVar;
        bdlVar.i(a);
        bdlVar.i(a2);
        a.h(this);
        a2.h(this);
    }

    @Override // defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        bbh bbhVar;
        if (obj == baa.k) {
            bbhVar = this.d;
        } else if (obj == baa.n) {
            bbhVar = this.e;
        } else {
            return;
        }
        bbhVar.d = bgaVar;
    }

    @Override // defpackage.bbc
    public final void d() {
        this.g = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.bcf
    public final void e(bce bceVar, int i, List list, bce bceVar2) {
        bfs.d(bceVar, i, list, bceVar2, this);
    }

    @Override // defpackage.bak
    public final void f(List list, List list2) {
        for (int i = 0; i < list.size(); i++) {
            bak bakVar = (bak) list.get(i);
            if (bakVar instanceof bbb) {
                bbb bbbVar = (bbb) bakVar;
                if (bbbVar.e == 1) {
                    this.h.d(bbbVar);
                    bbbVar.a(this);
                }
            }
        }
    }

    @Override // defpackage.bak
    public final String g() {
        return this.b;
    }

    @Override // defpackage.bau
    public final Path i() {
        if (this.g) {
            return this.a;
        }
        this.a.reset();
        if (this.f.e) {
            this.g = true;
            return this.a;
        }
        PointF pointF = (PointF) this.d.e();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        this.a.reset();
        float f3 = f2 * 0.55228f;
        float f4 = -f;
        float f5 = -f3;
        float f6 = f3 + 0.0f;
        float f7 = 0.55228f * f;
        float f8 = -f7;
        float f9 = f7 + 0.0f;
        float f10 = -f2;
        if (this.f.d) {
            this.a.moveTo(0.0f, f10);
            this.a.cubicTo(f8, f10, f4, f5, f4, 0.0f);
            this.a.cubicTo(f4, f6, f8, f2, 0.0f, f2);
            this.a.cubicTo(f9, f2, f, f6, f, 0.0f);
            this.a.cubicTo(f, f5, f9, f10, 0.0f, f10);
        } else {
            this.a.moveTo(0.0f, f10);
            this.a.cubicTo(f9, f10, f, f5, f, 0.0f);
            this.a.cubicTo(f, f6, f9, f2, 0.0f, f2);
            this.a.cubicTo(f8, f2, f4, f6, f4, 0.0f);
            this.a.cubicTo(f4, f5, f8, f10, 0.0f, f10);
        }
        PointF pointF2 = (PointF) this.e.e();
        this.a.offset(pointF2.x, pointF2.y);
        this.a.close();
        this.h.e(this.a);
        this.g = true;
        return this.a;
    }
}
