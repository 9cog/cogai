package defpackage;

import android.content.Context;
import android.os.Trace;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: aaw  reason: default package */
/* loaded from: classes.dex */
public class aaw {
    public aaw() {
    }

    public static aax a(aay aayVar) {
        ogo.e(aayVar, "state");
        int ordinal = aayVar.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return null;
                }
                return aax.ON_RESUME;
            }
            return aax.ON_START;
        }
        return aax.ON_CREATE;
    }

    public static String b(String str, String str2) {
        return "room_table_modification_trigger_" + str + '_' + str2;
    }

    public static aqi c(Context context) {
        ogo.e(context, "context");
        return ask.c(context);
    }

    public static void d(ace aceVar, chy chyVar, aaz aazVar) {
        AutoCloseable autoCloseable;
        ogo.e(aceVar, "viewModel");
        ogo.e(chyVar, "registry");
        ogo.e(aazVar, "lifecycle");
        acr acrVar = aceVar.h;
        synchronized (acrVar.d) {
            autoCloseable = (AutoCloseable) acrVar.a.get("androidx.lifecycle.savedstate.vm.tag");
        }
        abu abuVar = (abu) autoCloseable;
        if (abuVar != null && !abuVar.b) {
            abuVar.b(chyVar, aazVar);
            e(chyVar, aazVar);
        }
    }

    public static void e(chy chyVar, aaz aazVar) {
        aay aayVar = aazVar.a;
        if (aayVar != aay.INITIALIZED && !aayVar.a(aay.STARTED)) {
            aazVar.a(new aav(aazVar, chyVar));
        } else {
            chyVar.d(aau.class);
        }
    }

    public static apz f(xm xmVar, final String str, final Executor executor, final ofi ofiVar) {
        ogo.e(executor, "executor");
        final abl ablVar = new abl(apz.b);
        return new aqa(kr.y(new qq() { // from class: aqb
            @Override // defpackage.qq
            public final Object a(final qo qoVar) {
                final String str2 = str;
                final ofi ofiVar2 = ofiVar;
                final abl ablVar2 = ablVar;
                executor.execute(new Runnable() { // from class: aqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3 = str2;
                        ofi ofiVar3 = ofiVar2;
                        abl ablVar3 = ablVar2;
                        qo qoVar2 = qoVar;
                        boolean isEnabled = Trace.isEnabled();
                        if (isEnabled) {
                            try {
                                wr.l(str3);
                            } finally {
                                if (isEnabled) {
                                    Trace.endSection();
                                }
                            }
                        }
                        ofiVar3.a();
                        ablVar3.i(apz.a);
                        qoVar2.c(apz.a);
                    }
                });
                return ocn.a;
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [ajm, java.lang.Object] */
    public static void g(aii aiiVar, bdx bdxVar) {
        aiiVar.a(bdxVar.a);
    }

    public aaw(byte[] bArr) {
    }
}
