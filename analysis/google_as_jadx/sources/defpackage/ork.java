package defpackage;
/* compiled from: PG */
/* renamed from: ork  reason: default package */
/* loaded from: classes.dex */
public final class ork {
    public static final orr a = new orr("REMOVE_FROZEN");
    private final int c;
    private final boolean d;
    private final int e;
    private final ftc g;
    private final ojc f = new ojc(null, ojd.a);
    public final ojb b = new ojb(0, ojd.a);

    public ork(int i, boolean z) {
        this.c = i;
        this.d = z;
        int i2 = i - 1;
        this.e = i2;
        this.g = new ftc(i);
        if (i2 <= 1073741823) {
            if ((i & i2) == 0) {
                return;
            }
            throw new IllegalStateException("Check failed.");
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int a(Object obj) {
        ork orkVar = this;
        while (true) {
            long j = orkVar.b.b;
            if ((3458764513820540928L & j) != 0) {
                if ((2305843009213693952L & j) == 0) {
                    return 1;
                }
                return 2;
            }
            int i = orkVar.e;
            int i2 = (int) ((j & 1152921503533105152L) >> 30);
            int i3 = (int) (1073741823 & j);
            if (((i2 + 2) & i) == (i3 & i)) {
                return 1;
            }
            if (!orkVar.d) {
                if (orkVar.g.ac(i2 & i).a != null) {
                    int i4 = orkVar.c;
                    if (i4 < 1024 || ((i2 - i3) & 1073741823) > (i4 >> 1)) {
                        break;
                    }
                }
            }
            if (orkVar.b.c(j, (((i2 + 1) & 1073741823) << 30) | ogy.ac(j, 1152921503533105152L))) {
                orkVar.g.ac(i2 & i).c(obj);
                while ((orkVar.b.b & 1152921504606846976L) != 0) {
                    orkVar = orkVar.c();
                    Object obj2 = orkVar.g.ac(orkVar.e & i2).a;
                    if ((obj2 instanceof orj) && ((orj) obj2).a == i2) {
                        orkVar.g.ac(orkVar.e & i2).c(obj);
                        continue;
                    } else {
                        orkVar = null;
                        continue;
                    }
                    if (orkVar == null) {
                        return 0;
                    }
                }
                return 0;
            }
        }
        return 1;
    }

    public final Object b() {
        while (true) {
            long j = this.b.b;
            long j2 = 1152921504606846976L;
            if ((j & 1152921504606846976L) != 0) {
                return a;
            }
            int i = this.e;
            int i2 = (int) (j & 1073741823);
            int i3 = i2 & i;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i) == i3) {
                return null;
            }
            Object obj = this.g.ac(i3).a;
            if (obj == null) {
                if (this.d) {
                    return null;
                }
            } else if (obj instanceof orj) {
                return null;
            } else {
                int i4 = (i2 + 1) & 1073741823;
                if (this.b.c(j, ogy.ad(j, i4))) {
                    this.g.ac(this.e & i2).c(null);
                    return obj;
                } else if (this.d) {
                    ork orkVar = this;
                    while (true) {
                        ojb ojbVar = orkVar.b;
                        while (true) {
                            long j3 = ojbVar.b;
                            long j4 = j3 & 1073741823;
                            boolean z = okk.a;
                            if ((j3 & j2) != 0) {
                                orkVar = orkVar.c();
                                break;
                            } else if (orkVar.b.c(j3, ogy.ad(j3, i4))) {
                                orkVar.g.ac(((int) j4) & orkVar.e).c(null);
                                orkVar = null;
                                break;
                            } else {
                                j2 = 1152921504606846976L;
                            }
                        }
                        if (orkVar == null) {
                            return obj;
                        }
                        j2 = 1152921504606846976L;
                    }
                }
            }
        }
    }

    public final ork c() {
        long j;
        while (true) {
            ojb ojbVar = this.b;
            j = ojbVar.b;
            if ((j & 1152921504606846976L) == 0) {
                long j2 = j | 1152921504606846976L;
                if (ojbVar.c(j, j2)) {
                    j = j2;
                    break;
                }
            } else {
                break;
            }
        }
        ojc ojcVar = this.f;
        while (true) {
            ork orkVar = (ork) ojcVar.a;
            if (orkVar != null) {
                return orkVar;
            }
            ojc ojcVar2 = this.f;
            int i = this.c;
            ork orkVar2 = new ork(i + i, this.d);
            long j3 = 1152921503533105152L & j;
            int i2 = (int) (1073741823 & j);
            while (true) {
                int i3 = this.e;
                int i4 = i2 & i3;
                if (i4 != (i3 & ((int) (j3 >> 30)))) {
                    Object obj = this.g.ac(i4).a;
                    if (obj == null) {
                        obj = new orj(i2);
                    }
                    orkVar2.g.ac(orkVar2.e & i2).c(obj);
                    i2++;
                }
            }
            orkVar2.b.b = ogy.ac(j, 1152921504606846976L);
            ojcVar2.d(null, orkVar2);
        }
    }

    public final boolean d() {
        ojb ojbVar;
        long j;
        do {
            ojbVar = this.b;
            j = ojbVar.b;
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!ojbVar.c(j, 2305843009213693952L | j));
        return true;
    }

    public final boolean e() {
        long j = this.b.b;
        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
            return true;
        }
        return false;
    }
}
