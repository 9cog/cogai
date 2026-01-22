package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Process;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
/* compiled from: PG */
/* renamed from: tx  reason: default package */
/* loaded from: classes.dex */
public class tx {
    public static int b(Context context, String str) {
        wl.u(str, "permission must be non-null");
        return context.checkPermission(str, Process.myPid(), Process.myUid());
    }

    public static ColorStateList c(Context context, int i) {
        ColorStateList colorStateList;
        Object obj;
        hla hlaVar;
        Resources.Theme theme;
        Resources resources = context.getResources();
        Resources.Theme theme2 = context.getTheme();
        ThreadLocal threadLocal = uj.a;
        uf ufVar = new uf(resources, theme2);
        synchronized (uj.c) {
            SparseArray sparseArray = (SparseArray) uj.b.get(ufVar);
            colorStateList = null;
            if (sparseArray != null && sparseArray.size() > 0 && (hlaVar = (hla) sparseArray.get(i)) != null) {
                if (((Configuration) hlaVar.c).equals(ufVar.a.getConfiguration()) && (((theme = ufVar.b) == null && hlaVar.a == 0) || (theme != null && hlaVar.a == theme.hashCode()))) {
                    obj = hlaVar.b;
                } else {
                    sparseArray.remove(i);
                }
            }
            obj = null;
        }
        if (obj == null) {
            TypedValue typedValue = (TypedValue) uj.a.get();
            if (typedValue == null) {
                typedValue = new TypedValue();
                uj.a.set(typedValue);
            }
            resources.getValue(i, typedValue, true);
            if (typedValue.type < 28 || typedValue.type > 31) {
                try {
                    colorStateList = uc.a(resources, resources.getXml(i), theme2);
                } catch (Exception e) {
                    Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
                }
            }
            if (colorStateList != null) {
                synchronized (uj.c) {
                    SparseArray sparseArray2 = (SparseArray) uj.b.get(ufVar);
                    if (sparseArray2 == null) {
                        sparseArray2 = new SparseArray();
                        uj.b.put(ufVar, sparseArray2);
                    }
                    sparseArray2.append(i, new hla(colorStateList, ufVar.a.getConfiguration(), theme2));
                }
                obj = colorStateList;
            } else {
                obj = resources.getColorStateList(i, theme2);
            }
        }
        return (ColorStateList) obj;
    }

    public static void d(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        if ((i & 1) != 0) {
            if ((i & 4) == 0) {
                i |= 2;
            } else {
                throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
            }
        }
        int i2 = i;
        int i3 = i2 & 4;
        if ((i2 & 2) == 0) {
            if (i3 == 0) {
                throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
            }
        } else if (i3 != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        context.registerReceiver(broadcastReceiver, intentFilter, null, null, i2);
    }
}
