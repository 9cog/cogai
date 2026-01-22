package defpackage;

import android.graphics.Rect;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: azj  reason: default package */
/* loaded from: classes.dex */
public final class azj {
    public Map a;
    public Map b;
    public Map c;
    public qb d;
    public px e;
    public List f;
    public Rect g;
    public float h;
    public float i;
    public float j;
    public final wo l = new wo(null);
    private final HashSet m = new HashSet();
    public int k = 0;

    public final float a() {
        return (b() / this.j) * 1000.0f;
    }

    public final float b() {
        return this.i - this.h;
    }

    public final bdo c(long j) {
        return (bdo) this.e.c(j);
    }

    public final void d(String str) {
        bfq.a(str);
        this.m.add(str);
    }

    public final void e(int i) {
        this.k += i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        for (bdo bdoVar : this.f) {
            sb.append(bdoVar.a("\t"));
        }
        return sb.toString();
    }
}
