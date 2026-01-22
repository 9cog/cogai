package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.Instant;
import j$.util.concurrent.ConcurrentHashMap;
/* compiled from: PG */
/* renamed from: gmh  reason: default package */
/* loaded from: classes.dex */
public final class gmh implements jpp {
    private static final lph b = fmb.a;
    final ConcurrentHashMap a = new ConcurrentHashMap();
    private final egr c;
    private final fqf d;

    public gmh(egr egrVar, fqf fqfVar) {
        this.d = fqfVar;
        this.c = egrVar;
    }

    private final void g(gmg gmgVar) {
        mns createBuilder = bgk.a.createBuilder();
        int C = a.C(gmgVar.h);
        int i = 1;
        if (C == 0) {
            C = 1;
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bgk bgkVar = (bgk) mnzVar;
        bgkVar.c = C - 1;
        bgkVar.b |= 1;
        int i2 = gmgVar.f;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        bgk bgkVar2 = (bgk) createBuilder.b;
        bgkVar2.b |= 32;
        bgkVar2.h = i2;
        mxu b2 = mxu.b(gmgVar.d);
        if (b2 == null) {
            b2 = mxu.UNKNOWN;
        }
        switch (b2.ordinal()) {
            case 0:
                break;
            case 1:
                i = 2;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 5;
                break;
            case Barcode.PRODUCT /* 5 */:
                i = 8;
                break;
            case Barcode.SMS /* 6 */:
                i = 6;
                break;
            case Barcode.TEXT /* 7 */:
                i = 7;
                break;
            case 8:
                i = 10;
                break;
            case Barcode.WIFI /* 9 */:
                i = 11;
                break;
            case Barcode.GEO /* 10 */:
                i = 12;
                break;
            default:
                throw new AssertionError("Invalid application domain.");
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        bgk bgkVar3 = (bgk) mnzVar2;
        bgkVar3.e = i - 1;
        bgkVar3.b |= 4;
        String str = gmgVar.e;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        bgk bgkVar4 = (bgk) mnzVar3;
        str.getClass();
        bgkVar4.b = 8 | bgkVar4.b;
        bgkVar4.f = str;
        myf b3 = myf.b(gmgVar.g);
        if (b3 == null) {
            b3 = myf.ERRORTYPE_UNKNOWN;
        }
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        egr egrVar = this.c;
        bgk bgkVar5 = (bgk) createBuilder.b;
        bgkVar5.d = b3.n;
        bgkVar5.b |= 2;
        egrVar.j((bgk) createBuilder.m());
    }

    private static final int h(gmg gmgVar) {
        try {
            long epochMilli = Instant.now().minusMillis(gmgVar.c).toEpochMilli();
            int i = (int) epochMilli;
            if (epochMilli != i) {
                throw new ArithmeticException();
            }
            return i;
        } catch (IllegalArgumentException e) {
            ((lpe) ((lpe) ((lpe) b.g()).i(e)).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/CheckRecognitionSupportWestWorldMetricsLogger", "calLatencyToInt", (char) 171, "CheckRecognitionSupportWestWorldMetricsLogger.java")).s("Latency too large.");
            return -1;
        }
    }

    @Override // defpackage.jpp
    public final void a(String str, myf myfVar) {
        if (!this.a.containsKey(str)) {
            ((lpe) ((lpe) b.g()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/CheckRecognitionSupportWestWorldMetricsLogger", "onEndCheckRecognitionSupport", 126, "CheckRecognitionSupportWestWorldMetricsLogger.java")).s("CheckRecognitionSupport duplicate end event, ignore to log information.");
            return;
        }
        gmg gmgVar = (gmg) this.a.get(str);
        mns builder = gmgVar.toBuilder();
        if (!builder.b.isMutable()) {
            builder.o();
        }
        gmg gmgVar2 = (gmg) builder.b;
        gmgVar2.h = 1;
        gmgVar2.b |= 64;
        int h = h(gmgVar);
        if (!builder.b.isMutable()) {
            builder.o();
        }
        mnz mnzVar = builder.b;
        gmg gmgVar3 = (gmg) mnzVar;
        gmgVar3.b |= 16;
        gmgVar3.f = h;
        if (!mnzVar.isMutable()) {
            builder.o();
        }
        gmg gmgVar4 = (gmg) builder.b;
        gmgVar4.g = myfVar.n;
        gmgVar4.b |= 32;
        gmg gmgVar5 = (gmg) builder.m();
        ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/CheckRecognitionSupportWestWorldMetricsLogger", "onEndCheckRecognitionSupport", 141, "CheckRecognitionSupportWestWorldMetricsLogger.java")).v("onEndCheckRecognitionSupport error: %s", gmgVar5);
        this.a.remove(str);
        g(gmgVar5);
    }

    @Override // defpackage.jpp
    public final void b(String str) {
        if (!this.a.containsKey(str)) {
            ((lpe) ((lpe) b.g()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/CheckRecognitionSupportWestWorldMetricsLogger", "onEndCheckRecognitionSupport", 103, "CheckRecognitionSupportWestWorldMetricsLogger.java")).s("CheckRecognitionSupport duplicate end event, ignore to log information.");
            return;
        }
        gmg gmgVar = (gmg) this.a.get(str);
        mns builder = gmgVar.toBuilder();
        if (!builder.b.isMutable()) {
            builder.o();
        }
        gmg gmgVar2 = (gmg) builder.b;
        gmgVar2.h = 2;
        gmgVar2.b |= 64;
        int h = h(gmgVar);
        if (!builder.b.isMutable()) {
            builder.o();
        }
        gmg gmgVar3 = (gmg) builder.b;
        gmgVar3.b |= 16;
        gmgVar3.f = h;
        gmg gmgVar4 = (gmg) builder.m();
        ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/CheckRecognitionSupportWestWorldMetricsLogger", "onEndCheckRecognitionSupport", 117, "CheckRecognitionSupportWestWorldMetricsLogger.java")).v("onEndCheckRecognitionSupport success: %s", gmgVar4);
        this.a.remove(str);
        g(gmgVar4);
    }

    @Override // defpackage.jpp
    public final void e(String str, mxu mxuVar, String str2) {
        if (true != this.d.c(str2)) {
            str2 = "UNKNOWN";
        }
        ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/CheckRecognitionSupportWestWorldMetricsLogger", "onStartCheckRecognitionSupport", 58, "CheckRecognitionSupportWestWorldMetricsLogger.java")).v("onStartCheckRecognitionSupport(): callingPackageName: %s", str2);
        mns createBuilder = gmg.a.createBuilder();
        long epochMilli = Instant.now().toEpochMilli();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        gmg gmgVar = (gmg) mnzVar;
        gmgVar.b = 1 | gmgVar.b;
        gmgVar.c = epochMilli;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        gmg gmgVar2 = (gmg) mnzVar2;
        gmgVar2.d = mxuVar.m;
        gmgVar2.b |= 4;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        gmg gmgVar3 = (gmg) createBuilder.b;
        str2.getClass();
        gmgVar3.b |= 8;
        gmgVar3.e = str2;
        this.a.put(str, (gmg) createBuilder.m());
    }

    @Override // defpackage.jpp
    public final void c() {
    }

    @Override // defpackage.jpp
    public final void d() {
    }

    @Override // defpackage.jpp
    public final void f() {
    }
}
