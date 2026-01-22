package com.android.billingclient.api;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private int f6064a;

    /* renamed from: b  reason: collision with root package name */
    private String f6065b;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f6066a;

        /* renamed from: b  reason: collision with root package name */
        private String f6067b = "";

        /* synthetic */ a(c2.f0 f0Var) {
        }

        public h a() {
            h hVar = new h();
            hVar.f6064a = this.f6066a;
            hVar.f6065b = this.f6067b;
            return hVar;
        }

        public a b(String str) {
            this.f6067b = str;
            return this;
        }

        public a c(int i10) {
            this.f6066a = i10;
            return this;
        }
    }

    public static a c() {
        return new a(null);
    }

    public String a() {
        return this.f6065b;
    }

    public int b() {
        return this.f6064a;
    }

    public String toString() {
        String h10 = com.google.android.gms.internal.play_billing.b0.h(this.f6064a);
        String str = this.f6065b;
        return "Response Code: " + h10 + ", Debug Message: " + str;
    }
}
