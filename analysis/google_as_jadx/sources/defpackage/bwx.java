package defpackage;

import android.content.ComponentName;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.service.autofill.augmented.FillCallback;
import android.service.autofill.augmented.FillController;
import android.service.autofill.augmented.FillRequest;
import android.service.autofill.augmented.FillResponse;
import android.service.autofill.augmented.PresentationParams;
import android.text.TextUtils;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Optional;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: bwx  reason: default package */
/* loaded from: classes.dex */
public final class bwx implements bow {
    private static final lph a = flb.a;
    private final bxx b;
    private final bxg c;
    private final boe d;
    private final hdy e;
    private final edg f;
    private final okh g;
    private final efw h;
    private final bov i;
    private final egr j;
    private final hmg k;
    private final hnd l;

    public bwx(bxx bxxVar, bxg bxgVar, boe boeVar, hdy hdyVar, edg edgVar, hnd hndVar, hmg hmgVar, okh okhVar, efw efwVar, bov bovVar, egr egrVar) {
        ogo.e(bxxVar, "autofillRequestHandler");
        ogo.e(bxgVar, "responseStrategy");
        ogo.e(boeVar, "serviceProxy");
        ogo.e(hdyVar, "configReader");
        ogo.e(edgVar, "modelReader");
        ogo.e(hndVar, "clock");
        ogo.e(efwVar, "localeTracker");
        ogo.e(bovVar, "localRequestInfoHistory");
        ogo.e(egrVar, "intelligenceStatsLog");
        this.b = bxxVar;
        this.c = bxgVar;
        this.d = boeVar;
        this.e = hdyVar;
        this.f = edgVar;
        this.l = hndVar;
        this.k = hmgVar;
        this.g = okhVar;
        this.h = efwVar;
        this.i = bovVar;
        this.j = egrVar;
    }

    private final void g(long j) {
        ((lpe) a.h()).u("Timeout processing onFillRequest: %d ms.", oiw.b(j));
        mns createBuilder = bgp.a.createBuilder();
        ogo.e(createBuilder, "builder");
        mrz mrzVar = mrz.AIAI_AUTOFILL_REQUEST_TIMEOUT;
        ogo.e(mrzVar, "value");
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        egr egrVar = this.j;
        bgp bgpVar = (bgp) createBuilder.b;
        bgpVar.c = mrzVar.bu;
        bgpVar.b |= 1;
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        egrVar.s((bgp) m);
    }

    private final synchronized boolean h(efu efuVar, Set set) {
        boolean a2 = bvc.a((bvh) this.e.f(), set, efuVar);
        Boolean bool = (Boolean) this.k.d(false);
        if (a2) {
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.bow
    public final synchronized void a() {
        ((bxh) this.d).a = null;
        this.b.c(null);
    }

    @Override // defpackage.bow
    public final void b(FillRequest fillRequest, CancellationSignal cancellationSignal, FillController fillController, FillCallback fillCallback) {
        ogo.e(fillRequest, "request");
        ogo.e(cancellationSignal, "cancellationSignal");
        ogo.e(fillController, "controller");
        ogo.e(fillCallback, "callback");
        ogl.s(this.g, null, null, new bwu(this, fillRequest, cancellationSignal, fillController, fillCallback, null), 3);
    }

    @Override // defpackage.bow
    public final synchronized void c(PrintWriter printWriter) {
        String str;
        String str2;
        ogo.e(printWriter, "pw");
        efu b = this.h.b();
        ogo.b(b);
        moo mooVar = ((gav) this.f.b()).f;
        ogo.d(mooVar, "getLocalesSupportedList(...)");
        if (true != h(b, hgz.D(mooVar))) {
            str = "disabled";
        } else {
            str = "enabled";
        }
        printWriter.printf("AiAi Augmented Autofill Handler is %s in AiAi settings for %s in [%s].\n\n", str, b.b(), TextUtils.join(",", ((gav) this.f.b()).f));
        if (((bxh) this.d).a != null) {
            str2 = "connected (working)";
        } else {
            str2 = "NOT connected (ERROR!)";
        }
        printWriter.printf("Service connection: %s\n\n", str2);
        this.b.d(printWriter);
        this.i.b(printWriter);
    }

    @Override // defpackage.bow
    public final synchronized void d(pac pacVar) {
        ogo.e(pacVar, "connectorCallback");
        boe boeVar = this.d;
        ((bxh) boeVar).a = pacVar;
        this.b.c(boeVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(abs absVar, bdx bdxVar, bdy bdyVar, bdx bdxVar2, bdy bdyVar2, oei oeiVar) {
        bwv bwvVar;
        int i;
        bdx bdxVar3;
        bdx bdxVar4;
        bwx bwxVar;
        bor borVar;
        lgl lglVar;
        lgl lglVar2;
        if (oeiVar instanceof bwv) {
            bwvVar = (bwv) oeiVar;
            int i2 = bwvVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bwvVar.c = i2 - Integer.MIN_VALUE;
                bwv bwvVar2 = bwvVar;
                Object obj = bwvVar2.a;
                oeq oeqVar = oeq.a;
                i = bwvVar2.c;
                if (i == 0) {
                    if (i == 1) {
                        borVar = bwvVar2.e;
                        bdx bdxVar5 = bwvVar2.f;
                        bdx bdxVar6 = bwvVar2.g;
                        bwxVar = bwvVar2.d;
                        obr.k(obj);
                        bdxVar4 = bdxVar5;
                        bdxVar3 = bdxVar6;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    ((lpe) a.f()).s("Autofill onFillRequest");
                    lph lphVar = bot.a;
                    bor borVar2 = new bor(null);
                    borVar2.a = hnd.K().toEpochMilli();
                    borVar2.i = (byte) (borVar2.i | 1);
                    ond B = ogo.B(1, 0, 6);
                    bwvVar2.d = this;
                    bdxVar3 = bdxVar;
                    bwvVar2.g = bdxVar3;
                    bdxVar4 = bdxVar2;
                    bwvVar2.f = bdxVar4;
                    bwvVar2.e = borVar2;
                    bwvVar2.c = 1;
                    obj = f(absVar, bdyVar, bdyVar2, borVar2, B, bwvVar2);
                    if (obj != oeqVar) {
                        bwxVar = this;
                        borVar = borVar2;
                    } else {
                        return oeqVar;
                    }
                }
                FillResponse fillResponse = (FillResponse) obj;
                bov bovVar = bwxVar.i;
                lglVar = borVar.d;
                if (lglVar == null) {
                    borVar.e = lglVar.f();
                } else if (borVar.e == null) {
                    int i3 = lgq.d;
                    borVar.e = lmc.a;
                }
                lglVar2 = borVar.g;
                if (lglVar2 == null) {
                    borVar.h = lglVar2.f();
                } else if (borVar.h == null) {
                    int i4 = lgq.d;
                    borVar.h = lmc.a;
                }
                if (borVar.i == 3) {
                    StringBuilder sb = new StringBuilder();
                    if ((borVar.i & 1) == 0) {
                        sb.append(" requestTimestampMs");
                    }
                    if ((borVar.i & 2) == 0) {
                        sb.append(" processingDurationMillis");
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                }
                bovVar.a(new bot(borVar.a, borVar.b, borVar.c, borVar.e, borVar.f, borVar.h));
                if (!((CancellationSignal) bdxVar3.a).isCanceled()) {
                    ((FillCallback) bdxVar4.a).onSuccess(fillResponse);
                }
                return ocn.a;
            }
        }
        bwvVar = new bwv(this, oeiVar);
        bwv bwvVar22 = bwvVar;
        Object obj2 = bwvVar22.a;
        oeq oeqVar2 = oeq.a;
        i = bwvVar22.c;
        if (i == 0) {
        }
        FillResponse fillResponse2 = (FillResponse) obj2;
        bov bovVar2 = bwxVar.i;
        lglVar = borVar.d;
        if (lglVar == null) {
        }
        lglVar2 = borVar.g;
        if (lglVar2 == null) {
        }
        if (borVar.i == 3) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0350 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0226 A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #2 {all -> 0x0066, blocks: (B:16:0x005f, B:68:0x0222, B:70:0x0226), top: B:119:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02a5 A[Catch: all -> 0x02ef, TRY_ENTER, TryCatch #5 {all -> 0x02ef, blocks: (B:86:0x02a5, B:87:0x02ab), top: B:125:0x02a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02ab A[Catch: all -> 0x02ef, TRY_LEAVE, TryCatch #5 {all -> 0x02ef, blocks: (B:86:0x02a5, B:87:0x02ab), top: B:125:0x02a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02f1 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [ond] */
    /* JADX WARN: Type inference failed for: r1v6, types: [ond] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r32v0, types: [ond, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(abs absVar, bdy bdyVar, bdy bdyVar2, bor borVar, ond ondVar, oei oeiVar) {
        bww bwwVar;
        bww bwwVar2;
        bor borVar2;
        long j;
        boolean z;
        bwx bwxVar;
        ?? r1;
        Object valueOf;
        String str;
        int i;
        boc bocVar;
        bdy bdyVar3;
        bdy bdyVar4;
        oiw oiwVar;
        bxy bxyVar;
        FillResponse fillResponse;
        oiw oiwVar2;
        boolean z2;
        abs absVar2 = absVar;
        if (oeiVar instanceof bww) {
            bwwVar = (bww) oeiVar;
            int i2 = bwwVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bwwVar.f = i2 - Integer.MIN_VALUE;
                bwwVar2 = bwwVar;
                Object obj = bwwVar2.d;
                oeq oeqVar = oeq.a;
                switch (bwwVar2.f) {
                    case 0:
                        obr.k(obj);
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        try {
                            efu b = this.h.b();
                            moo mooVar = ((gav) this.f.b()).f;
                            ogo.d(mooVar, "getLocalesSupportedList(...)");
                            lhz D = hgz.D(mooVar);
                            ogo.b(b);
                            if (!h(b, D)) {
                                borVar.a(bos.c);
                                borVar.a(bos.b);
                                ((lpe) a.f()).s("Autofill setting is off or Locale is not supported");
                                int i3 = oiw.b;
                                long i4 = ogy.i(SystemClock.elapsedRealtime() - elapsedRealtime, oiy.c);
                                borVar.d(oiw.b(i4));
                                oiw oiwVar3 = new oiw(i4);
                                bwwVar2.f = 1;
                                if (ondVar.f(oiwVar3, bwwVar2) != oeqVar) {
                                    return null;
                                }
                                return oeqVar;
                            }
                            if (absVar.u() != null && absVar.u().isText() && !TextUtils.isEmpty(absVar.u().getTextValue())) {
                                a.m().s("Text already present in the field. Suppressing augmented autofill.");
                            } else {
                                PresentationParams t = absVar.t();
                                if (t == null) {
                                    a.m().s("No presentation parameters provided. Suppressing augmented autofill.");
                                } else if (t.getSuggestionArea() == null) {
                                    a.m().s("No strip coordinates provided. Suppressing augmented autofill.");
                                } else {
                                    ogo.e(absVar2, "request");
                                    ogo.e(borVar, "eventBuilder");
                                    if (borVar.c().isPresent()) {
                                        valueOf = borVar.c().get();
                                    } else {
                                        valueOf = Long.valueOf(hnd.K().toEpochMilli());
                                    }
                                    long longValue = ((Number) valueOf).longValue();
                                    Object obj2 = absVar2.a;
                                    brb c = this.c.c(absVar2, longValue);
                                    ComponentName s = absVar.s();
                                    if (c != null) {
                                        str = c.D();
                                    } else {
                                        str = null;
                                    }
                                    boq c2 = boq.c(s);
                                    if (str != null) {
                                        c2 = boq.e(c2, str);
                                        borVar.a(bos.k);
                                    }
                                    boq boqVar = c2;
                                    int a2 = this.c.a(absVar2);
                                    if (a2 > 0 && a2 > 1) {
                                        i = a2;
                                        String languageTags = this.c.b(absVar2).toLanguageTags();
                                        ogo.d(languageTags, "toLanguageTags(...)");
                                        bocVar = new boc(UUID.randomUUID().toString(), longValue, b, boqVar, (bqi) obj2, i, languageTags, c);
                                        borVar.b(bocVar);
                                        bxx bxxVar = this.b;
                                        okh okhVar = this.g;
                                        bwwVar2.a = this;
                                        bwwVar2.k = absVar2;
                                        bwwVar2.j = bdyVar;
                                        bwwVar2.i = bdyVar2;
                                        bwwVar2.h = borVar;
                                        bwwVar2.b = ondVar;
                                        bwwVar2.g = bocVar;
                                        bwwVar2.c = elapsedRealtime;
                                        bwwVar2.f = 3;
                                        obj = bxxVar.b(bocVar, okhVar, borVar, ondVar, bwwVar2);
                                        if (obj == oeqVar) {
                                            bdyVar3 = bdyVar;
                                            bdyVar4 = bdyVar2;
                                            borVar2 = borVar;
                                            j = elapsedRealtime;
                                            bwxVar = this;
                                            r1 = ondVar;
                                            bxyVar = (bxy) obj;
                                            if (bxyVar == null) {
                                                boolean containsValue = bxyVar.b.a.containsValue(msf.MODEL_STATUS_TIME_OUT);
                                                try {
                                                    Iterator it = bxyVar.b.a.entrySet().iterator();
                                                    while (it.hasNext()) {
                                                        Map.Entry entry = (Map.Entry) it.next();
                                                        z2 = containsValue;
                                                        try {
                                                            ((lpe) a.f()).G("[%s] %s", ((gax) entry.getKey()).name(), ((msf) entry.getValue()).name());
                                                            it = it;
                                                            containsValue = z2;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            z = z2;
                                                            try {
                                                                ((lpe) ((lpe) a.h()).i(th)).s("Failure processing onFillRequest.");
                                                                borVar2.a(bos.f);
                                                                int i5 = oiw.b;
                                                                hnd hndVar = bwxVar.l;
                                                                long i6 = ogy.i(SystemClock.elapsedRealtime() - j, oiy.c);
                                                                borVar2.d(oiw.b(i6));
                                                                if (z) {
                                                                }
                                                                oiwVar = new oiw(i6);
                                                                bwwVar2.a = null;
                                                                bwwVar2.k = null;
                                                                bwwVar2.j = null;
                                                                bwwVar2.i = null;
                                                                bwwVar2.h = null;
                                                                bwwVar2.b = null;
                                                                bwwVar2.g = null;
                                                                bwwVar2.f = 5;
                                                                if (r1.f(oiwVar, bwwVar2) == oeqVar) {
                                                                }
                                                            } catch (Throwable th2) {
                                                                int i7 = oiw.b;
                                                                hnd hndVar2 = bwxVar.l;
                                                                long i8 = ogy.i(SystemClock.elapsedRealtime() - j, oiy.c);
                                                                borVar2.d(oiw.b(i8));
                                                                if (z) {
                                                                    borVar2.a(bos.e);
                                                                    bwxVar.g(i8);
                                                                }
                                                                oiw oiwVar4 = new oiw(i8);
                                                                bwwVar2.a = th2;
                                                                bwwVar2.k = null;
                                                                bwwVar2.j = null;
                                                                bwwVar2.i = null;
                                                                bwwVar2.h = null;
                                                                bwwVar2.b = null;
                                                                bwwVar2.g = null;
                                                                bwwVar2.f = 6;
                                                                if (r1.f(oiwVar4, bwwVar2) == oeqVar) {
                                                                    return oeqVar;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
                                                    }
                                                    z2 = containsValue;
                                                    Optional d = bwxVar.c.d(absVar2, bocVar, bdyVar3, bdyVar4, bxyVar.a);
                                                    ogo.d(d, "createResponse(...)");
                                                    fillResponse = (FillResponse) ogy.e(d);
                                                    z = z2;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    z2 = containsValue;
                                                }
                                            } else {
                                                fillResponse = null;
                                                z = false;
                                            }
                                            try {
                                                if (fillResponse == null) {
                                                    borVar2.a(bos.a);
                                                } else {
                                                    borVar2.a(bos.b);
                                                }
                                                int i9 = oiw.b;
                                                hnd hndVar3 = bwxVar.l;
                                                long i10 = ogy.i(SystemClock.elapsedRealtime() - j, oiy.c);
                                                borVar2.d(oiw.b(i10));
                                                if (z) {
                                                    borVar2.a(bos.e);
                                                    bwxVar.g(i10);
                                                }
                                                oiwVar2 = new oiw(i10);
                                                bwwVar2.a = fillResponse;
                                                bwwVar2.k = null;
                                                bwwVar2.j = null;
                                                bwwVar2.i = null;
                                                bwwVar2.h = null;
                                                bwwVar2.b = null;
                                                bwwVar2.g = null;
                                                bwwVar2.f = 4;
                                                if (r1.f(oiwVar2, bwwVar2) != oeqVar) {
                                                    return oeqVar;
                                                }
                                                return fillResponse;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                ((lpe) ((lpe) a.h()).i(th)).s("Failure processing onFillRequest.");
                                                borVar2.a(bos.f);
                                                int i52 = oiw.b;
                                                hnd hndVar4 = bwxVar.l;
                                                long i62 = ogy.i(SystemClock.elapsedRealtime() - j, oiy.c);
                                                borVar2.d(oiw.b(i62));
                                                if (z) {
                                                }
                                                oiwVar = new oiw(i62);
                                                bwwVar2.a = null;
                                                bwwVar2.k = null;
                                                bwwVar2.j = null;
                                                bwwVar2.i = null;
                                                bwwVar2.h = null;
                                                bwwVar2.b = null;
                                                bwwVar2.g = null;
                                                bwwVar2.f = 5;
                                                if (r1.f(oiwVar, bwwVar2) == oeqVar) {
                                                }
                                            }
                                        } else {
                                            return oeqVar;
                                        }
                                    }
                                    i = 1;
                                    String languageTags2 = this.c.b(absVar2).toLanguageTags();
                                    ogo.d(languageTags2, "toLanguageTags(...)");
                                    bocVar = new boc(UUID.randomUUID().toString(), longValue, b, boqVar, (bqi) obj2, i, languageTags2, c);
                                    borVar.b(bocVar);
                                    bxx bxxVar2 = this.b;
                                    okh okhVar2 = this.g;
                                    bwwVar2.a = this;
                                    bwwVar2.k = absVar2;
                                    bwwVar2.j = bdyVar;
                                    bwwVar2.i = bdyVar2;
                                    bwwVar2.h = borVar;
                                    bwwVar2.b = ondVar;
                                    bwwVar2.g = bocVar;
                                    bwwVar2.c = elapsedRealtime;
                                    bwwVar2.f = 3;
                                    obj = bxxVar2.b(bocVar, okhVar2, borVar, ondVar, bwwVar2);
                                    if (obj == oeqVar) {
                                    }
                                }
                            }
                            borVar.a(bos.d);
                            borVar.a(bos.b);
                            ((lpe) a.f()).s("Request is invalid");
                            int i11 = oiw.b;
                            long i12 = ogy.i(SystemClock.elapsedRealtime() - elapsedRealtime, oiy.c);
                            borVar.d(oiw.b(i12));
                            oiw oiwVar5 = new oiw(i12);
                            bwwVar2.f = 2;
                            if (ondVar.f(oiwVar5, bwwVar2) != oeqVar) {
                                return null;
                            }
                            return oeqVar;
                        } catch (Throwable th5) {
                            th = th5;
                            borVar2 = borVar;
                            j = elapsedRealtime;
                            z = false;
                            bwxVar = this;
                            r1 = ondVar;
                            ((lpe) ((lpe) a.h()).i(th)).s("Failure processing onFillRequest.");
                            borVar2.a(bos.f);
                            int i522 = oiw.b;
                            hnd hndVar42 = bwxVar.l;
                            long i622 = ogy.i(SystemClock.elapsedRealtime() - j, oiy.c);
                            borVar2.d(oiw.b(i622));
                            if (z) {
                                borVar2.a(bos.e);
                                bwxVar.g(i622);
                            }
                            oiwVar = new oiw(i622);
                            bwwVar2.a = null;
                            bwwVar2.k = null;
                            bwwVar2.j = null;
                            bwwVar2.i = null;
                            bwwVar2.h = null;
                            bwwVar2.b = null;
                            bwwVar2.g = null;
                            bwwVar2.f = 5;
                            if (r1.f(oiwVar, bwwVar2) == oeqVar) {
                                return null;
                            }
                            return oeqVar;
                        }
                    case 1:
                        obr.k(obj);
                        return null;
                    case 2:
                        obr.k(obj);
                        return null;
                    case 3:
                        j = bwwVar2.c;
                        boc bocVar2 = bwwVar2.g;
                        r1 = bwwVar2.b;
                        borVar2 = bwwVar2.h;
                        bdyVar4 = bwwVar2.i;
                        bdyVar3 = bwwVar2.j;
                        abs absVar3 = bwwVar2.k;
                        bwxVar = (bwx) bwwVar2.a;
                        try {
                            obr.k(obj);
                            bocVar = bocVar2;
                            absVar2 = absVar3;
                            r1 = r1;
                            bxyVar = (bxy) obj;
                            if (bxyVar == null) {
                            }
                            if (fillResponse == null) {
                            }
                            int i92 = oiw.b;
                            hnd hndVar32 = bwxVar.l;
                            long i102 = ogy.i(SystemClock.elapsedRealtime() - j, oiy.c);
                            borVar2.d(oiw.b(i102));
                            if (z) {
                            }
                            oiwVar2 = new oiw(i102);
                            bwwVar2.a = fillResponse;
                            bwwVar2.k = null;
                            bwwVar2.j = null;
                            bwwVar2.i = null;
                            bwwVar2.h = null;
                            bwwVar2.b = null;
                            bwwVar2.g = null;
                            bwwVar2.f = 4;
                            if (r1.f(oiwVar2, bwwVar2) != oeqVar) {
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            z = false;
                            ((lpe) ((lpe) a.h()).i(th)).s("Failure processing onFillRequest.");
                            borVar2.a(bos.f);
                            int i5222 = oiw.b;
                            hnd hndVar422 = bwxVar.l;
                            long i6222 = ogy.i(SystemClock.elapsedRealtime() - j, oiy.c);
                            borVar2.d(oiw.b(i6222));
                            if (z) {
                            }
                            oiwVar = new oiw(i6222);
                            bwwVar2.a = null;
                            bwwVar2.k = null;
                            bwwVar2.j = null;
                            bwwVar2.i = null;
                            bwwVar2.h = null;
                            bwwVar2.b = null;
                            bwwVar2.g = null;
                            bwwVar2.f = 5;
                            if (r1.f(oiwVar, bwwVar2) == oeqVar) {
                            }
                        }
                        break;
                    case 4:
                        FillResponse fillResponse2 = (FillResponse) bwwVar2.a;
                        obr.k(obj);
                        return fillResponse2;
                    case Barcode.PRODUCT /* 5 */:
                        obr.k(obj);
                        return null;
                    case Barcode.SMS /* 6 */:
                        Throwable th7 = (Throwable) bwwVar2.a;
                        obr.k(obj);
                        throw th7;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        bwwVar = new bww(this, oeiVar);
        bwwVar2 = bwwVar;
        Object obj3 = bwwVar2.d;
        oeq oeqVar2 = oeq.a;
        switch (bwwVar2.f) {
        }
    }
}
