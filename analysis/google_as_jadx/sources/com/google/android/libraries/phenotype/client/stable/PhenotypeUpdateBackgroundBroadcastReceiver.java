package com.google.android.libraries.phenotype.client.stable;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcel;
import android.util.Log;
import j$.util.Objects;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class PhenotypeUpdateBackgroundBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        final String stringExtra = intent.getStringExtra("com.google.android.gms.phenotype.PACKAGE_NAME");
        if (stringExtra != null) {
            if (!stringExtra.contains("../") && !stringExtra.contains("/..")) {
                final jgz a = jgz.a(context);
                if (a == null) {
                    jgz.c();
                    hgz.am(false);
                    return;
                }
                Map map = jhr.b;
                if (map == null) {
                    synchronized (jhr.a) {
                        map = jhr.b;
                        if (map == null) {
                            lgu lguVar = new lgu();
                            try {
                                String[] list = context.getAssets().list("phenotype");
                                if (list != null) {
                                    for (String str : list) {
                                        if (str.endsWith("_package_metadata.binarypb")) {
                                            try {
                                                InputStream open = context.getAssets().open("phenotype/" + str);
                                                try {
                                                    mnl mnlVar = mnl.a;
                                                    mpt mptVar = mpt.a;
                                                    jhr jhrVar = new jhr(context, (jhs) mnz.parseFrom(jhs.a, open, mnl.a));
                                                    lguVar.h(jhrVar.c, jhrVar);
                                                    if (open != null) {
                                                        open.close();
                                                    }
                                                } catch (Throwable th) {
                                                    if (open != null) {
                                                        try {
                                                            open.close();
                                                        } catch (Throwable th2) {
                                                            th.addSuppressed(th2);
                                                        }
                                                    }
                                                    throw th;
                                                    break;
                                                }
                                            } catch (mor e) {
                                                Log.e("PackageInfo", "Unable to read Phenotype PackageMetadata for " + str, e);
                                            }
                                        }
                                    }
                                }
                            } catch (IOException e2) {
                                Log.e("PackageInfo", "Unable to read Phenotype PackageMetadata from assets.", e2);
                            }
                            lgy b = lguVar.b();
                            jhr.b = b;
                            map = b;
                        }
                    }
                }
                if (!map.isEmpty()) {
                    final jhr jhrVar2 = (jhr) map.get(stringExtra);
                    if (jhrVar2 != null && jhrVar2.g == 7) {
                        final BroadcastReceiver.PendingResult goAsync = goAsync();
                        final maf r = ((maf) lys.h(maf.q(lys.g(maf.q(jhv.b(a).a()), new jhu(stringExtra, 0), a.b())), new lzc() { // from class: jhz
                            @Override // defpackage.lzc
                            public final man a(Object obj) {
                                final String str2;
                                jhr jhrVar3 = jhr.this;
                                List list2 = (List) obj;
                                if (!jhrVar3.f) {
                                    list2 = lgq.m("");
                                }
                                int i = lgq.d;
                                lgl lglVar = new lgl();
                                Iterator it = list2.iterator();
                                while (true) {
                                    jgz jgzVar = a;
                                    if (it.hasNext()) {
                                        String str3 = stringExtra;
                                        String str4 = (String) it.next();
                                        if (!jic.a.containsKey(new kzj(str3, str4))) {
                                            final nzn nznVar = new nzn(jgzVar, str3, str4, jhrVar3.d);
                                            if (jhrVar3.e) {
                                                Context context2 = jgzVar.b;
                                                str2 = jhw.a(context2).getString(jhrVar3.c, "");
                                            } else {
                                                str2 = str4;
                                            }
                                            Object obj2 = nznVar.c;
                                            Object obj3 = nznVar.a;
                                            ico d = ((jgz) obj2).d();
                                            hgz.at(str2);
                                            Object obj4 = d.a;
                                            nzi nziVar = new nzi((byte[]) null);
                                            final String str5 = (String) obj3;
                                            nziVar.b = new hlb() { // from class: hob
                                                @Override // defpackage.hlb
                                                public final void a(Object obj5, Object obj6) {
                                                    int i2 = hod.i;
                                                    hof hofVar = new hof((ico) obj6);
                                                    hog hogVar = (hog) ((hoh) obj5).q();
                                                    Parcel a2 = hogVar.a();
                                                    bjq.e(a2, hofVar);
                                                    a2.writeString(str5);
                                                    a2.writeString(str2);
                                                    a2.writeString(null);
                                                    hogVar.z(11, a2);
                                                }
                                            };
                                            hpd b2 = ((hjr) obj4).b(nziVar.d());
                                            lzj lzjVar = lzj.a;
                                            hph hphVar = new hph();
                                            hph hphVar2 = (hph) b2;
                                            hphVar2.f.c(new hox(lzjVar, hphVar));
                                            hphVar2.e();
                                            man g = lys.g(ico.h(hphVar), new kza() { // from class: jid
                                                @Override // defpackage.kza
                                                public final Object a(Object obj5) {
                                                    int i2;
                                                    long j;
                                                    double d2;
                                                    String str6;
                                                    mmy mmyVar;
                                                    jhe jheVar = (jhe) obj5;
                                                    mns createBuilder = jif.a.createBuilder();
                                                    if (jheVar == null) {
                                                        return (jif) createBuilder.m();
                                                    }
                                                    for (jhf jhfVar : jheVar.f) {
                                                        mns createBuilder2 = jig.a.createBuilder();
                                                        String str7 = jhfVar.e;
                                                        if (!createBuilder2.b.isMutable()) {
                                                            createBuilder2.o();
                                                        }
                                                        mnz mnzVar = createBuilder2.b;
                                                        jig jigVar = (jig) mnzVar;
                                                        str7.getClass();
                                                        jigVar.b |= 1;
                                                        jigVar.e = str7;
                                                        int i3 = jhfVar.c;
                                                        boolean z = false;
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 2) {
                                                                    if (i3 != 3) {
                                                                        if (i3 != 4) {
                                                                            if (i3 != 5) {
                                                                                i2 = 0;
                                                                            } else {
                                                                                i2 = 5;
                                                                            }
                                                                        } else {
                                                                            i2 = 4;
                                                                        }
                                                                    } else {
                                                                        i2 = 3;
                                                                    }
                                                                } else {
                                                                    i2 = 2;
                                                                }
                                                            } else {
                                                                i2 = 1;
                                                            }
                                                        } else {
                                                            i2 = 6;
                                                        }
                                                        if (i2 != 0) {
                                                            int i4 = i2 - 1;
                                                            if (i4 != 0) {
                                                                if (i4 != 1) {
                                                                    if (i4 != 2) {
                                                                        if (i4 != 3) {
                                                                            if (i4 == 4) {
                                                                                if (i3 == 5) {
                                                                                    mmyVar = (mmy) jhfVar.d;
                                                                                } else {
                                                                                    mmyVar = mmy.b;
                                                                                }
                                                                                if (!createBuilder2.b.isMutable()) {
                                                                                    createBuilder2.o();
                                                                                }
                                                                                jig jigVar2 = (jig) createBuilder2.b;
                                                                                mmyVar.getClass();
                                                                                jigVar2.c = 6;
                                                                                jigVar2.d = mmyVar;
                                                                            } else {
                                                                                throw new IllegalStateException("No known flag type");
                                                                            }
                                                                        } else {
                                                                            if (i3 == 4) {
                                                                                str6 = (String) jhfVar.d;
                                                                            } else {
                                                                                str6 = "";
                                                                            }
                                                                            if (!mnzVar.isMutable()) {
                                                                                createBuilder2.o();
                                                                            }
                                                                            jig jigVar3 = (jig) createBuilder2.b;
                                                                            str6.getClass();
                                                                            jigVar3.c = 5;
                                                                            jigVar3.d = str6;
                                                                        }
                                                                    } else {
                                                                        if (i3 == 3) {
                                                                            d2 = ((Double) jhfVar.d).doubleValue();
                                                                        } else {
                                                                            d2 = 0.0d;
                                                                        }
                                                                        if (!createBuilder2.b.isMutable()) {
                                                                            createBuilder2.o();
                                                                        }
                                                                        jig jigVar4 = (jig) createBuilder2.b;
                                                                        jigVar4.c = 4;
                                                                        jigVar4.d = Double.valueOf(d2);
                                                                    }
                                                                } else {
                                                                    if (i3 == 2) {
                                                                        z = ((Boolean) jhfVar.d).booleanValue();
                                                                    }
                                                                    if (!createBuilder2.b.isMutable()) {
                                                                        createBuilder2.o();
                                                                    }
                                                                    jig jigVar5 = (jig) createBuilder2.b;
                                                                    jigVar5.c = 3;
                                                                    jigVar5.d = Boolean.valueOf(z);
                                                                }
                                                            } else {
                                                                if (i3 == 1) {
                                                                    j = ((Long) jhfVar.d).longValue();
                                                                } else {
                                                                    j = 0;
                                                                }
                                                                if (!createBuilder2.b.isMutable()) {
                                                                    createBuilder2.o();
                                                                }
                                                                jig jigVar6 = (jig) createBuilder2.b;
                                                                jigVar6.c = 2;
                                                                jigVar6.d = Long.valueOf(j);
                                                            }
                                                            jig jigVar7 = (jig) createBuilder2.m();
                                                            if (!createBuilder.b.isMutable()) {
                                                                createBuilder.o();
                                                            }
                                                            jif jifVar = (jif) createBuilder.b;
                                                            jigVar7.getClass();
                                                            moo mooVar = jifVar.g;
                                                            if (!mooVar.c()) {
                                                                jifVar.g = mnz.mutableCopy(mooVar);
                                                            }
                                                            jifVar.g.add(jigVar7);
                                                        } else {
                                                            throw null;
                                                        }
                                                    }
                                                    String str8 = jheVar.e;
                                                    if (!createBuilder.b.isMutable()) {
                                                        createBuilder.o();
                                                    }
                                                    mnz mnzVar2 = createBuilder.b;
                                                    jif jifVar2 = (jif) mnzVar2;
                                                    str8.getClass();
                                                    jifVar2.b = 4 | jifVar2.b;
                                                    jifVar2.e = str8;
                                                    String str9 = jheVar.c;
                                                    if (!mnzVar2.isMutable()) {
                                                        createBuilder.o();
                                                    }
                                                    mnz mnzVar3 = createBuilder.b;
                                                    jif jifVar3 = (jif) mnzVar3;
                                                    str9.getClass();
                                                    jifVar3.b = 1 | jifVar3.b;
                                                    jifVar3.c = str9;
                                                    long j2 = jheVar.i;
                                                    if (!mnzVar3.isMutable()) {
                                                        createBuilder.o();
                                                    }
                                                    mnz mnzVar4 = createBuilder.b;
                                                    jif jifVar4 = (jif) mnzVar4;
                                                    jifVar4.b |= 8;
                                                    jifVar4.f = j2;
                                                    if ((jheVar.b & 2) != 0) {
                                                        mmy mmyVar2 = jheVar.d;
                                                        if (!mnzVar4.isMutable()) {
                                                            createBuilder.o();
                                                        }
                                                        jif jifVar5 = (jif) createBuilder.b;
                                                        mmyVar2.getClass();
                                                        jifVar5.b |= 2;
                                                        jifVar5.d = mmyVar2;
                                                    }
                                                    return (jif) createBuilder.m();
                                                }
                                            }, ((jgz) nznVar.c).b());
                                            maf q = maf.q(g);
                                            Objects.requireNonNull(nznVar);
                                            lglVar.h(lys.h(lys.h(q, new lzc() { // from class: jhx
                                                @Override // defpackage.lzc
                                                public final man a(Object obj5) {
                                                    final jif jifVar = (jif) obj5;
                                                    final nzn nznVar2 = nzn.this;
                                                    return mgb.M(new Callable() { // from class: jie
                                                        @Override // java.util.concurrent.Callable
                                                        public final Object call() {
                                                            nfq nfqVar = new nfq(null, null);
                                                            nzn nznVar3 = nzn.this;
                                                            jif jifVar2 = jifVar;
                                                            try {
                                                                nzn e3 = ((jgz) nznVar3.c).e();
                                                                Object obj6 = nznVar3.b;
                                                                jyv jyvVar = new jyv(jifVar2);
                                                                jyvVar.a = new nfq[]{nfqVar};
                                                                Void r7 = (Void) e3.j((Uri) obj6, jyvVar);
                                                            } catch (IOException | RuntimeException e4) {
                                                                hnd.O(Level.WARNING, ((jgz) nznVar3.c).b(), e4, "Failed to update snapshot for %s flags may be stale.", nznVar3.a);
                                                            }
                                                            return null;
                                                        }
                                                    }, ((jgz) nznVar2.c).b());
                                                }
                                            }, jgzVar.b()), new jib(jgzVar, g, jhrVar3, str4, 1), jgzVar.b()));
                                        }
                                    } else {
                                        return mgb.S(lglVar.f()).a(new Callable() { // from class: jhy
                                            @Override // java.util.concurrent.Callable
                                            public final Object call() {
                                                return null;
                                            }
                                        }, jgzVar.b());
                                    }
                                }
                            }
                        }, a.b())).r(25L, TimeUnit.SECONDS, a.b());
                        r.c(new Runnable() { // from class: jia
                            @Override // java.lang.Runnable
                            public final void run() {
                                maf mafVar = maf.this;
                                String str2 = stringExtra;
                                BroadcastReceiver.PendingResult pendingResult = goAsync;
                                try {
                                    try {
                                        mgb.P(mafVar);
                                        Log.i("PhenotypeBackgroundRecv", a.aq(str2, "Successfully updated snapshot for "));
                                    } catch (ExecutionException e3) {
                                        Log.w("PhenotypeBackgroundRecv", a.aq(str2, "Failed to update local snapshot for "), e3);
                                    }
                                } finally {
                                    pendingResult.finish();
                                }
                            }
                        }, a.b());
                        return;
                    }
                    Log.i("PhenotypeBackgroundRecv", a.am(stringExtra, "Skipping ", " which doesn't use ProcessStable flags."));
                    return;
                }
                return;
            }
            Log.w("PhenotypeBackgroundRecv", a.am(stringExtra, "Got an invalid config package for P/H that includes '..': ", ". Exiting."));
        }
    }
}
