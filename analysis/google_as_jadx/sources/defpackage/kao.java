package defpackage;
/* compiled from: PG */
/* renamed from: kao  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class kao implements lzc {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ kao(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [kza, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return ((kas) this.a).b.h();
            }
            return mgb.I(this.a.a(obj));
        }
        pac pacVar = (pac) obj;
        return ((kas) this.a).c.c();
    }
}
