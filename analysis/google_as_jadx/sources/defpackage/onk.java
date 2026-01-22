package defpackage;
/* compiled from: PG */
/* renamed from: onk  reason: default package */
/* loaded from: classes.dex */
public final class onk extends omz {
    private final int f;
    private final int g;

    public onk(int i, int i2) {
        super(i);
        this.f = i;
        this.g = i2;
        if (i2 != 1) {
            if (i > 0) {
                return;
            }
            throw new IllegalArgumentException(a.ar(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        }
        int i3 = ogx.a;
        String c = new ogj(omz.class).c();
        throw new IllegalArgumentException("This implementation does not support suspension for senders, use " + c + " instead");
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
        return defpackage.ocn.a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object D(Object obj) {
        oqs oqsVar;
        orr orrVar = onb.c;
        oqs oqsVar2 = (oqs) this.d.a;
        while (true) {
            long b = this.b.b();
            long j = b & 1152921504606846975L;
            boolean t = super.t(b);
            long j2 = onb.a;
            long j3 = j / j2;
            int i = (int) (j % j2);
            if (oqsVar2.b != j3) {
                oqs A = super.A(j3, oqsVar2);
                if (A == null) {
                    if (t) {
                        return new onf(k());
                    }
                } else {
                    oqsVar = A;
                }
            } else {
                oqsVar = oqsVar2;
            }
            int w = super.w(oqsVar, i, obj, j, orrVar, t);
            if (w != 0) {
                if (w == 1) {
                    break;
                } else if (w != 2) {
                    if (w != 3) {
                        if (w != 4) {
                            oqsVar.d();
                            oqsVar2 = oqsVar;
                        } else {
                            if (j < a()) {
                                oqsVar.d();
                            }
                            return new onf(k());
                        }
                    } else {
                        throw new IllegalStateException("unexpected");
                    }
                } else if (t) {
                    oqsVar.g();
                    return new onf(k());
                } else {
                    l((oqsVar.b * onb.a) + i);
                }
            } else {
                oqsVar.d();
                return ocn.a;
            }
        }
    }

    @Override // defpackage.omz, defpackage.onq
    public final Object f(Object obj, oei oeiVar) {
        Object D = D(obj);
        if (!(D instanceof onf)) {
            return ocn.a;
        }
        onf onfVar = (onf) D;
        throw k();
    }

    @Override // defpackage.omz, defpackage.onq
    public final Object h(Object obj) {
        return D(obj);
    }

    @Override // defpackage.omz
    protected final boolean u() {
        if (this.g == 2) {
            return true;
        }
        return false;
    }
}
