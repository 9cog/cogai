package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: bbg  reason: default package */
/* loaded from: classes.dex */
final class bbg implements bbe {
    private final bfy a;
    private float b = -1.0f;

    public bbg(List list) {
        this.a = (bfy) list.get(0);
    }

    @Override // defpackage.bbe
    public final float a() {
        return this.a.b();
    }

    @Override // defpackage.bbe
    public final float b() {
        return this.a.c();
    }

    @Override // defpackage.bbe
    public final bfy c() {
        return this.a;
    }

    @Override // defpackage.bbe
    public final boolean d(float f) {
        if (this.b == f) {
            return true;
        }
        this.b = f;
        return false;
    }

    @Override // defpackage.bbe
    public final boolean e() {
        return false;
    }

    @Override // defpackage.bbe
    public final boolean f(float f) {
        if (!this.a.e()) {
            return true;
        }
        return false;
    }
}
