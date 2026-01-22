package com.android.billingclient.api;

import android.text.TextUtils;
import com.android.billingclient.api.i;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private boolean f6035a;

    /* renamed from: b  reason: collision with root package name */
    private String f6036b;

    /* renamed from: c  reason: collision with root package name */
    private String f6037c;

    /* renamed from: d  reason: collision with root package name */
    private c f6038d;

    /* renamed from: e  reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.j f6039e;

    /* renamed from: f  reason: collision with root package name */
    private ArrayList f6040f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f6041g;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f6042a;

        /* renamed from: b  reason: collision with root package name */
        private String f6043b;

        /* renamed from: c  reason: collision with root package name */
        private List f6044c;

        /* renamed from: d  reason: collision with root package name */
        private ArrayList f6045d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f6046e;

        /* renamed from: f  reason: collision with root package name */
        private c.a f6047f;

        /* synthetic */ a(c2.z zVar) {
            c.a a10 = c.a();
            c.a.h(a10);
            this.f6047f = a10;
        }

        public g a() {
            ArrayList arrayList = this.f6045d;
            boolean z9 = true;
            boolean z10 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            List list = this.f6044c;
            boolean z11 = (list == null || list.isEmpty()) ? false : true;
            if (z10 || z11) {
                if (z10 && z11) {
                    throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
                }
                if (!z10) {
                    b bVar = (b) this.f6044c.get(0);
                    for (int i10 = 0; i10 < this.f6044c.size(); i10++) {
                        b bVar2 = (b) this.f6044c.get(i10);
                        if (bVar2 == null) {
                            throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                        }
                        if (i10 != 0 && !bVar2.b().e().equals(bVar.b().e()) && !bVar2.b().e().equals("play_pass_subs")) {
                            throw new IllegalArgumentException("All products should have same ProductType.");
                        }
                    }
                    String h10 = bVar.b().h();
                    for (b bVar3 : this.f6044c) {
                        if (!bVar.b().e().equals("play_pass_subs") && !bVar3.b().e().equals("play_pass_subs") && !h10.equals(bVar3.b().h())) {
                            throw new IllegalArgumentException("All products must have the same package name.");
                        }
                    }
                } else if (this.f6045d.contains(null)) {
                    throw new IllegalArgumentException("SKU cannot be null.");
                } else {
                    if (this.f6045d.size() > 1) {
                        SkuDetails skuDetails = (SkuDetails) this.f6045d.get(0);
                        String b10 = skuDetails.b();
                        ArrayList arrayList2 = this.f6045d;
                        int size = arrayList2.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            SkuDetails skuDetails2 = (SkuDetails) arrayList2.get(i11);
                            if (!b10.equals("play_pass_subs") && !skuDetails2.b().equals("play_pass_subs") && !b10.equals(skuDetails2.b())) {
                                throw new IllegalArgumentException("SKUs should have the same type.");
                            }
                        }
                        String f10 = skuDetails.f();
                        ArrayList arrayList3 = this.f6045d;
                        int size2 = arrayList3.size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            SkuDetails skuDetails3 = (SkuDetails) arrayList3.get(i12);
                            if (!b10.equals("play_pass_subs") && !skuDetails3.b().equals("play_pass_subs") && !f10.equals(skuDetails3.f())) {
                                throw new IllegalArgumentException("All SKUs must have the same package name.");
                            }
                        }
                    }
                }
                g gVar = new g(null);
                if ((!z10 || ((SkuDetails) this.f6045d.get(0)).f().isEmpty()) && (!z11 || ((b) this.f6044c.get(0)).b().h().isEmpty())) {
                    z9 = false;
                }
                gVar.f6035a = z9;
                gVar.f6036b = this.f6042a;
                gVar.f6037c = this.f6043b;
                gVar.f6038d = this.f6047f.a();
                ArrayList arrayList4 = this.f6045d;
                gVar.f6040f = arrayList4 != null ? new ArrayList(arrayList4) : new ArrayList();
                gVar.f6041g = this.f6046e;
                List list2 = this.f6044c;
                gVar.f6039e = list2 != null ? com.google.android.gms.internal.play_billing.j.z(list2) : com.google.android.gms.internal.play_billing.j.A();
                return gVar;
            }
            throw new IllegalArgumentException("Details of the products must be provided.");
        }

        public a b(String str) {
            this.f6042a = str;
            return this;
        }

        public a c(String str) {
            this.f6043b = str;
            return this;
        }

        public a d(List<b> list) {
            this.f6044c = new ArrayList(list);
            return this;
        }

        public a e(c cVar) {
            this.f6047f = c.d(cVar);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final i f6048a;

        /* renamed from: b  reason: collision with root package name */
        private final String f6049b;

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private i f6050a;

            /* renamed from: b  reason: collision with root package name */
            private String f6051b;

            /* synthetic */ a(c2.a0 a0Var) {
            }

            public b a() {
                com.google.android.gms.internal.play_billing.b.c(this.f6050a, "ProductDetails is required for constructing ProductDetailsParams.");
                if (this.f6050a.f() != null) {
                    com.google.android.gms.internal.play_billing.b.c(this.f6051b, "offerToken is required for constructing ProductDetailsParams for subscriptions.");
                }
                return new b(this, null);
            }

            public a b(String str) {
                this.f6051b = str;
                return this;
            }

            public a c(i iVar) {
                this.f6050a = iVar;
                if (iVar.c() != null) {
                    iVar.c().getClass();
                    i.a c10 = iVar.c();
                    if (c10.d() != null) {
                        this.f6051b = c10.d();
                    }
                }
                return this;
            }
        }

        /* synthetic */ b(a aVar, c2.b0 b0Var) {
            this.f6048a = aVar.f6050a;
            this.f6049b = aVar.f6051b;
        }

        public static a a() {
            return new a(null);
        }

        public final i b() {
            return this.f6048a;
        }

        public final String c() {
            return this.f6049b;
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private String f6052a;

        /* renamed from: b  reason: collision with root package name */
        private String f6053b;

        /* renamed from: c  reason: collision with root package name */
        private int f6054c = 0;

        /* renamed from: d  reason: collision with root package name */
        private int f6055d = 0;

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private String f6056a;

            /* renamed from: b  reason: collision with root package name */
            private String f6057b;

            /* renamed from: c  reason: collision with root package name */
            private boolean f6058c;

            /* renamed from: d  reason: collision with root package name */
            private int f6059d = 0;

            /* renamed from: e  reason: collision with root package name */
            private int f6060e = 0;

            /* synthetic */ a(c2.c0 c0Var) {
            }

            static /* synthetic */ a h(a aVar) {
                aVar.f6058c = true;
                return aVar;
            }

            public c a() {
                boolean z9 = (TextUtils.isEmpty(this.f6056a) && TextUtils.isEmpty(null)) ? false : true;
                boolean isEmpty = true ^ TextUtils.isEmpty(this.f6057b);
                if (z9 && isEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (this.f6058c || z9 || isEmpty) {
                    c cVar = new c(null);
                    cVar.f6052a = this.f6056a;
                    cVar.f6054c = this.f6059d;
                    cVar.f6055d = this.f6060e;
                    cVar.f6053b = this.f6057b;
                    return cVar;
                }
                throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
            }

            public a b(String str) {
                this.f6056a = str;
                return this;
            }

            @Deprecated
            public a c(String str) {
                this.f6056a = str;
                return this;
            }

            public a d(String str) {
                this.f6057b = str;
                return this;
            }

            @Deprecated
            public a e(int i10) {
                this.f6059d = i10;
                return this;
            }

            @Deprecated
            public a f(int i10) {
                this.f6059d = i10;
                return this;
            }

            public a g(int i10) {
                this.f6060e = i10;
                return this;
            }
        }

        /* synthetic */ c(c2.d0 d0Var) {
        }

        public static a a() {
            return new a(null);
        }

        static /* bridge */ /* synthetic */ a d(c cVar) {
            a a10 = a();
            a10.c(cVar.f6052a);
            a10.f(cVar.f6054c);
            a10.g(cVar.f6055d);
            a10.d(cVar.f6053b);
            return a10;
        }

        @Deprecated
        final int b() {
            return this.f6054c;
        }

        final int c() {
            return this.f6055d;
        }

        final String e() {
            return this.f6052a;
        }

        final String f() {
            return this.f6053b;
        }
    }

    /* synthetic */ g(c2.e0 e0Var) {
    }

    public static a a() {
        return new a(null);
    }

    @Deprecated
    public final int b() {
        return this.f6038d.b();
    }

    public final int c() {
        return this.f6038d.c();
    }

    public final String d() {
        return this.f6036b;
    }

    public final String e() {
        return this.f6037c;
    }

    public final String f() {
        return this.f6038d.e();
    }

    public final String g() {
        return this.f6038d.f();
    }

    public final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f6040f);
        return arrayList;
    }

    public final List i() {
        return this.f6039e;
    }

    public final boolean q() {
        return this.f6041g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean r() {
        return (this.f6036b == null && this.f6037c == null && this.f6038d.f() == null && this.f6038d.b() == 0 && this.f6038d.c() == 0 && !this.f6035a && !this.f6041g) ? false : true;
    }
}
