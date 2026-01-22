package defpackage;

import j$.time.Instant;
import j$.util.Optional;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: cut  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cut implements Runnable {
    public final /* synthetic */ cux a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ cut(cux cuxVar, Object obj, boolean z, int i) {
        this.d = i;
        this.a = cuxVar;
        this.c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d != 0) {
            cux cuxVar = this.a;
            if (cuxVar.g.isEmpty()) {
                return;
            }
            if (this.b) {
                throw null;
            }
            cuxVar.g.get();
            throw null;
        }
        cux cuxVar2 = this.a;
        AtomicReference atomicReference = cuxVar2.j;
        Object obj = this.c;
        atomicReference.set(obj);
        if (cuxVar2.i.get()) {
            cuxVar2.k();
            cuxVar2.c.am();
            ((lpe) ((lpe) cux.a.h()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "maybeStartTranslationSession", 1082, "CaptionsEventFuserImpl.java")).s("maybeStartTranslationSession(): Called when translate flag seems to be off, skipping");
        }
        Locale locale = (Locale) obj;
        cuxVar2.u = Optional.of(new csx(locale));
        boolean z = this.b;
        ((lpe) ((lpe) cux.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "startSessionsForNewSourceLocale", 616, "CaptionsEventFuserImpl.java")).H("startSessionsForNewSourceLocale(): locale = %s, startAsr = %b  in EC flow", obj, z);
        if (z) {
            cvb cvbVar = cuxVar2.d;
            synchronized (cvbVar.c) {
                cvbVar.j = (Locale) obj;
                if (cvbVar.e.c.get()) {
                    cvbVar.b();
                    cvbVar.c();
                }
            }
        } else {
            cuxVar2.d.j = locale;
        }
        if (!cuxVar2.n.isEmpty() && ((ctz) hgz.v(cuxVar2.n)).a.equals(obj)) {
            return;
        }
        cuxVar2.n.add(new ctz(locale, Instant.now().toEpochMilli()));
    }
}
