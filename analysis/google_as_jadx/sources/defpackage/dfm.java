package defpackage;

import com.google.android.as.R;
import j$.time.Instant;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dfm  reason: default package */
/* loaded from: classes.dex */
final class dfm implements maa {
    final /* synthetic */ dfr a;
    private final /* synthetic */ int b;

    public dfm(dfr dfrVar, int i) {
        this.b = i;
        this.a = dfrVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                this.a.b.b(new cug("Error starting call", th));
                synchronized (this.a.s) {
                    this.a.u = true;
                }
                return;
            }
            this.a.b.b(new cug("Error shutting down CallSession", th, 34));
            return;
        }
        this.a.b.b(new cug("Error in playing the audio to upstream", th));
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        Locale locale;
        String str;
        Instant instant;
        Locale locale2;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                Void r5 = (Void) obj;
                ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$4", "onSuccess", 521, "CallSessionImpl.java")).s("CallSessionImpl::startCallAnsweredSession(): successfully started session.");
                dfr dfrVar = this.a;
                if (dfrVar.h && dfrVar.r.get()) {
                    locale = (Locale) dfrVar.q.get();
                } else {
                    locale = (Locale) dfrVar.p.get();
                }
                chk chkVar = (chk) chu.f(chq.SYSTEM_MESSAGE);
                String t = ws.t(dfrVar.f, locale, R.string.system_message_call_starts);
                if (t != null) {
                    chkVar.b = t;
                    if (locale != null) {
                        chkVar.d = locale;
                        Instant now = Instant.now();
                        if (now != null) {
                            chkVar.c = now;
                            chq chqVar = chkVar.a;
                            if (chqVar != null && (str = chkVar.b) != null && (instant = chkVar.c) != null && (locale2 = chkVar.d) != null) {
                                dfrVar.b.a(new chl(chqVar, str, instant, locale2));
                                return;
                            }
                            StringBuilder sb = new StringBuilder();
                            if (chkVar.a == null) {
                                sb.append(" type");
                            }
                            if (chkVar.b == null) {
                                sb.append(" text");
                            }
                            if (chkVar.c == null) {
                                sb.append(" timestamp");
                            }
                            if (chkVar.d == null) {
                                sb.append(" language");
                            }
                            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                        }
                        throw new NullPointerException("Null timestamp");
                    }
                    throw new NullPointerException("Null language");
                }
                throw new NullPointerException("Null text");
            }
            Void r52 = (Void) obj;
            ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$1", "onSuccess", 239, "CallSessionImpl.java")).s("CallSessionImpl::close(): successfully shut down services.");
            return;
        }
        Void r53 = (Void) obj;
        dfr dfrVar2 = this.a;
        dfrVar2.i = dfrVar2.i.map(new dfp(1));
    }
}
