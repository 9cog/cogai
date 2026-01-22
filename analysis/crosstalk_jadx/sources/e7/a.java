package e7;

import f7.a;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.f;
import java.util.HashMap;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final f7.a<Object> f8400a;

    /* renamed from: b  reason: collision with root package name */
    public final FlutterJNI f8401b;

    /* renamed from: c  reason: collision with root package name */
    private b f8402c;

    /* renamed from: d  reason: collision with root package name */
    public final a.d<Object> f8403d;

    /* renamed from: e7.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0112a implements a.d<Object> {
        C0112a() {
        }

        @Override // f7.a.d
        public void a(Object obj, a.e<Object> eVar) {
            if (a.this.f8402c == null) {
                eVar.a(null);
                return;
            }
            HashMap hashMap = (HashMap) obj;
            String str = (String) hashMap.get("type");
            HashMap hashMap2 = (HashMap) hashMap.get("data");
            r6.b.f("AccessibilityChannel", "Received " + str + " message.");
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1140076541:
                    if (str.equals("tooltip")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -649620375:
                    if (str.equals("announce")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 114595:
                    if (str.equals("tap")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 97604824:
                    if (str.equals("focus")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 114203431:
                    if (str.equals("longPress")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    String str2 = (String) hashMap2.get("message");
                    if (str2 != null) {
                        a.this.f8402c.e(str2);
                        break;
                    }
                    break;
                case 1:
                    String str3 = (String) hashMap2.get("message");
                    if (str3 != null) {
                        a.this.f8402c.d(str3);
                        break;
                    }
                    break;
                case 2:
                    Integer num = (Integer) hashMap.get("nodeId");
                    if (num != null) {
                        a.this.f8402c.c(num.intValue());
                        break;
                    }
                    break;
                case 3:
                    Integer num2 = (Integer) hashMap.get("nodeId");
                    if (num2 != null) {
                        a.this.f8402c.f(num2.intValue());
                        break;
                    }
                    break;
                case 4:
                    Integer num3 = (Integer) hashMap.get("nodeId");
                    if (num3 != null) {
                        a.this.f8402c.g(num3.intValue());
                        break;
                    }
                    break;
            }
            eVar.a(null);
        }
    }

    /* loaded from: classes.dex */
    public interface b extends FlutterJNI.a {
        void c(int i10);

        void d(String str);

        void e(String str);

        void f(int i10);

        void g(int i10);
    }

    public a(t6.a aVar, FlutterJNI flutterJNI) {
        C0112a c0112a = new C0112a();
        this.f8403d = c0112a;
        f7.a<Object> aVar2 = new f7.a<>(aVar, "flutter/accessibility", f7.r.f8875a);
        this.f8400a = aVar2;
        aVar2.e(c0112a);
        this.f8401b = flutterJNI;
    }

    public void b(int i10, f.g gVar) {
        this.f8401b.dispatchSemanticsAction(i10, gVar);
    }

    public void c(int i10, f.g gVar, Object obj) {
        this.f8401b.dispatchSemanticsAction(i10, gVar, obj);
    }

    public void d() {
        this.f8401b.setSemanticsEnabled(false);
    }

    public void e() {
        this.f8401b.setSemanticsEnabled(true);
    }

    public void f(int i10) {
        this.f8401b.setAccessibilityFeatures(i10);
    }

    public void g(b bVar) {
        this.f8402c = bVar;
        this.f8401b.setAccessibilityDelegate(bVar);
    }
}
