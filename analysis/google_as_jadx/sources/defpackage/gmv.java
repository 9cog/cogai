package defpackage;

import android.os.Process;
import android.text.TextUtils;
import com.google.android.libraries.barhopper.Barcode;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.Predicate$CC;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: gmv  reason: default package */
/* loaded from: classes.dex */
public final class gmv implements jts, jtr {
    public static final lph a = fmb.a;
    final gms f;
    private final egq g;
    private final gmm h;
    private final hdy i;
    private gmu k;
    private final Optional l;
    private final Map m;
    private final fqf n;
    public final Object b = new Object();
    private final Map j = new HashMap();
    final Map c = new HashMap();
    final Map d = new HashMap();
    public final Map e = new HashMap();

    static {
        lhz.N("de-DE", "en-AU", "en-CA", "en-GB", "en-IE", "en-IN", "en-SG", "en-US", "es-ES", "es-US", "fr-CA", "fr-FR", "hi-IN", "it-IT");
        lhz.K("ja-JP", "zh-CN", "zh-TW");
        lhz.N("delete", "elimina", "eliminar", "eliminare", "elimine", "eliminá", "lösch", "lösche", "löschen", "supprime", "supprimer", "supprimez", "suprima", "suprime", "suprimir", "suprimí");
        Duration.ofSeconds(2L);
        Duration.ofSeconds(5L);
    }

    public gmv(egr egrVar, egq egqVar, fqf fqfVar, mar marVar, hdy hdyVar, Optional optional) {
        Optional.empty();
        this.m = new ConcurrentHashMap();
        this.g = egqVar;
        this.n = fqfVar;
        this.h = new gmm(egrVar, marVar);
        this.i = hdyVar;
        this.f = new gms(hdyVar);
        this.l = optional;
        hdyVar.g(new hel() { // from class: gmo
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                git gitVar = (git) obj;
                git gitVar2 = (git) obj2;
                gmv gmvVar = gmv.this;
                gmvVar.c.clear();
                gmvVar.d.clear();
                gmvVar.e.clear();
                synchronized (gmvVar.b) {
                    gmvVar.f.b(true);
                }
            }
        });
    }

    private final Optional m(String str, String str2) {
        if (!this.j.containsKey(str)) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "getRecognitionSession", 577, "RecognitionSessionWestworldMetricsLogger.java")).G("%s(): no recognition session found with request id %s", str2, str);
            return Optional.empty();
        }
        gmu gmuVar = (gmu) this.j.get(str);
        if (gmuVar == null) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "getRecognitionSession", 584, "RecognitionSessionWestworldMetricsLogger.java")).v("%s(): unexpected event, ignoring!", str2);
            return Optional.empty();
        }
        return Optional.of(gmuVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final void n(gmu gmuVar) {
        char c;
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "logAsrSessionPerformance", 1911, "RecognitionSessionWestworldMetricsLogger.java")).v("logAsrSessionPerformance(): session: %s", gmuVar);
        mns createBuilder = bgi.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gmf gmfVar = (gmf) gmuVar;
        int i = gmfVar.a;
        mnz mnzVar = createBuilder.b;
        bgi bgiVar = (bgi) mnzVar;
        int i2 = 1;
        bgiVar.b |= 1;
        bgiVar.c = i;
        boolean z = gmfVar.c.c;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        bgi bgiVar2 = (bgi) mnzVar2;
        bgiVar2.b |= 2;
        bgiVar2.d = z;
        String str = gmfVar.b;
        switch (str.hashCode()) {
            case 95406413:
                if (str.equals("de-DE")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 96597976:
                if (str.equals("en-AU")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 96598018:
                if (str.equals("en-CA")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 96598143:
                if (str.equals("en-GB")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 96598208:
                if (str.equals("en-IE")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 96598217:
                if (str.equals("en-IN")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 96598520:
                if (str.equals("en-SG")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 96598594:
                if (str.equals("en-US")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 96747053:
                if (str.equals("es-ES")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 96747549:
                if (str.equals("es-US")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 97640703:
                if (str.equals("fr-CA")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 97640813:
                if (str.equals("fr-FR")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 100471053:
                if (str.equals("it-IT")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 100828572:
                if (str.equals("ja-JP")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                i2 = 4;
                break;
            case 1:
                i2 = 2;
                break;
            case 2:
                i2 = 3;
                break;
            case 3:
                i2 = 5;
                break;
            case 4:
                i2 = 6;
                break;
            case Barcode.PRODUCT /* 5 */:
                i2 = 7;
                break;
            case Barcode.SMS /* 6 */:
                i2 = 8;
                break;
            case Barcode.TEXT /* 7 */:
                i2 = 9;
                break;
            case '\b':
                i2 = 10;
                break;
            case Barcode.WIFI /* 9 */:
                i2 = 11;
                break;
            case Barcode.GEO /* 10 */:
                i2 = 12;
                break;
            case Barcode.CALENDAR_EVENT /* 11 */:
                i2 = 13;
                break;
            case Barcode.DRIVER_LICENSE /* 12 */:
                i2 = 14;
                break;
            case Barcode.BOARDING_PASS /* 13 */:
                i2 = 15;
                break;
        }
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        bgi bgiVar3 = (bgi) mnzVar3;
        bgiVar3.n = i2 - 1;
        bgiVar3.b |= 2048;
        int i3 = gmfVar.d;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        bgi bgiVar4 = (bgi) createBuilder.b;
        bgiVar4.b |= 4096;
        bgiVar4.o = i3;
        int b = this.g.b(gmfVar.g - gmfVar.f);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgi bgiVar5 = (bgi) createBuilder.b;
        int i4 = b - 1;
        if (b != 0) {
            bgiVar5.e = i4;
            bgiVar5.b |= 4;
            int myUid = Process.myUid();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar4 = createBuilder.b;
            bgi bgiVar6 = (bgi) mnzVar4;
            bgiVar6.b |= 16384;
            bgiVar6.q = myUid;
            int i5 = gmfVar.i;
            if (i5 != 0) {
                if (!mnzVar4.isMutable()) {
                    createBuilder.o();
                }
                bgi bgiVar7 = (bgi) createBuilder.b;
                bgiVar7.b |= 8192;
                bgiVar7.p = i5;
            }
            if (gmfVar.q) {
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar5 = createBuilder.b;
                bgi bgiVar8 = (bgi) mnzVar5;
                bgiVar8.b |= 128;
                bgiVar8.j = 0;
                if (!mnzVar5.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar6 = createBuilder.b;
                bgi bgiVar9 = (bgi) mnzVar6;
                bgiVar9.b |= 256;
                bgiVar9.k = 0;
                bhr bhrVar = gmfVar.k;
                if (!mnzVar6.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar7 = createBuilder.b;
                bgi bgiVar10 = (bgi) mnzVar7;
                bgiVar10.f = bhrVar;
                bgiVar10.b |= 8;
                bhr bhrVar2 = gmfVar.l;
                if (!mnzVar7.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar8 = createBuilder.b;
                bgi bgiVar11 = (bgi) mnzVar8;
                bgiVar11.g = bhrVar2;
                bgiVar11.b |= 16;
                bhr bhrVar3 = gmfVar.m;
                if (!mnzVar8.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar9 = createBuilder.b;
                bgi bgiVar12 = (bgi) mnzVar9;
                bgiVar12.h = bhrVar3;
                bgiVar12.b |= 32;
                bhr bhrVar4 = gmfVar.n;
                if (!mnzVar9.isMutable()) {
                    createBuilder.o();
                }
                bgi bgiVar13 = (bgi) createBuilder.b;
                bgiVar13.i = bhrVar4;
                bgiVar13.b |= 64;
            }
            this.h.a(new gmp((bgi) createBuilder.m(), 0));
            if (!this.l.isEmpty()) {
                jtx jtxVar = (jtx) this.l.get();
                if (jtxVar.e()) {
                    jtxVar.g();
                    return;
                }
                return;
            }
            return;
        }
        throw null;
    }

    @Override // defpackage.jts
    public final void a() {
        synchronized (this.b) {
            this.f.b(true);
            this.m.clear();
        }
        this.j.clear();
    }

    @Override // defpackage.jts
    public final void b(String str) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "onEndRecognitionSession", 381, "RecognitionSessionWestworldMetricsLogger.java")).s("onEndRecognition()");
        Optional m = m(str, "onEndRecognitionSession");
        if (!m.isEmpty()) {
            long epochMilli = Instant.now().toEpochMilli();
            gmt j = ((gmu) m.get()).j();
            j.c(epochMilli);
            gmu a2 = j.a();
            if (((gmf) a2).q) {
                this.k = a2;
                this.m.put(Long.valueOf(((gmf) a2).f), this.k);
                synchronized (this.b) {
                    gms gmsVar = this.f;
                    gmq e = gmr.e();
                    e.c(epochMilli);
                    ((gmc) e).b = 3;
                    gmsVar.a(e.a());
                }
            } else {
                n(a2);
            }
            this.j.remove(str);
        }
    }

    @Override // defpackage.jtr
    public final void c(String str) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "onEndSpeech", 555, "RecognitionSessionWestworldMetricsLogger.java")).s("onEndSpeech()");
        Optional m = m(str, "onEndSpeech");
        if (!m.isEmpty() && ((gmu) m.get()).r()) {
            synchronized (this.b) {
                gms gmsVar = this.f;
                gmq e = gmr.e();
                ((gmc) e).b = 8;
                e.c(Instant.now().toEpochMilli());
                gmsVar.a(e.a());
            }
        }
    }

    @Override // defpackage.jtr
    public final void d(String str, jsz jszVar) {
        lph lphVar = a;
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "onFinalResults", 494, "RecognitionSessionWestworldMetricsLogger.java")).s("onFinalResults()");
        moo mooVar = jszVar.c;
        if (mooVar.isEmpty()) {
            ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "onFinalResults", 497, "RecognitionSessionWestworldMetricsLogger.java")).s("onFinalResults(): empty results from soda.");
            return;
        }
        Optional m = m(str, "onFinalResults");
        if (!m.isEmpty() && ((gmu) m.get()).r()) {
            Collection.EL.stream(mooVar).limit(1L).filter(new Predicate() { // from class: gmn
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
                    lph lphVar2 = gmv.a;
                    if (!((String) obj).isEmpty()) {
                        return true;
                    }
                    return false;
                }
            }).findFirst().ifPresent(new gmp(this, 1));
        }
    }

    @Override // defpackage.jts
    public final void e(String str, juw juwVar, jux juxVar) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "onInitializeRecognizer", 363, "RecognitionSessionWestworldMetricsLogger.java")).t("onInitializeRecognizer(): packageVersion: %s", juwVar.c);
        Optional m = m(str, "onInitializeRecognizer");
        if (m.isPresent()) {
            gmt j = ((gmu) m.get()).j();
            j.g(juwVar.c);
            j.h(juxVar);
            this.j.put(str, j.a());
        }
    }

    @Override // defpackage.jtr
    public final void f(String str, jtv jtvVar) {
        lph lphVar = a;
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "onPartialResults", 465, "RecognitionSessionWestworldMetricsLogger.java")).s("onPartialResults()");
        String str2 = jtvVar.c;
        if (TextUtils.isEmpty(str2)) {
            ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "onPartialResults", 468, "RecognitionSessionWestworldMetricsLogger.java")).s("onPartialResults(): empty partials from soda.");
            return;
        }
        Optional m = m(str, "onPartialResults");
        if (!m.isEmpty() && ((gmu) m.get()).r()) {
            synchronized (this.b) {
                gms gmsVar = this.f;
                gmq e = gmr.e();
                ((gmc) e).b = 5;
                e.c(Instant.now().toEpochMilli());
                e.b(str2);
                gmsVar.a(e.a());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0127  */
    @Override // defpackage.jts
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(String str, jtu jtuVar) {
        int i;
        boolean z;
        bhr bhrVar;
        gmu gmuVar;
        int i2 = jtuVar.a;
        String str2 = jtuVar.c;
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "onStartRecognitionSession", 315, "RecognitionSessionWestworldMetricsLogger.java")).z("onStartRecognition(): callerUid: %d, locale: %s", i2, str2);
        fqf fqfVar = this.n;
        String str3 = jtuVar.b;
        if (true != fqfVar.c(str3)) {
            i = 0;
        } else {
            i = i2;
        }
        long epochMilli = Instant.now().toEpochMilli();
        boolean z2 = jtuVar.d;
        if (z2 && (gmuVar = this.k) != null) {
            gmf gmfVar = (gmf) gmuVar;
            if (i2 == gmfVar.d && str3.equals(gmfVar.e) && str2.equals(((gmf) this.k).b) && epochMilli - ((gmf) this.k).g <= 1000) {
                z = true;
                gme gmeVar = new gme();
                gmeVar.b("");
                gmeVar.e(false);
                gmeVar.c(0L);
                gmeVar.k = (short) (gmeVar.k | 16176);
                gmeVar.d = lgy.h(new HashMap());
                gmeVar.d(0);
                bhrVar = bhr.a;
                if (bhrVar == null) {
                    gmeVar.e = bhrVar;
                    bhr bhrVar2 = bhr.a;
                    if (bhrVar2 != null) {
                        gmeVar.f = bhrVar2;
                        gmeVar.g = bhrVar2;
                        gmeVar.h = bhrVar2;
                        gmeVar.i = lmh.a;
                        gmeVar.g(1);
                        gmeVar.h(jux.a);
                        gmeVar.j = lmh.a;
                        gmeVar.f(false);
                        gmeVar.c = epochMilli;
                        short s = gmeVar.k;
                        gmeVar.b = i;
                        gmeVar.k = (short) (s | 6);
                        gmeVar.b(str3);
                        if (str2 != null) {
                            gmeVar.a = str2;
                            gmeVar.e(z);
                            gmeVar.g(0);
                            gmeVar.f(z2);
                            gmu a2 = gmeVar.a();
                            if (z2) {
                                if (z) {
                                    synchronized (this.b) {
                                        gms gmsVar = this.f;
                                        gmq e = gmr.e();
                                        e.c(epochMilli);
                                        ((gmc) e).b = 4;
                                        gmsVar.a(e.a());
                                    }
                                } else {
                                    synchronized (this.b) {
                                        gms gmsVar2 = this.f;
                                        gmq e2 = gmr.e();
                                        e2.c(epochMilli);
                                        ((gmc) e2).b = 2;
                                        gmsVar2.a(e2.a());
                                    }
                                }
                            }
                            this.j.put(str, a2);
                            return;
                        }
                        throw new NullPointerException("Null locale");
                    }
                    throw new NullPointerException("Null punctuationTranscriptionStats");
                }
                throw new NullPointerException("Null wordTranscriptionStats");
            }
        }
        z = false;
        gme gmeVar2 = new gme();
        gmeVar2.b("");
        gmeVar2.e(false);
        gmeVar2.c(0L);
        gmeVar2.k = (short) (gmeVar2.k | 16176);
        gmeVar2.d = lgy.h(new HashMap());
        gmeVar2.d(0);
        bhrVar = bhr.a;
        if (bhrVar == null) {
        }
    }

    @Override // defpackage.jtr
    public final void h(String str) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "onStartSpeech", 533, "RecognitionSessionWestworldMetricsLogger.java")).s("onStartSpeech()");
        Optional m = m(str, "onStartSpeech");
        if (!m.isEmpty() && ((gmu) m.get()).r()) {
            synchronized (this.b) {
                gms gmsVar = this.f;
                gmq e = gmr.e();
                ((gmc) e).b = 7;
                e.c(Instant.now().toEpochMilli());
                gmsVar.a(e.a());
            }
        }
    }

    @Override // defpackage.jts
    public final void i(String str, int i) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/RecognitionSessionWestworldMetricsLogger", "onEndRecognitionSession", 412, "RecognitionSessionWestworldMetricsLogger.java")).t("onEndRecognition(): error: %d", i);
        Optional m = m(str, "onEndRecognitionSession");
        if (!m.isEmpty()) {
            long epochMilli = Instant.now().toEpochMilli();
            gmt j = ((gmu) m.get()).j();
            j.c(epochMilli);
            j.d(i);
            gmu a2 = j.a();
            if (((gmf) a2).q) {
                this.k = a2;
                this.m.put(Long.valueOf(((gmf) a2).f), this.k);
                synchronized (this.b) {
                    gms gmsVar = this.f;
                    gmq e = gmr.e();
                    e.c(epochMilli);
                    ((gmc) e).b = 3;
                    gmsVar.a(e.a());
                }
            } else {
                n(a2);
            }
            this.j.remove(str);
        }
    }

    @Override // defpackage.jtr
    public final void j() {
    }

    @Override // defpackage.jts
    public final void k() {
    }

    @Override // defpackage.jts
    public final void l() {
    }
}
