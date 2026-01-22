package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: ati  reason: default package */
/* loaded from: classes.dex */
public final class ati implements aqt {
    public static final String a = apt.a("CommandHandler");
    public final Context b;
    public final Map c = new HashMap();
    public final Object d = new Object();
    public final arn e;

    public ati(Context context, arn arnVar) {
        this.b = context;
        this.e = arnVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent b(Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent c(Context context, awe aweVar) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        f(intent, aweVar);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent d(Context context, awe aweVar) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        f(intent, aweVar);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static awe e(Intent intent) {
        return new awe(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void f(Intent intent, awe aweVar) {
        intent.putExtra("KEY_WORKSPEC_ID", aweVar.a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", aweVar.b);
    }

    @Override // defpackage.aqt
    public final void a(awe aweVar, boolean z) {
        synchronized (this.d) {
            atn atnVar = (atn) this.c.remove(aweVar);
            this.e.c(aweVar);
            if (atnVar != null) {
                apt.b();
                Objects.toString(atnVar.c);
                atnVar.a();
                if (z) {
                    atnVar.g.execute(new atp(atnVar.d, d(atnVar.a, atnVar.c), atnVar.b));
                }
                if (atnVar.i) {
                    atnVar.g.execute(new atp(atnVar.d, b(atnVar.a), atnVar.b));
                }
            }
        }
    }
}
