package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: bs  reason: default package */
/* loaded from: classes.dex */
public final class bs implements aat, ajg, ack {
    public aaz a = null;
    public csx b = null;
    private final ac c;
    private final Runnable d;
    private acg e;
    private final bdx f;

    public bs(ac acVar, bdx bdxVar, Runnable runnable) {
        this.c = acVar;
        this.f = bdxVar;
        this.d = runnable;
    }

    @Override // defpackage.abc
    public final aaz J() {
        b();
        return this.a;
    }

    @Override // defpackage.aat
    public final acg K() {
        Application application;
        ac acVar = this.c;
        acg K = acVar.K();
        if (!K.equals(acVar.aa)) {
            this.e = K;
            return K;
        }
        if (this.e == null) {
            Context applicationContext = this.c.v().getApplicationContext();
            while (true) {
                if (applicationContext instanceof ContextWrapper) {
                    if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                        break;
                    }
                    applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                } else {
                    application = null;
                    break;
                }
            }
            ac acVar2 = this.c;
            this.e = new aca(application, acVar2, acVar2.l);
        }
        return this.e;
    }

    @Override // defpackage.aat
    public final aco L() {
        Application application;
        Context applicationContext = this.c.v().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        acp acpVar = new acp();
        if (application != null) {
            acpVar.b(acf.b, application);
        }
        acpVar.b(abw.a, this.c);
        acpVar.b(abw.b, this);
        Bundle bundle = this.c.l;
        if (bundle != null) {
            acpVar.b(abw.c, bundle);
        }
        return acpVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(aax aaxVar) {
        this.a.b(aaxVar);
    }

    @Override // defpackage.ajg
    public final chy au() {
        b();
        return (chy) this.b.a;
    }

    @Override // defpackage.ack
    public final bdx av() {
        b();
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        if (this.a == null) {
            this.a = new aaz(this);
            csx y = wp.y(this);
            this.b = y;
            y.b();
            this.d.run();
        }
    }
}
