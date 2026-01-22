package defpackage;
/* compiled from: PG */
/* renamed from: ndh  reason: default package */
/* loaded from: classes.dex */
public final class ndh implements ndx {
    private volatile Object a;
    private final Object b = new Object();
    private final pac c;

    public ndh(pac pacVar) {
        this.c = pacVar;
    }

    @Override // defpackage.ndx
    public final Object bh() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    pac pacVar = this.c;
                    neh nehVar = bkm.a;
                    this.a = new bkc(new nzl(pacVar.a, (byte[]) null));
                }
            }
        }
        return this.a;
    }
}
