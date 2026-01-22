package defpackage;

import android.net.Uri;
import android.util.Log;
import java.util.Map;
/* compiled from: PG */
/* renamed from: hzj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hzj implements kza {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ hzj(hzv hzvVar, kzi kziVar, int i) {
        this.c = i;
        this.a = hzvVar;
        this.b = kziVar;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                lgy lgyVar = (lgy) obj;
                lnq it = ((lgy) this.b).entrySet().iterator();
                while (true) {
                    Object obj2 = this.a;
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        hvw hvwVar = (hvw) entry.getValue();
                        if (hvwVar != null && lgyVar.containsKey(hvwVar)) {
                            ((lgu) obj2).h((hvh) entry.getKey(), (Uri) lgyVar.get(hvwVar));
                        }
                    } else {
                        return ((lgu) obj2).d();
                    }
                }
            } else {
                Object obj3 = this.a;
                hzv hzvVar = (hzv) this.b;
                hvj hvjVar = (hvj) obj3;
                lgy c = hzvVar.c(hzvVar.b(hvjVar), (lgy) obj);
                for (hvh hvhVar : hvjVar.o) {
                    if (!c.containsKey(hvhVar)) {
                        Object[] objArr = {"FileGroupManager", hvjVar.d, hvhVar.c};
                        int i2 = iey.a;
                        if (Log.isLoggable("MDD", 5)) {
                            Log.w("MDD", iey.a("%s: Detected corruption of isolated structure for group %s %s", objArr));
                        }
                        return false;
                    }
                }
                return true;
            }
        } else {
            if (!((Boolean) obj).booleanValue()) {
                ((hzv) this.a).b.k(1036);
            }
            return this.b;
        }
    }

    public /* synthetic */ hzj(Object obj, Object obj2, int i) {
        this.c = i;
        this.b = obj;
        this.a = obj2;
    }
}
