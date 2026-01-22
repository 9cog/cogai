package defpackage;
/* compiled from: PG */
/* renamed from: jje  reason: default package */
/* loaded from: classes.dex */
public final class jje {
    public final jji a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final jjk e;
    private final int[] f;
    private boolean g;
    private lhz h = lmi.a;

    public jje(String str, boolean z, int i, jjk jjkVar, int[] iArr, jjj jjjVar, lhz lhzVar) {
        boolean z2;
        this.b = str;
        this.d = z;
        this.a = new jji(i, lhzVar, jjjVar);
        if (iArr.length > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.e = jjkVar;
        this.f = iArr;
    }

    public final int a() {
        return this.a.a;
    }

    public final jjj b() {
        return this.a.c;
    }

    public final synchronized lhz c() {
        int[] iArr;
        if (!this.g) {
            lhx lhxVar = new lhx();
            for (int i : this.f) {
                jji jjiVar = this.a;
                lhxVar.c(new jji(i, jjiVar.b, new jjj(jjiVar.a())));
            }
            this.h = lhxVar.f();
            this.g = true;
        }
        return this.h;
    }
}
