package defpackage;
/* compiled from: PG */
/* renamed from: nzi  reason: default package */
/* loaded from: classes.dex */
public final class nzi {
    public boolean a;
    public Object b;
    public Object[] c;

    public nzi() {
    }

    public final void a(nzh... nzhVarArr) {
        String[] strArr = new String[nzhVarArr.length];
        for (int i = 0; i < nzhVarArr.length; i++) {
            strArr[i] = nzhVarArr[i].bb;
        }
        this.b = strArr;
    }

    public final void b() {
        this.a = true;
    }

    public final void c(nzu... nzuVarArr) {
        String[] strArr = new String[nzuVarArr.length];
        for (int i = 0; i < nzuVarArr.length; i++) {
            strArr[i] = nzuVarArr[i].f;
        }
        this.c = strArr;
    }

    public final hlf d() {
        boolean z;
        if (this.b != null) {
            z = true;
        } else {
            z = false;
        }
        grx.j(z, "execute parameter required");
        return new hlf(this, (hiv[]) this.c, this.a);
    }

    public nzi(byte[] bArr) {
        this.a = true;
    }

    public nzi(nzj nzjVar) {
        boolean z = nzjVar.b;
        this.b = nzjVar.c;
        this.c = nzjVar.d;
        this.a = nzjVar.e;
    }
}
