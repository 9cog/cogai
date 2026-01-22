package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nzg  reason: default package */
/* loaded from: classes.dex */
public final class nzg {
    static {
        Logger.getLogger(nzg.class.getName());
    }

    private nzg() {
    }

    public static byte[][] a(List list) {
        int size = list.size();
        int i = size + size;
        byte[][] bArr = new byte[i];
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            nzy nzyVar = (nzy) it.next();
            int i3 = i2 + 1;
            bArr[i2] = nzyVar.f.k();
            i2 += 2;
            bArr[i3] = nzyVar.g.k();
        }
        Logger logger = nxw.a;
        int i4 = 0;
        while (i4 < i) {
            byte[] bArr2 = bArr[i4];
            int i5 = i4 + 1;
            byte[] bArr3 = bArr[i5];
            if (nxw.a(bArr2, nxw.b)) {
                for (byte b : bArr3) {
                    if (b == 44) {
                        ArrayList arrayList = new ArrayList(i + 10);
                        for (int i6 = 0; i6 < i4; i6++) {
                            arrayList.add(bArr[i6]);
                        }
                        while (i4 < i) {
                            byte[] bArr4 = bArr[i4];
                            byte[] bArr5 = bArr[i4 + 1];
                            if (!nxw.a(bArr4, nxw.b)) {
                                arrayList.add(bArr4);
                                arrayList.add(bArr5);
                            } else {
                                int i7 = 0;
                                int i8 = 0;
                                while (true) {
                                    int length = bArr5.length;
                                    if (i7 <= length) {
                                        if (i7 == length || bArr5[i7] == 44) {
                                            byte[] j = ltw.d.j(new String(bArr5, i8, i7 - i8, StandardCharsets.US_ASCII));
                                            arrayList.add(bArr4);
                                            arrayList.add(j);
                                            i8 = i7 + 1;
                                        }
                                        i7++;
                                    }
                                }
                            }
                            i4 += 2;
                        }
                        return (byte[][]) arrayList.toArray(new byte[0]);
                    }
                }
                bArr[i5] = ltw.d.j(new String(bArr3, StandardCharsets.US_ASCII));
            }
            i4 += 2;
        }
        return bArr;
    }
}
