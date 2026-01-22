package defpackage;

import android.text.TextUtils;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.WeakHashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kvf  reason: default package */
/* loaded from: classes.dex */
public abstract class kvf implements kwl {
    private final kwl a;
    private final UUID b;
    private final String c;
    private Thread d;

    public kvf(String str, kwl kwlVar, nvp nvpVar) {
        this.c = str;
        this.a = kwlVar;
        this.b = kwlVar.d();
        Object obj = nvpVar.a;
        this.d = Thread.currentThread();
    }

    @Override // defpackage.kwl
    public final kwl a() {
        return this.a;
    }

    @Override // defpackage.kwl
    public final String b() {
        return this.c;
    }

    @Override // defpackage.kwl
    public final Thread c() {
        return this.d;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kwl, java.lang.Object] */
    @Override // defpackage.kwm, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        nvp e = kvr.e();
        ?? r1 = e.c;
        if (r1 != 0) {
            if (this == r1) {
                kvr.f(e, r1.a());
                this.d = null;
                return;
            }
            String b = b();
            String b2 = r1.b();
            throw new kvp("Tried to end span " + b + ", but that span is not the current span. The current span is " + b2 + ".");
        }
        String b3 = b();
        throw new kvo("Tried to end [" + b3 + "], but no trace was active. This is caused by mismatched or missing calls to beginSpan.");
    }

    @Override // defpackage.kwl
    public final UUID d() {
        return this.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x01fd, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
        r14 = r1.c.d;
        r9 = java.lang.Integer.valueOf(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b0, code lost:
        if (r14.containsKey(r9) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b2, code lost:
        r1.c.d.put(r9, new defpackage.kwi(r6, 1073741824));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00be, code lost:
        if (r13 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c0, code lost:
        r13.c = r1.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cd, code lost:
        if (r13 == null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cf, code lost:
        r13.c = r1.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d3, code lost:
        r1.d = r6;
        r1.e++;
        r1.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01cc, code lost:
        if (r1.c(r12, r13, r14, (r14 + r13) - r12) != false) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0252  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        kwj kwjVar;
        kwh kwhVar;
        String str;
        String str2;
        WeakHashMap weakHashMap = kvr.a;
        int i = 0;
        int i2 = 0;
        kwl kwlVar = this;
        while (kwlVar != null) {
            i++;
            i2 += kwlVar.b().length();
            kwlVar = kwlVar.a();
            if (kwlVar != null) {
                i2 += 4;
            }
        }
        if (i > 250) {
            String[] strArr = new String[i];
            kwl kwlVar2 = this;
            for (int i3 = i - 1; i3 >= 0; i3--) {
                strArr[i3] = kwlVar2.b();
                kwlVar2 = kwlVar2.a();
            }
            lgu lguVar = new lgu();
            lnq it = lhz.H(strArr).iterator();
            int i4 = 0;
            while (it.hasNext()) {
                lguVar.h(it.next(), Integer.valueOf(i4));
                i4++;
            }
            lgy b = lguVar.b();
            lmh lmhVar = (lmh) b;
            int i5 = i >> 2;
            if (lmhVar.c <= i5) {
                int i6 = i + 1;
                int[] iArr = new int[i6];
                for (int i7 = 0; i7 < i; i7++) {
                    iArr[i7] = ((Integer) b.get(strArr[i7])).intValue();
                }
                iArr[i] = lmhVar.c;
                kwk kwkVar = new kwk(iArr);
                int i8 = 0;
                while (true) {
                    int i9 = -1;
                    if (i8 >= i6) {
                        break;
                    }
                    kwkVar.f++;
                    int i10 = kwkVar.a[i8];
                    while (true) {
                        kwi kwiVar = null;
                        while (true) {
                            if (kwkVar.f <= 0) {
                                break;
                            } else if (kwkVar.e == 0) {
                                break;
                            } else {
                                int[] iArr2 = kwkVar.a;
                                int i11 = ((kwi) kwkVar.c.d.get(Integer.valueOf(iArr2[kwkVar.d]))).a;
                                int i12 = kwkVar.e;
                                if (iArr2[i11 + i12] == i10) {
                                    if (kwiVar != null) {
                                        kwiVar.c = kwkVar.c;
                                    }
                                    kwkVar.e = i12 + 1;
                                    kwkVar.b();
                                } else {
                                    kwi kwiVar2 = (kwi) kwkVar.c.d.get(Integer.valueOf(kwkVar.a[kwkVar.d]));
                                    int i13 = kwiVar2.a;
                                    kwi kwiVar3 = new kwi(i13, kwkVar.e + i13 + i9);
                                    kwkVar.c.d.put(Integer.valueOf(kwkVar.a[kwkVar.d]), kwiVar3);
                                    kwiVar3.d.put(Integer.valueOf(kwkVar.a[kwiVar3.b + 1]), kwiVar2);
                                    kwiVar2.a = kwiVar3.b + 1;
                                    if (kwiVar != null) {
                                        kwiVar.c = kwiVar3;
                                    }
                                    kwiVar3.d.put(Integer.valueOf(i10), new kwi(i8, 1073741824));
                                    kwkVar.f--;
                                    kwkVar.a();
                                    kwiVar = kwiVar3;
                                    i9 = -1;
                                }
                            }
                        }
                        kwkVar.f += i9;
                        kwkVar.a();
                    }
                    i8++;
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                kwh kwhVar2 = new kwh(kwkVar.b, 0, -1, -1);
                arrayDeque.push(kwhVar2);
                while (!arrayDeque.isEmpty()) {
                    kwh kwhVar3 = (kwh) arrayDeque.pop();
                    for (kwi kwiVar4 : kwhVar3.d.d.values()) {
                        if (!kwkVar.c(kwhVar3.b, kwhVar3.c, kwiVar4.a, kwiVar4.b)) {
                            if (kwiVar4.d.isEmpty()) {
                                int i14 = kwhVar3.b;
                                int i15 = kwhVar3.c;
                                int i16 = kwiVar4.a;
                            }
                            kwhVar = new kwh(kwiVar4, 1, kwiVar4.a, kwiVar4.b);
                            if (kwhVar2.a >= kwhVar.a) {
                                kwhVar2 = kwhVar;
                            }
                            arrayDeque.push(kwhVar);
                        }
                        kwhVar = new kwh(kwiVar4, kwhVar3.a + 1, kwhVar3.b, kwhVar3.c);
                        if (kwhVar2.a >= kwhVar.a) {
                        }
                        arrayDeque.push(kwhVar);
                    }
                }
                int[] iArr3 = kwkVar.a;
                kwi kwiVar5 = kwkVar.b;
                int min = Math.min(iArr3.length, kwhVar2.c + 1);
                int i17 = 0;
                loop9: while (true) {
                    int[] iArr4 = kwkVar.a;
                    int i18 = kwhVar2.b;
                    kwiVar5 = (kwi) kwiVar5.d.get(Integer.valueOf(iArr4[i18 + (i17 % (min - i18))]));
                    if (kwiVar5 == null) {
                        break;
                    }
                    for (int i19 = kwiVar5.a; i19 < kwiVar5.b + 1; i19++) {
                        int[] iArr5 = kwkVar.a;
                        if (i19 < iArr5.length) {
                            int i20 = kwhVar2.b;
                            if (iArr5[i20 + (i17 % (min - i20))] != iArr5[i19]) {
                                break loop9;
                            }
                            i17++;
                        }
                    }
                }
                int i21 = kwhVar2.b;
                kwj kwjVar2 = new kwj(i21, min, i17 / (min - i21));
                if (kwjVar2.c * (kwjVar2.b - kwjVar2.a) >= i5) {
                    kwjVar = kwjVar2;
                    str = "";
                    if (kwjVar != null) {
                        int i22 = kwjVar.a;
                        if (i22 <= 0) {
                            str2 = "";
                        } else {
                            str2 = String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i22))).concat(" -> ");
                        }
                        int i23 = kwjVar.a;
                        int i24 = i23 + ((kwjVar.b - i23) * kwjVar.c);
                        if (i24 < i) {
                            str = " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i24, i))));
                        }
                        str = String.format(Locale.US, "%s{%s}x%d%s", str2, TextUtils.join(" -> ", Arrays.copyOfRange(strArr, kwjVar.a, kwjVar.b)), Integer.valueOf(kwjVar.c), str);
                    }
                    if (!str.isEmpty()) {
                        return str;
                    }
                }
            }
            kwjVar = null;
            str = "";
            if (kwjVar != null) {
            }
            if (!str.isEmpty()) {
            }
        }
        char[] cArr = new char[i2];
        kwl kwlVar3 = this;
        while (kwlVar3 != null) {
            String b2 = kwlVar3.b();
            i2 -= b2.length();
            b2.getChars(0, b2.length(), cArr, i2);
            kwlVar3 = kwlVar3.a();
            if (kwlVar3 != null) {
                i2 -= 4;
                " -> ".getChars(0, 4, cArr, i2);
            }
        }
        return new String(cArr);
    }

    public kvf(String str, UUID uuid, nvp nvpVar) {
        this.c = str;
        this.a = null;
        this.b = uuid;
        Object obj = nvpVar.a;
        this.d = Thread.currentThread();
    }
}
