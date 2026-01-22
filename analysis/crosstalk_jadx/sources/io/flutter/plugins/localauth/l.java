package io.flutter.plugins.localauth;

import f7.a;
import io.flutter.plugins.localauth.f;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final /* synthetic */ class l {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements f.i<f.d> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f10598a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a.e f10599b;

        a(ArrayList arrayList, a.e eVar) {
            this.f10598a = arrayList;
            this.f10599b = eVar;
        }

        @Override // io.flutter.plugins.localauth.f.i
        /* renamed from: a */
        public void success(f.d dVar) {
            this.f10598a.add(0, Integer.valueOf(dVar.index));
            this.f10599b.a(this.f10598a);
        }
    }

    public static f7.i<Object> a() {
        return f.h.f10592d;
    }

    public static /* synthetic */ void b(f.g gVar, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        try {
            arrayList.add(0, gVar.b());
        } catch (Throwable th) {
            arrayList = f.a(th);
        }
        eVar.a(arrayList);
    }

    public static /* synthetic */ void c(f.g gVar, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        try {
            arrayList.add(0, gVar.a());
        } catch (Throwable th) {
            arrayList = f.a(th);
        }
        eVar.a(arrayList);
    }

    public static /* synthetic */ void d(f.g gVar, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        try {
            arrayList.add(0, gVar.e());
        } catch (Throwable th) {
            arrayList = f.a(th);
        }
        eVar.a(arrayList);
    }

    public static /* synthetic */ void e(f.g gVar, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        try {
            arrayList.add(0, gVar.c());
        } catch (Throwable th) {
            arrayList = f.a(th);
        }
        eVar.a(arrayList);
    }

    public static /* synthetic */ void f(f.g gVar, Object obj, a.e eVar) {
        ArrayList arrayList = (ArrayList) obj;
        gVar.d((f.c) arrayList.get(0), (f.e) arrayList.get(1), new a(new ArrayList(), eVar));
    }

    public static void g(f7.c cVar, final f.g gVar) {
        f7.a aVar = new f7.a(cVar, "dev.flutter.pigeon.local_auth_android.LocalAuthApi.isDeviceSupported", a());
        if (gVar != null) {
            aVar.e(new a.d() { // from class: io.flutter.plugins.localauth.g
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    l.b(f.g.this, obj, eVar);
                }
            });
        } else {
            aVar.e(null);
        }
        f7.a aVar2 = new f7.a(cVar, "dev.flutter.pigeon.local_auth_android.LocalAuthApi.deviceCanSupportBiometrics", a());
        if (gVar != null) {
            aVar2.e(new a.d() { // from class: io.flutter.plugins.localauth.h
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    l.c(f.g.this, obj, eVar);
                }
            });
        } else {
            aVar2.e(null);
        }
        f7.a aVar3 = new f7.a(cVar, "dev.flutter.pigeon.local_auth_android.LocalAuthApi.stopAuthentication", a());
        if (gVar != null) {
            aVar3.e(new a.d() { // from class: io.flutter.plugins.localauth.i
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    l.d(f.g.this, obj, eVar);
                }
            });
        } else {
            aVar3.e(null);
        }
        f7.a aVar4 = new f7.a(cVar, "dev.flutter.pigeon.local_auth_android.LocalAuthApi.getEnrolledBiometrics", a());
        if (gVar != null) {
            aVar4.e(new a.d() { // from class: io.flutter.plugins.localauth.j
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    l.e(f.g.this, obj, eVar);
                }
            });
        } else {
            aVar4.e(null);
        }
        f7.a aVar5 = new f7.a(cVar, "dev.flutter.pigeon.local_auth_android.LocalAuthApi.authenticate", a());
        if (gVar != null) {
            aVar5.e(new a.d() { // from class: io.flutter.plugins.localauth.k
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    l.f(f.g.this, obj, eVar);
                }
            });
        } else {
            aVar5.e(null);
        }
    }
}
