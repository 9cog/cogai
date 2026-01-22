package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: hwh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hwh implements lzb {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ hwh(hxj hxjVar, hxl hxlVar, int i) {
        this.c = i;
        this.b = hxjVar;
        this.a = hxlVar;
    }

    @Override // defpackage.lzb
    public final man a() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            Object obj = this.b;
                            final hxj hxjVar = (hxj) this.a;
                            final huw huwVar = (huw) obj;
                            return knj.D(hxjVar.n(huwVar), new lzc() { // from class: hwv
                                @Override // defpackage.lzc
                                public final man a(Object obj2) {
                                    long j;
                                    boolean z;
                                    int i2;
                                    boolean z2;
                                    String string;
                                    int i3;
                                    kzi kziVar;
                                    ta[] taVarArr;
                                    hyd hydVar = (hyd) obj2;
                                    int b = hydVar.b() - 1;
                                    if (b != 1) {
                                        if (b != 2) {
                                            huw huwVar2 = huwVar;
                                            hxj hxjVar2 = hxj.this;
                                            hvj d = hydVar.d();
                                            Context context = hxjVar2.a;
                                            ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("download-notification-channel-id", context.getResources().getString(R.string.mdd_download_notification_channel_name), 3));
                                            mns createBuilder = hvs.a.createBuilder();
                                            if (!createBuilder.b.isMutable()) {
                                                createBuilder.o();
                                            }
                                            String str = huwVar2.a;
                                            hvs hvsVar = (hvs) createBuilder.b;
                                            str.getClass();
                                            hvsVar.b |= 1;
                                            hvsVar.c = str;
                                            String packageName = hxjVar2.a.getPackageName();
                                            if (!createBuilder.b.isMutable()) {
                                                createBuilder.o();
                                            }
                                            hvs hvsVar2 = (hvs) createBuilder.b;
                                            packageName.getClass();
                                            hvsVar2.b |= 2;
                                            hvsVar2.d = packageName;
                                            hvs hvsVar3 = (hvs) createBuilder.m();
                                            hxw a = hxw.a(str);
                                            long j2 = huwVar2.i;
                                            if (j2 > 0) {
                                                j = j2;
                                            } else {
                                                j = 0;
                                            }
                                            if (j > 2147483647L) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                i2 = 100;
                                            } else {
                                                i2 = (int) j;
                                            }
                                            int i4 = i2;
                                            if (j <= 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            hvl hvlVar = d.m;
                                            if (hvlVar == null) {
                                                hvlVar = hvl.a;
                                            }
                                            int C = a.C(hvlVar.d);
                                            if (C == 0) {
                                                C = 1;
                                            }
                                            if (huwVar2.g.e()) {
                                                try {
                                                    C = a.C(hjl.b((huq) huwVar2.g.b()).d);
                                                    if (C == 0) {
                                                        C = 1;
                                                    }
                                                } catch (mor unused) {
                                                }
                                            }
                                            int i5 = C - 1;
                                            if (i5 != 0 && i5 != 2) {
                                                string = hxjVar2.a.getResources().getString(R.string.mdd_notification_download_paused);
                                            } else {
                                                string = hxjVar2.a.getResources().getString(R.string.mdd_notification_download_paused_wifi);
                                            }
                                            String str2 = string;
                                            tt ttVar = new tt(hxjVar2.a);
                                            String str3 = huwVar2.a;
                                            Context context2 = hxjVar2.a;
                                            kzi kziVar2 = huwVar2.d;
                                            hxw a2 = hxw.a(str3);
                                            to l = hfc.l(context2);
                                            l.f((String) kziVar2.c(str3));
                                            l.e((String) huwVar2.e.c(huwVar2.a));
                                            l.g = null;
                                            l.i(17301633);
                                            l.g(true);
                                            l.h(i4, 0, false);
                                            String str4 = huwVar2.a;
                                            int i6 = huwVar2.k;
                                            int hashCode = str4.hashCode();
                                            if (i6 == 2) {
                                                Context context3 = hxjVar2.a;
                                                kzi kziVar3 = hxjVar2.g;
                                                String str5 = a2.a;
                                                i3 = i4;
                                                Intent intent = new Intent(context3, (Class) kziVar3.b());
                                                intent.setPackage(context3.getPackageName());
                                                intent.putExtra("cancel-action", hashCode);
                                                intent.putExtra("key", str5);
                                                PendingIntent foregroundService = PendingIntent.getForegroundService(context3, hashCode, jkf.b(intent, 1140850688), 1140850688);
                                                String string2 = context3.getResources().getString(R.string.mdd_notification_action_cancel);
                                                hgz.at(foregroundService);
                                                IconCompat f = IconCompat.f(null, "", 17301642);
                                                Bundle bundle = new Bundle();
                                                CharSequence c = to.c(string2);
                                                ArrayList arrayList = new ArrayList();
                                                ArrayList arrayList2 = new ArrayList();
                                                if (!arrayList.isEmpty()) {
                                                    ta[] taVarArr2 = (ta[]) arrayList.toArray(new ta[arrayList.size()]);
                                                }
                                                if (arrayList2.isEmpty()) {
                                                    taVarArr = null;
                                                } else {
                                                    taVarArr = (ta[]) arrayList2.toArray(new ta[arrayList2.size()]);
                                                }
                                                l.b.add(new tm(f, c, foregroundService, bundle, taVarArr));
                                                ttVar.a(hashCode, l.a());
                                            } else {
                                                i3 = i4;
                                            }
                                            hxf hxfVar = new hxf(hxjVar2, a2, z2, z, j, huwVar2, l, i3, ttVar, hashCode, str2);
                                            ((igx) hxjVar2.f.b()).g(huwVar2.a, hxfVar);
                                            try {
                                                if (huwVar2.g.e()) {
                                                    kziVar = kzi.h(hjl.b((huq) huwVar2.g.b()));
                                                } else {
                                                    kziVar = kyi.a;
                                                }
                                                mao maoVar = new mao(new hwr(1));
                                                ihe e = ihe.d(maoVar).f(new hws(hxjVar2, hvsVar3, kziVar, 0), hxjVar2.e).f(new hwj((Object) hxjVar2, (Object) huwVar2, 5), hxjVar2.e).e(new hwp(4), hxjVar2.e);
                                                man D = knj.D(hxjVar2.i.f(a.a, e), new hwj(maoVar, e, 6), hxjVar2.e);
                                                knj.E(D, new hxa(hxfVar), hxjVar2.e);
                                                return D;
                                            } catch (mor e2) {
                                                return mgb.H(e2);
                                            }
                                        }
                                        return mgb.I(hydVar.a());
                                    }
                                    return hydVar.c();
                                }
                            }, hxjVar.e);
                        }
                        hui huiVar = (hui) this.b;
                        hum humVar = huiVar.a;
                        String str = humVar.c;
                        String str2 = humVar.j;
                        long j = humVar.i;
                        int i2 = iey.a;
                        hum humVar2 = huiVar.a;
                        int i3 = humVar2.b & 2;
                        Object obj2 = this.a;
                        if (i3 != 0) {
                            hxj hxjVar2 = (hxj) obj2;
                            if (!hxjVar2.a.getPackageName().equals(humVar2.d)) {
                                iey.f("%s: Added group = '%s' with wrong owner package: '%s' v.s. '%s' ", "MobileDataDownload", humVar2.c, hxjVar2.a.getPackageName(), humVar2.d);
                                return mgb.I(false);
                            }
                        } else {
                            mns builder = humVar2.toBuilder();
                            String packageName = ((hxj) obj2).a.getPackageName();
                            if (!builder.b.isMutable()) {
                                builder.o();
                            }
                            hum humVar3 = (hum) builder.b;
                            packageName.getClass();
                            humVar3.b |= 2;
                            humVar3.d = packageName;
                            humVar2 = (hum) builder.m();
                        }
                        mns createBuilder = hvs.a.createBuilder();
                        String str3 = humVar2.c;
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        mnz mnzVar = createBuilder.b;
                        hvs hvsVar = (hvs) mnzVar;
                        str3.getClass();
                        hvsVar.b |= 1;
                        hvsVar.c = str3;
                        String str4 = humVar2.d;
                        if (!mnzVar.isMutable()) {
                            createBuilder.o();
                        }
                        hvs hvsVar2 = (hvs) createBuilder.b;
                        str4.getClass();
                        hvsVar2.b = 2 | hvsVar2.b;
                        hvsVar2.d = str4;
                        try {
                            byte[] byteArray = humVar2.toByteArray();
                            mnl mnlVar = mnl.a;
                            mpt mptVar = mpt.a;
                            final hvj hvjVar = (hvj) mnz.parseFrom(hvj.a, byteArray, mnl.a);
                            Stream map = Collection.EL.stream(humVar2.h).map(new Function() { // from class: igk
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo39andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj3) {
                                    Object ae;
                                    hul hulVar = (hul) obj3;
                                    for (hvh hvhVar : hvj.this.o) {
                                        if (hvhVar.c.equals(hulVar.c)) {
                                            mnx mnxVar = hus.b;
                                            hulVar.c(mnxVar);
                                            if (hulVar.i.n(mnxVar.d)) {
                                                mnx mnxVar2 = hus.b;
                                                hulVar.c(mnxVar2);
                                                Object k = hulVar.i.k(mnxVar2.d);
                                                if (k == null) {
                                                    ae = mnxVar2.b;
                                                } else {
                                                    ae = mnxVar2.ae(k);
                                                }
                                                hus husVar = (hus) ae;
                                                mns builder2 = hvhVar.toBuilder();
                                                long j2 = husVar.c;
                                                if (!builder2.b.isMutable()) {
                                                    builder2.o();
                                                }
                                                mnz mnzVar2 = builder2.b;
                                                hvh hvhVar2 = (hvh) mnzVar2;
                                                hvhVar2.b |= 4;
                                                hvhVar2.e = j2;
                                                long j3 = husVar.d;
                                                if (!mnzVar2.isMutable()) {
                                                    builder2.o();
                                                }
                                                hvh hvhVar3 = (hvh) builder2.b;
                                                hvhVar3.b |= 128;
                                                hvhVar3.j = j3;
                                                return (hvh) builder2.m();
                                            }
                                            return hvhVar;
                                        }
                                    }
                                    throw new IllegalArgumentException("DataFileGroupInternal does not contain DataFile with fileId: ".concat(String.valueOf(hulVar.c)));
                                }

                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            int i4 = lgq.d;
                            lgq lgqVar = (lgq) map.collect(led.a);
                            mns builder2 = hvjVar.toBuilder();
                            if (!builder2.b.isMutable()) {
                                builder2.o();
                            }
                            ((hvj) builder2.b).o = hvj.emptyProtobufList();
                            builder2.S(lgqVar);
                            final hvj hvjVar2 = (hvj) builder2.m();
                            final iba ibaVar = ((hxj) obj2).d;
                            final hvs hvsVar3 = (hvs) createBuilder.m();
                            final lzc lzcVar = ((hxj) obj2).h;
                            String str5 = hvsVar3.c;
                            return knj.z(knj.D(ibaVar.e(), new lzc() { // from class: iax
                                /* JADX WARN: Code restructure failed: missing block: B:29:0x008d, code lost:
                                    r15 = true;
                                 */
                                @Override // defpackage.lzc
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final man a(Object obj3) {
                                    lgq j2;
                                    String a;
                                    int C;
                                    boolean z;
                                    boolean z2;
                                    int A;
                                    ncn ncnVar;
                                    Void r3 = (Void) obj3;
                                    hvj hvjVar3 = hvjVar2;
                                    boolean isEmpty = hvjVar3.d.isEmpty();
                                    lzc lzcVar2 = lzcVar;
                                    iba ibaVar2 = iba.this;
                                    if (isEmpty) {
                                        iey.d("%s Group name missing in added group", "DataFileGroupValidator");
                                    } else if (hvjVar3.d.contains("|")) {
                                        iey.e("%s Group name = %s contains '|'", "DataFileGroupValidator", hvjVar3.d);
                                    } else if (hvjVar3.e.contains("|")) {
                                        iey.e("%s Owner package = %s contains '|'", "DataFileGroupValidator", hvjVar3.e);
                                    } else {
                                        Iterator it = hvjVar3.o.iterator();
                                        loop0: while (true) {
                                            if (it.hasNext()) {
                                                hvh hvhVar = (hvh) it.next();
                                                if (!hvhVar.c.isEmpty() && !hvhVar.c.contains("|")) {
                                                    boolean z3 = hjl.m(hvhVar) ? false : false;
                                                    int A2 = a.A(hvhVar.f);
                                                    if (A2 == 0) {
                                                        A2 = 1;
                                                    }
                                                    boolean z4 = A2 - 1 != 0 ? !z3 : z3;
                                                    if (hjl.m(hvhVar) && !z3) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    boolean z5 = z4 | z;
                                                    int A3 = a.A(hvhVar.n);
                                                    if (A3 == 0 || A3 != 2 || !hvhVar.o.isEmpty()) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    if (hvhVar.d.isEmpty() || hvhVar.d.contains("|")) {
                                                        break;
                                                    }
                                                    boolean z6 = z2;
                                                    if (hvhVar.e < 0 || !z5 || !z6 || hjl.l(hvhVar).contains("|")) {
                                                        break;
                                                    }
                                                    huz huzVar = ibaVar2.l;
                                                    if ((hvhVar.b & 32) != 0) {
                                                        ncm ncmVar = hvhVar.h;
                                                        if (ncmVar == null) {
                                                            ncmVar = ncm.a;
                                                        }
                                                        if (!hfc.i(ncmVar)) {
                                                            break;
                                                        }
                                                        String str6 = hvjVar3.d;
                                                        if (hjl.m(hvhVar)) {
                                                            huzVar.r();
                                                            ncm ncmVar2 = hvhVar.h;
                                                            if (ncmVar2 == null) {
                                                                ncmVar2 = ncm.a;
                                                            }
                                                            if (ncmVar2.b.size() > 1) {
                                                                iey.e("Download zip folder transform cannot not be applied with other transforms. Group = %s, file id = %s", str6, hvhVar.c);
                                                                break;
                                                            }
                                                            ncm ncmVar3 = hvhVar.h;
                                                            if (ncmVar3 == null) {
                                                                ncmVar3 = ncm.a;
                                                            }
                                                            ncl nclVar = (ncl) ncmVar3.b.get(0);
                                                            if (nclVar.b == 4) {
                                                                ncnVar = (ncn) nclVar.c;
                                                            } else {
                                                                ncnVar = ncn.a;
                                                            }
                                                            if (!"*".equals(ncnVar.c)) {
                                                                iey.e("Download zip folder transform can only have * as target. Group = %s, file id = %s", str6, hvhVar.c);
                                                                break;
                                                            }
                                                        }
                                                        int A4 = a.A(hvhVar.f);
                                                        if ((A4 == 0 || A4 != 2) && (hvhVar.b & 64) == 0) {
                                                            iey.e("Download checksum must be provided. Group = %s, file id = %s", hvjVar3.d, hvhVar.c);
                                                            break;
                                                        }
                                                    }
                                                    if ((hvhVar.b & 256) != 0) {
                                                        ncm ncmVar4 = hvhVar.k;
                                                        if (ncmVar4 == null) {
                                                            ncmVar4 = ncm.a;
                                                        }
                                                        if (!hfc.i(ncmVar4)) {
                                                            break;
                                                        }
                                                    }
                                                    String str7 = hvjVar3.d;
                                                    for (hvk hvkVar : hvhVar.l) {
                                                        if (!hvkVar.c.isEmpty() && !hvkVar.c.contains("|") && (hvkVar.b & 2) != 0 && hvkVar.d >= 0 && !hvkVar.e.isEmpty() && !hvkVar.e.contains("|")) {
                                                            int i5 = hvkVar.b;
                                                            if ((i5 & 8) != 0 && (A = a.A(hvkVar.f)) != 0) {
                                                                Iterator it2 = it;
                                                                if (A != 1 && (i5 & 16) != 0) {
                                                                    hvf hvfVar = hvkVar.g;
                                                                    if (hvfVar == null) {
                                                                        hvfVar = hvf.a;
                                                                    }
                                                                    if (hvfVar.b.isEmpty()) {
                                                                        break loop0;
                                                                    }
                                                                    hvf hvfVar2 = hvkVar.g;
                                                                    if (hvfVar2 == null) {
                                                                        hvfVar2 = hvf.a;
                                                                    }
                                                                    if (hvfVar2.b.contains("|")) {
                                                                        break loop0;
                                                                    }
                                                                    it = it2;
                                                                } else {
                                                                    break loop0;
                                                                }
                                                            } else {
                                                                break loop0;
                                                            }
                                                        } else {
                                                            break loop0;
                                                        }
                                                    }
                                                    Iterator it3 = it;
                                                    if (hjl.q(hvhVar)) {
                                                        huzVar.q();
                                                        iey.f("%s File detected as sideloaded, but sideloading is not enabled. group = %s, file id = %s, file url = %s", "DataFileGroupValidator", hvjVar3.d, hvhVar.c, hvhVar.d);
                                                        break;
                                                    }
                                                    it = it3;
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                int i6 = 0;
                                                loop2: while (true) {
                                                    if (i6 < hvjVar3.o.size()) {
                                                        int i7 = i6 + 1;
                                                        for (int i8 = i7; i8 < hvjVar3.o.size(); i8++) {
                                                            if (((hvh) hvjVar3.o.get(i6)).c.equals(((hvh) hvjVar3.o.get(i8)).c)) {
                                                                iey.f("%s Repeated file id in added group = %s, file id = %s", "DataFileGroupValidator", hvjVar3.d, ((hvh) hvjVar3.o.get(i6)).c);
                                                                break loop2;
                                                            }
                                                        }
                                                        i6 = i7;
                                                    } else {
                                                        hvl hvlVar = hvjVar3.m;
                                                        if (hvlVar == null) {
                                                            hvlVar = hvl.a;
                                                        }
                                                        int C2 = a.C(hvlVar.d);
                                                        if (C2 != 0 && C2 == 3) {
                                                            hvl hvlVar2 = hvjVar3.m;
                                                            if (hvlVar2 == null) {
                                                                hvlVar2 = hvl.a;
                                                            }
                                                            if (hvlVar2.e <= 0) {
                                                                iey.d("%s For DOWNLOAD_FIRST_ON_WIFI_THEN_ON_ANY_NETWORK policy, the download_first_on_wifi_period_secs must be > 0", "DataFileGroupValidator");
                                                            }
                                                        }
                                                        if (!hgz.d(ibaVar2.b) && (C = a.C(hvjVar3.j)) != 0 && C == 3) {
                                                            iey.d("%s For AllowedReaders ALL_APPS policy, the device should be migrated to new key", "DataFileGroupValidator");
                                                        } else {
                                                            moo<hvh> mooVar = hvjVar3.o;
                                                            Iterator it4 = mooVar.iterator();
                                                            while (true) {
                                                                if (it4.hasNext()) {
                                                                    int A5 = a.A(((hvh) it4.next()).f);
                                                                    if (A5 != 0 && A5 == 2) {
                                                                        lgl e = lgq.e(mooVar.size());
                                                                        for (hvh hvhVar2 : mooVar) {
                                                                            int A6 = a.A(hvhVar2.f);
                                                                            if (A6 == 0) {
                                                                                A6 = 1;
                                                                            }
                                                                            if (A6 - 1 != 0) {
                                                                                mns builder3 = hvhVar2.toBuilder();
                                                                                String str8 = hvhVar2.d;
                                                                                MessageDigest b = iei.b();
                                                                                if (b == null) {
                                                                                    a = "";
                                                                                } else {
                                                                                    byte[] bytes = str8.getBytes();
                                                                                    b.update(bytes, 0, bytes.length);
                                                                                    a = iei.a(b.digest());
                                                                                }
                                                                                if (hjl.m(hvhVar2)) {
                                                                                    if (!builder3.b.isMutable()) {
                                                                                        builder3.o();
                                                                                    }
                                                                                    hvh hvhVar3 = (hvh) builder3.b;
                                                                                    hvhVar3.b |= 64;
                                                                                    hvhVar3.i = a;
                                                                                } else {
                                                                                    if (!builder3.b.isMutable()) {
                                                                                        builder3.o();
                                                                                    }
                                                                                    hvh hvhVar4 = (hvh) builder3.b;
                                                                                    hvhVar4.b |= 16;
                                                                                    hvhVar4.g = a;
                                                                                }
                                                                                hvh hvhVar5 = (hvh) builder3.b;
                                                                                String str9 = hvhVar5.c;
                                                                                String str10 = hvhVar5.g;
                                                                                int i9 = iey.a;
                                                                                e.h((hvh) builder3.m());
                                                                            } else {
                                                                                e.h(hvhVar2);
                                                                            }
                                                                        }
                                                                        j2 = e.f();
                                                                    }
                                                                } else {
                                                                    j2 = lgq.j(mooVar);
                                                                    break;
                                                                }
                                                            }
                                                            mns builder4 = hvjVar3.toBuilder();
                                                            if (!builder4.b.isMutable()) {
                                                                builder4.o();
                                                            }
                                                            ((hvj) builder4.b).o = hvj.emptyProtobufList();
                                                            builder4.S(j2);
                                                            hvj hvjVar4 = (hvj) builder4.m();
                                                            try {
                                                                hzv hzvVar = ibaVar2.d;
                                                                boolean r = hjl.r(hjl.h(hvjVar4));
                                                                hvs hvsVar4 = hvsVar3;
                                                                if (!r) {
                                                                    if (hzvVar.t(hvsVar4.d)) {
                                                                        man I = mgb.I(null);
                                                                        hzvVar.h.n();
                                                                        hvl hvlVar3 = hvjVar4.m;
                                                                        if (hvlVar3 == null) {
                                                                            hvlVar3 = hvl.a;
                                                                        }
                                                                        int A7 = a.A(hvlVar3.f);
                                                                        if (A7 != 0 && A7 == 2) {
                                                                            I = hzvVar.q(hzvVar.c.h(hvsVar4), new hyq(hzvVar, hvsVar4, hvjVar4, 13));
                                                                        }
                                                                        return ihe.d(ihe.d(I).f(new hyq(hzvVar, hvsVar4, hvjVar4, 14), hzvVar.e).f(new hyq(hzvVar, hvsVar4, hvjVar4, 15), hzvVar.e)).f(new iat(ibaVar2, hvsVar4, lzcVar2, 1), ibaVar2.j).e(new iaq(2), ibaVar2.j);
                                                                    }
                                                                    iey.f("%s: Trying to add group %s for uninstalled app %s.", "FileGroupManager", hvsVar4.c, hvsVar4.d);
                                                                    hzv.A(1042, hzvVar.b, hvjVar4);
                                                                    throw new icl();
                                                                }
                                                                iey.e("%s: Trying to add expired group %s.", "FileGroupManager", hvsVar4.c);
                                                                hzv.A(1048, hzvVar.b, hvjVar4);
                                                                throw new hyn();
                                                            } catch (hxy | hyn | icl e2) {
                                                                iey.i("%s %s", "MDDManager", e2.getClass());
                                                                return mgb.H(e2);
                                                            } catch (IOException e3) {
                                                                iey.e("%s %s", "MDDManager", e3.getClass());
                                                                return mgb.H(e3);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    ibaVar2.c.l(1020, hvjVar3.d, hvjVar3.f, hvjVar3.s, hvjVar3.t);
                                    return mgb.I(false);
                                }
                            }, ibaVar.j), IOException.class, new hwt(1), ((hxj) obj2).e);
                        } catch (mor e) {
                            iey.g(e, "%s: Unable to convert from DataFileGroup to DataFileGroupInternal.", "MobileDataDownload");
                            return mgb.I(false);
                        }
                    }
                    mns createBuilder2 = hvs.a.createBuilder();
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    Object obj3 = this.a;
                    Object obj4 = this.b;
                    hvs hvsVar4 = (hvs) createBuilder2.b;
                    String str6 = ((hxl) obj3).a;
                    str6.getClass();
                    hvsVar4.b = 1 | hvsVar4.b;
                    hvsVar4.c = str6;
                    hxj hxjVar3 = (hxj) obj4;
                    String packageName2 = hxjVar3.a.getPackageName();
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    hvs hvsVar5 = (hvs) createBuilder2.b;
                    packageName2.getClass();
                    hvsVar5.b |= 2;
                    hvsVar5.d = packageName2;
                    hvs hvsVar6 = (hvs) createBuilder2.m();
                    iba ibaVar2 = hxjVar3.d;
                    String str7 = hvsVar6.c;
                    int i5 = iey.a;
                    return knj.C(knj.D(ibaVar2.e(), new iau(ibaVar2, hvsVar6, 3), ibaVar2.j), new hwp(2), hxjVar3.e);
                }
                mns createBuilder3 = hvs.a.createBuilder();
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                Object obj5 = this.b;
                Object obj6 = this.a;
                hvs hvsVar7 = (hvs) createBuilder3.b;
                hvb hvbVar = (hvb) obj5;
                String str8 = hvbVar.a;
                str8.getClass();
                hvsVar7.b |= 1;
                hvsVar7.c = str8;
                hxj hxjVar4 = (hxj) obj6;
                String packageName3 = hxjVar4.a.getPackageName();
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                hvs hvsVar8 = (hvs) createBuilder3.b;
                packageName3.getClass();
                hvsVar8.b = 2 | hvsVar8.b;
                hvsVar8.d = packageName3;
                hvs hvsVar9 = (hvs) createBuilder3.m();
                return knj.D(hxjVar4.d.d(hvsVar9, true), new hws(hxjVar4, hvbVar, hvsVar9, 3), hxjVar4.e);
            }
            Object obj7 = this.b;
            Object obj8 = this.a;
            hxj hxjVar5 = (hxj) obj8;
            return knj.D(hxjVar5.n((huw) obj7), new hwj(obj8, obj7, 1), hxjVar5.e);
        }
        int i6 = iey.a;
        Object obj9 = this.a;
        hxj hxjVar6 = (hxj) obj9;
        iba ibaVar3 = hxjVar6.d;
        man D = knj.D(ibaVar3.e(), new iar(ibaVar3, 13), ibaVar3.j);
        Object obj10 = this.b;
        return knj.D(knj.C(D, new hwq(obj10, 1), hxjVar6.e), new hwj(obj9, obj10, 3), hxjVar6.e);
    }

    public /* synthetic */ hwh(hxj hxjVar, Object obj, int i) {
        this.c = i;
        this.a = hxjVar;
        this.b = obj;
    }
}
