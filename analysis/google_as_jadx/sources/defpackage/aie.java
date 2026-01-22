package defpackage;
/* compiled from: PG */
/* renamed from: aie  reason: default package */
/* loaded from: classes.dex */
public final class aie implements ajt {
    final /* synthetic */ aif a;

    public aie(aif aifVar) {
        this.a = aifVar;
    }

    @Override // defpackage.ajt
    public final String b() {
        return this.a.g;
    }

    @Override // defpackage.ajt
    public final void h(ajs ajsVar) {
        int length = this.a.a.length;
        for (int i = 1; i < length; i++) {
            aif aifVar = this.a;
            int i2 = aifVar.a[i];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5) {
                                ajsVar.f(i);
                            }
                        } else {
                            byte[] bArr = aifVar.e[i];
                            ogo.b(bArr);
                            ajsVar.c(i, bArr);
                        }
                    } else {
                        String str = aifVar.d[i];
                        ogo.b(str);
                        ajsVar.g(i, str);
                    }
                } else {
                    ajsVar.d(i, aifVar.c[i]);
                }
            } else {
                ajsVar.e(i, aifVar.b[i]);
            }
        }
    }
}
