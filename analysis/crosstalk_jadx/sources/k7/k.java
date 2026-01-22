package k7;

import f7.a;
import java.util.ArrayList;
import java.util.List;
import k7.b;
/* loaded from: classes.dex */
public final /* synthetic */ class k {
    public static f7.i<Object> a() {
        return new f7.r();
    }

    public static /* synthetic */ void b(b.InterfaceC0162b interfaceC0162b, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        try {
            arrayList.add(0, interfaceC0162b.remove((String) ((ArrayList) obj).get(0)));
        } catch (Throwable th) {
            arrayList = b.a(th);
        }
        eVar.a(arrayList);
    }

    public static /* synthetic */ void c(b.InterfaceC0162b interfaceC0162b, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        ArrayList arrayList2 = (ArrayList) obj;
        try {
            arrayList.add(0, interfaceC0162b.f((String) arrayList2.get(0), (Boolean) arrayList2.get(1)));
        } catch (Throwable th) {
            arrayList = b.a(th);
        }
        eVar.a(arrayList);
    }

    public static /* synthetic */ void d(b.InterfaceC0162b interfaceC0162b, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        ArrayList arrayList2 = (ArrayList) obj;
        try {
            arrayList.add(0, interfaceC0162b.e((String) arrayList2.get(0), (String) arrayList2.get(1)));
        } catch (Throwable th) {
            arrayList = b.a(th);
        }
        eVar.a(arrayList);
    }

    public static /* synthetic */ void e(b.InterfaceC0162b interfaceC0162b, Object obj, a.e eVar) {
        Long valueOf;
        ArrayList<Object> arrayList = new ArrayList<>();
        ArrayList arrayList2 = (ArrayList) obj;
        String str = (String) arrayList2.get(0);
        Number number = (Number) arrayList2.get(1);
        if (number == null) {
            valueOf = null;
        } else {
            try {
                valueOf = Long.valueOf(number.longValue());
            } catch (Throwable th) {
                arrayList = b.a(th);
            }
        }
        arrayList.add(0, interfaceC0162b.d(str, valueOf));
        eVar.a(arrayList);
    }

    public static /* synthetic */ void f(b.InterfaceC0162b interfaceC0162b, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        ArrayList arrayList2 = (ArrayList) obj;
        try {
            arrayList.add(0, interfaceC0162b.g((String) arrayList2.get(0), (Double) arrayList2.get(1)));
        } catch (Throwable th) {
            arrayList = b.a(th);
        }
        eVar.a(arrayList);
    }

    public static /* synthetic */ void g(b.InterfaceC0162b interfaceC0162b, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        ArrayList arrayList2 = (ArrayList) obj;
        try {
            arrayList.add(0, interfaceC0162b.c((String) arrayList2.get(0), (List) arrayList2.get(1)));
        } catch (Throwable th) {
            arrayList = b.a(th);
        }
        eVar.a(arrayList);
    }

    public static /* synthetic */ void h(b.InterfaceC0162b interfaceC0162b, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        ArrayList arrayList2 = (ArrayList) obj;
        try {
            arrayList.add(0, interfaceC0162b.b((String) arrayList2.get(0), (List) arrayList2.get(1)));
        } catch (Throwable th) {
            arrayList = b.a(th);
        }
        eVar.a(arrayList);
    }

    public static /* synthetic */ void i(b.InterfaceC0162b interfaceC0162b, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        ArrayList arrayList2 = (ArrayList) obj;
        try {
            arrayList.add(0, interfaceC0162b.a((String) arrayList2.get(0), (List) arrayList2.get(1)));
        } catch (Throwable th) {
            arrayList = b.a(th);
        }
        eVar.a(arrayList);
    }

    public static void j(f7.c cVar, final b.InterfaceC0162b interfaceC0162b) {
        f7.a aVar = new f7.a(cVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.remove", a(), cVar.b());
        if (interfaceC0162b != null) {
            aVar.e(new a.d() { // from class: k7.c
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    k.b(b.InterfaceC0162b.this, obj, eVar);
                }
            });
        } else {
            aVar.e(null);
        }
        f7.a aVar2 = new f7.a(cVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setBool", a(), cVar.b());
        if (interfaceC0162b != null) {
            aVar2.e(new a.d() { // from class: k7.d
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    k.c(b.InterfaceC0162b.this, obj, eVar);
                }
            });
        } else {
            aVar2.e(null);
        }
        f7.a aVar3 = new f7.a(cVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setString", a(), cVar.b());
        if (interfaceC0162b != null) {
            aVar3.e(new a.d() { // from class: k7.e
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    k.d(b.InterfaceC0162b.this, obj, eVar);
                }
            });
        } else {
            aVar3.e(null);
        }
        f7.a aVar4 = new f7.a(cVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setInt", a(), cVar.b());
        if (interfaceC0162b != null) {
            aVar4.e(new a.d() { // from class: k7.f
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    k.e(b.InterfaceC0162b.this, obj, eVar);
                }
            });
        } else {
            aVar4.e(null);
        }
        f7.a aVar5 = new f7.a(cVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDouble", a(), cVar.b());
        if (interfaceC0162b != null) {
            aVar5.e(new a.d() { // from class: k7.g
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    k.f(b.InterfaceC0162b.this, obj, eVar);
                }
            });
        } else {
            aVar5.e(null);
        }
        f7.a aVar6 = new f7.a(cVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setStringList", a(), cVar.b());
        if (interfaceC0162b != null) {
            aVar6.e(new a.d() { // from class: k7.h
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    k.g(b.InterfaceC0162b.this, obj, eVar);
                }
            });
        } else {
            aVar6.e(null);
        }
        f7.a aVar7 = new f7.a(cVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.clear", a(), cVar.b());
        if (interfaceC0162b != null) {
            aVar7.e(new a.d() { // from class: k7.i
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    k.h(b.InterfaceC0162b.this, obj, eVar);
                }
            });
        } else {
            aVar7.e(null);
        }
        f7.a aVar8 = new f7.a(cVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.getAll", a(), cVar.b());
        if (interfaceC0162b != null) {
            aVar8.e(new a.d() { // from class: k7.j
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    k.i(b.InterfaceC0162b.this, obj, eVar);
                }
            });
        } else {
            aVar8.e(null);
        }
    }
}
