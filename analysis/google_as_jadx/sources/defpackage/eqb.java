package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: eqb  reason: default package */
/* loaded from: classes.dex */
public final class eqb implements epu {
    public static final lph a = flc.a;
    private final Context f;
    private final ggp h;
    private int g = 2;
    public final List b = new ArrayList();
    public final List c = new ArrayList();
    public final List d = new ArrayList();
    public mvt e = mvt.b;

    public eqb(ggp ggpVar, Context context) {
        this.h = ggpVar;
        this.f = context;
    }

    public static kpr d(hhv hhvVar) {
        hhz hhzVar = hhvVar.c;
        if (hhzVar == null) {
            hhzVar = hhz.a;
        }
        byte[] v = hhzVar.b.v();
        hia hiaVar = hhvVar.b;
        if (hiaVar == null) {
            hiaVar = hia.a;
        }
        lgy lgyVar = (lgy) Collection.EL.stream(hiaVar.c).collect(led.a(new epw(0), new epw(2)));
        hia hiaVar2 = hhvVar.b;
        if (hiaVar2 == null) {
            hiaVar2 = hia.a;
        }
        return new kpr(hiaVar2.b, lgyVar, v);
    }

    private static lgq e(kbb kbbVar) {
        Stream map = Collection.EL.stream(kbbVar.c).map(new epw(1));
        int i = lgq.d;
        return (lgq) map.collect(led.a);
    }

    @Override // defpackage.epu
    public final synchronized man a(ol olVar) {
        mbc mbcVar = new mbc();
        if (!b()) {
            mbcVar.n(new IllegalStateException("Empty survey, skipped"));
            return mbcVar;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.google.android.as.oss", "com.google.android.apps.miphone.astrea.survey.service.SurveyConfirmActivity"));
        intent.setFlags(524288);
        List list = this.b;
        mns createBuilder = hhy.a.createBuilder();
        mns createBuilder2 = hhu.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        hhu hhuVar = (hhu) createBuilder2.b;
        moo mooVar = hhuVar.b;
        if (!mooVar.c()) {
            hhuVar.b = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(list, hhuVar.b);
        hhu hhuVar2 = (hhu) createBuilder2.m();
        for (int i = 0; i < this.c.size(); i++) {
            mns createBuilder3 = hib.a.createBuilder();
            String str = (String) this.c.get(i);
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            hib hibVar = (hib) createBuilder3.b;
            str.getClass();
            hibVar.b |= 1;
            hibVar.c = str;
            String str2 = (String) this.d.get(i);
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            hib hibVar2 = (hib) createBuilder3.b;
            str2.getClass();
            hibVar2.b |= 2;
            hibVar2.d = str2;
            hib hibVar3 = (hib) createBuilder3.m();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            hhy hhyVar = (hhy) createBuilder.b;
            hibVar3.getClass();
            moo mooVar2 = hhyVar.d;
            if (!mooVar2.c()) {
                hhyVar.d = mnz.mutableCopy(mooVar2);
            }
            hhyVar.d.add(hibVar3);
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        hhy hhyVar2 = (hhy) mnzVar;
        hhuVar2.getClass();
        hhyVar2.c = hhuVar2;
        hhyVar2.b |= 1;
        int i2 = this.g;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        hhy hhyVar3 = (hhy) createBuilder.b;
        hhyVar3.e = a.G(i2);
        hhyVar3.b |= 2;
        intent.putExtra("requests", ((hhy) createBuilder.m()).toByteArray());
        olVar.a("AIAI_SURVEY", new or(), new eqa(mbcVar)).b(intent);
        return mbcVar;
    }

    @Override // defpackage.epu
    public final boolean b() {
        return Collection.EL.stream(this.b).anyMatch(new Predicate() { // from class: epv
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                lph lphVar = eqb.a;
                hhr hhrVar = ((hht) obj).e;
                if (hhrVar == null) {
                    hhrVar = hhr.a;
                }
                if (hhrVar.b == 5) {
                    return true;
                }
                return false;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x01e1, code lost:
        if (r0.contains(java.lang.String.valueOf(r2.b)) != false) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    @Override // defpackage.kaz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void c(kbb kbbVar, kay kayVar) {
        boolean z;
        hif hifVar;
        int i;
        hhn hhnVar;
        String lastPathSegment = kbbVar.a.getLastPathSegment();
        hht hhtVar = null;
        if (TextUtils.isEmpty(lastPathSegment)) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl", "send", 94, "SurveyManagerClientImpl.java")).s("Invalid survey url");
            kayVar.a(null);
            return;
        }
        int hashCode = lastPathSegment.hashCode();
        int i2 = -1;
        if (hashCode != -1714886392) {
            if (hashCode != -102176956) {
                if (hashCode == 857931430 && lastPathSegment.equals("trigger_anonymous")) {
                    z = false;
                    if (!z) {
                        if (!z) {
                            if (!z) {
                                ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl", "send", 185, "SurveyManagerClientImpl.java")).v("Unsupported request: %s", lastPathSegment);
                                kayVar.a(null);
                                return;
                            }
                            mns createBuilder = hhw.a.createBuilder();
                            String uri = kbbVar.a.toString();
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            mnz mnzVar = createBuilder.b;
                            hhw hhwVar = (hhw) mnzVar;
                            uri.getClass();
                            hhwVar.b = 1 | hhwVar.b;
                            hhwVar.c = uri;
                            if (!mnzVar.isMutable()) {
                                createBuilder.o();
                            }
                            hhw hhwVar2 = (hhw) createBuilder.b;
                            hhwVar2.e = a.G(3);
                            hhwVar2.b |= 2;
                            lgq e = e(kbbVar);
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            hhw hhwVar3 = (hhw) createBuilder.b;
                            moo mooVar = hhwVar3.d;
                            if (!mooVar.c()) {
                                hhwVar3.d = mnz.mutableCopy(mooVar);
                            }
                            mmh.addAll(e, hhwVar3.d);
                            final hhw hhwVar4 = (hhw) createBuilder.m();
                            if (hhwVar4 == null) {
                                kayVar.a(null);
                                return;
                            }
                            final oap a2 = hie.a((nfx) this.h.a);
                            mgb.Q(kr.y(new qq() { // from class: hih
                                @Override // defpackage.qq
                                public final Object a(qo qoVar) {
                                    if (r3 != 0) {
                                        hii hiiVar = new hii(qoVar, 1);
                                        njc njcVar = hie.a;
                                        if (njcVar == null) {
                                            synchronized (hie.class) {
                                                njcVar = hie.a;
                                                if (njcVar == null) {
                                                    niz a3 = njc.a();
                                                    a3.c = njb.SERVER_STREAMING;
                                                    a3.d = njc.c("com.google.android.apps.miphone.astrea.survey.api.SurveyService", "RequestSurvey");
                                                    a3.b();
                                                    hhx hhxVar = hhx.a;
                                                    mnl mnlVar = oam.a;
                                                    a3.a = new oal(hhxVar);
                                                    a3.b = new oal(hhv.a);
                                                    njcVar = a3.a();
                                                    hie.a = njcVar;
                                                }
                                            }
                                        }
                                        oap oapVar = a2;
                                        oax.b(oapVar.a.a(njcVar, oapVar.b), hhwVar4, hiiVar);
                                        return "survey request scheduled";
                                    }
                                    hii hiiVar2 = new hii(qoVar, 0);
                                    njc njcVar2 = hie.b;
                                    if (njcVar2 == null) {
                                        synchronized (hie.class) {
                                            njcVar2 = hie.b;
                                            if (njcVar2 == null) {
                                                niz a4 = njc.a();
                                                a4.c = njb.SERVER_STREAMING;
                                                a4.d = njc.c("com.google.android.apps.miphone.astrea.survey.api.SurveyService", "StartupConfig");
                                                a4.b();
                                                hhw hhwVar5 = hhw.a;
                                                mnl mnlVar2 = oam.a;
                                                a4.a = new oal(hhwVar5);
                                                a4.b = new oal(hhv.a);
                                                njcVar2 = a4.a();
                                                hie.b = njcVar2;
                                            }
                                        }
                                    }
                                    oap oapVar2 = a2;
                                    oax.b(oapVar2.a.a(njcVar2, oapVar2.b), hhwVar4, hiiVar2);
                                    return "survey start config request scheduled";
                                }
                            }), new epz(kayVar), lzj.a);
                            return;
                        }
                        try {
                            hic hicVar = (hic) mnz.parseFrom(hic.a, kbbVar.b, mnl.a());
                            mns createBuilder2 = hht.a.createBuilder();
                            String uri2 = kbbVar.a.toString();
                            if (!createBuilder2.b.isMutable()) {
                                createBuilder2.o();
                            }
                            hht hhtVar2 = (hht) createBuilder2.b;
                            uri2.getClass();
                            hhtVar2.b |= 1;
                            hhtVar2.c = uri2;
                            hhr hhrVar = hicVar.b;
                            if (hhrVar == null) {
                                hhrVar = hhr.a;
                            }
                            if (!createBuilder2.b.isMutable()) {
                                createBuilder2.o();
                            }
                            hht hhtVar3 = (hht) createBuilder2.b;
                            hhrVar.getClass();
                            hhtVar3.e = hhrVar;
                            hhtVar3.b |= 2;
                            lgq e2 = e(kbbVar);
                            if (!createBuilder2.b.isMutable()) {
                                createBuilder2.o();
                            }
                            hht hhtVar4 = (hht) createBuilder2.b;
                            moo mooVar2 = hhtVar4.d;
                            if (!mooVar2.c()) {
                                hhtVar4.d = mnz.mutableCopy(mooVar2);
                            }
                            mmh.addAll(e2, hhtVar4.d);
                            hhtVar = (hht) createBuilder2.m();
                        } catch (mor e3) {
                            ((lpe) ((lpe) ((lpe) a.h()).i(e3)).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl", "createSurveyRecordEventRequest", (char) 368, "SurveyManagerClientImpl.java")).s("createSurveyRecordEventRequest error");
                        }
                        if (hhtVar != null) {
                            List list = this.c;
                            hhr hhrVar2 = hhtVar.e;
                            if (hhrVar2 == null) {
                                hhrVar2 = hhr.a;
                            }
                            if (hhrVar2.b == 5) {
                                hhr hhrVar3 = hhtVar.e;
                                if (hhrVar3 == null) {
                                    hhrVar3 = hhr.a;
                                }
                                if (hhrVar3.b == 5) {
                                    hhnVar = (hhn) hhrVar3.c;
                                } else {
                                    hhnVar = hhn.a;
                                }
                            }
                            this.b.add(hhtVar);
                        }
                        kayVar.a(new kpr(200, lmh.a, new byte[0]));
                        return;
                    }
                    try {
                        hifVar = (hif) mnz.parseFrom(hif.a, kbbVar.b, mnl.a());
                    } catch (mor e4) {
                        ((lpe) ((lpe) ((lpe) a.h()).i(e4)).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl", "parseSurveyTriggerRequest", (char) 280, "SurveyManagerClientImpl.java")).s("createSurveyTriggerRequest error");
                        hifVar = null;
                    }
                    if (hifVar == null) {
                        kayVar.a(null);
                        return;
                    }
                    hig higVar = hifVar.b;
                    if (higVar == null) {
                        higVar = hig.a;
                    }
                    String str = higVar.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (true != str.equals("BUm9xoo5m0qDdAHCFS70Qnvr8ZNC")) {
                            i = 2;
                        } else {
                            i = 3;
                        }
                        this.g = i;
                        String uri3 = kbbVar.a.toString();
                        int i3 = this.g;
                        Context context = this.f;
                        try {
                            i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                        } catch (PackageManager.NameNotFoundException unused) {
                            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl", "getAiAiVersionCode", 405, "SurveyManagerClientImpl.java")).s("getAiAiVersionCode(): NameNotFoundException");
                        }
                        lgq e5 = e(kbbVar);
                        mns createBuilder3 = hhx.a.createBuilder();
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        mnz mnzVar2 = createBuilder3.b;
                        hhx hhxVar = (hhx) mnzVar2;
                        uri3.getClass();
                        hhxVar.b |= 1;
                        hhxVar.c = uri3;
                        if (!mnzVar2.isMutable()) {
                            createBuilder3.o();
                        }
                        hhx hhxVar2 = (hhx) createBuilder3.b;
                        hhxVar2.e = a.G(i3);
                        hhxVar2.b |= 2;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        hhx hhxVar3 = (hhx) createBuilder3.b;
                        hhxVar3.i = a.G(3);
                        hhxVar3.b |= 32;
                        hig higVar2 = hifVar.b;
                        if (higVar2 == null) {
                            higVar2 = hig.a;
                        }
                        boolean z2 = higVar2.c;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        mnz mnzVar3 = createBuilder3.b;
                        hhx hhxVar4 = (hhx) mnzVar3;
                        hhxVar4.b |= 4;
                        hhxVar4.f = z2;
                        if (!mnzVar3.isMutable()) {
                            createBuilder3.o();
                        }
                        hhx hhxVar5 = (hhx) createBuilder3.b;
                        hhxVar5.b |= 16;
                        hhxVar5.h = i2;
                        hhl hhlVar = hifVar.c;
                        if (hhlVar == null) {
                            hhlVar = hhl.a;
                        }
                        hhk hhkVar = hhlVar.b;
                        if (hhkVar == null) {
                            hhkVar = hhk.a;
                        }
                        int i4 = hhkVar.b;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        mnz mnzVar4 = createBuilder3.b;
                        hhx hhxVar6 = (hhx) mnzVar4;
                        hhxVar6.b |= 8;
                        hhxVar6.g = i4;
                        if (!mnzVar4.isMutable()) {
                            createBuilder3.o();
                        }
                        hhx hhxVar7 = (hhx) createBuilder3.b;
                        moo mooVar3 = hhxVar7.d;
                        if (!mooVar3.c()) {
                            hhxVar7.d = mnz.mutableCopy(mooVar3);
                        }
                        mmh.addAll(e5, hhxVar7.d);
                        final hhx hhxVar8 = (hhx) createBuilder3.m();
                        final oap a3 = hie.a((nfx) this.h.a);
                        mgb.Q(kr.y(new qq() { // from class: hih
                            @Override // defpackage.qq
                            public final Object a(qo qoVar) {
                                if (r3 != 0) {
                                    hii hiiVar = new hii(qoVar, 1);
                                    njc njcVar = hie.a;
                                    if (njcVar == null) {
                                        synchronized (hie.class) {
                                            njcVar = hie.a;
                                            if (njcVar == null) {
                                                niz a32 = njc.a();
                                                a32.c = njb.SERVER_STREAMING;
                                                a32.d = njc.c("com.google.android.apps.miphone.astrea.survey.api.SurveyService", "RequestSurvey");
                                                a32.b();
                                                hhx hhxVar9 = hhx.a;
                                                mnl mnlVar = oam.a;
                                                a32.a = new oal(hhxVar9);
                                                a32.b = new oal(hhv.a);
                                                njcVar = a32.a();
                                                hie.a = njcVar;
                                            }
                                        }
                                    }
                                    oap oapVar = a3;
                                    oax.b(oapVar.a.a(njcVar, oapVar.b), hhxVar8, hiiVar);
                                    return "survey request scheduled";
                                }
                                hii hiiVar2 = new hii(qoVar, 0);
                                njc njcVar2 = hie.b;
                                if (njcVar2 == null) {
                                    synchronized (hie.class) {
                                        njcVar2 = hie.b;
                                        if (njcVar2 == null) {
                                            niz a4 = njc.a();
                                            a4.c = njb.SERVER_STREAMING;
                                            a4.d = njc.c("com.google.android.apps.miphone.astrea.survey.api.SurveyService", "StartupConfig");
                                            a4.b();
                                            hhw hhwVar5 = hhw.a;
                                            mnl mnlVar2 = oam.a;
                                            a4.a = new oal(hhwVar5);
                                            a4.b = new oal(hhv.a);
                                            njcVar2 = a4.a();
                                            hie.b = njcVar2;
                                        }
                                    }
                                }
                                oap oapVar2 = a3;
                                oax.b(oapVar2.a.a(njcVar2, oapVar2.b), hhxVar8, hiiVar2);
                                return "survey start config request scheduled";
                            }
                        }), new epy(this, kayVar), lzj.a);
                        return;
                    }
                    throw new IllegalArgumentException("triggerId cannot be empty");
                }
                z = true;
                if (!z) {
                }
            } else {
                if (lastPathSegment.equals("startup_config")) {
                    z = true;
                    if (!z) {
                    }
                }
                z = true;
                if (!z) {
                }
            }
        } else {
            if (lastPathSegment.equals("event_anonymous")) {
                z = true;
                if (!z) {
                }
            }
            z = true;
            if (!z) {
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
