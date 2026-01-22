package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nsf  reason: default package */
/* loaded from: classes.dex */
public final class nsf {
    public static final Logger a = Logger.getLogger(nsf.class.getName());

    private nsf() {
    }

    public static Object a(mcx mcxVar) {
        char c;
        double parseDouble;
        hgz.an(mcxVar.p(), "unexpected end of JSON");
        int r = mcxVar.r() - 1;
        boolean z = false;
        if (r != 0) {
            if (r != 2) {
                if (r != 5) {
                    if (r != 6) {
                        if (r != 7) {
                            if (r == 8) {
                                int i = mcxVar.d;
                                if (i == 0) {
                                    i = mcxVar.a();
                                }
                                if (i == 7) {
                                    mcxVar.d = 0;
                                    int[] iArr = mcxVar.i;
                                    int i2 = mcxVar.h - 1;
                                    iArr[i2] = iArr[i2] + 1;
                                    return null;
                                }
                                throw mcxVar.e("null");
                            }
                            throw new IllegalStateException("Bad token: ".concat(mcxVar.f()));
                        }
                        return Boolean.valueOf(mcxVar.q());
                    }
                    int i3 = mcxVar.d;
                    if (i3 == 0) {
                        i3 = mcxVar.a();
                    }
                    if (i3 == 15) {
                        mcxVar.d = 0;
                        int[] iArr2 = mcxVar.i;
                        int i4 = mcxVar.h - 1;
                        iArr2[i4] = iArr2[i4] + 1;
                        parseDouble = mcxVar.e;
                    } else {
                        if (i3 == 16) {
                            char[] cArr = mcxVar.b;
                            int i5 = mcxVar.c;
                            int i6 = mcxVar.f;
                            mcxVar.g = new String(cArr, i5, i6);
                            mcxVar.c = i5 + i6;
                        } else if (i3 != 8 && i3 != 9) {
                            if (i3 == 10) {
                                mcxVar.g = mcxVar.k();
                            } else if (i3 != 11) {
                                throw mcxVar.e("a double");
                            }
                        } else {
                            if (i3 == 8) {
                                c = '\'';
                            } else {
                                c = '\"';
                            }
                            mcxVar.g = mcxVar.i(c);
                        }
                        mcxVar.d = 11;
                        parseDouble = Double.parseDouble(mcxVar.g);
                        if (mcxVar.a != mcl.LENIENT && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
                            throw mcxVar.d("JSON forbids NaN and infinities: " + parseDouble);
                        }
                        mcxVar.g = null;
                        mcxVar.d = 0;
                        int[] iArr3 = mcxVar.i;
                        int i7 = mcxVar.h - 1;
                        iArr3[i7] = iArr3[i7] + 1;
                    }
                    return Double.valueOf(parseDouble);
                }
                return mcxVar.j();
            }
            mcxVar.m();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (mcxVar.p()) {
                String h = mcxVar.h();
                hgz.af(!linkedHashMap.containsKey(h), "Duplicate key found: %s", h);
                linkedHashMap.put(h, a(mcxVar));
            }
            if (mcxVar.r() == 4) {
                z = true;
            }
            hgz.an(z, "Bad token: ".concat(mcxVar.f()));
            mcxVar.o();
            return DesugarCollections.unmodifiableMap(linkedHashMap);
        }
        mcxVar.l();
        ArrayList arrayList = new ArrayList();
        while (mcxVar.p()) {
            arrayList.add(a(mcxVar));
        }
        if (mcxVar.r() == 2) {
            z = true;
        }
        hgz.an(z, "Bad token: ".concat(mcxVar.f()));
        mcxVar.n();
        return DesugarCollections.unmodifiableList(arrayList);
    }
}
