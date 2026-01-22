package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lgm  reason: default package */
/* loaded from: classes.dex */
public final class lgm extends lnr {
    private final lgq a;

    public lgm(lgq lgqVar, int i) {
        super(lgqVar.size(), i);
        this.a = lgqVar;
    }

    @Override // defpackage.lnr
    protected final Object a(int i) {
        return this.a.get(i);
    }
}
