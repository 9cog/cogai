package defpackage;
/* compiled from: PG */
/* renamed from: alc  reason: default package */
/* loaded from: classes.dex */
class alc extends wr {
    protected un[] m;
    String n;
    int o;
    int p;

    public alc() {
        this.m = null;
        this.o = 0;
    }

    public un[] getPathData() {
        return this.m;
    }

    public String getPathName() {
        return this.n;
    }

    public void setPathData(un[] unVarArr) {
        un[] unVarArr2 = this.m;
        if (unVarArr2 != null && unVarArr != null) {
            if (unVarArr2.length == unVarArr.length) {
                for (int i = 0; i < unVarArr2.length; i++) {
                    un unVar = unVarArr2[i];
                    char c = unVar.a;
                    un unVar2 = unVarArr[i];
                    if (c == unVar2.a && unVar.b.length == unVar2.b.length) {
                    }
                }
                un[] unVarArr3 = this.m;
                for (int i2 = 0; i2 < unVarArr.length; i2++) {
                    unVarArr3[i2].a = unVarArr[i2].a;
                    int i3 = 0;
                    while (true) {
                        float[] fArr = unVarArr[i2].b;
                        if (i3 < fArr.length) {
                            unVarArr3[i2].b[i3] = fArr[i3];
                            i3++;
                        }
                    }
                }
                return;
            }
        }
        this.m = ta.O(unVarArr);
    }

    public boolean x() {
        return false;
    }

    public alc(alc alcVar) {
        this.m = null;
        this.o = 0;
        this.n = alcVar.n;
        int i = alcVar.p;
        this.p = 0;
        this.m = ta.O(alcVar.m);
    }
}
