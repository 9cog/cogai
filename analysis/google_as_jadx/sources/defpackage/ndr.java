package defpackage;

import android.app.Application;
import android.app.Service;
/* compiled from: PG */
/* renamed from: ndr  reason: default package */
/* loaded from: classes.dex */
public final class ndr implements ndx {
    private final Service a;
    private Object b;

    public ndr(Service service) {
        this.a = service;
    }

    @Override // defpackage.ndx
    public final Object bh() {
        if (this.b == null) {
            Application application = this.a.getApplication();
            ogl.W(application instanceof ndx, "Hilt service must be attached to an @HiltAndroidApp Application. Found: %s", application.getClass());
            chy cy = ((ndq) mic.H(application, ndq.class)).cy();
            cy.a = this.a;
            ogl.T(cy.a, Service.class);
            this.b = new bkb((bkc) cy.b, (Service) cy.a);
        }
        return this.b;
    }
}
