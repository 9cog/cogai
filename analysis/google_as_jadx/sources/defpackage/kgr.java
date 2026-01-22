package defpackage;

import com.google.android.libraries.vision.visionkit.pipeline.NativePipelineImpl;
/* compiled from: PG */
/* renamed from: kgr  reason: default package */
/* loaded from: classes.dex */
public final class kgr {
    public final kgp a;
    public long b;
    public final mnl c;
    public final bdy d;
    private long e;
    private long f;
    private long g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kgr() {
        this(new kgn((kgs) r0.m(), "demopipeline"));
        mns createBuilder = kgs.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        kgs kgsVar = (kgs) createBuilder.b;
        kgsVar.b |= 2;
        kgsVar.f = true;
    }

    public kgr(kgn kgnVar) {
        kgs kgsVar = kgnVar.a;
        String str = kgnVar.b;
        mnl a = mnl.a();
        if (a == null) {
            mpt mptVar = mpt.a;
            a = mnl.a;
        }
        if (kgsVar.c == 5 && ((Boolean) kgsVar.d).booleanValue()) {
            this.a = new kgq();
        } else if (kgsVar.c == 6 && ((Boolean) kgsVar.d).booleanValue()) {
            this.a = new NativePipelineImpl(this, this, a);
        } else {
            this.a = new NativePipelineImpl(str, this, this, a);
        }
        if ((kgsVar.b & 32) != 0) {
            this.d = new bdy(null, null, null);
        } else {
            this.d = new bdy(null, null, null);
        }
        this.c = a;
        this.e = this.a.initializeFrameBufferReleaseCallback(this.a.initializeFrameManager());
        this.f = this.a.initializeResultsCallback();
        this.g = this.a.initializeIsolationCallback();
        this.b = this.a.initialize(kgsVar.toByteArray(), this.e, this.f, this.g, 0L, 0L);
    }
}
