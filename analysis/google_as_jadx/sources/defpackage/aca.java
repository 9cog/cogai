package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
/* compiled from: PG */
/* renamed from: aca  reason: default package */
/* loaded from: classes.dex */
public final class aca extends aci implements acg {
    private Application a;
    private final acg b;
    private Bundle c;
    private aaz d;
    private chy e;

    public aca() {
        this.b = new acf();
    }

    @Override // defpackage.acg
    public final ace a(Class cls) {
        ogo.e(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // defpackage.acg
    public final ace b(Class cls, aco acoVar) {
        Constructor b;
        ogo.e(cls, "modelClass");
        String str = (String) acoVar.a(acj.a);
        if (str != null) {
            if (acoVar.a(abw.a) != null && acoVar.a(abw.b) != null) {
                Application application = (Application) acoVar.a(acf.b);
                boolean isAssignableFrom = aal.class.isAssignableFrom(cls);
                if (isAssignableFrom && application != null) {
                    b = acb.b(cls, acb.a);
                } else {
                    b = acb.b(cls, acb.b);
                }
                if (b == null) {
                    return this.b.b(cls, acoVar);
                }
                if (isAssignableFrom && application != null) {
                    return acb.a(cls, b, application, abw.a(acoVar));
                }
                return acb.a(cls, b, abw.a(acoVar));
            } else if (this.d != null) {
                return d(str, cls);
            } else {
                throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            }
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // defpackage.acg
    public final ace c(ohn ohnVar, aco acoVar) {
        return b(ogl.y(ohnVar), acoVar);
    }

    public final ace d(String str, Class cls) {
        Constructor b;
        ace a;
        AutoCloseable autoCloseable;
        Application application;
        ogo.e(cls, "modelClass");
        aaz aazVar = this.d;
        if (aazVar != null) {
            boolean isAssignableFrom = aal.class.isAssignableFrom(cls);
            if (isAssignableFrom && this.a != null) {
                b = acb.b(cls, acb.a);
            } else {
                b = acb.b(cls, acb.b);
            }
            if (b == null) {
                if (this.a != null) {
                    return this.b.a(cls);
                }
                if (ach.c == null) {
                    ach.c = new ach();
                }
                ach achVar = ach.c;
                ogo.b(achVar);
                return achVar.a(cls);
            }
            chy chyVar = this.e;
            ogo.b(chyVar);
            Bundle bundle = this.c;
            ogo.e(chyVar, "registry");
            abu abuVar = new abu(str, abo.b(chyVar.b(str), bundle));
            abuVar.b(chyVar, aazVar);
            aaw.e(chyVar, aazVar);
            if (isAssignableFrom && (application = this.a) != null) {
                a = acb.a(cls, b, application, abuVar.a);
            } else {
                a = acb.a(cls, b, abuVar.a);
            }
            acr acrVar = a.h;
            if (acrVar.c) {
                acr.a(abuVar);
            } else {
                synchronized (acrVar.d) {
                    autoCloseable = (AutoCloseable) acrVar.a.put("androidx.lifecycle.savedstate.vm.tag", abuVar);
                }
                acr.a(autoCloseable);
            }
            return a;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // defpackage.aci
    public final void e(ace aceVar) {
        ogo.e(aceVar, "viewModel");
        if (this.d != null) {
            chy chyVar = this.e;
            ogo.b(chyVar);
            aaz aazVar = this.d;
            ogo.b(aazVar);
            aaw.d(aceVar, chyVar, aazVar);
        }
    }

    public aca(Application application, ajg ajgVar, Bundle bundle) {
        acf acfVar;
        this.e = ajgVar.au();
        this.d = ajgVar.J();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            if (acf.a == null) {
                acf.a = new acf(application);
            }
            acfVar = acf.a;
            ogo.b(acfVar);
        } else {
            acfVar = new acf();
        }
        this.b = acfVar;
    }
}
