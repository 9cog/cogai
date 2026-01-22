package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: bbf  reason: default package */
/* loaded from: classes.dex */
final class bbf implements bbe {
    private final List a;
    private bfy c = null;
    private float d = -1.0f;
    private bfy b = g(0.0f);

    public bbf(List list) {
        this.a = list;
    }

    private final bfy g(float f) {
        bfy bfyVar = (bfy) this.a.get(this.a.size() - 1);
        if (f >= bfyVar.c()) {
            return bfyVar;
        }
        for (int size = this.a.size() - 2; size > 0; size--) {
            bfy bfyVar2 = (bfy) this.a.get(size);
            if (this.b != bfyVar2 && bfyVar2.d(f)) {
                return bfyVar2;
            }
        }
        return (bfy) this.a.get(0);
    }

    @Override // defpackage.bbe
    public final float a() {
        return ((bfy) this.a.get(this.a.size() - 1)).b();
    }

    @Override // defpackage.bbe
    public final float b() {
        return ((bfy) this.a.get(0)).c();
    }

    @Override // defpackage.bbe
    public final bfy c() {
        return this.b;
    }

    @Override // defpackage.bbe
    public final boolean d(float f) {
        bfy bfyVar = this.c;
        bfy bfyVar2 = this.b;
        if (bfyVar == bfyVar2 && this.d == f) {
            return true;
        }
        this.c = bfyVar2;
        this.d = f;
        return false;
    }

    @Override // defpackage.bbe
    public final boolean e() {
        return false;
    }

    @Override // defpackage.bbe
    public final boolean f(float f) {
        if (this.b.d(f)) {
            if (!this.b.e()) {
                return true;
            }
            return false;
        }
        this.b = g(f);
        return true;
    }
}
