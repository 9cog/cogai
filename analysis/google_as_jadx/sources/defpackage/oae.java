package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: oae  reason: default package */
/* loaded from: classes.dex */
public final class oae implements Closeable {
    public final oyl a;
    public final nzz b;
    private final oac c;

    public oae(oyl oylVar) {
        this.a = oylVar;
        oac oacVar = new oac(oylVar);
        this.c = oacVar;
        this.b = new nzz(oacVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c6, code lost:
        throw new java.io.IOException(defpackage.a.ak(r3, "Invalid dynamic table size update "));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List a(int i, short s, byte b, int i2) {
        int b2;
        oac oacVar = this.c;
        oacVar.d = i;
        oacVar.a = i;
        oacVar.e = s;
        oacVar.b = b;
        oacVar.c = i2;
        while (true) {
            nzz nzzVar = this.b;
            if (!nzzVar.b.z()) {
                byte d = nzzVar.b.d();
                int i3 = d & 255;
                if (i3 != 128) {
                    if ((d & 128) == 128) {
                        b2 = nzzVar.b(i3, 127);
                        int i4 = b2 - 1;
                        if (nzz.g(i4)) {
                            nzzVar.a.add(oab.b[i4]);
                        } else {
                            int length = oab.b.length;
                            int a = nzzVar.a(b2 - 62);
                            if (a < 0) {
                                break;
                            }
                            nzy[] nzyVarArr = nzzVar.e;
                            if (a > nzyVarArr.length - 1) {
                                break;
                            }
                            nzzVar.a.add(nzyVarArr[a]);
                        }
                    } else if (i3 == 64) {
                        oym d2 = nzzVar.d();
                        oab.a(d2);
                        nzzVar.f(new nzy(d2, nzzVar.d()));
                    } else if ((d & 64) == 64) {
                        nzzVar.f(new nzy(nzzVar.c(nzzVar.b(i3, 63) - 1), nzzVar.d()));
                    } else if ((d & 32) == 32) {
                        int b3 = nzzVar.b(i3, 31);
                        nzzVar.d = b3;
                        if (b3 < 0 || b3 > nzzVar.c) {
                            break;
                        }
                        nzzVar.e();
                    } else if (i3 != 16 && i3 != 0) {
                        nzzVar.a.add(new nzy(nzzVar.c(nzzVar.b(i3, 15) - 1), nzzVar.d()));
                    } else {
                        oym d3 = nzzVar.d();
                        oab.a(d3);
                        nzzVar.a.add(new nzy(d3, nzzVar.d()));
                    }
                } else {
                    throw new IOException("index == 0");
                }
            } else {
                nzz nzzVar2 = this.b;
                ArrayList arrayList = new ArrayList(nzzVar2.a);
                nzzVar2.a.clear();
                return arrayList;
            }
        }
        throw new IOException("Header index too large " + b2);
    }

    public final void b() {
        this.a.f();
        this.a.d();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
