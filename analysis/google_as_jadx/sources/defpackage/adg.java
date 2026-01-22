package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
/* compiled from: PG */
@Deprecated
/* renamed from: adg  reason: default package */
/* loaded from: classes.dex */
public final class adg {
    private static final Object a = new Object();
    private static adg b;
    private final Context c;
    private final HashMap d = new HashMap();
    private final HashMap e = new HashMap();
    private final ArrayList f = new ArrayList();
    private final Handler g;

    private adg(Context context) {
        this.c = context;
        this.g = new ade(this, context.getMainLooper());
    }

    public static adg a(Context context) {
        adg adgVar;
        synchronized (a) {
            if (b == null) {
                b = new adg(context.getApplicationContext());
            }
            adgVar = b;
        }
        return adgVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        int size;
        csx[] csxVarArr;
        while (true) {
            synchronized (this.d) {
                size = this.f.size();
                if (size <= 0) {
                    return;
                }
                csxVarArr = new csx[size];
                this.f.toArray(csxVarArr);
                this.f.clear();
            }
            for (int i = 0; i < size; i++) {
                csx csxVar = csxVarArr[i];
                int size2 = ((ArrayList) csxVar.a).size();
                for (int i2 = 0; i2 < size2; i2++) {
                    adf adfVar = (adf) ((ArrayList) csxVar.a).get(i2);
                    if (!adfVar.d) {
                        adfVar.b.onReceive(this.c, (Intent) csxVar.b);
                    }
                }
            }
        }
    }

    public final void c(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.d) {
            adf adfVar = new adf(intentFilter, broadcastReceiver);
            ArrayList arrayList = (ArrayList) this.d.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                this.d.put(broadcastReceiver, arrayList);
            }
            arrayList.add(adfVar);
            for (int i = 0; i < intentFilter.countActions(); i++) {
                String action = intentFilter.getAction(i);
                ArrayList arrayList2 = (ArrayList) this.e.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                    this.e.put(action, arrayList2);
                }
                arrayList2.add(adfVar);
            }
        }
    }

    public final void d(Intent intent) {
        if (f(intent)) {
            b();
        }
    }

    public final void e(BroadcastReceiver broadcastReceiver) {
        synchronized (this.d) {
            ArrayList arrayList = (ArrayList) this.d.remove(broadcastReceiver);
            if (arrayList == null) {
                return;
            }
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    adf adfVar = (adf) arrayList.get(size);
                    adfVar.d = true;
                    for (int i = 0; i < adfVar.a.countActions(); i++) {
                        String action = adfVar.a.getAction(i);
                        ArrayList arrayList2 = (ArrayList) this.e.get(action);
                        if (arrayList2 != null) {
                            int size2 = arrayList2.size();
                            while (true) {
                                size2--;
                                if (size2 < 0) {
                                    break;
                                }
                                adf adfVar2 = (adf) arrayList2.get(size2);
                                if (adfVar2.b == broadcastReceiver) {
                                    adfVar2.d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.e.remove(action);
                            }
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final boolean f(Intent intent) {
        boolean z;
        int i;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        boolean z2;
        synchronized (this.d) {
            String action = intent.getAction();
            String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.c.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z3 = true;
            if ((intent.getFlags() & 8) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Objects.toString(intent);
            }
            ArrayList arrayList3 = (ArrayList) this.e.get(intent.getAction());
            if (arrayList3 != null) {
                if (z) {
                    Objects.toString(arrayList3);
                }
                ArrayList arrayList4 = null;
                int i2 = 0;
                while (i2 < arrayList3.size()) {
                    adf adfVar = (adf) arrayList3.get(i2);
                    if (z) {
                        Objects.toString(adfVar.a);
                    }
                    if (adfVar.c) {
                        i = i2;
                        arrayList2 = arrayList3;
                        str = action;
                        str2 = resolveTypeIfNeeded;
                        arrayList = arrayList4;
                        z2 = z3;
                    } else {
                        IntentFilter intentFilter = adfVar.a;
                        String str3 = action;
                        String str4 = resolveTypeIfNeeded;
                        i = i2;
                        str = action;
                        arrayList = arrayList4;
                        arrayList2 = arrayList3;
                        str2 = resolveTypeIfNeeded;
                        z2 = z3;
                        int match = intentFilter.match(str3, str4, scheme, data, categories, "LocalBroadcastManager");
                        if (match >= 0) {
                            if (z) {
                                Integer.toHexString(match);
                            }
                            if (arrayList == null) {
                                arrayList4 = new ArrayList();
                            } else {
                                arrayList4 = arrayList;
                            }
                            arrayList4.add(adfVar);
                            adfVar.c = z2;
                            i2 = i + 1;
                            z3 = z2;
                            action = str;
                            arrayList3 = arrayList2;
                            resolveTypeIfNeeded = str2;
                        }
                    }
                    arrayList4 = arrayList;
                    i2 = i + 1;
                    z3 = z2;
                    action = str;
                    arrayList3 = arrayList2;
                    resolveTypeIfNeeded = str2;
                }
                ArrayList arrayList5 = arrayList4;
                boolean z4 = z3;
                if (arrayList5 != null) {
                    for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                        ((adf) arrayList5.get(i3)).c = false;
                    }
                    this.f.add(new csx(intent, arrayList5));
                    if (!this.g.hasMessages(z4 ? 1 : 0)) {
                        this.g.sendEmptyMessage(z4 ? 1 : 0);
                    }
                    return z4;
                }
            }
            return false;
        }
    }
}
