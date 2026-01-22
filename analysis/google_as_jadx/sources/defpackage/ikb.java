package defpackage;
/* compiled from: PG */
/* renamed from: ikb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ikb implements ihn {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    private final /* synthetic */ int e;

    public /* synthetic */ ikb(ily ilyVar, ino inoVar, String str, int i, int i2) {
        this.e = i2;
        this.c = ilyVar;
        this.d = inoVar;
        this.a = str;
        this.b = i;
    }

    @Override // defpackage.ihn
    public final void a(Object obj) {
        if (this.e != 0) {
            ((iki) obj).l(inc.c((String) this.d, this.b), this.a, (Throwable) this.c);
            return;
        }
        boolean z = true;
        if (this.b != 1) {
            z = false;
        }
        ((iki) obj).m((ily) this.c, ((ino) this.d).e(), this.a, z);
    }

    public /* synthetic */ ikb(String str, int i, String str2, iiv iivVar, int i2) {
        this.e = i2;
        this.d = str;
        this.b = i;
        this.a = str2;
        this.c = iivVar;
    }
}
