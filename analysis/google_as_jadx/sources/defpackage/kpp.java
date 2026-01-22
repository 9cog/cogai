package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* compiled from: PG */
/* renamed from: kpp  reason: default package */
/* loaded from: classes.dex */
public final class kpp {
    private static kpp a;
    private final Context c;
    private final ExecutorService d = kpi.a.b;
    private final long e = b;
    private static final bdy f = new bdy("SetupCompatServiceInvoker");
    private static final long b = TimeUnit.SECONDS.toMillis(10);

    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    private kpp(Context context) {
        this.c = context;
    }

    public static synchronized kpp a(Context context) {
        kpp kppVar;
        synchronized (kpp.class) {
            if (a == null) {
                a = new kpp(context.getApplicationContext());
            }
            kppVar = a;
        }
        return kppVar;
    }

    public final void b(int i, Bundle bundle) {
        try {
            kpd b2 = kps.b(this.c, this.e, TimeUnit.MILLISECONDS);
            if (b2 != null) {
                Bundle bundle2 = Bundle.EMPTY;
                Parcel a2 = b2.a();
                a2.writeInt(i);
                bjq.c(a2, bundle);
                bjq.c(a2, bundle2);
                b2.d(2, a2);
                return;
            }
            f.t("logMetric failed since service reference is null. Are the permissions valid?");
        } catch (RemoteException | IllegalStateException | InterruptedException | TimeoutException e) {
            f.s(String.format("Exception occurred while trying to log metric = [%s]", bundle), e);
        }
    }

    public final void c(String str, Bundle bundle) {
        try {
            kpd b2 = kps.b(this.c, this.e, TimeUnit.MILLISECONDS);
            if (b2 != null) {
                Parcel a2 = b2.a();
                bjq.c(a2, bundle);
                b2.d(3, a2);
                return;
            }
            f.t("Report focusChange failed since service reference is null. Are the permission valid?");
        } catch (RemoteException | InterruptedException | UnsupportedOperationException | TimeoutException e) {
            f.s(String.format("Exception occurred while %s trying report windowFocusChange to SetupWizard.", str), e);
        }
    }

    public final void d(final int i, final Bundle bundle) {
        try {
            this.d.execute(new Runnable() { // from class: kpo
                @Override // java.lang.Runnable
                public final void run() {
                    kpp.this.b(i, bundle);
                }
            });
        } catch (RejectedExecutionException e) {
            f.s(String.format("Metric of type %d dropped since queue is full.", Integer.valueOf(i)), e);
        }
    }

    public final void e(final String str, final Bundle bundle) {
        try {
            this.d.execute(new Runnable() { // from class: kpn
                @Override // java.lang.Runnable
                public final void run() {
                    kpp.this.c(str, bundle);
                }
            });
        } catch (RejectedExecutionException e) {
            f.s(String.format("Screen %s report focus changed failed.", str), e);
        }
    }
}
