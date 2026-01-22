package defpackage;
/* compiled from: PG */
/* renamed from: eon  reason: default package */
/* loaded from: classes.dex */
class eon extends iuj implements ndy {
    private volatile ndr a;
    private final Object b = new Object();

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ndy
    /* renamed from: g */
    public final ndr aV() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = new ndr(this);
                }
            }
        }
        return this.a;
    }

    public void h() {
        throw null;
    }

    @Override // android.app.Service
    public void onCreate() {
        h();
        super.onCreate();
    }
}
