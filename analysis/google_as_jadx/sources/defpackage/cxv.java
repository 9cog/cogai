package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: cxv  reason: default package */
/* loaded from: classes.dex */
public final class cxv extends cxh implements cxn {
    public static final lph a = flc.a;
    public final cxm b;
    public final Executor c;
    public final dca d;
    public final dhw e;
    public final PackageManager f;
    public final cpc g;
    public volatile cxf h;
    public volatile cxl i;

    public cxv(cxm cxmVar, dca dcaVar, dhw dhwVar, Context context, cpc cpcVar) {
        this.b = cxmVar;
        this.d = dcaVar;
        this.e = dhwVar;
        lph lphVar = dwy.a;
        this.c = dvx.a;
        this.f = context.getPackageManager();
        this.g = cpcVar;
    }

    public final void b() {
        try {
            lph lphVar = a;
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "unbindInternal", 197, "SessionServiceBinderImpl.java")).s("SessionServiceBinderImpl::unbind().");
            this.i = null;
            cxf cxfVar = this.h;
            if (cxfVar != null) {
                cxfVar.e();
            } else {
                ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "unbindInternal", 203, "SessionServiceBinderImpl.java")).s("SessionServiceBinderImpl::unbind(). Callback is null. Already unbound or the binding is dead.");
            }
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "unbindInternal", (char) 208, "SessionServiceBinderImpl.java")).s("SessionServiceBinderImpl::unbind(). Callback is null. Error executing callback.onDone() - the binder appears to be dead.");
        }
    }

    @Override // defpackage.cxi
    public final void e() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "pauseSession", 168, "SessionServiceBinderImpl.java")).s("SessionServiceBinder::pauseSession()");
        this.c.execute(new cxr(this, 1));
    }

    @Override // defpackage.cxi
    public final void f() {
        final cxl cxlVar = this.i;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "resumeSession", 180, "SessionServiceBinderImpl.java")).s("SessionServiceBinder::resumeSession()");
        this.c.execute(new Runnable() { // from class: cxt
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                lpe lpeVar = (lpe) ((lpe) cxv.a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "resumeSession", 184, "SessionServiceBinderImpl.java");
                cxl cxlVar2 = cxlVar;
                if (cxlVar2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                lpeVar.v("SessionServiceBinder::resumeSession()...Handling needed: %s", Boolean.valueOf(z));
                if (cxlVar2 == null) {
                    return;
                }
                cxv cxvVar = cxv.this;
                cxvVar.e.g(cxlVar2.a);
                cxvVar.d.b(cxlVar2.b);
            }
        });
    }

    @Override // defpackage.cxi
    public final void g(final cxl cxlVar, final cxf cxfVar) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "startSession", 84, "SessionServiceBinderImpl.java")).v("SessionServiceBinder::startSession(). Audio source: %s", cxlVar.b);
        this.c.execute(new Runnable() { // from class: cxs
            @Override // java.lang.Runnable
            public final void run() {
                final cxv cxvVar = cxv.this;
                cxf cxfVar2 = cxfVar;
                try {
                    cxfVar2.asBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: cxq
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            cxv.this.h = null;
                        }
                    }, 0);
                    cxvVar.h = cxfVar2;
                    cxl cxlVar2 = cxlVar;
                    cxm cxmVar = cxvVar.b;
                    chv chvVar = cxlVar2.b;
                    cxl cxlVar3 = ((cyh) cxmVar).i;
                    if (cxlVar3 != null && ((chvVar.equals(chv.AUDIO_SOURCE_MEDIA) && cxlVar3.b.equals(chv.AUDIO_SOURCE_MEDIA)) || (chvVar.equals(chv.AUDIO_SOURCE_VOIP_CALL) && cxlVar3.b.equals(chv.AUDIO_SOURCE_VOIP_CALL)))) {
                        ((lpe) ((lpe) cxv.a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "startSession", 102, "SessionServiceBinderImpl.java")).v("SessionServiceBinderImpl::startSession(). There is still an active session that should continue. Source: %s", cxlVar2.b);
                        cxvVar.d.b(cxlVar2.b);
                        cxvVar.e.g(cxlVar2.a);
                        return;
                    }
                    cxvVar.i = cxlVar2;
                    if (!cxvVar.g.F()) {
                        cxvVar.g.p(cxlVar2.h);
                        cxvVar.g.O();
                    }
                    cxm cxmVar2 = cxvVar.b;
                    if (((cyh) cxmVar2).i != null) {
                        cxmVar2.c();
                        cxvVar.e.a();
                    }
                    Integer a2 = cxvVar.b.a(cxlVar2);
                    if (a2 == null) {
                        ((lpe) ((lpe) cxv.a.g()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "startSession", 130, "SessionServiceBinderImpl.java")).v("CaptionsForegroundService::onStartCommand(): Can't start for source %s - overlay type is undefined.", cxlVar2.b);
                        cxvVar.b();
                        return;
                    }
                    ((lpe) ((lpe) cxv.a.e()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "startSession", 138, "SessionServiceBinderImpl.java")).v("SessionServiceBinder::startSession(). Overlay type: %d", a2);
                    cxvVar.d.b(cxlVar2.b);
                    cxvVar.e.g(cxlVar2.a);
                    cxvVar.e.f(a2.intValue(), ((cyh) cxvVar.b).c);
                    if (chv.a(cxlVar2.b) && !cxlVar2.f) {
                        return;
                    }
                    cxvVar.b.b(cxlVar2);
                } catch (RemoteException e) {
                    ((lpe) ((lpe) ((lpe) cxv.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "startSession", ']', "SessionServiceBinderImpl.java")).s("SessionServiceBinder::startSession(). The calling side appears to be dead. Can't start session");
                    cxvVar.h = null;
                }
            }
        });
    }

    @Override // defpackage.cxi
    public final void h() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBinderImpl", "stopSession", 157, "SessionServiceBinderImpl.java")).s("SessionServiceBinderImpl::stopSession()");
        this.c.execute(new cxr(this, 0));
    }
}
