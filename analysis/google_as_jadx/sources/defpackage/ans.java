package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.window.reflection.Consumer2;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: PG */
/* renamed from: ans  reason: default package */
/* loaded from: classes.dex */
public final class ans implements anb {
    public static volatile ans a;
    public static final ReentrantLock b = new ReentrantLock();
    public final CopyOnWriteArrayList c;
    public final anm d;
    private final anr e;

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, androidx.window.extensions.embedding.ActivityEmbeddingComponent] */
    public ans(Context context, final anm anmVar) {
        ogo.e(context, "applicationContext");
        this.d = anmVar;
        final anr anrVar = new anr(this);
        this.e = anrVar;
        this.c = new CopyOnWriteArrayList();
        if (anmVar != null) {
            ogo.e(anrVar, "embeddingCallback");
            int i = ((aly) anmVar.c).a;
            if (i == 1) {
                Object obj = anmVar.d;
                Object obj2 = anmVar.a;
                int i2 = ogx.a;
                ogj ogjVar = new ogj(List.class);
                anl anlVar = new anl(anrVar, anmVar);
                ogo.e(obj2, "obj");
                amd amdVar = (amd) obj;
                Method method = obj2.getClass().getMethod("setSplitInfoCallback", amdVar.a());
                Object newProxyInstance = Proxy.newProxyInstance(amdVar.a, new Class[]{amdVar.a()}, new amc(ogjVar, anlVar));
                ogo.d(newProxyInstance, "newProxyInstance(...)");
                method.invoke(obj2, newProxyInstance);
            } else if (i >= 2 && i < 5) {
                anmVar.a(anrVar);
            } else if (i >= 5) {
                anmVar.a(anrVar);
                anmVar.a.registerActivityStackCallback(new Executor() { // from class: ani
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        runnable.run();
                    }
                }, new Consumer2() { // from class: anh
                    @Override // androidx.window.reflection.Consumer2, androidx.window.extensions.core.util.function.Consumer
                    public final void accept(Object obj3) {
                        List<Object> list = (List) obj3;
                        ogo.e(list, "activityStacks");
                        Object obj4 = anmVar.b;
                        ogo.e(list, "activityStacks");
                        ArrayList arrayList = new ArrayList(obr.aC(list));
                        for (Object obj5 : list) {
                            arrayList.add(amt.b(ame$$ExternalSyntheticApiModelOutline0.m5m(obj5)));
                        }
                        anp.this.a();
                    }
                });
            }
        }
        new HashMap();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, androidx.window.extensions.embedding.ActivityEmbeddingComponent] */
    @Override // defpackage.anb
    public final boolean a(Activity activity) {
        boolean isActivityEmbedded;
        ogo.e(activity, "activity");
        anm anmVar = this.d;
        if (anmVar != null) {
            ogo.e(activity, "activity");
            isActivityEmbedded = anmVar.a.isActivityEmbedded(activity);
            return isActivityEmbedded;
        }
        return false;
    }
}
