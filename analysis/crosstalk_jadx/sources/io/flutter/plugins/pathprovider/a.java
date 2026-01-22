package io.flutter.plugins.pathprovider;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class a {

    /* renamed from: io.flutter.plugins.pathprovider.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0147a extends RuntimeException {

        /* renamed from: e  reason: collision with root package name */
        public final String f10600e;

        /* renamed from: f  reason: collision with root package name */
        public final Object f10601f;
    }

    /* loaded from: classes.dex */
    public interface b {
        List<String> a();

        String b();

        String c();

        String d();

        String e();

        String f();

        List<String> g(c cVar);
    }

    /* loaded from: classes.dex */
    public enum c {
        ROOT(0),
        MUSIC(1),
        PODCASTS(2),
        RINGTONES(3),
        ALARMS(4),
        NOTIFICATIONS(5),
        PICTURES(6),
        MOVIES(7),
        DOWNLOADS(8),
        DCIM(9),
        DOCUMENTS(10);
        
        final int index;

        c(int i10) {
            this.index = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static ArrayList<Object> a(Throwable th) {
        Object obj;
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof C0147a) {
            C0147a c0147a = (C0147a) th;
            arrayList.add(c0147a.f10600e);
            arrayList.add(c0147a.getMessage());
            obj = c0147a.f10601f;
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            obj = "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th);
        }
        arrayList.add(obj);
        return arrayList;
    }
}
