package defpackage;

import java.util.Collections;
/* compiled from: PG */
/* renamed from: bby  reason: default package */
/* loaded from: classes.dex */
public final class bby extends bbh {
    private final Object e;

    public bby(bga bgaVar) {
        this(bgaVar, null);
    }

    @Override // defpackage.bbh
    public final float a() {
        return 1.0f;
    }

    @Override // defpackage.bbh
    public final Object e() {
        bga bgaVar = this.d;
        Object obj = this.e;
        float f = this.c;
        return bgaVar.b(0.0f, 0.0f, obj, obj, f, f, f);
    }

    @Override // defpackage.bbh
    public final Object f(bfy bfyVar, float f) {
        return e();
    }

    @Override // defpackage.bbh
    public final void i() {
        if (this.d != null) {
            super.i();
        }
    }

    @Override // defpackage.bbh
    public final void j(float f) {
        this.c = f;
    }

    public bby(bga bgaVar, Object obj) {
        super(Collections.emptyList());
        this.d = bgaVar;
        this.e = obj;
    }
}
