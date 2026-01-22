package defpackage;

import j$.time.Instant;
import j$.util.Optional;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: cwc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cwc implements Runnable {
    public final /* synthetic */ cwe a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ cwc(cwe cweVar, Object obj, boolean z, int i) {
        this.d = i;
        this.a = cweVar;
        this.c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d != 0) {
            cwe cweVar = this.a;
            AtomicReference atomicReference = cweVar.i;
            Object obj = this.c;
            atomicReference.set(obj);
            if (cweVar.h.get()) {
                cweVar.k();
                cweVar.b.am();
                ((lpe) ((lpe) cwe.a.h()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "maybeStartTranslationSession", 798, "CaptionsEventFuserImpl.java")).s("maybeStartTranslationSession(): Called when translate flag seems to be off, skipping");
            }
            Locale locale = (Locale) obj;
            cweVar.r = Optional.of(new csx(locale));
            boolean z = this.b;
            ((lpe) ((lpe) cwe.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "startSessionsForNewSourceLocale", 491, "CaptionsEventFuserImpl.java")).H("startSessionsForNewSourceLocale(): locale = %s, startAsr = %b", obj, z);
            if (z) {
                cwj cwjVar = cweVar.c;
                synchronized (cwjVar.c) {
                    cwjVar.k = (Locale) obj;
                    if (cwjVar.e.c.get()) {
                        cwjVar.b();
                        cwjVar.c();
                    }
                }
            } else {
                cweVar.c.k = locale;
            }
            if (!cweVar.m.isEmpty() && ((ctz) hgz.v(cweVar.m)).a.equals(obj)) {
                return;
            }
            cweVar.m.add(new ctz(locale, Instant.now().toEpochMilli()));
            return;
        }
        cwe cweVar2 = this.a;
        if (cweVar2.f.isEmpty()) {
            return;
        }
        if (this.b) {
            throw null;
        }
        cweVar2.f.get();
        throw null;
    }
}
