package defpackage;

import android.os.Build;
import android.os.RemoteException;
import com.google.android.apps.miphone.aiai.common.settings.service.ClearDataService;
import j$.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: eqf  reason: default package */
/* loaded from: classes.dex */
public final class eqf implements eqg {
    private static final boolean a;
    private final Optional b;
    private final AtomicInteger c;

    static {
        boolean z = true;
        if (!ogo.i(Build.TYPE, "eng") && !ogo.i(Build.TYPE, "userdebug")) {
            z = false;
        }
        a = z;
    }

    public eqf(dph dphVar, Optional optional) {
        ogo.e(dphVar, "commandLineConfiguration");
        ogo.e(optional, "flavorConfiguration");
        this.b = optional;
        this.c = new AtomicInteger(0);
    }

    private final void j() {
        if (a) {
            dph dphVar = (dph) ogy.e(this.b);
        }
    }

    @Override // defpackage.eqg
    public final /* synthetic */ String a(String str, String str2) {
        ogo.e(str, "className");
        return str + "." + str2;
    }

    @Override // defpackage.eqg
    public final void b() {
        j();
    }

    @Override // defpackage.eqg
    public final /* synthetic */ void c(String str, Runnable runnable) {
        g();
        j();
        try {
            runnable.run();
        } finally {
            f(str);
        }
    }

    @Override // defpackage.eqg
    public final void d() {
        j();
    }

    @Override // defpackage.eqg
    public final void e() {
        j();
    }

    @Override // defpackage.eqg
    public final void f(String str) {
        ogo.e(str, "label");
        j();
    }

    @Override // defpackage.eqg
    public final void g() {
        this.c.getAndIncrement();
    }

    @Override // defpackage.eqg
    public final /* synthetic */ void h(Runnable runnable) {
        j();
        try {
            runnable.run();
        } finally {
            j();
        }
    }

    @Override // defpackage.eqg
    public final /* synthetic */ void i(ela elaVar) {
        j();
        try {
            elj eljVar = elaVar.f;
            int i = elaVar.a;
            int[] iArr = elaVar.b;
            long j = elaVar.c;
            long j2 = elaVar.d;
            elh elhVar = elaVar.e;
            try {
                ClearDataService clearDataService = eljVar.a;
                clearDataService.a(((eke) clearDataService.b.a()).b(i, lhz.G(mgb.aa(iArr)), j, j2), i, elhVar);
            } catch (IllegalArgumentException e) {
                throw new RemoteException("IllegalArgumentException: ".concat(String.valueOf(e.getMessage())));
            }
        } finally {
            j();
        }
    }
}
