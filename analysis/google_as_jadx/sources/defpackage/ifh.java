package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.util.StatsEvent;
import android.util.StatsLog;
import java.util.List;
/* compiled from: PG */
/* renamed from: ifh  reason: default package */
/* loaded from: classes.dex */
public final class ifh implements iet {
    public final huz a;
    public kzi b = kyi.a;
    private final Context c;
    private final String d;
    private final gsc e;
    private final ggp f;

    public ifh(Context context, gsc gscVar, ggp ggpVar, huz huzVar) {
        this.c = context;
        this.e = gscVar;
        this.d = context.getPackageName();
        this.f = ggpVar;
        this.a = huzVar;
    }

    private final man t(final int i, final lzb lzbVar, final int i2) {
        return knj.D(this.f.q(i2, this.b), new lzc() { // from class: ifc
            @Override // defpackage.lzc
            public final man a(Object obj) {
                final kzi kziVar = (kzi) obj;
                if (!kziVar.e()) {
                    return mai.a;
                }
                final int i3 = i2;
                final int i4 = i;
                lzb lzbVar2 = lzbVar;
                final ifh ifhVar = ifh.this;
                return ihe.d(lzbVar2.a()).e(new kza() { // from class: ifa
                    @Override // defpackage.kza
                    public final Object a(Object obj2) {
                        List<lwq> list = (List) obj2;
                        if (list != null) {
                            for (lwq lwqVar : list) {
                                kzi kziVar2 = kziVar;
                                int i5 = i3;
                                ifh.this.r(i4, lwqVar.toBuilder(), i5, (lxh) kziVar2.b());
                            }
                            return null;
                        }
                        return null;
                    }
                }, lzj.a);
            }
        }, lzj.a);
    }

    private final void u(int i, mns mnsVar, long j) {
        mns createBuilder = lxh.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lxh lxhVar = (lxh) createBuilder.b;
        lxhVar.b |= 1;
        lxhVar.c = false;
        r(i, mnsVar, j, (lxh) createBuilder.m());
    }

    @Override // defpackage.iet
    public final man a(lzb lzbVar) {
        return t(1046, new ife(lzbVar, 1), this.a.a());
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, iez] */
    @Override // defpackage.iet
    public final man b(final String str, final kzi kziVar) {
        man I = mgb.I(kyi.a);
        if (this.b.e()) {
            I = this.b.b().c(str);
        }
        return knj.C(ihe.d(I).e(new kza() { // from class: ifd
            @Override // defpackage.kza
            public final Object a(Object obj) {
                kzi kziVar2 = (kzi) obj;
                mns createBuilder = lws.a.createBuilder();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                String str2 = str;
                lws lwsVar = (lws) createBuilder.b;
                lwsVar.b |= 1;
                lwsVar.c = str2;
                if (kziVar2.e()) {
                    long longValue = ((Long) kziVar2.b()).longValue();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    lws lwsVar2 = (lws) createBuilder.b;
                    lwsVar2.b |= 2;
                    lwsVar2.d = longValue;
                }
                kzi kziVar3 = kziVar;
                if (kziVar3.e()) {
                    String simpleName = kziVar3.b().getClass().getSimpleName();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    lws lwsVar3 = (lws) createBuilder.b;
                    simpleName.getClass();
                    lwsVar3.b |= 4;
                    lwsVar3.e = simpleName;
                    if (((Throwable) kziVar3.b()).getCause() != null) {
                        String simpleName2 = ((Throwable) kziVar3.b()).getCause().getClass().getSimpleName();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        lws lwsVar4 = (lws) createBuilder.b;
                        simpleName2.getClass();
                        lwsVar4.b |= 8;
                        lwsVar4.f = simpleName2;
                    }
                    if (kziVar3.b() instanceof huu) {
                        String name = ((huu) kziVar3.b()).a.name();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        lws lwsVar5 = (lws) createBuilder.b;
                        name.getClass();
                        lwsVar5.b |= 16;
                        lwsVar5.g = name;
                    }
                }
                return (lws) createBuilder.m();
            }
        }, lzj.a), new kza() { // from class: iff
            @Override // defpackage.kza
            public final Object a(Object obj) {
                lws lwsVar = (lws) obj;
                mns createBuilder = lwq.a.createBuilder();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                ifh ifhVar = ifh.this;
                lwq lwqVar = (lwq) createBuilder.b;
                lwsVar.getClass();
                lwqVar.x = lwsVar;
                lwqVar.d |= 32768;
                ifhVar.s(1120, createBuilder, ifhVar.a.b());
                return null;
            }
        }, lzj.a);
    }

    @Override // defpackage.iet
    public final man c(lzb lzbVar) {
        return t(1058, new ife(lzbVar, 0), 100);
    }

    @Override // defpackage.iet
    public final man d(lzb lzbVar) {
        return t(1057, new ife(lzbVar, 2), this.a.c());
    }

    @Override // defpackage.iet
    public final void e(lwr lwrVar) {
        if (!iey.b(100L)) {
            return;
        }
        mns createBuilder = lwq.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwq lwqVar = (lwq) createBuilder.b;
        lwrVar.getClass();
        lwqVar.q = lwrVar;
        lwqVar.d |= 4;
        u(1075, createBuilder, 100L);
    }

    @Override // defpackage.iet
    public final void f(lwo lwoVar, lwt lwtVar) {
        mns createBuilder = lwq.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        lwq lwqVar = (lwq) mnzVar;
        lwtVar.getClass();
        lwqVar.r = lwtVar;
        lwqVar.d |= 8;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        lwq lwqVar2 = (lwq) createBuilder.b;
        lwoVar.getClass();
        lwqVar2.e = lwoVar;
        lwqVar2.b |= 256;
        s(1082, createBuilder, this.a.b());
    }

    @Override // defpackage.iet
    public final void g(lwx lwxVar) {
        mns createBuilder = lwq.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwq lwqVar = (lwq) createBuilder.b;
        lwxVar.getClass();
        lwqVar.s = lwxVar;
        lwqVar.d |= 256;
        s(1110, createBuilder, 100L);
    }

    @Override // defpackage.iet
    public final void h(lwo lwoVar) {
        mns createBuilder = lwq.a.createBuilder();
        mns createBuilder2 = lxc.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        lxc lxcVar = (lxc) createBuilder2.b;
        lwoVar.getClass();
        lxcVar.c = lwoVar;
        lxcVar.b |= 1;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwq lwqVar = (lwq) createBuilder.b;
        lxc lxcVar2 = (lxc) createBuilder2.m();
        lxcVar2.getClass();
        lwqVar.p = lxcVar2;
        lwqVar.d |= 1;
        s(1071, createBuilder, this.a.b());
    }

    @Override // defpackage.iet
    public final void i(lwo lwoVar, int i) {
        mns createBuilder = lxd.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lxd lxdVar = (lxd) createBuilder.b;
        lxdVar.b |= 1;
        lxdVar.c = i;
        lxd lxdVar2 = (lxd) createBuilder.m();
        mns createBuilder2 = lwq.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar = createBuilder2.b;
        lwq lwqVar = (lwq) mnzVar;
        lxdVar2.getClass();
        lwqVar.u = lxdVar2;
        lwqVar.d |= 2048;
        if (!mnzVar.isMutable()) {
            createBuilder2.o();
        }
        lwq lwqVar2 = (lwq) createBuilder2.b;
        lwoVar.getClass();
        lwqVar2.e = lwoVar;
        lwqVar2.b |= 256;
        s(1117, createBuilder2, this.a.b());
    }

    @Override // defpackage.iet
    public final void j(lwo lwoVar, lxg lxgVar) {
        mns createBuilder = lwq.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        lwq lwqVar = (lwq) mnzVar;
        lxgVar.getClass();
        lwqVar.t = lxgVar;
        lwqVar.d |= 512;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        lwq lwqVar2 = (lwq) createBuilder.b;
        lwoVar.getClass();
        lwqVar2.e = lwoVar;
        lwqVar2.b |= 256;
        s(1018, createBuilder, this.a.b());
    }

    @Override // defpackage.iet
    public final void k(int i) {
        s(i, lwq.a.createBuilder(), this.a.b());
    }

    @Override // defpackage.iet
    public final void l(int i, String str, int i2, long j, String str2) {
        mns createBuilder = lwo.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        lwo lwoVar = (lwo) mnzVar;
        str.getClass();
        lwoVar.b |= 1;
        lwoVar.c = str;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        lwo lwoVar2 = (lwo) mnzVar2;
        lwoVar2.b |= 2;
        lwoVar2.d = i2;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        lwo lwoVar3 = (lwo) mnzVar3;
        lwoVar3.b |= 64;
        lwoVar3.i = j;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        lwo lwoVar4 = (lwo) createBuilder.b;
        str2.getClass();
        lwoVar4.b |= 128;
        lwoVar4.j = str2;
        lwo lwoVar5 = (lwo) createBuilder.m();
        mns createBuilder2 = lwq.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        lwq lwqVar = (lwq) createBuilder2.b;
        lwoVar5.getClass();
        lwqVar.e = lwoVar5;
        lwqVar.b |= 256;
        s(i, createBuilder2, this.a.b());
    }

    @Override // defpackage.iet
    public final void m(int i, int i2) {
        mns createBuilder = lwq.a.createBuilder();
        mns createBuilder2 = lwv.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar = createBuilder2.b;
        lwv lwvVar = (lwv) mnzVar;
        lwvVar.b |= 2;
        lwvVar.d = i2;
        if (!mnzVar.isMutable()) {
            createBuilder2.o();
        }
        lwv lwvVar2 = (lwv) createBuilder2.b;
        lwvVar2.c = i - 2;
        lwvVar2.b |= 1;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwq lwqVar = (lwq) createBuilder.b;
        lwv lwvVar3 = (lwv) createBuilder2.m();
        lwvVar3.getClass();
        lwqVar.k = lwvVar3;
        lwqVar.c |= 32768;
        s(1053, createBuilder, this.a.b());
    }

    @Override // defpackage.iet
    public final void n(lwo lwoVar, int i, long j, long j2, String str, int i2) {
        mns createBuilder = lwq.a.createBuilder();
        mns createBuilder2 = lwy.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar = createBuilder2.b;
        lwy lwyVar = (lwy) mnzVar;
        lwoVar.getClass();
        lwyVar.c = lwoVar;
        lwyVar.b |= 1;
        if (!mnzVar.isMutable()) {
            createBuilder2.o();
        }
        lwy lwyVar2 = (lwy) createBuilder2.b;
        lwyVar2.d = a.H(i);
        lwyVar2.b |= 2;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar2 = createBuilder2.b;
        lwy lwyVar3 = (lwy) mnzVar2;
        lwyVar3.b |= 4;
        lwyVar3.e = j;
        if (!mnzVar2.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar3 = createBuilder2.b;
        lwy lwyVar4 = (lwy) mnzVar3;
        lwyVar4.b |= 8;
        lwyVar4.f = j2;
        if (!mnzVar3.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar4 = createBuilder2.b;
        lwy lwyVar5 = (lwy) mnzVar4;
        str.getClass();
        lwyVar5.b |= 16;
        lwyVar5.g = str;
        if (!mnzVar4.isMutable()) {
            createBuilder2.o();
        }
        lwy lwyVar6 = (lwy) createBuilder2.b;
        lwyVar6.b |= 32;
        lwyVar6.h = i2;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwq lwqVar = (lwq) createBuilder.b;
        lwy lwyVar7 = (lwy) createBuilder2.m();
        lwyVar7.getClass();
        lwqVar.n = lwyVar7;
        lwqVar.c |= 4194304;
        s(1068, createBuilder, this.a.b());
    }

    @Override // defpackage.iet
    public final void o(lwo lwoVar, int i) {
        mns createBuilder = lwq.a.createBuilder();
        mns createBuilder2 = lxf.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        lxf lxfVar = (lxf) createBuilder2.b;
        lxfVar.c = a.H(i);
        lxfVar.b |= 1;
        lxf lxfVar2 = (lxf) createBuilder2.m();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        lwq lwqVar = (lwq) mnzVar;
        lxfVar2.getClass();
        lwqVar.w = lxfVar2;
        lwqVar.d |= 16384;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        lwq lwqVar2 = (lwq) createBuilder.b;
        lwoVar.getClass();
        lwqVar2.e = lwoVar;
        lwqVar2.b |= 256;
        s(1119, createBuilder, this.a.b());
    }

    @Override // defpackage.iet
    public final void p(int i) {
        u(i, lwq.a.createBuilder(), 10000L);
    }

    @Override // defpackage.iet
    public final void q(int i, lwo lwoVar, int i2) {
        mns createBuilder = lwq.a.createBuilder();
        mns createBuilder2 = lwu.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        lwu lwuVar = (lwu) createBuilder2.b;
        lwuVar.c = lre.p(i);
        lwuVar.b |= 1;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar = createBuilder2.b;
        lwu lwuVar2 = (lwu) mnzVar;
        lwoVar.getClass();
        lwuVar2.d = lwoVar;
        lwuVar2.b |= 2;
        if (!mnzVar.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar2 = createBuilder2.b;
        lwu lwuVar3 = (lwu) mnzVar2;
        if (i2 != 1) {
            lwuVar3.e = i2 - 2;
            lwuVar3.b |= 4;
            if (!mnzVar2.isMutable()) {
                createBuilder2.o();
            }
            lwu lwuVar4 = (lwu) createBuilder2.b;
            lwuVar4.b |= 8;
            lwuVar4.f = 0;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            lwq lwqVar = (lwq) createBuilder.b;
            lwu lwuVar5 = (lwu) createBuilder2.m();
            lwuVar5.getClass();
            lwqVar.o = lwuVar5;
            lwqVar.c |= Integer.MIN_VALUE;
            s(1070, createBuilder, this.a.b());
            return;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public final void r(int i, mns mnsVar, long j, lxh lxhVar) {
        boolean z;
        int i2;
        mns createBuilder = lwn.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        String str = this.d;
        mnz mnzVar = createBuilder.b;
        lwn lwnVar = (lwn) mnzVar;
        str.getClass();
        int i3 = 2;
        lwnVar.b |= 2;
        lwnVar.d = str;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        lwn lwnVar2 = (lwn) createBuilder.b;
        lwnVar2.b |= 1;
        lwnVar2.c = 616991814;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        lwq lwqVar = (lwq) mnsVar.b;
        lwq lwqVar2 = lwq.a;
        lwqVar.b |= 524288;
        lwqVar.f = j;
        mns createBuilder2 = lwp.a.createBuilder();
        if (this.c.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) != null) {
            z = true;
        } else {
            z = false;
        }
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        lwp lwpVar = (lwp) createBuilder2.b;
        lwpVar.b |= 1;
        lwpVar.c = z;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        lwq lwqVar3 = (lwq) mnsVar.b;
        lwp lwpVar2 = (lwp) createBuilder2.m();
        lwpVar2.getClass();
        lwqVar3.i = lwpVar2;
        lwqVar3.c |= 128;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        lwq lwqVar4 = (lwq) mnsVar.b;
        lwn lwnVar3 = (lwn) createBuilder.m();
        lwnVar3.getClass();
        lwqVar4.m = lwnVar3;
        lwqVar4.c |= 524288;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        lwq lwqVar5 = (lwq) mnsVar.b;
        lxhVar.getClass();
        lwqVar5.g = lxhVar;
        lwqVar5.b |= 1048576;
        mnz m = mnsVar.m();
        switch (i - 2) {
            case 1005:
                i2 = 1007;
                break;
            case 1006:
                i2 = 1008;
                break;
            case 1007:
                i2 = 1009;
                break;
            case 1008:
                i2 = 1010;
                break;
            case 1009:
                i2 = 1011;
                break;
            case 1010:
                i2 = 1012;
                break;
            case 1011:
                i2 = 1013;
                break;
            case 1012:
                i2 = 1014;
                break;
            case 1013:
                i2 = 1015;
                break;
            case 1014:
                i2 = 1016;
                break;
            case 1015:
                i2 = 1017;
                break;
            case 1016:
                i2 = 1018;
                break;
            case 1017:
                i2 = 1019;
                break;
            case 1018:
                i2 = 1020;
                break;
            case 1019:
                i2 = 1021;
                break;
            case 1020:
                i2 = 1022;
                break;
            case 1021:
                i2 = 1023;
                break;
            case 1022:
                i2 = 1024;
                break;
            case 1023:
                i2 = 1025;
                break;
            case 1024:
                i2 = 1026;
                break;
            case 1025:
                i2 = 1027;
                break;
            case 1026:
                i2 = 1028;
                break;
            case 1027:
                i2 = 1029;
                break;
            case 1028:
                i2 = 1030;
                break;
            case 1029:
                i2 = 1031;
                break;
            case 1030:
                i2 = 1032;
                break;
            case 1031:
                i2 = 1033;
                break;
            case 1032:
                i2 = 1034;
                break;
            case 1033:
                i2 = 1035;
                break;
            case 1034:
                i2 = 1036;
                break;
            case 1035:
                i2 = 1037;
                break;
            case 1036:
                i2 = 1038;
                break;
            case 1037:
                i2 = 1039;
                break;
            case 1038:
                i2 = 1040;
                break;
            case 1039:
                i2 = 1041;
                break;
            case 1040:
                i2 = 1042;
                break;
            case 1041:
                i2 = 1043;
                break;
            case 1042:
                i2 = 1044;
                break;
            case 1043:
                i2 = 1045;
                break;
            case 1044:
                i2 = 1046;
                break;
            case 1045:
                i2 = 1047;
                break;
            case 1046:
                i2 = 1048;
                break;
            case 1047:
                i2 = 1049;
                break;
            case 1048:
                i2 = 1050;
                break;
            case 1049:
                i2 = 1051;
                break;
            case 1050:
                i2 = 1052;
                break;
            case 1051:
                i2 = 1053;
                break;
            case 1052:
                i2 = 1054;
                break;
            case 1053:
                i2 = 1055;
                break;
            case 1054:
                i2 = 1056;
                break;
            case 1055:
                i2 = 1057;
                break;
            case 1056:
                i2 = 1058;
                break;
            case 1057:
                i2 = 1059;
                break;
            case 1058:
                i2 = 1060;
                break;
            case 1059:
                i2 = 1061;
                break;
            case 1060:
                i2 = 1062;
                break;
            case 1061:
                i2 = 1063;
                break;
            case 1062:
                i2 = 1064;
                break;
            case 1063:
                i2 = 1065;
                break;
            case 1064:
                i2 = 1066;
                break;
            case 1065:
                i2 = 1067;
                break;
            case 1066:
                i2 = 1068;
                break;
            case 1067:
                i2 = 1069;
                break;
            case 1068:
                i2 = 1070;
                break;
            case 1069:
                i2 = 1071;
                break;
            case 1070:
                i2 = 1072;
                break;
            case 1071:
                i2 = 1073;
                break;
            case 1072:
                i2 = 1074;
                break;
            case 1073:
                i2 = 1075;
                break;
            case 1074:
                i2 = 1076;
                break;
            case 1075:
                i2 = 1077;
                break;
            case 1076:
                i2 = 1078;
                break;
            case 1077:
                i2 = 1079;
                break;
            case 1078:
                i2 = 1080;
                break;
            case 1079:
                i2 = 1081;
                break;
            case 1080:
                i2 = 1082;
                break;
            case 1081:
                i2 = 1083;
                break;
            case 1082:
                i2 = 1084;
                break;
            case 1083:
                i2 = 1085;
                break;
            case 1084:
                i2 = 1086;
                break;
            case 1085:
                i2 = 1087;
                break;
            case 1086:
                i2 = 1088;
                break;
            case 1087:
                i2 = 1089;
                break;
            case 1088:
                i2 = 1090;
                break;
            case 1089:
                i2 = 1091;
                break;
            case 1090:
                i2 = 1092;
                break;
            case 1091:
                i2 = 1093;
                break;
            case 1092:
                i2 = 1094;
                break;
            case 1093:
                i2 = 1095;
                break;
            case 1094:
                i2 = 1096;
                break;
            case 1095:
                i2 = 1097;
                break;
            case 1096:
                i2 = 1098;
                break;
            case 1097:
                i2 = 1099;
                break;
            case 1098:
                i2 = 1100;
                break;
            case 1099:
                i2 = 1101;
                break;
            case 1100:
                i2 = 1102;
                break;
            case 1101:
                i2 = 1103;
                break;
            case 1102:
                i2 = 1104;
                break;
            case 1103:
                i2 = 1105;
                break;
            case 1104:
                i2 = 1106;
                break;
            case 1105:
                i2 = 1107;
                break;
            case 1106:
                i2 = 1108;
                break;
            case 1107:
                i2 = 1109;
                break;
            case 1108:
                i2 = 1110;
                break;
            case 1109:
                i2 = 1111;
                break;
            case 1110:
                i2 = 1112;
                break;
            case 1111:
                i2 = 1113;
                break;
            case 1112:
                i2 = 1114;
                break;
            case 1113:
                i2 = 1115;
                break;
            case 1114:
                i2 = 1116;
                break;
            case 1115:
                i2 = 1117;
                break;
            case 1116:
                i2 = 1118;
                break;
            case 1117:
                i2 = 1119;
                break;
            default:
                i2 = 1120;
                break;
        }
        int i4 = i2 - 2;
        if (i4 != 1007) {
            if (i4 != 1032) {
                if (i4 != 1044) {
                    if (i4 != 1068) {
                        if (i4 != 1070) {
                            if (i4 != 1080) {
                                if (i4 != 1108) {
                                    if (i4 != 1055) {
                                        if (i4 != 1056) {
                                            if (i4 != 1115) {
                                                if (i4 != 1116) {
                                                    int i5 = iey.a;
                                                    return;
                                                }
                                                lxb lxbVar = ((lwq) m).v;
                                                if (lxbVar == null) {
                                                    lxbVar = lxb.a;
                                                }
                                                int q = lre.q(lxbVar.b);
                                                if (q != 0) {
                                                    i3 = q;
                                                }
                                                int p = lre.p(i3);
                                                String str2 = lxbVar.c;
                                                StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
                                                newBuilder.setAtomId(210806);
                                                newBuilder.writeInt(p);
                                                newBuilder.writeString(str2);
                                                newBuilder.usePooledBuffer();
                                                StatsLog.write(newBuilder.build());
                                                return;
                                            }
                                            lwq lwqVar6 = (lwq) m;
                                            lxd lxdVar = lwqVar6.u;
                                            if (lxdVar == null) {
                                                lxdVar = lxd.a;
                                            }
                                            int i6 = lxdVar.c;
                                            int i7 = (int) lwqVar6.f;
                                            lwo lwoVar = lwqVar6.e;
                                            if (lwoVar == null) {
                                                lwoVar = lwo.a;
                                            }
                                            gsc.q(210805, i6, gsc.n(i7, lwoVar).toByteArray());
                                            return;
                                        }
                                        lwq lwqVar7 = (lwq) m;
                                        lxa lxaVar = lwqVar7.l;
                                        if (lxaVar == null) {
                                            lxaVar = lxa.a;
                                        }
                                        mns createBuilder3 = bik.a.createBuilder();
                                        for (lwz lwzVar : lxaVar.c) {
                                            mns createBuilder4 = bij.a.createBuilder();
                                            int i8 = (int) lwqVar7.f;
                                            lwo lwoVar2 = lwzVar.c;
                                            if (lwoVar2 == null) {
                                                lwoVar2 = lwo.a;
                                            }
                                            bgy n = gsc.n(i8, lwoVar2);
                                            if (!createBuilder4.b.isMutable()) {
                                                createBuilder4.o();
                                            }
                                            mnz mnzVar2 = createBuilder4.b;
                                            bij bijVar = (bij) mnzVar2;
                                            n.getClass();
                                            bijVar.c = n;
                                            bijVar.b |= 1;
                                            long j2 = lwzVar.d;
                                            if (!mnzVar2.isMutable()) {
                                                createBuilder4.o();
                                            }
                                            mnz mnzVar3 = createBuilder4.b;
                                            bij bijVar2 = (bij) mnzVar3;
                                            bijVar2.b |= 2;
                                            bijVar2.d = j2;
                                            long j3 = lwzVar.e;
                                            if (!mnzVar3.isMutable()) {
                                                createBuilder4.o();
                                            }
                                            bij bijVar3 = (bij) createBuilder4.b;
                                            bijVar3.b |= 4;
                                            bijVar3.e = j3;
                                            bij bijVar4 = (bij) createBuilder4.m();
                                            if (!createBuilder3.b.isMutable()) {
                                                createBuilder3.o();
                                            }
                                            bik bikVar = (bik) createBuilder3.b;
                                            bijVar4.getClass();
                                            moo mooVar = bikVar.b;
                                            if (!mooVar.c()) {
                                                bikVar.b = mnz.mutableCopy(mooVar);
                                            }
                                            bikVar.b.add(bijVar4);
                                        }
                                        gsc.p(210801, ((bik) createBuilder3.m()).toByteArray());
                                        return;
                                    }
                                    lwq lwqVar8 = (lwq) m;
                                    lxe lxeVar = lwqVar8.j;
                                    if (lxeVar == null) {
                                        lxeVar = lxe.a;
                                    }
                                    mns createBuilder5 = bha.a.createBuilder();
                                    for (int i9 = 0; i9 < lxeVar.c.size(); i9++) {
                                        mns createBuilder6 = bgz.a.createBuilder();
                                        long a = lxeVar.d.a(i9);
                                        if (!createBuilder6.b.isMutable()) {
                                            createBuilder6.o();
                                        }
                                        bgz bgzVar = (bgz) createBuilder6.b;
                                        bgzVar.b |= 1;
                                        bgzVar.c = a;
                                        long a2 = lxeVar.e.a(i9);
                                        if (!createBuilder6.b.isMutable()) {
                                            createBuilder6.o();
                                        }
                                        bgz bgzVar2 = (bgz) createBuilder6.b;
                                        bgzVar2.b |= 2;
                                        bgzVar2.d = a2;
                                        long a3 = lxeVar.f.a(i9);
                                        if (!createBuilder6.b.isMutable()) {
                                            createBuilder6.o();
                                        }
                                        bgz bgzVar3 = (bgz) createBuilder6.b;
                                        bgzVar3.b |= 4;
                                        bgzVar3.e = a3;
                                        bgy n2 = gsc.n((int) lwqVar8.f, (lwo) lxeVar.c.get(i9));
                                        if (!createBuilder6.b.isMutable()) {
                                            createBuilder6.o();
                                        }
                                        bgz bgzVar4 = (bgz) createBuilder6.b;
                                        n2.getClass();
                                        bgzVar4.f = n2;
                                        bgzVar4.b |= 8;
                                        bgz bgzVar5 = (bgz) createBuilder6.m();
                                        if (!createBuilder5.b.isMutable()) {
                                            createBuilder5.o();
                                        }
                                        bha bhaVar = (bha) createBuilder5.b;
                                        bgzVar5.getClass();
                                        moo mooVar2 = bhaVar.b;
                                        if (!mooVar2.c()) {
                                            bhaVar.b = mnz.mutableCopy(mooVar2);
                                        }
                                        bhaVar.b.add(bgzVar5);
                                    }
                                    byte[] byteArray = ((bha) createBuilder5.m()).toByteArray();
                                    long j4 = lxeVar.h;
                                    long j5 = lxeVar.i;
                                    StatsEvent.Builder newBuilder2 = StatsEvent.newBuilder();
                                    newBuilder2.setAtomId(503);
                                    newBuilder2.writeByteArray(byteArray);
                                    newBuilder2.writeLong(j4);
                                    newBuilder2.writeLong(j5);
                                    newBuilder2.usePooledBuffer();
                                    StatsLog.write(newBuilder2.build());
                                    return;
                                }
                                lwq lwqVar9 = (lwq) m;
                                lwx lwxVar = lwqVar9.s;
                                if (lwxVar == null) {
                                    lwxVar = lwx.a;
                                }
                                mns createBuilder7 = bil.a.createBuilder();
                                for (lwo lwoVar3 : lwxVar.e) {
                                    bgy n3 = gsc.n((int) lwqVar9.f, lwoVar3);
                                    if (!createBuilder7.b.isMutable()) {
                                        createBuilder7.o();
                                    }
                                    bil bilVar = (bil) createBuilder7.b;
                                    n3.getClass();
                                    moo mooVar3 = bilVar.b;
                                    if (!mooVar3.c()) {
                                        bilVar.b = mnz.mutableCopy(mooVar3);
                                    }
                                    bilVar.b.add(n3);
                                }
                                int o = lre.o(lwxVar.c);
                                if (o == 0) {
                                    o = 2;
                                }
                                int n4 = lre.n(o);
                                int am = mgb.am(lwxVar.d);
                                if (am != 0) {
                                    i3 = am;
                                }
                                int al = mgb.al(i3);
                                byte[] byteArray2 = ((bil) createBuilder7.m()).toByteArray();
                                long j6 = lwxVar.f;
                                StatsEvent.Builder newBuilder3 = StatsEvent.newBuilder();
                                newBuilder3.setAtomId(210800);
                                newBuilder3.writeInt(n4);
                                newBuilder3.writeInt(al);
                                newBuilder3.writeByteArray(byteArray2);
                                newBuilder3.writeLong(j6);
                                newBuilder3.usePooledBuffer();
                                StatsLog.write(newBuilder3.build());
                                return;
                            }
                            lwq lwqVar10 = (lwq) m;
                            lwt lwtVar = lwqVar10.r;
                            if (lwtVar == null) {
                                lwtVar = lwt.a;
                            }
                            int i10 = lwtVar.c;
                            long j7 = lwtVar.d;
                            long j8 = lwtVar.e;
                            int i11 = (int) lwqVar10.f;
                            lwo lwoVar4 = lwqVar10.e;
                            if (lwoVar4 == null) {
                                lwoVar4 = lwo.a;
                            }
                            byte[] byteArray3 = gsc.n(i11, lwoVar4).toByteArray();
                            StatsEvent.Builder newBuilder4 = StatsEvent.newBuilder();
                            newBuilder4.setAtomId(210803);
                            newBuilder4.writeInt(i10);
                            newBuilder4.writeLong(j7);
                            newBuilder4.writeLong(j8);
                            newBuilder4.writeByteArray(byteArray3);
                            newBuilder4.usePooledBuffer();
                            StatsLog.write(newBuilder4.build());
                            return;
                        }
                        gsc.o(m, 2);
                        return;
                    }
                    lwq lwqVar11 = (lwq) m;
                    lwu lwuVar = lwqVar11.o;
                    if (lwuVar == null) {
                        lwuVar = lwu.a;
                    }
                    int i12 = (int) lwqVar11.f;
                    lwo lwoVar5 = lwuVar.d;
                    if (lwoVar5 == null) {
                        lwoVar5 = lwo.a;
                    }
                    bgy n5 = gsc.n(i12, lwoVar5);
                    int q2 = lre.q(lwuVar.c);
                    if (q2 != 0) {
                        i3 = q2;
                    }
                    gsc.q(502, lre.p(i3), n5.toByteArray());
                    return;
                }
                lwq lwqVar12 = (lwq) m;
                lwo lwoVar6 = lwqVar12.e;
                if (lwoVar6 == null) {
                    lwoVar6 = lwo.a;
                }
                lww lwwVar = lwqVar12.h;
                if (lwwVar == null) {
                    lwwVar = lww.a;
                }
                bgy n6 = gsc.n((int) lwqVar12.f, lwoVar6);
                int C = dor.C(lwwVar.c);
                if (C != 0) {
                    i3 = C;
                }
                int H = a.H(i3);
                long j9 = lwwVar.d;
                long j10 = lwwVar.e;
                byte[] byteArray4 = n6.toByteArray();
                int i13 = lwwVar.f;
                StatsEvent.Builder newBuilder5 = StatsEvent.newBuilder();
                newBuilder5.setAtomId(490);
                newBuilder5.writeInt(H);
                newBuilder5.writeLong(j9);
                newBuilder5.writeLong(j10);
                newBuilder5.writeByteArray(byteArray4);
                newBuilder5.writeInt(i13);
                newBuilder5.usePooledBuffer();
                StatsLog.write(newBuilder5.build());
                return;
            }
            lwq lwqVar13 = (lwq) m;
            int i14 = (int) lwqVar13.f;
            lwo lwoVar7 = lwqVar13.e;
            if (lwoVar7 == null) {
                lwoVar7 = lwo.a;
            }
            gsc.p(210804, gsc.n(i14, lwoVar7).toByteArray());
            return;
        }
        gsc.o(m, 3);
    }

    public final void s(int i, mns mnsVar, long j) {
        knj.E(this.f.q(j, this.b), new ifg(this, i, mnsVar, j), lzj.a);
    }
}
