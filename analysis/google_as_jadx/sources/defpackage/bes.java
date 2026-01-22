package defpackage;

import android.graphics.Color;
import android.view.animation.Interpolator;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: bes  reason: default package */
/* loaded from: classes.dex */
public final class bes {
    public static final /* synthetic */ int a = 0;
    private static final abs b = abs.y("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");
    private static final abs c = abs.y("d", "a");
    private static final abs d = abs.y("ty", "nm");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:409:0x03e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x040b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bdo a(bfl bflVar, azj azjVar) {
        ArrayList arrayList;
        String str;
        char c2;
        char c3;
        char c4;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        bflVar.h();
        boolean z = false;
        Float valueOf = Float.valueOf(0.0f);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        long j = -1;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        long j2 = 0;
        String str2 = null;
        bcs bcsVar = null;
        float f6 = 1.0f;
        bcr bcrVar = null;
        anm anmVar = null;
        int i5 = 1;
        bcj bcjVar = null;
        bdx bdxVar = null;
        osh oshVar = null;
        String str3 = "UNSET";
        String str4 = null;
        while (bflVar.n()) {
            switch (bflVar.q(b)) {
                case 0:
                    str3 = bflVar.f();
                    break;
                case 1:
                    j2 = bflVar.b();
                    break;
                case 2:
                    str2 = bflVar.f();
                    break;
                case 3:
                    int b2 = bflVar.b();
                    if (b2 < 6) {
                        i = new int[]{1, 2, 3, 4, 5, 6, 7}[b2];
                        break;
                    } else {
                        i = 7;
                        break;
                    }
                case 4:
                    j = bflVar.b();
                    break;
                case Barcode.PRODUCT /* 5 */:
                    i2 = (int) (bflVar.b() * bfx.a());
                    break;
                case Barcode.SMS /* 6 */:
                    i3 = (int) (bflVar.b() * bfx.a());
                    break;
                case Barcode.TEXT /* 7 */:
                    i4 = Color.parseColor(bflVar.f());
                    break;
                case 8:
                    bcsVar = beb.a(bflVar, azjVar);
                    break;
                case Barcode.WIFI /* 9 */:
                    int b3 = bflVar.b();
                    wo.p();
                    if (b3 >= 6) {
                        azjVar.d(a.ak(b3, "Unsupported matte type: "));
                        break;
                    } else {
                        i5 = wo.p()[b3];
                        int i6 = i5 - 1;
                        if (i5 != 0) {
                            if (i6 != 3) {
                                if (i6 == 4) {
                                    azjVar.d("Unsupported matte type: Luma Inverted");
                                }
                            } else {
                                azjVar.d("Unsupported matte type: Luma");
                            }
                            azjVar.e(1);
                            break;
                        } else {
                            throw null;
                        }
                    }
                case Barcode.GEO /* 10 */:
                    bflVar.g();
                    while (bflVar.n()) {
                        bflVar.h();
                        bcl bclVar = null;
                        bcp bcpVar = null;
                        boolean z3 = false;
                        int i7 = 0;
                        while (bflVar.n()) {
                            String e = bflVar.e();
                            int hashCode = e.hashCode();
                            if (hashCode != 111) {
                                if (hashCode != 3588) {
                                    if (hashCode != 104433) {
                                        if (hashCode == 3357091 && e.equals("mode")) {
                                            c2 = 0;
                                        }
                                        c2 = 65535;
                                    } else {
                                        if (e.equals("inv")) {
                                            c2 = 3;
                                        }
                                        c2 = 65535;
                                    }
                                } else {
                                    if (e.equals("pt")) {
                                        c2 = 1;
                                    }
                                    c2 = 65535;
                                }
                            } else {
                                if (e.equals("o")) {
                                    c2 = 2;
                                }
                                c2 = 65535;
                            }
                            if (c2 != 0) {
                                if (c2 != 1) {
                                    if (c2 != 2) {
                                        if (c2 != 3) {
                                            bflVar.m();
                                        } else {
                                            z3 = bflVar.o();
                                        }
                                    } else {
                                        bclVar = wp.s(bflVar, azjVar);
                                    }
                                } else {
                                    bcpVar = wp.u(bflVar, azjVar);
                                }
                            } else {
                                String f7 = bflVar.f();
                                int hashCode2 = f7.hashCode();
                                if (hashCode2 != 97) {
                                    if (hashCode2 != 105) {
                                        if (hashCode2 != 110) {
                                            if (hashCode2 == 115 && f7.equals("s")) {
                                                c3 = 1;
                                                if (c3 == 0) {
                                                    if (c3 != 1) {
                                                        if (c3 != 2) {
                                                            if (c3 != 3) {
                                                                bfq.a(a.am(e, "Unknown mask mode ", ". Defaulting to Add."));
                                                                i7 = 1;
                                                            } else {
                                                                azjVar.d("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                                                i7 = 3;
                                                            }
                                                        } else {
                                                            i7 = 4;
                                                        }
                                                    } else {
                                                        i7 = 2;
                                                    }
                                                } else {
                                                    i7 = 1;
                                                }
                                            }
                                            c3 = 65535;
                                            if (c3 == 0) {
                                            }
                                        } else {
                                            if (f7.equals("n")) {
                                                c3 = 2;
                                                if (c3 == 0) {
                                                }
                                            }
                                            c3 = 65535;
                                            if (c3 == 0) {
                                            }
                                        }
                                    } else {
                                        if (f7.equals("i")) {
                                            c3 = 3;
                                            if (c3 == 0) {
                                            }
                                        }
                                        c3 = 65535;
                                        if (c3 == 0) {
                                        }
                                    }
                                } else {
                                    if (f7.equals("a")) {
                                        c3 = 0;
                                        if (c3 == 0) {
                                        }
                                    }
                                    c3 = 65535;
                                    if (c3 == 0) {
                                    }
                                }
                            }
                        }
                        bflVar.j();
                        arrayList2.add(new hmf(i7, bcpVar, bclVar, z3));
                    }
                    azjVar.e(arrayList2.size());
                    bflVar.i();
                    break;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    bflVar.g();
                    while (bflVar.n()) {
                        bcw a2 = bef.a(bflVar, azjVar);
                        if (a2 != null) {
                            arrayList3.add(a2);
                        }
                    }
                    bflVar.i();
                    break;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    bflVar.h();
                    while (bflVar.n()) {
                        int q = bflVar.q(c);
                        if (q != 0) {
                            if (q != 1) {
                                bflVar.l();
                                bflVar.m();
                            } else {
                                bflVar.g();
                                if (bflVar.n()) {
                                    abs absVar = bea.a;
                                    bflVar.h();
                                    anm anmVar2 = null;
                                    while (bflVar.n()) {
                                        if (bflVar.q(bea.a) != 0) {
                                            bflVar.l();
                                            bflVar.m();
                                        } else {
                                            bflVar.h();
                                            bci bciVar = null;
                                            bci bciVar2 = null;
                                            bcj bcjVar2 = null;
                                            bcj bcjVar3 = null;
                                            while (bflVar.n()) {
                                                int q2 = bflVar.q(bea.b);
                                                if (q2 != 0) {
                                                    if (q2 != 1) {
                                                        if (q2 != 2) {
                                                            if (q2 != 3) {
                                                                bflVar.l();
                                                                bflVar.m();
                                                            } else {
                                                                bcjVar3 = wp.p(bflVar, azjVar);
                                                            }
                                                        } else {
                                                            bcjVar2 = wp.p(bflVar, azjVar);
                                                        }
                                                    } else {
                                                        bciVar2 = wp.o(bflVar, azjVar);
                                                    }
                                                } else {
                                                    bciVar = wp.o(bflVar, azjVar);
                                                }
                                            }
                                            bflVar.j();
                                            anmVar2 = new anm(bciVar, bciVar2, bcjVar2, bcjVar3);
                                        }
                                    }
                                    bflVar.j();
                                    if (anmVar2 == null) {
                                        anmVar2 = new anm((bci) null, (bci) null, (bcj) null, (bcj) null);
                                    }
                                    anmVar = anmVar2;
                                }
                                while (bflVar.n()) {
                                    bflVar.m();
                                }
                                bflVar.i();
                            }
                        } else {
                            bcrVar = new bcr(wp.w(bflVar, bfx.a(), azjVar, beg.a));
                        }
                    }
                    bflVar.j();
                    break;
                case Barcode.BOARDING_PASS /* 13 */:
                    bflVar.g();
                    ArrayList arrayList4 = new ArrayList();
                    while (bflVar.n()) {
                        bflVar.h();
                        while (bflVar.n()) {
                            int q3 = bflVar.q(d);
                            if (q3 != 0) {
                                if (q3 != 1) {
                                    bflVar.l();
                                    bflVar.m();
                                } else {
                                    arrayList4.add(bflVar.f());
                                }
                            } else {
                                int b4 = bflVar.b();
                                if (b4 == 29) {
                                    abs absVar2 = bec.a;
                                    bdxVar = null;
                                    while (bflVar.n()) {
                                        if (bflVar.q(bec.a) != 0) {
                                            bflVar.l();
                                            bflVar.m();
                                        } else {
                                            bflVar.g();
                                            while (bflVar.n()) {
                                                bflVar.h();
                                                boolean z4 = z;
                                                bdx bdxVar2 = null;
                                                while (bflVar.n()) {
                                                    int q4 = bflVar.q(bec.b);
                                                    if (q4 != 0) {
                                                        if (q4 != 1) {
                                                            bflVar.l();
                                                            bflVar.m();
                                                        } else if (z4) {
                                                            bdxVar2 = new bdx(wp.p(bflVar, azjVar));
                                                        } else {
                                                            bflVar.m();
                                                        }
                                                    } else if (bflVar.b() == 0) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                bflVar.j();
                                                if (bdxVar2 != null) {
                                                    bdxVar = bdxVar2;
                                                }
                                                z = false;
                                            }
                                            bflVar.i();
                                            z = false;
                                        }
                                    }
                                } else if (b4 == 25) {
                                    abs absVar3 = beh.a;
                                    bci bciVar3 = null;
                                    bcj bcjVar4 = null;
                                    bcj bcjVar5 = null;
                                    bcj bcjVar6 = null;
                                    bcj bcjVar7 = null;
                                    while (bflVar.n()) {
                                        if (bflVar.q(beh.a) != 0) {
                                            bflVar.l();
                                            bflVar.m();
                                        } else {
                                            bflVar.g();
                                            while (bflVar.n()) {
                                                bflVar.h();
                                                String str5 = "";
                                                while (bflVar.n()) {
                                                    int q5 = bflVar.q(beh.b);
                                                    if (q5 != 0) {
                                                        if (q5 != 1) {
                                                            bflVar.l();
                                                            bflVar.m();
                                                        } else {
                                                            switch (str5.hashCode()) {
                                                                case 353103893:
                                                                    if (str5.equals("Distance")) {
                                                                        c4 = 3;
                                                                        break;
                                                                    }
                                                                    c4 = 65535;
                                                                    break;
                                                                case 397447147:
                                                                    if (str5.equals("Opacity")) {
                                                                        c4 = 1;
                                                                        break;
                                                                    }
                                                                    c4 = 65535;
                                                                    break;
                                                                case 1041377119:
                                                                    if (str5.equals("Direction")) {
                                                                        c4 = 2;
                                                                        break;
                                                                    }
                                                                    c4 = 65535;
                                                                    break;
                                                                case 1379387491:
                                                                    if (str5.equals("Shadow Color")) {
                                                                        c4 = 0;
                                                                        break;
                                                                    }
                                                                    c4 = 65535;
                                                                    break;
                                                                case 1383710113:
                                                                    if (str5.equals("Softness")) {
                                                                        c4 = 4;
                                                                        break;
                                                                    }
                                                                    c4 = 65535;
                                                                    break;
                                                                default:
                                                                    c4 = 65535;
                                                                    break;
                                                            }
                                                            if (c4 != 0) {
                                                                if (c4 != 1) {
                                                                    if (c4 != 2) {
                                                                        if (c4 != 3) {
                                                                            if (c4 != 4) {
                                                                                bflVar.m();
                                                                            } else {
                                                                                bcjVar7 = wp.p(bflVar, azjVar);
                                                                            }
                                                                        } else {
                                                                            bcjVar6 = wp.p(bflVar, azjVar);
                                                                        }
                                                                    } else {
                                                                        bcjVar5 = wp.q(bflVar, azjVar, false);
                                                                    }
                                                                } else {
                                                                    bcjVar4 = wp.q(bflVar, azjVar, false);
                                                                }
                                                            } else {
                                                                bciVar3 = wp.o(bflVar, azjVar);
                                                            }
                                                        }
                                                    } else {
                                                        str5 = bflVar.f();
                                                    }
                                                }
                                                bflVar.j();
                                            }
                                            bflVar.i();
                                        }
                                    }
                                    z = false;
                                    if (bciVar3 != null && bcjVar4 != null && bcjVar5 != null && bcjVar6 != null && bcjVar7 != null) {
                                        oshVar = new osh(bciVar3, bcjVar4, bcjVar5, bcjVar6, bcjVar7);
                                    } else {
                                        oshVar = null;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        }
                        bflVar.j();
                    }
                    bflVar.i();
                    azjVar.d("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(arrayList4.toString()));
                    continue;
                    break;
                case 14:
                    f6 = (float) bflVar.a();
                    continue;
                case 15:
                    f2 = (float) bflVar.a();
                    continue;
                case 16:
                    f3 = (float) (bflVar.a() * bfx.a());
                    continue;
                case 17:
                    f4 = (float) (bflVar.a() * bfx.a());
                    continue;
                case 18:
                    f = (float) bflVar.a();
                    continue;
                case 19:
                    f5 = (float) bflVar.a();
                    continue;
                case 20:
                    bcjVar = wp.q(bflVar, azjVar, z);
                    continue;
                case 21:
                    str4 = bflVar.f();
                    continue;
                case 22:
                    z2 = bflVar.o();
                    continue;
                default:
                    bflVar.l();
                    bflVar.m();
                    break;
            }
            z = false;
        }
        bflVar.j();
        ArrayList arrayList5 = new ArrayList();
        if (f > 0.0f) {
            arrayList = arrayList2;
            str = str4;
            arrayList5.add(new bfy(azjVar, valueOf, valueOf, (Interpolator) null, 0.0f, Float.valueOf(f)));
        } else {
            arrayList = arrayList2;
            str = str4;
        }
        if (f5 <= 0.0f) {
            f5 = azjVar.i;
        }
        Float valueOf2 = Float.valueOf(1.0f);
        arrayList5.add(new bfy(azjVar, valueOf2, valueOf2, (Interpolator) null, f, Float.valueOf(f5)));
        arrayList5.add(new bfy(azjVar, valueOf, valueOf, (Interpolator) null, f5, Float.valueOf(Float.MAX_VALUE)));
        if (str3.endsWith(".ai") || "ai".equals(str)) {
            azjVar.d("Convert your Illustrator layers to shape layers.");
        }
        return new bdo(arrayList3, azjVar, str3, j2, i, j, str2, arrayList, bcsVar, i2, i3, i4, f6, f2, f3, f4, bcrVar, anmVar, arrayList5, i5, bcjVar, z2, bdxVar, oshVar);
    }
}
