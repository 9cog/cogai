package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import j$.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ixf  reason: default package */
/* loaded from: classes.dex */
public final class ixf extends iwy {
    private static final lob d = lob.m("com/google/android/libraries/micore/telephony/common/audio/voip/VoipTxController");
    public Optional b;
    public boolean c;
    private final ixb e;
    private final maq f;
    private Optional g;
    private int h;

    public ixf(Context context, ixb ixbVar, maq maqVar) {
        super(context, new String[0]);
        this.b = Optional.empty();
        this.c = false;
        this.g = Optional.empty();
        this.e = ixbVar;
        this.f = maqVar;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [ixa, java.lang.Object] */
    @Override // defpackage.iwy
    public final synchronized void a() {
        if (this.b.isPresent()) {
            return;
        }
        Optional of = Optional.of(this.e.a(new AudioFormat.Builder().build()));
        this.b = of;
        of.get().c();
        this.c = true;
        this.g = Optional.of(this.f.b(new Callable() { // from class: ixe
            /* JADX WARN: Type inference failed for: r0v1, types: [ixa, java.lang.Object] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ixf ixfVar = ixf.this;
                ?? r0 = ixfVar.b.get();
                byte[] bArr = new byte[2000];
                while (!Thread.interrupted() && ixfVar.c) {
                    r0.f(bArr, 0, 2000);
                }
                r0.e();
                r0.d();
                return null;
            }
        }));
        this.h = 2;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object, man] */
    @Override // defpackage.iwy
    public final synchronized void b() {
        if (this.h != 2) {
            return;
        }
        this.c = false;
        if (this.g.isPresent()) {
            try {
                this.g.get().get(500L, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                ((lnz) ((lnz) ((lnz) d.h()).i(e)).j("com/google/android/libraries/micore/telephony/common/audio/voip/VoipTxController", "unmute", 90, "VoipTxController.java")).s("unmute() - exception occurred when waiting for audio track write loop to finish");
            }
        }
        this.h = 3;
        this.b = Optional.empty();
    }

    @Override // defpackage.iwy
    public final synchronized int c() {
        return this.h;
    }
}
