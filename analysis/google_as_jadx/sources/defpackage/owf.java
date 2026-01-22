package defpackage;
/* compiled from: PG */
/* renamed from: owf  reason: default package */
/* loaded from: classes.dex */
public final class owf extends oua {
    final /* synthetic */ owj d;
    final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owf(String str, owj owjVar, int i) {
        super(str);
        this.d = owjVar;
        this.e = i;
    }

    @Override // defpackage.oua
    public final long a() {
        synchronized (this.d) {
            this.d.w.remove(Integer.valueOf(this.e));
        }
        return -1L;
    }
}
