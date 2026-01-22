package defpackage;
/* compiled from: PG */
/* renamed from: lio  reason: default package */
/* loaded from: classes.dex */
final class lio extends lnr {
    static final lnr a = new lio(new Object[0]);
    private final Object[] b;

    public lio(Object[] objArr) {
        super(0, 0);
        this.b = objArr;
    }

    @Override // defpackage.lnr
    protected final Object a(int i) {
        return this.b[i];
    }
}
