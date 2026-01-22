package defpackage;
/* compiled from: PG */
/* renamed from: kwf  reason: default package */
/* loaded from: classes.dex */
public final class kwf extends kwg implements kwe {
    public static final kwg a = new kwf(null, new qa(0)).e();
    static final kwg b;

    static {
        kwe b2 = kwg.b();
        b2.a(kwg.e, true);
        b = ((kwg) b2).e();
    }

    public kwf(kwg kwgVar, qa qaVar) {
        super(kwgVar, qaVar);
    }

    @Override // defpackage.kwe
    public final void a(knj knjVar, Object obj) {
        hgz.an(!this.d, "Can't mutate after handing to trace");
        hgz.an(!h(knjVar), "Key already present");
        this.c.put(knjVar, obj);
    }
}
