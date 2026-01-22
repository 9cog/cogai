package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: hxj  reason: default package */
/* loaded from: classes.dex */
public final class hxj implements hwb {
    public final Context a;
    public final iet b;
    public final kzi c;
    public final iba d;
    public final Executor e;
    public final kzi f;
    public final kzi g;
    public final izc i;
    public final izc j;
    public final nzn k;
    private final List l;
    private final nzn n;
    private final ggp m = new ggp((byte[]) null, (byte[]) null);
    public final lzc h = new hwt(2);

    public hxj(Context context, iet ietVar, iba ibaVar, Executor executor, List list, kzi kziVar, nzn nznVar, kzi kziVar2, kzi kziVar3, nzn nznVar2) {
        this.a = context;
        this.b = ietVar;
        this.l = list;
        this.c = kziVar;
        this.e = executor;
        this.d = ibaVar;
        this.k = nznVar;
        this.f = kziVar2;
        this.g = kziVar3;
        this.n = nznVar2;
        this.j = izc.j(executor);
        this.i = new izc(executor, new hxg(kziVar3, context));
    }

    public static hue k(String str, long j, long j2, String str2, mmm mmmVar, boolean z) {
        mnu mnuVar = (mnu) hue.a.createBuilder();
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        hue hueVar = (hue) mnuVar.b;
        str.getClass();
        hueVar.b |= 1;
        hueVar.c = str;
        int i = (int) j;
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        hue hueVar2 = (hue) mnuVar.b;
        hueVar2.b |= 4;
        hueVar2.e = i;
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        hue hueVar3 = (hue) mnuVar.b;
        hueVar3.b |= 32;
        hueVar3.h = z;
        if (j2 > 0) {
            if (!mnuVar.b.isMutable()) {
                mnuVar.o();
            }
            hue hueVar4 = (hue) mnuVar.b;
            hueVar4.b |= 8;
            hueVar4.f = (int) j2;
        }
        if (j > 2147483647L || j2 > 2147483647L) {
            mnx mnxVar = huh.b;
            mns createBuilder = huh.a.createBuilder();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            huh huhVar = (huh) mnzVar;
            huhVar.c |= 1;
            huhVar.d = j;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            huh huhVar2 = (huh) createBuilder.b;
            huhVar2.c |= 2;
            huhVar2.e = j2;
            mnuVar.as(mnxVar, (huh) createBuilder.m());
        }
        if (str2 != null) {
            if (!mnuVar.b.isMutable()) {
                mnuVar.o();
            }
            hue hueVar5 = (hue) mnuVar.b;
            hueVar5.b |= 2;
            hueVar5.d = str2;
        }
        if (mmmVar != null) {
            if (!mnuVar.b.isMutable()) {
                mnuVar.o();
            }
            hue hueVar6 = (hue) mnuVar.b;
            hueVar6.g = mmmVar;
            hueVar6.b |= 16;
        }
        return (hue) mnuVar.m();
    }

    public static lwo l(hug hugVar) {
        mns createBuilder = lwo.a.createBuilder();
        String str = hugVar.c;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        lwo lwoVar = (lwo) mnzVar;
        str.getClass();
        lwoVar.b |= 1;
        lwoVar.c = str;
        String str2 = hugVar.d;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        lwo lwoVar2 = (lwo) mnzVar2;
        str2.getClass();
        lwoVar2.b |= 4;
        lwoVar2.e = str2;
        int i = hugVar.f;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        lwo lwoVar3 = (lwo) createBuilder.b;
        lwoVar3.b |= 2;
        lwoVar3.d = i;
        int size = hugVar.h.size();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        lwo lwoVar4 = (lwo) mnzVar3;
        lwoVar4.b |= 8;
        lwoVar4.f = size;
        String str3 = hugVar.j;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        lwo lwoVar5 = (lwo) mnzVar4;
        str3.getClass();
        lwoVar5.b |= 128;
        lwoVar5.j = str3;
        long j = hugVar.i;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        lwo lwoVar6 = (lwo) createBuilder.b;
        lwoVar6.b |= 64;
        lwoVar6.i = j;
        return (lwo) createBuilder.m();
    }

    public static kzi p(hvj hvjVar) {
        if (hvjVar != null) {
            return kzi.h(hvjVar.t);
        }
        return kyi.a;
    }

    public static List q(nzn nznVar, Uri uri, String str) {
        ArrayList arrayList = new ArrayList();
        for (Uri uri2 : nznVar.i(uri)) {
            if (nznVar.p(uri2)) {
                arrayList.addAll(q(nznVar, uri2, str));
            } else {
                String path = uri2.getPath();
                if (path != null) {
                    long h = nznVar.h(uri2);
                    mnu mnuVar = (mnu) hue.a.createBuilder();
                    String replaceFirst = path.replaceFirst(str, "");
                    if (!mnuVar.b.isMutable()) {
                        mnuVar.o();
                    }
                    hue hueVar = (hue) mnuVar.b;
                    replaceFirst.getClass();
                    hueVar.b |= 1;
                    hueVar.c = replaceFirst;
                    int i = (int) h;
                    if (!mnuVar.b.isMutable()) {
                        mnuVar.o();
                    }
                    hue hueVar2 = (hue) mnuVar.b;
                    hueVar2.b |= 4;
                    hueVar2.e = i;
                    String uri3 = uri2.toString();
                    if (!mnuVar.b.isMutable()) {
                        mnuVar.o();
                    }
                    hue hueVar3 = (hue) mnuVar.b;
                    uri3.getClass();
                    hueVar3.b |= 2;
                    hueVar3.d = uri3;
                    if (h > 2147483647L) {
                        mnx mnxVar = huh.b;
                        mns createBuilder = huh.a.createBuilder();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        huh huhVar = (huh) createBuilder.b;
                        huhVar.c |= 1;
                        huhVar.d = h;
                        mnuVar.as(mnxVar, (huh) createBuilder.m());
                    }
                    arrayList.add((hue) mnuVar.m());
                }
            }
        }
        return arrayList;
    }

    public static man r(final hvj hvjVar, kzi kziVar, String str, int i, final boolean z, final boolean z2, final iba ibaVar, Executor executor, final nzn nznVar) {
        ihe f;
        if (hvjVar == null) {
            return mgb.I(null);
        }
        final mns createBuilder = hug.a.createBuilder();
        String str2 = hvjVar.d;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        hug hugVar = (hug) mnzVar;
        str2.getClass();
        hugVar.b |= 1;
        hugVar.c = str2;
        String str3 = hvjVar.e;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        hug hugVar2 = (hug) mnzVar2;
        str3.getClass();
        hugVar2.b |= 2;
        hugVar2.d = str3;
        int i2 = hvjVar.f;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        hug hugVar3 = (hug) createBuilder.b;
        hugVar3.b |= 8;
        hugVar3.f = i2;
        mmm mmmVar = hvjVar.g;
        if (mmmVar == null) {
            mmmVar = mmm.a;
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        hug hugVar4 = (hug) mnzVar3;
        mmmVar.getClass();
        hugVar4.l = mmmVar;
        hugVar4.b |= 128;
        long j = hvjVar.s;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        hug hugVar5 = (hug) mnzVar4;
        hugVar5.b |= 32;
        hugVar5.i = j;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        hug hugVar6 = (hug) mnzVar5;
        hugVar6.g = i - 1;
        hugVar6.b |= 16;
        moo mooVar = hvjVar.u;
        if (!mnzVar5.isMutable()) {
            createBuilder.o();
        }
        hug hugVar7 = (hug) createBuilder.b;
        moo mooVar2 = hugVar7.k;
        if (!mooVar2.c()) {
            hugVar7.k = mnz.mutableCopy(mooVar2);
        }
        mmh.addAll(mooVar, hugVar7.k);
        if (kziVar.e()) {
            Object b = kziVar.b();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            hug hugVar8 = (hug) createBuilder.b;
            hugVar8.b |= 64;
            hugVar8.j = (String) b;
        }
        if (str != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            hug hugVar9 = (hug) createBuilder.b;
            hugVar9.b |= 4;
            hugVar9.e = str;
        }
        if ((hvjVar.b & 32) != 0) {
            mmm mmmVar2 = hvjVar.h;
            if (mmmVar2 == null) {
                mmmVar2 = mmm.a;
            }
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            hug hugVar10 = (hug) createBuilder.b;
            mmmVar2.getClass();
            hugVar10.m = mmmVar2;
            hugVar10.b |= 256;
        }
        final moo mooVar3 = hvjVar.o;
        man manVar = mai.a;
        if (i != 2) {
            hzv hzvVar = ibaVar.d;
            ihe e = ihe.d(mgb.I(hvjVar.o)).e(new hzh(hvjVar, 3), hzvVar.e);
            f = ihe.d(e.f(new hyt(hzvVar, 10), hzvVar.e).f(new hyt(e, 11), hzvVar.e)).f(new hwj(mooVar3, createBuilder, 8), executor);
        } else {
            if (hvjVar.n) {
                hgz.aa(true);
                String uri = hjl.j(ibaVar.b, ibaVar.i, hvjVar).toString();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                hug hugVar11 = (hug) createBuilder.b;
                uri.getClass();
                hugVar11.b |= 1024;
                hugVar11.n = uri;
            }
            int i3 = iey.a;
            final boolean p = hjl.p(hvjVar);
            lgu lguVar = new lgu();
            if (p) {
                lguVar.f(ibaVar.d.b(hvjVar));
            }
            final lgy d = lguVar.d();
            f = ihe.d(ihe.d(ibaVar.e()).f(new lzc() { // from class: iaz
                @Override // defpackage.lzc
                public final man a(Object obj) {
                    Void r1 = (Void) obj;
                    if (p && !z2) {
                        return mgb.I(lmh.a);
                    }
                    return iba.this.d.k(hvjVar);
                }
            }, ibaVar.j).e(new kza() { // from class: iao
                @Override // defpackage.kza
                public final Object a(Object obj) {
                    lgy lgyVar = (lgy) obj;
                    if (p) {
                        lgy lgyVar2 = d;
                        if (!z2) {
                            return lgyVar2;
                        }
                        return iba.this.d.c(lgyVar2, lgyVar);
                    }
                    return lgyVar;
                }
            }, ibaVar.j).e(new iap(ibaVar, 0), ibaVar.j)).f(new lzc() { // from class: hwy
                @Override // defpackage.lzc
                public final man a(Object obj) {
                    mmm mmmVar3;
                    nzn nznVar2 = nznVar;
                    lgy lgyVar = (lgy) obj;
                    for (hvh hvhVar : mooVar3) {
                        if (!lgyVar.containsKey(hvhVar)) {
                            kob a = huu.a();
                            a.d = hut.DOWNLOADED_FILE_NOT_FOUND_ERROR;
                            a.c = "getDataFileUris() resolved to null";
                            return mgb.H(a.a());
                        }
                        Uri uri2 = (Uri) lgyVar.get(hvhVar);
                        try {
                            boolean m = hjl.m(hvhVar);
                            mns mnsVar = createBuilder;
                            if (m && !z && nznVar2.p(uri2)) {
                                String path = uri2.getPath();
                                if (path != null) {
                                    List q = hxj.q(nznVar2, uri2, path);
                                    if (!mnsVar.b.isMutable()) {
                                        mnsVar.o();
                                    }
                                    hug hugVar12 = (hug) mnsVar.b;
                                    hug hugVar13 = hug.a;
                                    hugVar12.a();
                                    mmh.addAll(q, hugVar12.h);
                                }
                            } else {
                                String str4 = hvhVar.c;
                                long j2 = hvhVar.e;
                                long j3 = hvhVar.j;
                                String uri3 = uri2.toString();
                                if ((hvhVar.b & 8192) != 0) {
                                    mmmVar3 = hvhVar.q;
                                    if (mmmVar3 == null) {
                                        mmmVar3 = mmm.a;
                                    }
                                } else {
                                    mmmVar3 = null;
                                }
                                mnsVar.R(hxj.k(str4, j2, j3, uri3, mmmVar3, true));
                            }
                        } catch (IOException e2) {
                            iey.k(e2, "Failed to list files under directory:".concat(String.valueOf(String.valueOf(uri2))));
                        }
                    }
                    return mai.a;
                }
            }, executor);
        }
        return ihe.d(f).e(new hwq(createBuilder, 4), executor).a(huu.class, new hwp(3), executor);
    }

    private final man s(final boolean z) {
        return ihe.d(o()).f(new lzc(this) { // from class: hwe
            public final /* synthetic */ hxj a;

            {
                this.a = this;
            }

            @Override // defpackage.lzc
            public final man a(Object obj) {
                if (r3 != 0) {
                    Void r2 = (Void) obj;
                    hxj hxjVar = this.a;
                    return hxjVar.d.b(z, hxjVar.h);
                }
                Void r22 = (Void) obj;
                hxj hxjVar2 = this.a;
                return hxjVar2.d.b(z, hxjVar2.h);
            }
        }, this.e).f(new hwg(this, 1), this.e).f(new lzc(this) { // from class: hwe
            public final /* synthetic */ hxj a;

            {
                this.a = this;
            }

            @Override // defpackage.lzc
            public final man a(Object obj) {
                if (r3 != 0) {
                    Void r2 = (Void) obj;
                    hxj hxjVar = this.a;
                    return hxjVar.d.b(z, hxjVar.h);
                }
                Void r22 = (Void) obj;
                hxj hxjVar2 = this.a;
                return hxjVar2.d.b(z, hxjVar2.h);
            }
        }, this.e);
    }

    private final void t(int i, man manVar, long j, lwo lwoVar, hxi hxiVar, hxh hxhVar) {
        manVar.c(kwy.d(new hwn(this, j, lwoVar, manVar, hxhVar, hxiVar, i, 1)), lzj.a);
    }

    @Override // defpackage.hwb
    public final man a(hui huiVar) {
        long a = hqu.a();
        man p = this.m.p(new hwh(this, huiVar, 4), this.e);
        mns createBuilder = lwo.a.createBuilder();
        String str = huiVar.a.c;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        lwo lwoVar = (lwo) mnzVar;
        str.getClass();
        lwoVar.b |= 1;
        lwoVar.c = str;
        long j = huiVar.a.i;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        lwo lwoVar2 = (lwo) mnzVar2;
        lwoVar2.b |= 64;
        lwoVar2.i = j;
        String str2 = huiVar.a.j;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        lwo lwoVar3 = (lwo) mnzVar3;
        str2.getClass();
        lwoVar3.b |= 128;
        lwoVar3.j = str2;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        lwo lwoVar4 = (lwo) mnzVar4;
        lwoVar4.b |= 32;
        lwoVar4.h = false;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        lwo lwoVar5 = (lwo) mnzVar5;
        lwoVar5.b |= 256;
        lwoVar5.k = false;
        int i = huiVar.a.e;
        if (!mnzVar5.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar6 = createBuilder.b;
        lwo lwoVar6 = (lwo) mnzVar6;
        lwoVar6.b |= 2;
        lwoVar6.d = i;
        String str3 = huiVar.a.d;
        if (!mnzVar6.isMutable()) {
            createBuilder.o();
        }
        lwo lwoVar7 = (lwo) createBuilder.b;
        str3.getClass();
        lwoVar7.b = 4 | lwoVar7.b;
        lwoVar7.e = str3;
        int size = huiVar.a.h.size();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwo lwoVar8 = (lwo) createBuilder.b;
        lwoVar8.b |= 8;
        lwoVar8.f = size;
        final lwo lwoVar9 = (lwo) createBuilder.m();
        t(3, p, a, lwoVar9, new hxi() { // from class: hww
            @Override // defpackage.hxi
            public final lwo a(Object obj) {
                Boolean bool = (Boolean) obj;
                return lwo.this;
            }
        }, new hwx(0));
        return p;
    }

    @Override // defpackage.hwb
    public final man b() {
        return this.m.o(new hwu(this, 0), this.e);
    }

    @Override // defpackage.hwb
    public final man c(huw huwVar) {
        return knj.B(new hwh(this, huwVar, 1), this.e);
    }

    @Override // defpackage.hwb
    public final man d(huw huwVar) {
        this.a.getPackageName();
        int i = iey.a;
        return knj.B(new hwh(this, huwVar, 5), this.e);
    }

    @Override // defpackage.hwb
    public final man e(hvb hvbVar) {
        long a = hqu.a();
        man p = this.m.p(new hwh(this, hvbVar, 2), this.e);
        mns createBuilder = lwo.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        String str = hvbVar.a;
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
        lwoVar2.b |= 32;
        lwoVar2.h = false;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        lwo lwoVar3 = (lwo) mnzVar3;
        lwoVar3.b = 2 | lwoVar3.b;
        lwoVar3.d = -1;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        lwo lwoVar4 = (lwo) createBuilder.b;
        lwoVar4.b |= 64;
        lwoVar4.i = -1L;
        t(4, p, a, (lwo) createBuilder.m(), new hxi() { // from class: hwi
            @Override // defpackage.hxi
            public final lwo a(Object obj) {
                return hxj.l((hug) obj);
            }
        }, new hwx(1));
        return p;
    }

    @Override // defpackage.hwb
    public final man f(hvd hvdVar) {
        return this.m.p(new hwh(this, hvdVar, 0), this.e);
    }

    @Override // defpackage.hwb
    public final man g(hxl hxlVar) {
        return this.m.p(new hwh(this, hxlVar, 3), this.e);
    }

    @Override // defpackage.hwb
    public final man h() {
        return this.m.o(new hwu(this, 1), this.e);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // defpackage.hwb
    public final void i(final String str) {
        int i = iey.a;
        knj.D(this.i.h(str), new hwt(0), this.e);
        final nzn nznVar = this.n;
        knj.D(knj.D(((izc) nznVar.a).g(str), new lzc() { // from class: igs
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Object obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                nzn nznVar2 = nzn.this;
                String str2 = str;
                if (booleanValue) {
                    obj2 = nznVar2.a;
                } else {
                    obj2 = nznVar2.b;
                }
                return ((izc) obj2).h(str2);
            }
        }, nznVar.c), new lzc() { // from class: igr
            @Override // defpackage.lzc
            public final man a(Object obj) {
                kzi kziVar = (kzi) obj;
                if (kziVar.e()) {
                    int i2 = iey.a;
                    ((man) kziVar.b()).cancel(false);
                }
                return mai.a;
            }
        }, nznVar.c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.hwb
    public final man j(String str) {
        char c;
        man p;
        switch (str.hashCode()) {
            case -2105562759:
                if (str.equals("MDD.MAINTENANCE.PERIODIC.GCM.TASK")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1202768674:
                if (str.equals("MDD.CELLULAR.CHARGING.PERIODIC.TASK")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -69128772:
                if (str.equals("MDD.CHARGING.PERIODIC.TASK")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 437964371:
                if (str.equals("MDD.WIFI.CHARGING.PERIODIC.TASK")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        int i = iey.a;
                        p = mgb.H(new IllegalArgumentException("Unknown task tag sent to MDD.handleTask() ".concat(str)));
                    } else {
                        p = s(true);
                    }
                } else {
                    p = s(false);
                }
            } else {
                p = knj.D(o(), kwy.c(new hwg(this, 0)), this.e);
            }
        } else {
            ggp ggpVar = this.m;
            final iba ibaVar = this.d;
            Objects.requireNonNull(ibaVar);
            p = ggpVar.p(new lzb() { // from class: hwf
                @Override // defpackage.lzb
                public final man a() {
                    int i2 = iey.a;
                    iba ibaVar2 = iba.this;
                    return ihe.d(ibaVar2.e()).f(new iar(ibaVar2, 10), lzj.a).f(new iar(ibaVar2, 11), ibaVar2.j);
                }
            }, this.e);
        }
        return ihe.d(p).f(new hwj(this, (Object) str, 0), this.e).b(Exception.class, new hwj(this, (Object) str, 2), this.e);
    }

    public final man m(hvs hvsVar, hvj hvjVar, boolean z, boolean z2, boolean z3) {
        String str;
        int i;
        kzi p = p(hvjVar);
        if ((hvsVar.b & 4) != 0) {
            str = hvsVar.e;
        } else {
            str = null;
        }
        String str2 = str;
        if (true != z) {
            i = 3;
        } else {
            i = 2;
        }
        return knj.C(r(hvjVar, p, str2, i, z2, z3, this.d, this.e, this.k), new hwq(this, 0), this.e);
    }

    public final man n(final huw huwVar) {
        final hxw a = hxw.a(huwVar.a);
        mns createBuilder = hvs.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        final String str = huwVar.a;
        hvs hvsVar = (hvs) createBuilder.b;
        str.getClass();
        hvsVar.b |= 1;
        hvsVar.c = str;
        String packageName = this.a.getPackageName();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        hvs hvsVar2 = (hvs) createBuilder.b;
        packageName.getClass();
        hvsVar2.b |= 2;
        hvsVar2.d = packageName;
        final boolean e = huwVar.h.e();
        final hvs hvsVar3 = (hvs) createBuilder.m();
        return this.m.p(new lzb() { // from class: hwk
            @Override // defpackage.lzb
            public final man a() {
                final hxj hxjVar = hxj.this;
                izc izcVar = hxjVar.i;
                hxw hxwVar = a;
                izc izcVar2 = hxjVar.j;
                String str2 = hxwVar.a;
                final man h = izcVar.h(str2);
                final man h2 = izcVar2.h(str2);
                ggp I = gsc.I(h, h2);
                final hvs hvsVar4 = hvsVar3;
                final boolean z = e;
                final huw huwVar2 = huwVar;
                final String str3 = str;
                return I.n(new lzb() { // from class: hwl
                    @Override // defpackage.lzb
                    public final man a() {
                        man manVar = h;
                        if (((kzi) mgb.P(manVar)).e()) {
                            return mgb.I(new hya((man) ((kzi) mgb.P(manVar)).b()));
                        }
                        man manVar2 = h2;
                        if (((kzi) mgb.P(manVar2)).e()) {
                            return mgb.I(new hya((man) ((kzi) mgb.P(manVar2)).b()));
                        }
                        final String str4 = str3;
                        final huw huwVar3 = huwVar2;
                        final boolean z2 = z;
                        final hvs hvsVar5 = hvsVar4;
                        final hxj hxjVar2 = hxj.this;
                        return knj.D(knj.D(hxjVar2.d.d(hvsVar5, false), new hwj((Object) hxjVar2, (Object) hvsVar5, 4), hxjVar2.e), new lzc() { // from class: hwo
                            @Override // defpackage.lzc
                            public final man a(Object obj) {
                                final boolean z3;
                                icn icnVar = (icn) obj;
                                hvj hvjVar = icnVar.a;
                                if (hvjVar != null) {
                                    return mgb.I(new hyb(hvjVar));
                                }
                                final huw huwVar4 = huwVar3;
                                boolean z4 = z2;
                                hvj hvjVar2 = icnVar.b;
                                if (hvjVar2 == null) {
                                    hvs hvsVar6 = hvsVar5;
                                    kob a2 = huu.a();
                                    a2.d = hut.GROUP_NOT_FOUND_ERROR;
                                    a2.c = "Nothing to download for file group: ".concat(String.valueOf(hvsVar6.c));
                                    huu a3 = a2.a();
                                    if (z4) {
                                        ((hux) huwVar4.h.b()).b(a3);
                                    }
                                    return mgb.H(a3);
                                }
                                final hxj hxjVar3 = hxj.this;
                                if (z4) {
                                    kzi kziVar = hxjVar3.f;
                                    ((igx) kziVar.b()).g(huwVar4.a, (hux) huwVar4.h.b());
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                final String str5 = str4;
                                ihe e2 = ihe.d(hxj.r(hvjVar2, hxj.p(hvjVar2), null, 2, false, huwVar4.j, hxjVar3.d, hxjVar3.e, hxjVar3.k)).e(new hwp(4), hxjVar3.e).e(new kza() { // from class: hwm
                                    @Override // defpackage.kza
                                    public final Object a(Object obj2) {
                                        boolean z5 = z3;
                                        huw huwVar5 = huwVar4;
                                        hug hugVar = (hug) obj2;
                                        if (z5) {
                                            try {
                                                ((hux) huwVar5.h.b()).a(hugVar);
                                            } catch (Exception e3) {
                                                iey.j(e3, "%s: Listener onComplete failed for group %s", "MobileDataDownload", hugVar.c);
                                            }
                                            ((igx) hxj.this.f.b()).i(str5);
                                        }
                                        return hugVar;
                                    }
                                }, hxjVar3.e);
                                knj.E(e2.b, new hxb(hxjVar3, z3, str5), hxjVar3.e);
                                return e2.e(new hwp(1), lzj.a);
                            }
                        }, hxjVar2.e);
                    }
                }, hxjVar.e);
            }
        }, this.e);
    }

    public final man o() {
        ArrayList arrayList = new ArrayList();
        for (huy huyVar : this.l) {
            arrayList.add(huyVar.a());
        }
        return gsc.H(arrayList).m(new hwr(2), this.e);
    }
}
