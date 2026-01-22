package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: fsz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fsz implements kza {
    private final /* synthetic */ int a;

    public /* synthetic */ fsz(int i) {
        this.a = i;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7 = false;
        int i = 1;
        switch (this.a) {
            case 0:
                fnt fntVar = (fnt) obj;
                fro froVar = new fro();
                froVar.c(fntVar.c);
                froVar.a(fntVar.d);
                froVar.e = fntVar.e;
                froVar.f = fntVar.f;
                froVar.b(fntVar.g);
                int ac = dor.ac(fntVar.h);
                if (ac != 0) {
                    i = ac;
                }
                froVar.d(doz.aA(i - 1));
                froVar.j = fntVar.i;
                return froVar;
            case 1:
                foz fozVar = (foz) obj;
                fsp fspVar = new fsp();
                fspVar.e(fozVar.c);
                fspVar.a(hie.S(fozVar.d, new fsz(8)));
                fspVar.d(hie.S(fozVar.e, new fsz(9)));
                fspVar.g(fozVar.f);
                fspVar.c(fozVar.g);
                fspVar.b(fozVar.h);
                fspVar.h(fozVar.i);
                fspVar.o = fozVar.j;
                fspVar.p = fozVar.k;
                fspVar.q = fozVar.l;
                fspVar.r = fozVar.m;
                fspVar.s = fozVar.n;
                fspVar.t = fozVar.o;
                fspVar.u = fozVar.p;
                fspVar.v = fozVar.q;
                fspVar.f(fozVar.r);
                int ac2 = dor.ac(fozVar.s);
                if (ac2 == 0) {
                    ac2 = 1;
                }
                fspVar.i(doz.aA(ac2 - 1));
                fspVar.z = fozVar.t;
                moo mooVar = fozVar.u;
                fspVar.B = mooVar;
                if (mooVar != null) {
                    z7 = true;
                }
                fspVar.A = z7;
                return fspVar;
            case 2:
                fns fnsVar = (fns) obj;
                frn frnVar = new frn();
                fnl fnlVar = fnsVar.c;
                if (fnlVar == null) {
                    fnlVar = fnl.a;
                }
                fss fssVar = new fss();
                String str = fnlVar.c;
                fssVar.b = str;
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                fssVar.a = z;
                String str2 = fnlVar.d;
                fssVar.d = str2;
                if (str2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fssVar.c = z2;
                frnVar.e = fssVar;
                frnVar.a = true;
                fnm fnmVar = fnsVar.d;
                if (fnmVar == null) {
                    fnmVar = fnm.a;
                }
                fsw fswVar = new fsw();
                String str3 = fnmVar.c;
                fswVar.f = str3;
                if (str3 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                fswVar.c = z3;
                fno fnoVar = fnmVar.d;
                if (fnoVar == null) {
                    fnoVar = fno.a;
                }
                mjc mjcVar = new mjc((byte[]) null);
                String str4 = fnoVar.c;
                mjcVar.b = str4;
                if (str4 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                mjcVar.a = z4;
                fswVar.e = mjcVar;
                fswVar.b = true;
                int C = a.C(fnmVar.e);
                if (C == 0) {
                    C = 1;
                }
                int O = dor.O(C - 1);
                fswVar.d = O;
                if (O != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                fswVar.a = z5;
                frnVar.f = fswVar;
                frnVar.b = true;
                fnr fnrVar = fnsVar.e;
                if (fnrVar == null) {
                    fnrVar = fnr.a;
                }
                mjc mjcVar2 = new mjc((byte[]) null);
                String str5 = fnrVar.c;
                mjcVar2.b = str5;
                if (str5 != null) {
                    z7 = true;
                }
                mjcVar2.a = z7;
                frnVar.g = mjcVar2;
                frnVar.c = true;
                frnVar.d = fnsVar.f;
                return frnVar;
            case 3:
                fpd fpdVar = (fpd) obj;
                fss fssVar2 = new fss();
                String str6 = fpdVar.c;
                fssVar2.b = str6;
                if (str6 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                fssVar2.a = z6;
                String str7 = fpdVar.d;
                fssVar2.d = str7;
                if (str7 != null) {
                    z7 = true;
                }
                fssVar2.c = z7;
                return fssVar2;
            case 4:
                return doz.Z((fou) obj);
            case Barcode.PRODUCT /* 5 */:
                fnp fnpVar = (fnp) obj;
                frl frlVar = new frl();
                frlVar.a(hie.S(fnpVar.c, new fsz(10)));
                frlVar.b(hie.S(fnpVar.d, new fsz(0)));
                String str8 = fnpVar.e;
                frlVar.f = str8;
                if (str8 != null) {
                    z7 = true;
                }
                frlVar.e = z7;
                frlVar.g = fnpVar.f;
                frlVar.i = hie.S(fnpVar.g, new fsz(2));
                frlVar.h = true;
                return frlVar;
            case Barcode.SMS /* 6 */:
                return doz.aa((fow) obj);
            case Barcode.TEXT /* 7 */:
                fpf fpfVar = (fpf) obj;
                fsu fsuVar = new fsu();
                fsuVar.c(fpfVar.c);
                int D = dor.D(fpfVar.d);
                if (D != 0) {
                    i = D;
                }
                fsuVar.e(fss.d(i - 1));
                fsuVar.d(fpfVar.e);
                fsuVar.f = fpfVar.f;
                fsuVar.g = fpfVar.g;
                fsuVar.h = fpfVar.h;
                fsuVar.i = fpfVar.i;
                fpe fpeVar = fpfVar.j;
                if (fpeVar == null) {
                    fpeVar = fpe.a;
                }
                fsuVar.b(doz.ac(fpeVar));
                fsuVar.a(fpfVar.k);
                return fsuVar;
            case 8:
                fov fovVar = (fov) obj;
                fsm fsmVar = new fsm();
                fsmVar.c(fovVar.c);
                fsmVar.b(fovVar.d);
                fou fouVar = fovVar.e;
                if (fouVar == null) {
                    fouVar = fou.a;
                }
                fsmVar.d(doz.Z(fouVar));
                fsmVar.a(hie.S(fovVar.f, new fsz(4)));
                fsmVar.i = fovVar.g;
                fsmVar.e(fovVar.h);
                return fsmVar;
            case Barcode.WIFI /* 9 */:
                fpa fpaVar = (fpa) obj;
                fsq fsqVar = new fsq();
                fsqVar.b(hie.S(fpaVar.c, new fsz(6)));
                fsqVar.c(fpaVar.d);
                fsqVar.a(fpaVar.e);
                return fsqVar;
            default:
                return doz.aa((fow) obj);
        }
    }
}
