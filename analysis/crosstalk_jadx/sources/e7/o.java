package e7;

import f7.k;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8494a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f8495b;

    /* renamed from: c  reason: collision with root package name */
    private f7.k f8496c;

    /* renamed from: d  reason: collision with root package name */
    private k.d f8497d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f8498e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f8499f;

    /* renamed from: g  reason: collision with root package name */
    private final k.c f8500g;

    /* loaded from: classes.dex */
    class a implements k.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ byte[] f8501a;

        a(byte[] bArr) {
            this.f8501a = bArr;
        }

        @Override // f7.k.d
        public void error(String str, String str2, Object obj) {
            r6.b.b("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
        }

        @Override // f7.k.d
        public void notImplemented() {
        }

        @Override // f7.k.d
        public void success(Object obj) {
            o.this.f8495b = this.f8501a;
        }
    }

    /* loaded from: classes.dex */
    class b implements k.c {
        b() {
        }

        @Override // f7.k.c
        public void onMethodCall(f7.j jVar, k.d dVar) {
            Map i10;
            String str = jVar.f8863a;
            Object obj = jVar.f8864b;
            str.hashCode();
            if (str.equals("get")) {
                o.this.f8499f = true;
                if (!o.this.f8498e) {
                    o oVar = o.this;
                    if (oVar.f8494a) {
                        oVar.f8497d = dVar;
                        return;
                    }
                }
                o oVar2 = o.this;
                i10 = oVar2.i(oVar2.f8495b);
            } else if (!str.equals("put")) {
                dVar.notImplemented();
                return;
            } else {
                o.this.f8495b = (byte[]) obj;
                i10 = null;
            }
            dVar.success(i10);
        }
    }

    o(f7.k kVar, boolean z9) {
        this.f8498e = false;
        this.f8499f = false;
        b bVar = new b();
        this.f8500g = bVar;
        this.f8496c = kVar;
        this.f8494a = z9;
        kVar.e(bVar);
    }

    public o(t6.a aVar, boolean z9) {
        this(new f7.k(aVar, "flutter/restoration", f7.s.f8878b), z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> i(byte[] bArr) {
        HashMap hashMap = new HashMap();
        hashMap.put("enabled", Boolean.TRUE);
        hashMap.put("data", bArr);
        return hashMap;
    }

    public void g() {
        this.f8495b = null;
    }

    public byte[] h() {
        return this.f8495b;
    }

    public void j(byte[] bArr) {
        this.f8498e = true;
        k.d dVar = this.f8497d;
        if (dVar != null) {
            dVar.success(i(bArr));
            this.f8497d = null;
        } else if (this.f8499f) {
            this.f8496c.d("push", i(bArr), new a(bArr));
            return;
        }
        this.f8495b = bArr;
    }
}
