package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: ol  reason: default package */
/* loaded from: classes.dex */
public final class ol {
    public final Map a = new LinkedHashMap();
    public final Map b = new LinkedHashMap();
    public final Map c = new LinkedHashMap();
    public final List d = new ArrayList();
    public final transient Map e = new LinkedHashMap();
    public final Map f = new LinkedHashMap();
    public final Bundle g = new Bundle();
    final /* synthetic */ ni h;

    public ol(ni niVar) {
        this.h = niVar;
    }

    public final og a(String str, op opVar, of ofVar) {
        c(str);
        this.e.put(str, new abs(ofVar, opVar));
        if (this.f.containsKey(str)) {
            Object obj = this.f.get(str);
            this.f.remove(str);
            ofVar.a(obj);
        }
        oe oeVar = (oe) this.g.getParcelable(str, oe.class);
        if (oeVar != null) {
            this.g.remove(str);
            ofVar.a(opVar.a(oeVar.a, oeVar.b));
        }
        return new ok(this, str, opVar);
    }

    public final void b(int i, String str) {
        Map map = this.a;
        Integer valueOf = Integer.valueOf(i);
        map.put(valueOf, str);
        this.b.put(str, valueOf);
    }

    public final void c(String str) {
        if (((Integer) this.b.get(str)) == null) {
            oi oiVar = oi.a;
            Iterator a = ogo.o(new oia(oiVar, new oig(oiVar))).a();
            while (a.hasNext()) {
                Number number = (Number) a.next();
                if (!this.a.containsKey(Integer.valueOf(number.intValue()))) {
                    b(number.intValue(), str);
                    return;
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Iterable] */
    public final void d(String str) {
        Integer num;
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        if (this.f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f.get(str));
            this.f.remove(str);
        }
        if (this.g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((oe) this.g.getParcelable(str, oe.class)));
            this.g.remove(str);
        }
        csx csxVar = (csx) this.c.get(str);
        if (csxVar != null) {
            for (aba abaVar : csxVar.b) {
                ((aaz) csxVar.a).d(abaVar);
            }
            csxVar.b.clear();
            this.c.remove(str);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [of, java.lang.Object] */
    public final boolean e(int i, int i2, Intent intent) {
        Object obj;
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        abs absVar = (abs) this.e.get(str);
        if (absVar != null) {
            obj = absVar.b;
        } else {
            obj = null;
        }
        if (obj != null && this.d.contains(str)) {
            absVar.b.a(((op) absVar.a).a(i2, intent));
            this.d.remove(str);
            return true;
        }
        this.f.remove(str);
        this.g.putParcelable(str, new oe(i2, intent));
        return true;
    }

    public final void f(int i, op opVar, Object obj) {
        Bundle bundle;
        ni niVar = this.h;
        bdx c = opVar.c(niVar, obj);
        if (c != null) {
            new Handler(Looper.getMainLooper()).post(new nf(this, i, c, 1));
            return;
        }
        Intent b = opVar.b(obj);
        if (b.getExtras() != null) {
            Bundle extras = b.getExtras();
            ogo.b(extras);
            if (extras.getClassLoader() == null) {
                b.setExtrasClassLoader(niVar.getClassLoader());
            }
        }
        if (b.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = b.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            b.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if (ogo.i("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", b.getAction())) {
            String[] stringArrayExtra = b.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            tk.a(niVar, stringArrayExtra, i);
        } else if (ogo.i("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", b.getAction())) {
            oo ooVar = (oo) b.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                ogo.b(ooVar);
                niVar.startIntentSenderForResult(ooVar.a, i, ooVar.b, ooVar.c, ooVar.d, 0, bundle);
            } catch (IntentSender.SendIntentException e) {
                new Handler(Looper.getMainLooper()).post(new nf(this, i, e, 0));
            }
        } else {
            niVar.startActivityForResult(b, i, bundle);
        }
    }

    public ol() {
    }
}
