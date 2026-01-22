package v8;

import android.content.Context;
import android.content.Intent;
import me.carda.awesome_notifications.core.enumerators.k;
import me.carda.awesome_notifications.core.enumerators.o;
import me.carda.awesome_notifications.core.managers.LifeCycleManager;
import me.carda.awesome_notifications.core.managers.StatusBarManager;
import me.carda.awesome_notifications.core.services.ForegroundService;
/* loaded from: classes.dex */
public abstract class e extends v8.a {

    /* renamed from: a  reason: collision with root package name */
    public static String f15802a = "NotificationActionReceiver";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15803a;

        static {
            int[] iArr = new int[me.carda.awesome_notifications.core.enumerators.a.values().length];
            f15803a = iArr;
            try {
                iArr[me.carda.awesome_notifications.core.enumerators.a.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15803a[me.carda.awesome_notifications.core.enumerators.a.KeepOnTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15803a[me.carda.awesome_notifications.core.enumerators.a.SilentAction.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15803a[me.carda.awesome_notifications.core.enumerators.a.SilentBackgroundAction.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15803a[me.carda.awesome_notifications.core.enumerators.a.DismissAction.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15803a[me.carda.awesome_notifications.core.enumerators.a.DisabledAction.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static void c(Context context, Intent intent) {
        d(context, intent, false);
    }

    public static void d(Context context, Intent intent, boolean z9) {
        w8.a c10;
        String action;
        if (t8.a.f15586h.booleanValue()) {
            e9.a.a(f15802a, "New action received");
        }
        x8.d n10 = x8.d.n();
        k a10 = LifeCycleManager.a();
        h9.a aVar = null;
        try {
            aVar = n10.a(context, intent, a10);
        } catch (b9.a e10) {
            e10.printStackTrace();
        }
        if (aVar == null) {
            if (t8.a.f15586h.booleanValue()) {
                e9.a.e(f15802a, "The action received do not contain any awesome notification data and was discarded");
                return;
            }
            return;
        }
        me.carda.awesome_notifications.core.enumerators.a aVar2 = aVar.V;
        me.carda.awesome_notifications.core.enumerators.a aVar3 = me.carda.awesome_notifications.core.enumerators.a.DismissAction;
        if (aVar2 == aVar3) {
            aVar.f0(a10);
        } else {
            aVar.g0(a10);
        }
        if (aVar.V == aVar3 || n10.r(aVar)) {
            if (aVar.Z == o.ForegroundService) {
                ForegroundService.c(aVar.f9071k);
            } else {
                StatusBarManager.k(context).d(context, aVar.f9071k);
            }
        } else if (k9.o.c().e(aVar.f9642h0).booleanValue() && aVar.V != me.carda.awesome_notifications.core.enumerators.a.KeepOnTop) {
            StatusBarManager.k(context).b(context);
        }
        try {
            int i10 = a.f15803a[aVar.V.ordinal()];
            if (i10 == 1) {
                w8.a.c().f(context, aVar, z9);
                return;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        w8.a.c().b(context, intent.getAction(), aVar, intent);
                        return;
                    } else if (i10 != 5) {
                        return;
                    } else {
                        w8.a.c().h(context, aVar);
                        return;
                    }
                } else if (a10 != k.Terminated) {
                    w8.a.c().j(context, aVar);
                    return;
                } else {
                    c10 = w8.a.c();
                    action = intent.getAction();
                }
            } else if (a10 != k.Terminated) {
                w8.a.c().e(context, aVar);
                return;
            } else {
                c10 = w8.a.c();
                action = intent.getAction();
            }
            c10.a(context, action, aVar, intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // v8.a
    public void b(Context context, Intent intent) {
        c(context, intent);
    }
}
