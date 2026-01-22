package defpackage;
/* compiled from: PG */
/* renamed from: vs  reason: default package */
/* loaded from: classes.dex */
public final class vs extends vr {
    private final Object a;

    public vs() {
        super(12);
        this.a = new Object();
    }

    @Override // defpackage.vr
    public final Object a() {
        Object a;
        synchronized (this.a) {
            a = super.a();
        }
        return a;
    }

    @Override // defpackage.vr
    public final boolean b(Object obj) {
        boolean b;
        synchronized (this.a) {
            b = super.b(obj);
        }
        return b;
    }
}
