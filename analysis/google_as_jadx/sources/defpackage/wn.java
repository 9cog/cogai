package defpackage;

import android.app.Activity;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.Service;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.net.NetworkRequest;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.as.R;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
/* compiled from: PG */
/* renamed from: wn  reason: default package */
/* loaded from: classes.dex */
public class wn {
    public static void A(String str, ask askVar) {
        ogo.e(str, "name");
        WorkDatabase workDatabase = askVar.d;
        ogo.d(workDatabase, "workManagerImpl.workDatabase");
        workDatabase.r(new axq(workDatabase, str, askVar, 1));
    }

    public static void B(ask askVar) {
        arm.a(askVar.c, askVar.d, askVar.e);
    }

    public static int C(aor aorVar) {
        ogo.e(aorVar, "backoffPolicy");
        int ordinal = aorVar.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return 1;
            }
            throw new obz();
        }
        return 0;
    }

    public static int D(apu apuVar) {
        ogo.e(apuVar, "networkType");
        int ordinal = apuVar.ordinal();
        if (ordinal != 0) {
            int i = 1;
            if (ordinal != 1) {
                i = 2;
                if (ordinal != 2) {
                    i = 3;
                    if (ordinal != 3) {
                        i = 4;
                        if (ordinal != 4) {
                            if (apuVar == apu.TEMPORARILY_UNMETERED) {
                                return 5;
                            }
                            throw new IllegalArgumentException(a.al(apuVar, "Could not convert ", " to int"));
                        }
                    }
                }
            }
            return i;
        }
        return 0;
    }

    public static int E(aqd aqdVar) {
        ogo.e(aqdVar, "policy");
        int ordinal = aqdVar.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return 1;
            }
            throw new obz();
        }
        return 0;
    }

    public static int F(aqg aqgVar) {
        ogo.e(aqgVar, "state");
        int ordinal = aqgVar.ordinal();
        if (ordinal != 0) {
            int i = 1;
            if (ordinal != 1) {
                i = 2;
                if (ordinal != 2) {
                    i = 3;
                    if (ordinal != 3) {
                        i = 4;
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                return 5;
                            }
                            throw new obz();
                        }
                    }
                }
            }
            return i;
        }
        return 0;
    }

    public static aor G(int i) {
        if (i != 0) {
            if (i == 1) {
                return aor.LINEAR;
            }
            throw new IllegalArgumentException(a.ar(i, "Could not convert ", " to BackoffPolicy"));
        }
        return aor.EXPONENTIAL;
    }

    public static apu H(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return apu.TEMPORARILY_UNMETERED;
                            }
                            throw new IllegalArgumentException(a.ar(i, "Could not convert ", " to NetworkType"));
                        }
                        return apu.METERED;
                    }
                    return apu.NOT_ROAMING;
                }
                return apu.UNMETERED;
            }
            return apu.CONNECTED;
        }
        return apu.NOT_REQUIRED;
    }

    public static aqd I(int i) {
        if (i != 0) {
            if (i == 1) {
                return aqd.DROP_WORK_REQUEST;
            }
            throw new IllegalArgumentException(a.ar(i, "Could not convert ", " to OutOfQuotaPolicy"));
        }
        return aqd.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
    }

    public static aqg J(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return aqg.CANCELLED;
                            }
                            throw new IllegalArgumentException(a.ar(i, "Could not convert ", " to State"));
                        }
                        return aqg.BLOCKED;
                    }
                    return aqg.FAILED;
                }
                return aqg.SUCCEEDED;
            }
            return aqg.RUNNING;
        }
        return aqg.ENQUEUED;
    }

    public static axv K(byte[] bArr) {
        ogo.e(bArr, "bytes");
        if (bArr.length == 0) {
            return new axv((Object) null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            int readInt = objectInputStream.readInt();
            int[] iArr = new int[readInt];
            for (int i = 0; i < readInt; i++) {
                iArr[i] = objectInputStream.readInt();
            }
            int readInt2 = objectInputStream.readInt();
            int[] iArr2 = new int[readInt2];
            for (int i2 = 0; i2 < readInt2; i2++) {
                iArr2[i2] = objectInputStream.readInt();
            }
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            for (int i3 = 0; i3 < readInt2; i3++) {
                int i4 = iArr2[i3];
                try {
                    builder.addCapability(i4);
                } catch (IllegalArgumentException e) {
                    apt.b();
                    Log.w(axv.a, "Ignoring adding capability '" + i4 + '\'', e);
                }
            }
            for (int i5 = 0; i5 < readInt; i5++) {
                builder.addTransportType(iArr[i5]);
            }
            NetworkRequest build = builder.build();
            ogo.d(build, "networkRequest.build()");
            axv axvVar = new axv(build);
            ogl.B(objectInputStream, null);
            ogl.B(byteArrayInputStream, null);
            return axvVar;
        } finally {
        }
    }

    public static Set L(byte[] bArr) {
        ogo.e(bArr, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int readInt = objectInputStream.readInt();
                    for (int i = 0; i < readInt; i++) {
                        Uri parse = Uri.parse(objectInputStream.readUTF());
                        boolean readBoolean = objectInputStream.readBoolean();
                        ogo.d(parse, "uri");
                        linkedHashSet.add(new aov(parse, readBoolean));
                    }
                    ogl.B(objectInputStream, null);
                } finally {
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            ogl.B(byteArrayInputStream, null);
            return linkedHashSet;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ogl.B(byteArrayInputStream, th);
                throw th2;
            }
        }
    }

    public static byte[] M(axv axvVar) {
        Object obj = axvVar.b;
        if (obj == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            int[] transportTypes = ((NetworkRequest) obj).getTransportTypes();
            ogo.d(transportTypes, "request.transportTypes");
            int[] capabilities = ((NetworkRequest) obj).getCapabilities();
            ogo.d(capabilities, "request.capabilities");
            objectOutputStream.writeInt(transportTypes.length);
            for (int i : transportTypes) {
                objectOutputStream.writeInt(i);
            }
            objectOutputStream.writeInt(capabilities.length);
            for (int i2 : capabilities) {
                objectOutputStream.writeInt(i2);
            }
            ogl.B(objectOutputStream, null);
            ogl.B(byteArrayOutputStream, null);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ogo.d(byteArray, "outputStream.toByteArray()");
            return byteArray;
        } finally {
        }
    }

    public static byte[] N(Set set) {
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeInt(set.size());
            Iterator it = set.iterator();
            while (it.hasNext()) {
                aov aovVar = (aov) it.next();
                objectOutputStream.writeUTF(aovVar.a.toString());
                objectOutputStream.writeBoolean(aovVar.b);
            }
            ogl.B(objectOutputStream, null);
            ogl.B(byteArrayOutputStream, null);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ogo.d(byteArray, "outputStream.toByteArray()");
            return byteArray;
        } finally {
        }
    }

    public static void O(axk axkVar, String str, Set set) {
        ogo.e(str, "id");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            csx csxVar = new csx((String) it.next(), str);
            axn axnVar = (axn) axkVar;
            axnVar.a.o();
            axnVar.a.p();
            try {
                ((axn) axkVar).b.b(csxVar);
                ((axn) axkVar).a.s();
            } finally {
                axnVar.a.q();
            }
        }
    }

    public static awe P(awp awpVar) {
        ogo.e(awpVar, "<this>");
        return new awe(awpVar.a, awpVar.t);
    }

    public static void Q(Service service, int i, Notification notification, int i2) {
        try {
            service.startForeground(i, notification, i2);
        } catch (ForegroundServiceStartNotAllowedException e) {
            apt.b();
            Log.w(SystemForegroundService.a, "Unable to start foreground service", e);
        } catch (SecurityException e2) {
            apt.b();
            Log.w(SystemForegroundService.a, "Unable to start foreground service", e2);
        }
    }

    public static int R(bdx bdxVar) {
        ogo.e(bdxVar, "connection");
        aih l = bdxVar.l("SELECT changes()");
        try {
            l.m();
            return (int) l.c(0);
        } finally {
            l.j();
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.Map, java.lang.Object] */
    public static List S(bdx bdxVar, int i, int i2) {
        boolean z;
        ocb ocbVar;
        boolean z2;
        if (i == i2) {
            return odc.a;
        }
        if (i2 > i) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        do {
            if (z) {
                if (i >= i2) {
                    return arrayList;
                }
            } else if (i <= i2) {
                return arrayList;
            }
            if (z) {
                TreeMap treeMap = (TreeMap) bdxVar.a.get(Integer.valueOf(i));
                if (treeMap != null) {
                    ocbVar = new ocb(treeMap, treeMap.descendingKeySet());
                }
                ocbVar = null;
            } else {
                TreeMap treeMap2 = (TreeMap) bdxVar.a.get(Integer.valueOf(i));
                if (treeMap2 != null) {
                    ocbVar = new ocb(treeMap2, treeMap2.keySet());
                }
                ocbVar = null;
            }
            if (ocbVar == null) {
                break;
            }
            Map map = (Map) ocbVar.a;
            for (Number number : (Iterable) ocbVar.b) {
                int intValue = number.intValue();
                if (z) {
                    if (i + 1 <= intValue && intValue <= i2) {
                        Object obj = map.get(Integer.valueOf(intValue));
                        ogo.b(obj);
                        arrayList.add(obj);
                        z2 = true;
                        i = intValue;
                        continue;
                        break;
                    }
                } else if (i2 <= intValue && intValue < i) {
                    Object obj2 = map.get(Integer.valueOf(intValue));
                    ogo.b(obj2);
                    arrayList.add(obj2);
                    z2 = true;
                    i = intValue;
                    continue;
                    break;
                }
            }
            z2 = false;
            continue;
        } while (z2);
        return null;
    }

    public static void T(csx csxVar, bdx bdxVar) {
        ogo.e(bdxVar, "workSpecId");
        csxVar.C(bdxVar, -512);
    }

    public static float a(View view) {
        return view.getElevation();
    }

    public static float b(View view) {
        return view.getZ();
    }

    public static ColorStateList c(View view) {
        return view.getBackgroundTintList();
    }

    public static PorterDuff.Mode d(View view) {
        return view.getBackgroundTintMode();
    }

    public static xn e(View view, xn xnVar, Rect rect) {
        WindowInsets e = xnVar.e();
        if (e != null) {
            return xn.n(view.computeSystemWindowInsets(e, rect), view);
        }
        rect.setEmpty();
        return xnVar;
    }

    public static void f(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void g(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void h(View view, float f) {
        view.setElevation(f);
    }

    public static void i(View view, wd wdVar) {
        wm wmVar;
        if (wdVar != null) {
            wmVar = new wm(view, wdVar);
        } else {
            wmVar = null;
        }
        if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (wmVar != null) {
            view.setOnApplyWindowInsetsListener(wmVar);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        }
    }

    public static void j(View view) {
        view.stopNestedScroll();
    }

    public static boolean k(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static void l(ViewParent viewParent, View view, int i, int i2, int[] iArr, int i3) {
        if (viewParent instanceof wb) {
            ((wb) viewParent).d(view, i, i2, iArr, i3);
        } else if (i3 == 0) {
            try {
                viewParent.onNestedPreScroll(view, i, i2, iArr);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", a.al(viewParent, "ViewParent ", " does not implement interface method onNestedPreScroll"), e);
            }
        }
    }

    public static void m(ViewParent viewParent, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (viewParent instanceof wc) {
            ((wc) viewParent).f(view, i, i2, i3, i4, i5, iArr);
            return;
        }
        iArr[0] = iArr[0] + i3;
        iArr[1] = iArr[1] + i4;
        if (viewParent instanceof wb) {
            ((wb) viewParent).e(view, i, i2, i3, i4, i5);
        } else if (i5 == 0) {
            try {
                viewParent.onNestedScroll(view, i, i2, i3, i4);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", a.al(viewParent, "ViewParent ", " does not implement interface method onNestedScroll"), e);
            }
        }
    }

    public static void n(ViewParent viewParent, View view, View view2, int i, int i2) {
        if (viewParent instanceof wb) {
            ((wb) viewParent).g(view, view2, i, i2);
        } else if (i2 == 0) {
            try {
                viewParent.onNestedScrollAccepted(view, view2, i);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", a.al(viewParent, "ViewParent ", " does not implement interface method onNestedScrollAccepted"), e);
            }
        }
    }

    public static void o(ViewParent viewParent, View view, int i) {
        if (viewParent instanceof wb) {
            ((wb) viewParent).h(view, i);
        } else if (i == 0) {
            try {
                viewParent.onStopNestedScroll(view);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", a.al(viewParent, "ViewParent ", " does not implement interface method onStopNestedScroll"), e);
            }
        }
    }

    public static boolean p(ViewParent viewParent, View view, float f, float f2, boolean z) {
        try {
            return viewParent.onNestedFling(view, f, f2, z);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", a.al(viewParent, "ViewParent ", " does not implement interface method onNestedFling"), e);
            return false;
        }
    }

    public static boolean q(ViewParent viewParent, View view, float f, float f2) {
        try {
            return viewParent.onNestedPreFling(view, f, f2);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", a.al(viewParent, "ViewParent ", " does not implement interface method onNestedPreFling"), e);
            return false;
        }
    }

    public static boolean r(ViewParent viewParent, View view, View view2, int i, int i2) {
        if (viewParent instanceof wb) {
            return ((wb) viewParent).t(view, view2, i, i2);
        }
        if (i2 == 0) {
            try {
                return viewParent.onStartNestedScroll(view, view2, i);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", a.al(viewParent, "ViewParent ", " does not implement interface method onStartNestedScroll"), e);
                return false;
            }
        }
        return false;
    }

    public static void s(Activity activity, aax aaxVar) {
        ogo.e(activity, "activity");
        ogo.e(aaxVar, "event");
        if (activity instanceof abd) {
            ((abd) activity).a().b(aaxVar);
        } else if (activity instanceof abc) {
            aaz J = ((abc) activity).J();
            if (J instanceof aaz) {
                J.b(aaxVar);
            }
        }
    }

    public static void t(Activity activity) {
        abo aboVar = abp.Companion;
        abo.a(activity);
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new abq(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public static aay u(aay aayVar, aay aayVar2) {
        ogo.e(aayVar, "state1");
        if (aayVar2 != null && aayVar2.compareTo(aayVar) < 0) {
            return aayVar2;
        }
        return aayVar;
    }

    public static int v(ajk ajkVar, String str) {
        int b = ajkVar.b();
        for (int i = 0; i < b; i++) {
            if (ogo.i(str, ajkVar.d(i))) {
                return i;
            }
        }
        return -1;
    }

    public static int w(ajk ajkVar, String str) {
        int o = wo.o(ajkVar, str);
        if (o >= 0) {
            return o;
        }
        int b = ajkVar.b();
        ArrayList arrayList = new ArrayList(b);
        for (int i = 0; i < b; i++) {
            arrayList.add(ajkVar.d(i));
        }
        String aE = obr.aE(arrayList, null, null, null, 0, null, null, 63);
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + aE + ']');
    }

    public static void x(HashMap hashMap, oft oftVar) {
        int i;
        ogo.e(hashMap, "map");
        HashMap hashMap2 = new HashMap(999);
        loop0: while (true) {
            i = 0;
            for (Object obj : hashMap.keySet()) {
                ogo.d(obj, "key");
                hashMap2.put(obj, hashMap.get(obj));
                i++;
                if (i == 999) {
                    break;
                }
            }
            oftVar.a(hashMap2);
            hashMap2.clear();
        }
        if (i > 0) {
            oftVar.a(hashMap2);
        }
    }

    public static boolean y(afn afnVar, int i, int i2) {
        if ((i <= i2 || !afnVar.j) && afnVar.i && !afnVar.k.contains(Integer.valueOf(i))) {
            return true;
        }
        return false;
    }

    public static void z(ask askVar, String str) {
        icw d;
        WorkDatabase workDatabase = askVar.d;
        ogo.d(workDatabase, "workManagerImpl.workDatabase");
        awq E = workDatabase.E();
        avq z = workDatabase.z();
        List Q = obr.Q(str);
        while (!Q.isEmpty()) {
            String str2 = (String) obr.Y(Q);
            aqg a = E.a(str2);
            if (a != aqg.SUCCEEDED && a != aqg.FAILED) {
                axj axjVar = (axj) E;
                axjVar.a.o();
                akg d2 = axjVar.d.d();
                d2.g(1, str2);
                try {
                    ((axj) E).a.p();
                    d2.a();
                    ((axj) E).a.s();
                    ((axj) E).a.q();
                } finally {
                    axjVar.d.f(d2);
                }
            }
            Q.addAll(z.a(str2));
        }
        arh arhVar = askVar.f;
        ogo.d(arhVar, "workManagerImpl.processor");
        synchronized (arhVar.f) {
            apt.b();
            arhVar.d.add(str);
            d = arhVar.d(str);
        }
        arh.f(d, 1);
        for (arj arjVar : askVar.e) {
            arjVar.b(str);
        }
    }
}
