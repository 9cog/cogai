package defpackage;
/* compiled from: PG */
/* renamed from: abj  reason: default package */
/* loaded from: classes.dex */
public abstract class abj {
    final abm c;
    boolean d;
    int e = -1;
    final /* synthetic */ abk f;

    public abj(abk abkVar, abm abmVar) {
        this.f = abkVar;
        this.c = abmVar;
    }

    public abstract boolean aN();

    public boolean c(abc abcVar) {
        return false;
    }

    public final void d(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        if (z != this.d) {
            this.d = z;
            abk abkVar = this.f;
            if (true != z) {
                i = -1;
            } else {
                i = 1;
            }
            int i2 = abkVar.d;
            abkVar.d = i + i2;
            if (!abkVar.e) {
                abkVar.e = true;
                while (true) {
                    try {
                        int i3 = abkVar.d;
                        if (i2 == i3) {
                            break;
                        }
                        if (i2 == 0) {
                            if (i3 > 0) {
                                i2 = 0;
                                z2 = true;
                            } else {
                                i2 = 0;
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        if (i2 > 0 && i3 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2) {
                            abkVar.e();
                        } else if (z3) {
                            abkVar.f();
                        }
                        i2 = i3;
                    } finally {
                        abkVar.e = false;
                    }
                }
            }
            if (this.d) {
                this.f.c(this);
            }
        }
    }

    public void b() {
    }
}
