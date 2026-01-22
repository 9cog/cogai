package defpackage;
/* compiled from: PG */
/* renamed from: iih  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iih implements ihn {
    public final /* synthetic */ ily a;
    public final /* synthetic */ inc b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    private final /* synthetic */ int e;

    public /* synthetic */ iih(ily ilyVar, inc incVar, String str, its itsVar, int i) {
        this.e = i;
        this.a = ilyVar;
        this.b = incVar;
        this.c = str;
        this.d = itsVar;
    }

    @Override // defpackage.ihn
    public final void a(Object obj) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                Object obj2 = this.c;
                Object obj3 = this.d;
                ((iki) obj).r(this.a, this.b, (String) obj3, (Throwable) obj2);
                return;
            }
            Object obj4 = this.c;
            Object obj5 = this.d;
            ((iki) obj).s(this.a, this.b, (String) obj5, (Throwable) obj4);
            return;
        }
        Object obj6 = this.d;
        Object obj7 = this.c;
        ((iki) obj).j(this.a, this.b, (String) obj7, (its) obj6);
    }

    public /* synthetic */ iih(ily ilyVar, inc incVar, String str, Throwable th, int i) {
        this.e = i;
        this.a = ilyVar;
        this.b = incVar;
        this.d = str;
        this.c = th;
    }
}
