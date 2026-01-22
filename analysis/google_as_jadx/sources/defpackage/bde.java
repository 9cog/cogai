package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: bde  reason: default package */
/* loaded from: classes.dex */
public final class bde {
    public final List a;
    public PointF b;
    public boolean c;

    public bde() {
        this.a = new ArrayList();
    }

    public final void a(float f, float f2) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.b.set(f, f2);
    }

    public final String toString() {
        int size = this.a.size();
        boolean z = this.c;
        return "ShapeData{numCurves=" + size + "closed=" + z + "}";
    }

    public bde(PointF pointF, boolean z, List list) {
        this.b = pointF;
        this.c = z;
        this.a = new ArrayList(list);
    }
}
