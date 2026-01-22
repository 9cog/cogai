package defpackage;

import android.content.Context;
import com.google.android.libraries.assistant.soda.Soda;
import j$.util.Optional;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: eae  reason: default package */
/* loaded from: classes.dex */
public final class eae implements dze {
    public static final lph a = fky.a;
    public final dza b;
    public final eao c;
    public final Executor d;
    public final dzr e;
    public final String f;
    public final AtomicBoolean g;
    public final Context h;
    public final lhz i;
    public final Optional j;
    public Optional k;
    public Soda l;
    public volatile boolean m;
    public volatile boolean n;
    public Locale o;

    public eae(dzr dzrVar, dza dzaVar, eao eaoVar, dzc dzcVar, Optional optional, Optional optional2, Context context) {
        Optional empty = Optional.empty();
        lhz lhzVar = dzcVar.c;
        Locale locale = dzcVar.a;
        this.g = new AtomicBoolean(false);
        this.k = Optional.empty();
        this.m = false;
        this.n = false;
        this.k = empty;
        this.b = dzaVar;
        this.e = dzrVar;
        this.c = eaoVar;
        this.f = (String) optional2.orElse("dps_soda_jni");
        this.d = new mbb(eaoVar.c);
        this.h = context;
        this.i = lhzVar;
        this.o = locale;
        this.j = optional;
    }

    @Override // defpackage.dze
    public final man a() {
        return this.c.b;
    }

    public final void b(Optional optional) {
        mgb.Q(lys.h(maf.q(this.c.a), new lzc() { // from class: eaa
            @Override // defpackage.lzc
            public final man a(Object obj) {
                return (man) eae.this.c.e.apply((dzn) obj);
            }
        }, this.d), new eac(this, optional), lzj.a);
    }

    public final void c() {
        Soda soda = this.l;
        if (soda != null) {
            soda.k();
            this.l = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.g.getAndSet(true)) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl", "close", 256, "AsrSessionImpl.java")).v("close(): Already closing %s session", this.c.d);
        } else if (this.m) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl", "close", 262, "AsrSessionImpl.java")).v("close(): Already closed %s session", this.c.d);
        } else {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl", "close", 267, "AsrSessionImpl.java")).v("close(): Closing %s session", this.c.d);
            this.d.execute(new eab(this, 1));
        }
    }
}
