package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: gmx  reason: default package */
/* loaded from: classes.dex */
public final class gmx implements jrf {
    private static final lph a = fmb.a;
    private final egr b;
    private mns c;
    private final fqf d;

    public gmx(egr egrVar, fqf fqfVar) {
        this.d = fqfVar;
        this.b = egrVar;
    }

    private final void l() {
        mns createBuilder = bhs.a.createBuilder();
        int C = a.C(((gmw) this.c.b).m);
        int i = 1;
        if (C == 0) {
            C = 1;
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bhs bhsVar = (bhs) mnzVar;
        bhsVar.c = C - 1;
        bhsVar.b |= 1;
        myf b = myf.b(((gmw) this.c.b).l);
        if (b == null) {
            b = myf.ERRORTYPE_UNKNOWN;
        }
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        bhs bhsVar2 = (bhs) mnzVar2;
        bhsVar2.d = b.n;
        bhsVar2.b |= 2;
        int B = a.B(((gmw) this.c.b).n);
        if (B != 0) {
            i = B;
        }
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        bhs bhsVar3 = (bhs) mnzVar3;
        bhsVar3.e = i - 1;
        bhsVar3.b |= 4;
        String str = ((gmw) this.c.b).k;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        bhs bhsVar4 = (bhs) mnzVar4;
        str.getClass();
        bhsVar4.b |= 8;
        bhsVar4.f = str;
        String str2 = ((gmw) this.c.b).o;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        bhs bhsVar5 = (bhs) mnzVar5;
        str2.getClass();
        bhsVar5.b |= 16;
        bhsVar5.g = str2;
        int i2 = ((gmw) this.c.b).p;
        if (!mnzVar5.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar6 = createBuilder.b;
        bhs bhsVar6 = (bhs) mnzVar6;
        bhsVar6.b |= 32;
        bhsVar6.h = i2;
        int i3 = ((gmw) this.c.b).d;
        if (!mnzVar6.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar7 = createBuilder.b;
        bhs bhsVar7 = (bhs) mnzVar7;
        bhsVar7.b |= 64;
        bhsVar7.i = i3;
        int i4 = ((gmw) this.c.b).f;
        if (!mnzVar7.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar8 = createBuilder.b;
        bhs bhsVar8 = (bhs) mnzVar8;
        bhsVar8.b |= 128;
        bhsVar8.j = i4;
        int i5 = ((gmw) this.c.b).h;
        if (!mnzVar8.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar9 = createBuilder.b;
        bhs bhsVar9 = (bhs) mnzVar9;
        bhsVar9.b |= 256;
        bhsVar9.k = i5;
        int i6 = ((gmw) this.c.b).j;
        if (!mnzVar9.isMutable()) {
            createBuilder.o();
        }
        egr egrVar = this.b;
        bhs bhsVar10 = (bhs) createBuilder.b;
        bhsVar10.b |= 512;
        bhsVar10.l = i6;
        egrVar.R((bhs) createBuilder.m());
    }

    private static final int m(long j) {
        try {
            long epochMilli = Instant.now().minusMillis(j).toEpochMilli();
            int i = (int) epochMilli;
            if (epochMilli != i) {
                throw new ArithmeticException();
            }
            return i;
        } catch (IllegalArgumentException e) {
            ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "calLatencyToInt", (char) 247, "TriggerModelDownloadWestworldLogger.java")).s("Latency too large.");
            return -1;
        }
    }

    @Override // defpackage.jrf
    public final void a() {
        mns mnsVar = this.c;
        gmw gmwVar = (gmw) mnsVar.b;
        int C = a.C(gmwVar.m);
        if (C != 0 && C != 1) {
            ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onEndTriggerModelDownload", 155, "TriggerModelDownloadWestworldLogger.java")).s("TriggerModelDownload duplicate end event, ignore to log information.");
            return;
        }
        int m = m(gmwVar.c);
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        mnz mnzVar = mnsVar.b;
        gmw gmwVar2 = (gmw) mnzVar;
        gmwVar2.b |= 2;
        gmwVar2.d = m;
        if (!mnzVar.isMutable()) {
            mnsVar.o();
        }
        gmw gmwVar3 = (gmw) mnsVar.b;
        gmwVar3.m = 1;
        gmwVar3.b |= 2048;
        this.c = mnsVar;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onEndTriggerModelDownload", 163, "TriggerModelDownloadWestworldLogger.java")).t("onEndTriggerModelDownload(): success timestamp: %s", ((gmw) this.c.b).d);
        l();
    }

    @Override // defpackage.jrf
    public final void b(myf myfVar) {
        mns mnsVar = this.c;
        gmw gmwVar = (gmw) mnsVar.b;
        int C = a.C(gmwVar.m);
        if (C != 0 && C != 1) {
            ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onEndTriggerModelDownload", 173, "TriggerModelDownloadWestworldLogger.java")).s("TriggerModelDownload duplicate end event, ignore to log information.");
            return;
        }
        int m = m(gmwVar.c);
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        mnz mnzVar = mnsVar.b;
        gmw gmwVar2 = (gmw) mnzVar;
        gmwVar2.b |= 2;
        gmwVar2.d = m;
        if (!mnzVar.isMutable()) {
            mnsVar.o();
        }
        mnz mnzVar2 = mnsVar.b;
        gmw gmwVar3 = (gmw) mnzVar2;
        gmwVar3.m = 2;
        gmwVar3.b |= 2048;
        if (!mnzVar2.isMutable()) {
            mnsVar.o();
        }
        gmw gmwVar4 = (gmw) mnsVar.b;
        gmwVar4.l = myfVar.n;
        gmwVar4.b |= 1024;
        this.c = mnsVar;
        lph lphVar = a;
        lpe lpeVar = (lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onEndTriggerModelDownload", 183, "TriggerModelDownloadWestworldLogger.java");
        gmw gmwVar5 = (gmw) this.c.b;
        myf b = myf.b(gmwVar5.l);
        if (b == null) {
            b = myf.ERRORTYPE_UNKNOWN;
        }
        lpeVar.E("onEndTriggerModelDownload(): errorType: %s timestamp: %s", b, gmwVar5.d);
        switch (myfVar.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case Barcode.PRODUCT /* 5 */:
            case Barcode.GEO /* 10 */:
            case Barcode.CALENDAR_EVENT /* 11 */:
            case Barcode.DRIVER_LICENSE /* 12 */:
                break;
            case Barcode.SMS /* 6 */:
                mns mnsVar2 = this.c;
                int m2 = m(((gmw) mnsVar2.b).e);
                if (!mnsVar2.b.isMutable()) {
                    mnsVar2.o();
                }
                gmw gmwVar6 = (gmw) mnsVar2.b;
                gmwVar6.b |= 8;
                gmwVar6.f = m2;
                this.c = mnsVar2;
                break;
            case Barcode.TEXT /* 7 */:
                mns mnsVar3 = this.c;
                int m3 = m(((gmw) mnsVar3.b).i);
                if (!mnsVar3.b.isMutable()) {
                    mnsVar3.o();
                }
                gmw gmwVar7 = (gmw) mnsVar3.b;
                gmwVar7.b |= 128;
                gmwVar7.j = m3;
                this.c = mnsVar3;
                break;
            case 8:
            case Barcode.WIFI /* 9 */:
                mns mnsVar4 = this.c;
                int m4 = m(((gmw) mnsVar4.b).g);
                if (!mnsVar4.b.isMutable()) {
                    mnsVar4.o();
                }
                gmw gmwVar8 = (gmw) mnsVar4.b;
                gmwVar8.b |= 32;
                gmwVar8.h = m4;
                this.c = mnsVar4;
                break;
            default:
                ((lpe) ((lpe) lphVar.g()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onEndTriggerModelDownload", 216, "TriggerModelDownloadWestworldLogger.java")).v("Invalid ERRORTYPE! Not found: %s", myfVar.name());
                break;
        }
        l();
    }

    @Override // defpackage.jrf
    public final void c() {
        mns mnsVar = this.c;
        int m = m(((gmw) mnsVar.b).g);
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        gmw gmwVar = (gmw) mnsVar.b;
        gmwVar.b |= 32;
        gmwVar.h = m;
        this.c = mnsVar;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onGrpcExecutionComplete", 114, "TriggerModelDownloadWestworldLogger.java")).t("onGrpcExecutionComplete(): GRPC complete: %s", ((gmw) this.c.b).h);
    }

    @Override // defpackage.jrf
    public final void d(String str, int i) {
        mns mnsVar = this.c;
        int m = m(((gmw) mnsVar.b).e);
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        mnz mnzVar = mnsVar.b;
        gmw gmwVar = (gmw) mnzVar;
        gmwVar.b |= 8;
        gmwVar.f = m;
        if (!mnzVar.isMutable()) {
            mnsVar.o();
        }
        mnz mnzVar2 = mnsVar.b;
        gmw gmwVar2 = (gmw) mnzVar2;
        str.getClass();
        gmwVar2.b |= 8192;
        gmwVar2.o = str;
        if (!mnzVar2.isMutable()) {
            mnsVar.o();
        }
        gmw gmwVar3 = (gmw) mnsVar.b;
        gmwVar3.b |= 16384;
        gmwVar3.p = i;
        this.c = mnsVar;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onMatchingPackFound", 82, "TriggerModelDownloadWestworldLogger.java")).K("onCheckMatchingPackFound(): LP match found: %s, locale: %s, version: %s", Integer.valueOf(((gmw) this.c.b).f), str, Integer.valueOf(i));
    }

    @Override // defpackage.jrf
    public final void f(bjs bjsVar) {
        mns mnsVar = this.c;
        int m = m(((gmw) mnsVar.b).i);
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        gmw gmwVar = (gmw) mnsVar.b;
        gmwVar.b |= 128;
        gmwVar.j = m;
        int ordinal = bjsVar.ordinal();
        int i = 2;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal == 4) {
                            i = 6;
                        } else {
                            throw new AssertionError("Invalid enqueue status.");
                        }
                    } else {
                        i = 5;
                    }
                } else {
                    i = 4;
                }
            } else {
                i = 3;
            }
        }
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        gmw gmwVar2 = (gmw) mnsVar.b;
        gmwVar2.n = i - 1;
        gmwVar2.b |= 4096;
        this.c = mnsVar;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onModelDownloadScheduled", 137, "TriggerModelDownloadWestworldLogger.java")).t("onEndScheduleModelDonwload(): scheduled timestamp: %s", ((gmw) this.c.b).j);
    }

    @Override // defpackage.jrf
    public final void h() {
        mns mnsVar = this.c;
        long epochMilli = Instant.now().toEpochMilli();
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        gmw gmwVar = (gmw) mnsVar.b;
        gmw gmwVar2 = gmw.a;
        gmwVar.b |= 4;
        gmwVar.e = epochMilli;
        this.c = mnsVar;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onStartCheckMatchingPack", 68, "TriggerModelDownloadWestworldLogger.java")).u("onStartCheckMatchingPack(): start timestamp: %s", ((gmw) this.c.b).e);
    }

    @Override // defpackage.jrf
    public final void i() {
        mns mnsVar = this.c;
        long epochMilli = Instant.now().toEpochMilli();
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        gmw gmwVar = (gmw) mnsVar.b;
        gmw gmwVar2 = gmw.a;
        gmwVar.b |= 16;
        gmwVar.g = epochMilli;
        this.c = mnsVar;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onStartGrpcExecution", 103, "TriggerModelDownloadWestworldLogger.java")).u("onStartGrpcExecution(): start GRPC: %s", ((gmw) this.c.b).g);
    }

    @Override // defpackage.jrf
    public final void j() {
        mns mnsVar = this.c;
        long epochMilli = Instant.now().toEpochMilli();
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        gmw gmwVar = (gmw) mnsVar.b;
        gmw gmwVar2 = gmw.a;
        gmwVar.b |= 64;
        gmwVar.i = epochMilli;
        this.c = mnsVar;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onStartScheduleModelDonwload", 124, "TriggerModelDownloadWestworldLogger.java")).u("onStartScheduleModelDonwload(): start schedule timestamp: %s", ((gmw) this.c.b).i);
    }

    @Override // defpackage.jrf
    public final void k(String str) {
        if (true != this.d.c(str)) {
            str = "UNKNOWN";
        }
        mns createBuilder = gmw.a.createBuilder();
        long epochMilli = Instant.now().toEpochMilli();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        gmw gmwVar = (gmw) mnzVar;
        gmwVar.b = 1 | gmwVar.b;
        gmwVar.c = epochMilli;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        gmw gmwVar2 = (gmw) createBuilder.b;
        str.getClass();
        gmwVar2.b |= 256;
        gmwVar2.k = str;
        this.c = createBuilder;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/TriggerModelDownloadWestworldLogger", "onStartTriggerModelDownload", 57, "TriggerModelDownloadWestworldLogger.java")).u("onStartTriggerModelDownload(): start timestamp: %s", ((gmw) this.c.b).c);
    }

    @Override // defpackage.jrf
    public final void e() {
    }

    @Override // defpackage.jrf
    public final void g() {
    }
}
