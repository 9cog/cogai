package io.flutter.plugins.imagepicker;

import f7.a;
import io.flutter.plugins.imagepicker.q;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final /* synthetic */ class v {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements q.j<List<String>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f10339a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a.e f10340b;

        a(ArrayList arrayList, a.e eVar) {
            this.f10339a = arrayList;
            this.f10340b = eVar;
        }

        @Override // io.flutter.plugins.imagepicker.q.j
        public void a(Throwable th) {
            this.f10340b.a(q.a(th));
        }

        @Override // io.flutter.plugins.imagepicker.q.j
        /* renamed from: b */
        public void success(List<String> list) {
            this.f10339a.add(0, list);
            this.f10340b.a(this.f10339a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements q.j<List<String>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f10341a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a.e f10342b;

        b(ArrayList arrayList, a.e eVar) {
            this.f10341a = arrayList;
            this.f10342b = eVar;
        }

        @Override // io.flutter.plugins.imagepicker.q.j
        public void a(Throwable th) {
            this.f10342b.a(q.a(th));
        }

        @Override // io.flutter.plugins.imagepicker.q.j
        /* renamed from: b */
        public void success(List<String> list) {
            this.f10341a.add(0, list);
            this.f10342b.a(this.f10341a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements q.j<List<String>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f10343a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a.e f10344b;

        c(ArrayList arrayList, a.e eVar) {
            this.f10343a = arrayList;
            this.f10344b = eVar;
        }

        @Override // io.flutter.plugins.imagepicker.q.j
        public void a(Throwable th) {
            this.f10344b.a(q.a(th));
        }

        @Override // io.flutter.plugins.imagepicker.q.j
        /* renamed from: b */
        public void success(List<String> list) {
            this.f10343a.add(0, list);
            this.f10344b.a(this.f10343a);
        }
    }

    public static f7.i<Object> a() {
        return q.g.f10327d;
    }

    public static /* synthetic */ void b(q.f fVar, Object obj, a.e eVar) {
        ArrayList arrayList = (ArrayList) obj;
        fVar.b((q.l) arrayList.get(0), (q.h) arrayList.get(1), (q.e) arrayList.get(2), new a(new ArrayList(), eVar));
    }

    public static /* synthetic */ void c(q.f fVar, Object obj, a.e eVar) {
        ArrayList arrayList = (ArrayList) obj;
        fVar.c((q.l) arrayList.get(0), (q.n) arrayList.get(1), (q.e) arrayList.get(2), new b(new ArrayList(), eVar));
    }

    public static /* synthetic */ void d(q.f fVar, Object obj, a.e eVar) {
        ArrayList arrayList = (ArrayList) obj;
        fVar.a((q.i) arrayList.get(0), (q.e) arrayList.get(1), new c(new ArrayList(), eVar));
    }

    public static /* synthetic */ void e(q.f fVar, Object obj, a.e eVar) {
        ArrayList<Object> arrayList = new ArrayList<>();
        try {
            arrayList.add(0, fVar.d());
        } catch (Throwable th) {
            arrayList = q.a(th);
        }
        eVar.a(arrayList);
    }

    public static void f(f7.c cVar, final q.f fVar) {
        f7.a aVar = new f7.a(cVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickImages", a(), cVar.b());
        if (fVar != null) {
            aVar.e(new a.d() { // from class: io.flutter.plugins.imagepicker.r
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    v.b(q.f.this, obj, eVar);
                }
            });
        } else {
            aVar.e(null);
        }
        f7.a aVar2 = new f7.a(cVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickVideos", a(), cVar.b());
        if (fVar != null) {
            aVar2.e(new a.d() { // from class: io.flutter.plugins.imagepicker.s
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    v.c(q.f.this, obj, eVar);
                }
            });
        } else {
            aVar2.e(null);
        }
        f7.a aVar3 = new f7.a(cVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickMedia", a());
        if (fVar != null) {
            aVar3.e(new a.d() { // from class: io.flutter.plugins.imagepicker.t
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    v.d(q.f.this, obj, eVar);
                }
            });
        } else {
            aVar3.e(null);
        }
        f7.a aVar4 = new f7.a(cVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.retrieveLostResults", a(), cVar.b());
        if (fVar != null) {
            aVar4.e(new a.d() { // from class: io.flutter.plugins.imagepicker.u
                @Override // f7.a.d
                public final void a(Object obj, a.e eVar) {
                    v.e(q.f.this, obj, eVar);
                }
            });
        } else {
            aVar4.e(null);
        }
    }
}
