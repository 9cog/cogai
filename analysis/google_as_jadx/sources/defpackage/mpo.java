package defpackage;

import java.util.Iterator;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mpo  reason: default package */
/* loaded from: classes.dex */
public final class mpo implements mpz {
    private final mpk a;
    private final mqi b;
    private final boolean c;

    public mpo(mqi mqiVar, mpk mpkVar) {
        this.b = mqiVar;
        this.c = mpkVar instanceof mnv;
        this.a = mpkVar;
    }

    @Override // defpackage.mpz
    public final int a(Object obj) {
        mqj f = mqi.f(obj);
        int i = f.e;
        if (i == -1) {
            i = 0;
            for (int i2 = 0; i2 < f.b; i2++) {
                int a = mqt.a(f.c[i2]);
                int Y = mnh.Y(1);
                i += Y + Y + mnh.Z(2, a) + mnh.G(3, (mmy) f.d[i2]);
            }
            f.e = i;
        }
        if (this.c) {
            mnn u = mic.u(obj);
            int i3 = u.b.b;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                i4 += u.b(u.b.d(i5));
            }
            for (Map.Entry entry : u.b.a()) {
                i4 += u.b(entry);
            }
            return i + i4;
        }
        return i;
    }

    @Override // defpackage.mpz
    public final int b(Object obj) {
        int hashCode = mqi.f(obj).hashCode();
        if (this.c) {
            return (hashCode * 53) + mic.u(obj).hashCode();
        }
        return hashCode;
    }

    @Override // defpackage.mpz
    public final Object e() {
        mpk mpkVar = this.a;
        if (mpkVar instanceof mnz) {
            return ((mnz) mpkVar).newMutableInstance();
        }
        return mpkVar.newBuilderForType().n();
    }

    @Override // defpackage.mpz
    public final void g(Object obj) {
        this.b.e(obj);
        mic.x(obj);
    }

    @Override // defpackage.mpz
    public final void h(Object obj, Object obj2) {
        mqa.n(obj, obj2);
        if (this.c) {
            mqa.m(obj, obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b8 A[EDGE_INSN: B:55:0x00b8->B:33:0x00b8 ?: BREAK  , SYNTHETIC] */
    @Override // defpackage.mpz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Object obj, byte[] bArr, int i, int i2, mmn mmnVar) {
        mnz mnzVar = (mnz) obj;
        mqj mqjVar = mnzVar.unknownFields;
        if (mqjVar == mqj.a) {
            mqjVar = new mqj();
            mnzVar.unknownFields = mqjVar;
        }
        mnn b = ((mnv) obj).b();
        mnx mnxVar = null;
        while (i < i2) {
            int m = mmo.m(bArr, i, mmnVar);
            int i3 = mmnVar.a;
            if (i3 != mqt.a) {
                if (mqt.b(i3) == 2) {
                    mnx b2 = mmnVar.d.b(this.a, mqt.a(i3));
                    if (b2 != null) {
                        i = mmo.f(mpt.a.a(b2.c.getClass()), bArr, m, i2, mmnVar);
                        b.m(b2.d, mmnVar.c);
                    } else {
                        i = mmo.l(i3, bArr, m, i2, mqjVar, mmnVar);
                    }
                    mnxVar = b2;
                } else {
                    i = mmo.s(i3, bArr, m, i2, mmnVar);
                }
            } else {
                int i4 = 0;
                mmy mmyVar = null;
                while (m < i2) {
                    m = mmo.m(bArr, m, mmnVar);
                    int i5 = mmnVar.a;
                    int a = mqt.a(i5);
                    int b3 = mqt.b(i5);
                    if (a != 2) {
                        if (a == 3) {
                            if (mnxVar != null) {
                                m = mmo.f(mpt.a.a(mnxVar.c.getClass()), bArr, m, i2, mmnVar);
                                b.m(mnxVar.d, mmnVar.c);
                            } else if (b3 == 2) {
                                m = mmo.c(bArr, m, mmnVar);
                                mmyVar = (mmy) mmnVar.c;
                            }
                        }
                        if (i5 != mqt.b) {
                            break;
                        }
                        m = mmo.s(i5, bArr, m, i2, mmnVar);
                    } else if (b3 == 0) {
                        m = mmo.m(bArr, m, mmnVar);
                        i4 = mmnVar.a;
                        mnxVar = mmnVar.d.b(this.a, i4);
                    } else if (i5 != mqt.b) {
                    }
                }
                if (mmyVar != null) {
                    mqjVar.e(mqt.c(i4, 2), mmyVar);
                }
                i = m;
            }
        }
        if (i == i2) {
            return;
        }
        throw new mor("Failed to parse the message.");
    }

    @Override // defpackage.mpz
    public final boolean j(Object obj, Object obj2) {
        if (!mqi.f(obj).equals(mqi.f(obj2))) {
            return false;
        }
        if (this.c) {
            return mic.u(obj).equals(mic.u(obj2));
        }
        return true;
    }

    @Override // defpackage.mpz
    public final boolean k(Object obj) {
        return mic.u(obj).i();
    }

    @Override // defpackage.mpz
    public final void l(Object obj, mnd mndVar, mnl mnlVar) {
        boolean P;
        mqi mqiVar = this.b;
        Object b = mqiVar.b(obj);
        mnn v = mic.v(obj);
        while (mndVar.c() != Integer.MAX_VALUE) {
            try {
                int i = mndVar.a;
                if (i != mqt.a) {
                    if (mqt.b(i) == 2) {
                        mnx b2 = mnlVar.b(this.a, mqt.a(i));
                        if (b2 != null) {
                            mic.w(mndVar, b2, mnlVar, v);
                        } else {
                            P = mqiVar.a(b, mndVar, 0);
                        }
                    } else {
                        P = mndVar.P();
                    }
                    if (!P) {
                        break;
                    }
                } else {
                    mnx mnxVar = null;
                    mmy mmyVar = null;
                    int i2 = 0;
                    while (mndVar.c() != Integer.MAX_VALUE) {
                        int i3 = mndVar.a;
                        if (i3 == mqt.c) {
                            i2 = mndVar.i();
                            mnxVar = mnlVar.b(this.a, i2);
                        } else if (i3 == mqt.d) {
                            if (mnxVar != null) {
                                mic.w(mndVar, mnxVar, mnlVar, v);
                            } else {
                                mmyVar = mndVar.o();
                            }
                        } else if (!mndVar.P()) {
                            break;
                        }
                    }
                    if (mndVar.a == mqt.b) {
                        if (mmyVar != null) {
                            if (mnxVar != null) {
                                mpj newBuilderForType = mnxVar.c.newBuilderForType();
                                mnc k = mmyVar.k();
                                newBuilderForType.g(k, mnlVar);
                                v.m(mnxVar.d, newBuilderForType.n());
                                k.z(0);
                            } else {
                                mqiVar.c(b, i2, mmyVar);
                            }
                        }
                    } else {
                        throw new mor("Protocol message end-group tag did not match expected tag.");
                    }
                }
            } finally {
                mqi.g(obj, (mqj) b);
            }
        }
    }

    @Override // defpackage.mpz
    public final void m(Object obj, nzl nzlVar) {
        Iterator d = mic.u(obj).d();
        while (d.hasNext()) {
            Map.Entry entry = (Map.Entry) d.next();
            mnw mnwVar = (mnw) entry.getKey();
            if (mnwVar.a() == mqs.MESSAGE && !mnwVar.c) {
                if (entry instanceof mou) {
                    nzlVar.r(mnwVar.a, ((mow) ((mou) entry).a.getValue()).a());
                } else {
                    nzlVar.r(mnwVar.a, entry.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        mqj f = mqi.f(obj);
        for (int i = 0; i < f.b; i++) {
            nzlVar.r(mqt.a(f.c[i]), f.d[i]);
        }
    }
}
