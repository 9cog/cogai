package com.google.android.libraries.assistant.soda;

import android.content.Context;
import android.os.Trace;
import com.google.android.libraries.assistant.soda.data.SodaDataProviderJni;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PG */
/* loaded from: classes.dex */
public class Soda implements hqi {
    private final String A;
    private final ndp C;
    private final AtomicBoolean b = new AtomicBoolean(false);
    private final int c;
    private final Object d;
    private final ReentrantReadWriteLock e;
    private final Lock f;
    private final Lock g;
    private long h;
    private long i;
    private boolean j;
    private map k;
    private map l;
    private boolean m;
    private hpv n;
    private mbc o;
    private hpw p;
    private maq q;
    private mar r;
    private kzi s;
    private kzi t;
    private boolean u;
    private long v;
    private int w;
    private volatile int x;
    private volatile int y;
    private final String z;
    public static final lob a = lob.m("com/google/android/libraries/assistant/soda/Soda");
    private static final ico B = new ico((byte[]) null);

    public Soda(Context context, hpw hpwVar) {
        int c = B.c();
        this.c = c;
        this.d = new Object();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.e = reentrantReadWriteLock;
        this.f = reentrantReadWriteLock.readLock();
        this.g = reentrantReadWriteLock.writeLock();
        this.j = false;
        kyi kyiVar = kyi.a;
        this.s = kyiVar;
        this.t = kyiVar;
        this.u = false;
        this.v = 0L;
        this.w = 0;
        this.C = new ndp();
        this.x = 0;
        this.y = 0;
        this.z = "addAudioBytes_id" + c;
        this.A = "addTimestampedAudioBytes_id" + c;
        hqj.a(context);
        u();
        this.p = hpwVar;
    }

    private native boolean nativeAddAudio(long j, ByteBuffer byteBuffer, long j2);

    private native boolean nativeAddTimestampedAudio(long j, ByteBuffer byteBuffer, long j2, ByteBuffer byteBuffer2, long j3);

    public static native long nativeCreateSharedResources(Object obj);

    private native void nativeDelete(long j);

    private native boolean nativeDeleteDiarizationProcessor(long j);

    public static native boolean nativeDeleteSharedResources(Object obj, long j);

    private native boolean nativeDeleteSharedResourcesIfDiarizationProcessorAbsent(long j);

    private native byte[] nativeInit(long j, byte[] bArr);

    private native boolean nativeRequiresReinitialization(long j, byte[] bArr);

    private native void nativeSetDataProvider(long j, SodaDataProviderJni sodaDataProviderJni);

    private native byte[] nativeStartCapture(long j, byte[] bArr);

    private native void nativeStopCapture(long j);

    private static mar t(String str, int i) {
        nhh nhhVar = new nhh(null, null);
        nhhVar.h(str);
        nhhVar.i(i);
        return mgb.C(Executors.newSingleThreadScheduledExecutor(nhh.j(nhhVar)));
    }

    private final void u() {
        if (this.j) {
            if (this.i == 0) {
                ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/Soda", "createNativeSoda", 1490, "Soda.java")).s("SodaSharedResources should never be NULL_PTR when provided externally.");
                this.i = nativeCreateSharedResources(this);
            }
        } else if (this.i == 0) {
            this.i = nativeCreateSharedResources(this);
            ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/Soda", "createNativeSoda", 1497, "Soda.java")).s("Creating new SodaSharedResources");
        } else {
            ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/Soda", "createNativeSoda", 1499, "Soda.java")).s("Reusing cached SodaSharedResources");
        }
        this.g.lock();
        try {
            this.h = nativeConstruct(this.i);
        } finally {
            this.g.unlock();
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [hqn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v21, types: [hqn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [hpq, java.lang.Object] */
    private final synchronized void v(boolean z) {
        this.g.lock();
        if (this.t.e() && this.t.b().b()) {
            if (this.q != null) {
                knj.E(this.t.b().a(), new hps(0), this.q);
            } else {
                ((lnz) ((lnz) a.h()).j("com/google/android/libraries/assistant/soda/Soda", "delete", 1162, "Soda.java")).s("No background executor available to tear down data provider.");
            }
        }
        long j = this.h;
        if (j != 0) {
            nativeDelete(j);
            this.h = 0L;
            if (nativeDeleteSharedResourcesIfDiarizationProcessorAbsent(this.i)) {
                this.i = 0L;
            }
            if (this.i != 0 && b() <= 0) {
                mns createBuilder = mnj.a.createBuilder();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                ((mnj) createBuilder.b).b = 3600L;
                o((mnj) createBuilder.m());
                if (z && this.s.e()) {
                    this.s.b().b();
                }
            }
        }
        this.m = false;
        this.g.unlock();
    }

    private final void w() {
        if (this.h != 0) {
            return;
        }
        throw new IllegalStateException("SODA Android is not initialized");
    }

    @Override // defpackage.hqi
    public final long a() {
        return this.i;
    }

    public final synchronized long b() {
        map mapVar = this.k;
        if (mapVar != null) {
            return mapVar.getDelay(TimeUnit.SECONDS);
        }
        return -1L;
    }

    public final synchronized long c() {
        map mapVar = this.k;
        if (mapVar != null) {
            return 3600000 - mapVar.getDelay(TimeUnit.MILLISECONDS);
        }
        return -1L;
    }

    @Override // defpackage.hqi
    public final hpw d() {
        hpw hpwVar;
        synchronized (this.d) {
            hpwVar = this.p;
        }
        return hpwVar;
    }

    @Override // defpackage.hqi
    public final man e(nbd nbdVar, final InputStream inputStream, final kzi kziVar) {
        mvf mvfVar;
        nbc nbcVar;
        boolean z;
        nbc nbcVar2;
        nbc nbcVar3;
        mbc mbcVar = this.o;
        if (mbcVar != null && !mbcVar.isDone() && !this.o.isCancelled()) {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/Soda", "startCapture", 574, "Soda.java")).s("Another SODA capture session is active. Ignoring startCapture request.");
            return mgb.H(new hqq());
        }
        if (!nbdVar.c) {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/Soda", "startCapture", 581, "Soda.java")).s("Blocking calls to Soda.startCapture with InputStream are deprecated.");
            mnu mnuVar = (mnu) nbdVar.toBuilder();
            if (!mnuVar.b.isMutable()) {
                mnuVar.o();
            }
            nbd.d((nbd) mnuVar.b);
            nbdVar = (nbd) mnuVar.m();
            this.o = new mbc();
        } else {
            this.o = null;
        }
        if (this.n == null) {
            maq maqVar = this.q;
            if (maqVar == null) {
                maqVar = t("soda-background-%d", 1);
            }
            nba nbaVar = nbdVar.d;
            if (nbaVar == null) {
                nbaVar = nba.a;
            }
            if (nbaVar.b == 1) {
                nbcVar2 = (nbc) nbaVar.c;
            } else {
                nbcVar2 = nbc.a;
            }
            mxx mxxVar = nbcVar2.e;
            if (mxxVar == null) {
                mxxVar = mxx.a;
            }
            int i = mxxVar.d;
            nba nbaVar2 = nbdVar.d;
            if (nbaVar2 == null) {
                nbaVar2 = nba.a;
            }
            if (nbaVar2.b == 1) {
                nbcVar3 = (nbc) nbaVar2.c;
            } else {
                nbcVar3 = nbc.a;
            }
            mxx mxxVar2 = nbcVar3.e;
            if (mxxVar2 == null) {
                mxxVar2 = mxx.a;
            }
            this.n = new hpv(maqVar, this, i, mxxVar2.e);
        }
        mns createBuilder = mvf.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((mvf) createBuilder.b).b = 0;
        mvf mvfVar2 = (mvf) createBuilder.m();
        if (this.b.compareAndSet(false, true)) {
            this.y = 0;
            this.x = 0;
            nba nbaVar3 = nbdVar.d;
            if (nbaVar3 == null) {
                nbaVar3 = nba.a;
            }
            if (nbaVar3.b == 1) {
                nbcVar = (nbc) nbaVar3.c;
            } else {
                nbcVar = nbc.a;
            }
            int C = a.C(nbcVar.c);
            if (C != 0 && C == 3) {
                z = true;
            } else {
                z = false;
            }
            this.u = z;
            mxx mxxVar3 = nbcVar.e;
            if (mxxVar3 == null) {
                mxxVar3 = mxx.a;
            }
            int i2 = mxxVar3.e;
            int B2 = dor.B(mxxVar3.c);
            int i3 = 2;
            if (B2 == 0) {
                B2 = 2;
            }
            int i4 = B2 - 1;
            if (i4 != 1) {
                if (i4 != 2 && i4 != 3) {
                    throw new IllegalArgumentException(String.format("Unexpected SampleFormat: %d", Integer.valueOf(i4)));
                }
                i3 = 4;
            }
            this.w = i2 * i3;
            this.v = 0L;
            this.f.lock();
            try {
                w();
                try {
                    mvfVar = (mvf) ((mns) mvf.a.createBuilder().e(nativeStartCapture(this.h, nbdVar.toByteArray()), mnl.a())).m();
                } catch (mor unused) {
                    ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/Soda", "convertToStatus", 1402, "Soda.java")).s("Failed to deserialize received bytes to com.google.rpc.Status proto");
                    mns createBuilder2 = mvf.a.createBuilder();
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar = createBuilder2.b;
                    ((mvf) mnzVar).b = 13;
                    if (!mnzVar.isMutable()) {
                        createBuilder2.o();
                    }
                    ((mvf) createBuilder2.b).c = "failed to deserialize received bytes to com.google.rpc.Status proto";
                    mvfVar = (mvf) createBuilder2.m();
                }
                if (mvfVar.b != 0) {
                    ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/Soda", "startCaptureInternal", 1377, "Soda.java")).s("Failed to start a SODA capture session");
                    n();
                    this.b.set(false);
                }
            } finally {
                this.f.unlock();
            }
        } else {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/Soda", "startCaptureInternal", 1385, "Soda.java")).s("Another SODA capture session is active. Ignoring startCapture request.");
            mns createBuilder3 = mvf.a.createBuilder();
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            mnz mnzVar2 = createBuilder3.b;
            ((mvf) mnzVar2).b = 10;
            if (!mnzVar2.isMutable()) {
                createBuilder3.o();
            }
            ((mvf) createBuilder3.b).c = "another SODA capture session is active, ignoring startCapture request";
            mvfVar = (mvf) createBuilder3.m();
        }
        if (mvfVar.b != 0) {
            return mgb.H(new hqr(mvfVar.c));
        }
        final hpv hpvVar = this.n;
        hpvVar.f = new mbc();
        synchronized (hpvVar.g) {
            hpvVar.h = hpvVar.b.b(new Callable() { // from class: hpt
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i5;
                    int i6;
                    hpv hpvVar2 = hpv.this;
                    mbc mbcVar2 = hpvVar2.f;
                    int i7 = hpvVar2.d;
                    if (i7 != 0 && (i6 = hpvVar2.e) >= 8000 && i6 <= 384000) {
                        i5 = (i7 + i7) * (i6 / 1000) * 10;
                    } else {
                        ((lnz) ((lnz) hpv.a.g()).j("com/google/android/libraries/assistant/soda/SodaAudioPusher", "getAudioReadSize", 69, "SodaAudioPusher.java")).s("Incorrect Format set");
                        i5 = 0;
                    }
                    hpv.b(hpvVar2.c, inputStream, kziVar, mbcVar2, i5);
                    return null;
                }
            });
            mgb.Q(hpvVar.h, new hpu(hpvVar), lzj.a);
        }
        mbc mbcVar2 = hpvVar.f;
        if (this.o != null) {
            try {
                ((lnz) ((lnz) a.h()).j("com/google/android/libraries/assistant/soda/Soda", "startCapture", 617, "Soda.java")).s("Blocking until capture is stopped.");
                Void r6 = (Void) this.o.get();
            } catch (InterruptedException | ExecutionException e) {
                ((lnz) ((lnz) ((lnz) a.g()).i(e)).j("com/google/android/libraries/assistant/soda/Soda", "startCapture", 620, "Soda.java")).s("Exception while waiting for stop capture.");
            }
        }
        return mbcVar2;
    }

    public final synchronized nar f(mza mzaVar) {
        hqg hqgVar;
        hqgVar = new hqg((byte[]) null);
        hqgVar.b(mzaVar);
        return g(hqgVar.a());
    }

    protected final void finalize() {
        k();
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [hpq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v32, types: [hqn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v42, types: [hqn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v17, types: [hqn, java.lang.Object] */
    @Override // defpackage.hqi
    public final synchronized nar g(hqh hqhVar) {
        Object ae;
        boolean z = true;
        if (this.m) {
            mns createBuilder = nar.a.createBuilder();
            nat natVar = nat.DOUBLE_INIT;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            nar narVar = (nar) mnzVar;
            narVar.c = natVar.o;
            narVar.b |= 1;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            nar narVar2 = (nar) createBuilder.b;
            narVar2.b |= 2;
            narVar2.d = "SODA cannot be initialized more than once.";
            return (nar) createBuilder.m();
        }
        mza mzaVar = hqhVar.a;
        kzi kziVar = kyi.a;
        myz myzVar = mzaVar.e;
        if (myzVar == null) {
            myzVar = myz.a;
        }
        myq myqVar = myzVar.p;
        if (myqVar == null) {
            myqVar = myq.a;
        }
        mnx mnxVar = mym.b;
        myqVar.c(mnxVar);
        Object k = myqVar.i.k(mnxVar.d);
        if (k == null) {
            ae = mnxVar.b;
        } else {
            ae = mnxVar.ae(k);
        }
        int C = a.C(((mym) ae).d);
        if (C != 0 && C == 3 && !this.j) {
            ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/Soda", "initSodaWithParams", 333, "Soda.java")).s("Diarization session is being resumed - cancelling timeout.");
            kziVar = kzi.h(Long.valueOf(c()));
            mns createBuilder2 = mnj.a.createBuilder();
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            ((mnj) createBuilder2.b).b = -1L;
            o((mnj) createBuilder2.m());
        }
        this.g.lock();
        if (this.h == 0) {
            u();
        }
        w();
        kzi kziVar2 = hqhVar.c;
        this.t = kziVar2;
        if (kziVar2.e()) {
            if (this.t.b().d()) {
                if (this.q != null) {
                    knj.E(this.t.b().e(), new hps(1), this.q);
                } else {
                    ((lnz) ((lnz) a.h()).j("com/google/android/libraries/assistant/soda/Soda", "initSodaWithParams", 403, "Soda.java")).s("No background executor available to set up data provider.");
                }
            }
            nativeSetDataProvider(this.h, new SodaDataProviderJni(hqhVar.c.b()));
        }
        byte[] nativeInit = nativeInit(this.h, mzaVar.toByteArray());
        this.g.unlock();
        if (nativeInit == null) {
            k();
            mns createBuilder3 = nar.a.createBuilder();
            nat natVar2 = nat.UNDEFINED_BEHAVIOR;
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            mnz mnzVar2 = createBuilder3.b;
            nar narVar3 = (nar) mnzVar2;
            narVar3.c = natVar2.o;
            narVar3.b |= 1;
            if (!mnzVar2.isMutable()) {
                createBuilder3.o();
            }
            nar narVar4 = (nar) createBuilder3.b;
            narVar4.b |= 2;
            narVar4.d = "Unable to parse ConfigResult:  Serialized ConfigResult is null.";
            return (nar) createBuilder3.m();
        }
        try {
            nar narVar5 = (nar) ((mns) nar.a.createBuilder().e(nativeInit, mnl.a())).m();
            nat b = nat.b(narVar5.c);
            if (b == null) {
                b = nat.NO_ERROR;
            }
            if (b != nat.NO_ERROR) {
                z = false;
            }
            this.m = z;
            if (kziVar.e()) {
                if (z) {
                    if (this.s.e()) {
                        this.s.b().c(((Long) kziVar.b()).longValue());
                    }
                } else {
                    ((lnz) ((lnz) a.h()).j("com/google/android/libraries/assistant/soda/Soda", "initSodaWithParams", 453, "Soda.java")).s("Resume failed. Deleting soda to ensure processor cached.");
                    v(false);
                }
            }
            return narVar5;
        } catch (mor unused) {
            k();
            mns createBuilder4 = nar.a.createBuilder();
            nat natVar3 = nat.UNDEFINED_BEHAVIOR;
            if (!createBuilder4.b.isMutable()) {
                createBuilder4.o();
            }
            mnz mnzVar3 = createBuilder4.b;
            nar narVar6 = (nar) mnzVar3;
            narVar6.c = natVar3.o;
            narVar6.b |= 1;
            if (!mnzVar3.isMutable()) {
                createBuilder4.o();
            }
            nar narVar7 = (nar) createBuilder4.b;
            narVar7.b |= 2;
            narVar7.d = "Unable to parse ConfigResult: InvalidProtocolBufferException";
            return (nar) createBuilder4.m();
        }
    }

    public final void h(ByteBuffer byteBuffer, int i) {
        if (this.u) {
            ((lnz) ((lnz) ((lnz) a.g()).g(30, TimeUnit.SECONDS)).j("com/google/android/libraries/assistant/soda/Soda", "addAudio", 946, "Soda.java")).s("Client explicitly committed to provide timestamps, but called addAudio instead of addTimestampedAudio. Proceeding with fake timestamps.");
            ndp ndpVar = this.C;
            Object obj = ndpVar.a;
            if (obj != null && ((ByteBuffer) obj).capacity() >= 16) {
                ((ByteBuffer) ndpVar.a).clear();
            } else {
                ndpVar.a = ByteBuffer.allocateDirect(16);
            }
            Object obj2 = ndpVar.a;
            ByteBuffer byteBuffer2 = (ByteBuffer) obj2;
            byteBuffer2.putLong(Long.reverseBytes(this.v));
            byteBuffer2.putLong(0L);
            int capacity = byteBuffer2.capacity();
            this.f.lock();
            try {
                w();
                this.v += i / this.w;
                if (nativeAddTimestampedAudio(this.h, byteBuffer, i, (ByteBuffer) obj2, capacity)) {
                    this.y += i;
                }
                this.f.unlock();
                if (Trace.isEnabled()) {
                    wr.m(this.A, this.y);
                }
                this.v += i / this.w;
                return;
            } finally {
            }
        }
        this.f.lock();
        try {
            w();
            if (nativeAddAudio(this.h, byteBuffer, i)) {
                this.x += i;
            } else {
                ((lnz) ((lnz) ((lnz) a.h()).g(1, TimeUnit.SECONDS)).j("com/google/android/libraries/assistant/soda/Soda", "addAudio", 964, "Soda.java")).s("Failed to add audio to SODA.");
            }
            this.f.unlock();
            if (Trace.isEnabled()) {
                wr.m(this.z, this.x);
            }
        } finally {
        }
    }

    protected void handleShutdown() {
        synchronized (this.d) {
            hpw hpwVar = this.p;
            if (hpwVar != null) {
                hpwVar.a();
            }
        }
    }

    protected void handleSodaEvent(byte[] bArr) {
        int i;
        synchronized (this.d) {
            mnu mnuVar = (mnu) ((mnu) naa.a.createBuilder()).e(bArr, mnl.a());
            if (this.p != null) {
                mzz mzzVar = ((naa) mnuVar.b).d;
                if (mzzVar == null) {
                    mzzVar = mzz.a;
                }
                int E = dor.E(mzzVar.d);
                if (E != 0 && E == 4) {
                    hpw hpwVar = this.p;
                    mzz mzzVar2 = ((naa) mnuVar.b).d;
                    if (mzzVar2 == null) {
                        mzzVar2 = mzz.a;
                    }
                    mns createBuilder = myg.a.createBuilder();
                    int i2 = mzzVar2.b;
                    if (i2 == 1) {
                        mzk mzkVar = (mzk) mzzVar2.c;
                        if (mzkVar.c.size() > 0) {
                            String str = (String) mzkVar.c.get(0);
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            myg mygVar = (myg) createBuilder.b;
                            str.getClass();
                            mygVar.c |= 2;
                            mygVar.f = str;
                        }
                        i = 3;
                        if ((mzkVar.b & 32) != 0) {
                            nad nadVar = mzkVar.e;
                            if (nadVar == null) {
                                nadVar = nad.a;
                            }
                            String str2 = nadVar.b;
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            myg mygVar2 = (myg) createBuilder.b;
                            str2.getClass();
                            mygVar2.c |= 4;
                            mygVar2.g = str2;
                        }
                    } else if (i2 == 4) {
                        mzy mzyVar = (mzy) mzzVar2.c;
                        if (mzyVar.c.size() > 0) {
                            String str3 = (String) mzyVar.c.get(0);
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            myg mygVar3 = (myg) createBuilder.b;
                            str3.getClass();
                            mygVar3.c |= 2;
                            mygVar3.f = str3;
                        }
                        if ((mzyVar.b & 16) != 0) {
                            nad nadVar2 = mzyVar.d;
                            if (nadVar2 == null) {
                                nadVar2 = nad.a;
                            }
                            String str4 = nadVar2.b;
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            myg mygVar4 = (myg) createBuilder.b;
                            str4.getClass();
                            mygVar4.c |= 4;
                            mygVar4.g = str4;
                        }
                        i = 2;
                    } else {
                        i = 1;
                    }
                    for (mzu mzuVar : mzzVar2.e) {
                        mns createBuilder2 = nay.a.createBuilder();
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        nay nayVar = (nay) createBuilder2.b;
                        nayVar.c = i - 1;
                        nayVar.b |= 1;
                        mxz mxzVar = mzuVar.b;
                        if (mxzVar == null) {
                            mxzVar = mxz.a;
                        }
                        mns createBuilder3 = myh.a.createBuilder();
                        int i3 = mxzVar.b;
                        if (i3 == 9) {
                            myj b = myj.b(((Integer) mxzVar.c).intValue());
                            if (b == null) {
                                b = myj.QP_UNKNOWN;
                            }
                            if (!createBuilder3.b.isMutable()) {
                                createBuilder3.o();
                            }
                            myh myhVar = (myh) createBuilder3.b;
                            myhVar.c = Integer.valueOf(b.p);
                            myhVar.b = 1;
                        } else if (i3 == 8) {
                            String str5 = (String) mxzVar.c;
                            if (!createBuilder3.b.isMutable()) {
                                createBuilder3.o();
                            }
                            myh myhVar2 = (myh) createBuilder3.b;
                            str5.getClass();
                            myhVar2.b = 2;
                            myhVar2.c = str5;
                        }
                        myh myhVar3 = (myh) createBuilder3.m();
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        nay nayVar2 = (nay) createBuilder2.b;
                        myhVar3.getClass();
                        nayVar2.d = myhVar3;
                        nayVar2.b |= 4;
                        createBuilder.af((nay) createBuilder2.m());
                    }
                    String str6 = ((naa) mnuVar.b).g;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    myg mygVar5 = (myg) createBuilder.b;
                    str6.getClass();
                    mygVar5.c |= 1;
                    mygVar5.d = str6;
                    mnuVar.as(myg.b, (myg) createBuilder.m());
                    hpwVar.b((naa) mnuVar.m());
                }
                naa naaVar = (naa) mnuVar.b;
                if ((naaVar.b & 1) != 0) {
                    mzp mzpVar = naaVar.c;
                    if (mzpVar == null) {
                        mzpVar = mzp.b;
                    }
                    if (mzpVar.f.size() > 0) {
                        hpw hpwVar2 = this.p;
                        mns createBuilder4 = myg.a.createBuilder();
                        mzp mzpVar2 = ((naa) mnuVar.b).c;
                        if (mzpVar2 == null) {
                            mzpVar2 = mzp.b;
                        }
                        if ((mzpVar2.c & 1) != 0) {
                            mzn mznVar = mzpVar2.d;
                            if (mznVar == null) {
                                mznVar = mzn.a;
                            }
                            String str7 = mznVar.b;
                            if (!createBuilder4.b.isMutable()) {
                                createBuilder4.o();
                            }
                            myg mygVar6 = (myg) createBuilder4.b;
                            str7.getClass();
                            mygVar6.c |= 2;
                            mygVar6.f = str7;
                        }
                        if ((mzpVar2.c & 4) != 0) {
                            nad nadVar3 = mzpVar2.e;
                            if (nadVar3 == null) {
                                nadVar3 = nad.a;
                            }
                            String str8 = nadVar3.b;
                            if (!createBuilder4.b.isMutable()) {
                                createBuilder4.o();
                            }
                            myg mygVar7 = (myg) createBuilder4.b;
                            str8.getClass();
                            mygVar7.c |= 4;
                            mygVar7.g = str8;
                        }
                        for (myj myjVar : new moh(mzpVar2.f, mzp.a)) {
                            mns createBuilder5 = nay.a.createBuilder();
                            if (!createBuilder5.b.isMutable()) {
                                createBuilder5.o();
                            }
                            nay nayVar3 = (nay) createBuilder5.b;
                            nayVar3.c = 2;
                            nayVar3.b |= 1;
                            mns createBuilder6 = myh.a.createBuilder();
                            if (!createBuilder6.b.isMutable()) {
                                createBuilder6.o();
                            }
                            myh myhVar4 = (myh) createBuilder6.b;
                            myhVar4.c = Integer.valueOf(myjVar.p);
                            myhVar4.b = 1;
                            myh myhVar5 = (myh) createBuilder6.m();
                            if (!createBuilder5.b.isMutable()) {
                                createBuilder5.o();
                            }
                            nay nayVar4 = (nay) createBuilder5.b;
                            myhVar5.getClass();
                            nayVar4.d = myhVar5;
                            nayVar4.b |= 4;
                            createBuilder4.af((nay) createBuilder5.m());
                        }
                        if (!createBuilder4.b.isMutable()) {
                            createBuilder4.o();
                        }
                        myg mygVar8 = (myg) createBuilder4.b;
                        mygVar8.c = 8 | mygVar8.c;
                        mygVar8.h = true;
                        mnuVar.as(myg.b, (myg) createBuilder4.m());
                        hpwVar2.b((naa) mnuVar.m());
                    }
                }
                this.p.b((naa) mnuVar.m());
            }
        }
    }

    protected void handleStart() {
        synchronized (this.d) {
            hpw hpwVar = this.p;
            if (hpwVar != null) {
                hpwVar.c();
            }
        }
    }

    protected void handleStop(int i) {
        hqk hqkVar;
        this.b.set(false);
        synchronized (this.d) {
            hpw hpwVar = this.p;
            if (hpwVar != null) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                hqkVar = hqk.UNKNOWN;
                            } else {
                                hqkVar = hqk.HOTWORD_TIMEOUT;
                            }
                        } else {
                            hqkVar = hqk.ERROR;
                        }
                    } else {
                        hqkVar = hqk.MIC_END_OF_DATA;
                    }
                } else {
                    hqkVar = hqk.STOP_CALLED;
                }
                hpwVar.d(hqkVar);
            }
        }
        mbc mbcVar = this.o;
        if (mbcVar != null) {
            mbcVar.d(null);
        }
    }

    @Override // defpackage.hqi
    public final synchronized void i() {
        map mapVar = this.l;
        if (mapVar != null) {
            mapVar.cancel(false);
            this.l = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [hpq, java.lang.Object] */
    public final synchronized void j(nav navVar) {
        boolean z;
        if (!this.j) {
            lob lobVar = a;
            ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/assistant/soda/Soda", "clearDiarizationCache", 1281, "Soda.java")).v("#clearDiarizationCache: %s", navVar);
            if (this.i == 0) {
                ((lnz) ((lnz) lobVar.h()).j("com/google/android/libraries/assistant/soda/Soda", "clearDiarizationCache", 1284, "Soda.java")).s("SodaSharedResources is already NULL_PTR, nothing to delete.");
                return;
            }
            map mapVar = this.l;
            if (mapVar != null && mapVar.getDelay(TimeUnit.SECONDS) > 0) {
                i();
                ((lnz) ((lnz) lobVar.h()).j("com/google/android/libraries/assistant/soda/Soda", "clearDiarizationCache", 1297, "Soda.java")).s("Deleting soda early to force caching.");
                k();
            }
            long c = c();
            mns createBuilder = mnj.a.createBuilder();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            ((mnj) createBuilder.b).b = -1L;
            o((mnj) createBuilder.m());
            this.f.lock();
            if (this.h != 0) {
                z = nativeDeleteDiarizationProcessor(this.i);
                ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/assistant/soda/Soda", "clearDiarizationCache", 1318, "Soda.java")).v("DiarizationProcessor deleted from SodaSharedResources: %b", Boolean.valueOf(z));
            } else {
                boolean nativeDeleteSharedResources = nativeDeleteSharedResources(this, this.i);
                this.i = 0L;
                ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/assistant/soda/Soda", "clearDiarizationCache", 1325, "Soda.java")).v("Deleted SodaSharedResources. Diarization processor present: %b", Boolean.valueOf(nativeDeleteSharedResources));
                z = nativeDeleteSharedResources;
            }
            this.f.unlock();
            if (z && this.s.e()) {
                this.s.b().a(navVar, c);
            }
        }
    }

    @Override // defpackage.hqi
    public final synchronized void k() {
        v(true);
    }

    @Override // defpackage.hqi
    public final synchronized void l(mnj mnjVar, Runnable runnable) {
        map mapVar = this.l;
        if (mapVar != null) {
            mapVar.cancel(false);
        }
        if (this.r == null) {
            this.r = t("soda-lightweight-%d", 5);
        }
        this.l = this.r.d(new hpr(mnjVar, runnable, 0), mnjVar.b, TimeUnit.SECONDS);
    }

    @Override // defpackage.hqi
    public final void m(hpw hpwVar) {
        synchronized (this.d) {
            this.p = hpwVar;
        }
    }

    @Override // defpackage.hqi
    public final void n() {
        man manVar;
        this.f.lock();
        try {
            w();
            nativeStopCapture(this.h);
            this.f.unlock();
            hpv hpvVar = this.n;
            if (hpvVar != null) {
                synchronized (hpvVar.g) {
                    if (hpvVar.f != null && (manVar = hpvVar.h) != null && !manVar.isDone() && !hpvVar.f.isDone()) {
                        hpvVar.f.cancel(true);
                        hpvVar.i = new mbc();
                    }
                }
                mbc mbcVar = hpvVar.i;
                if (mbcVar != null) {
                    try {
                        mbcVar.get();
                    } catch (InterruptedException | ExecutionException e) {
                        ((lnz) ((lnz) ((lnz) hpv.a.g()).i(e)).j("com/google/android/libraries/assistant/soda/SodaAudioPusher", "stopRunner", 251, "SodaAudioPusher.java")).s("Exception occurred when trying to stop pushing SODA audio.");
                    }
                }
            }
        } catch (Throwable th) {
            this.f.unlock();
            throw th;
        }
    }

    public native long nativeConstruct(long j);

    public final synchronized void o(mnj mnjVar) {
        map mapVar;
        if (!this.j) {
            if (mnjVar.b == -1) {
                mapVar = this.k;
                this.k = null;
            } else {
                if (this.r == null) {
                    this.r = t("soda-lightweight-%d", 5);
                }
                ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/Soda", "updateSharedResourcesTimeout", 1236, "Soda.java")).u("Starting new shared resources timeout future for %d seconds.", mnjVar.b);
                map mapVar2 = this.k;
                this.k = this.r.d(new hpr(this, mnjVar, 1), mnjVar.b, TimeUnit.SECONDS);
                mapVar = mapVar2;
            }
            if (mapVar != null) {
                mapVar.cancel(false);
            }
        }
    }

    @Override // defpackage.hqi
    public final synchronized boolean p() {
        map mapVar = this.l;
        if (mapVar != null) {
            if (!mapVar.isDone()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.hqi
    public final synchronized boolean q() {
        return this.m;
    }

    @Override // defpackage.hqi
    public final boolean r() {
        return this.b.get();
    }

    @Override // defpackage.hqi
    public final synchronized boolean s(mza mzaVar) {
        if (this.m) {
            this.f.lock();
            boolean nativeRequiresReinitialization = nativeRequiresReinitialization(this.h, mzaVar.toByteArray());
            this.f.unlock();
            return nativeRequiresReinitialization;
        }
        return true;
    }

    public Soda(Context context, maq maqVar, mar marVar, long j) {
        int c = B.c();
        this.c = c;
        this.d = new Object();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.e = reentrantReadWriteLock;
        this.f = reentrantReadWriteLock.readLock();
        this.g = reentrantReadWriteLock.writeLock();
        this.j = false;
        kyi kyiVar = kyi.a;
        this.s = kyiVar;
        this.t = kyiVar;
        this.u = false;
        this.v = 0L;
        this.w = 0;
        this.C = new ndp();
        this.x = 0;
        this.y = 0;
        this.z = "addAudioBytes_id" + c;
        this.A = "addTimestampedAudioBytes_id" + c;
        hqj.a(context);
        this.q = maqVar;
        this.r = marVar;
        this.i = j;
        this.j = true;
        u();
    }

    public Soda(Context context, maq maqVar, mar marVar, kzi kziVar) {
        int c = B.c();
        this.c = c;
        this.d = new Object();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.e = reentrantReadWriteLock;
        this.f = reentrantReadWriteLock.readLock();
        this.g = reentrantReadWriteLock.writeLock();
        this.j = false;
        kyi kyiVar = kyi.a;
        this.s = kyiVar;
        this.t = kyiVar;
        this.u = false;
        this.v = 0L;
        this.w = 0;
        this.C = new ndp();
        this.x = 0;
        this.y = 0;
        this.z = "addAudioBytes_id" + c;
        this.A = "addTimestampedAudioBytes_id" + c;
        hqj.a(context);
        u();
        this.q = maqVar;
        this.r = marVar;
        this.s = kziVar;
    }
}
