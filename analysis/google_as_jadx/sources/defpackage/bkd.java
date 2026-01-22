package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: bkd  reason: default package */
/* loaded from: classes.dex */
public final class bkd implements ncx, ndw {
    public final abs a;
    private neh b;
    private neh c;
    private final bkd d;

    public bkd() {
        throw null;
    }

    @Override // defpackage.ncx
    public final Map a() {
        return lmh.a;
    }

    @Override // defpackage.ncx
    public final Map b() {
        return new nef(lgy.k("cyq", this.b, "cyy", this.c));
    }

    public bkd(abs absVar) {
        this.d = this;
        this.a = absVar;
        this.b = new bkk(this, 0, 0);
        this.c = new bkk(this, 1, 0);
    }
}
