package com.android.billingclient.api;

import java.util.HashSet;
import java.util.List;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.j f6140a;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private com.google.android.gms.internal.play_billing.j f6141a;

        /* synthetic */ a(c2.q0 q0Var) {
        }

        public j a() {
            return new j(this, null);
        }

        public a b(List<b> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            for (b bVar : list) {
                if (!"play_pass_subs".equals(bVar.c())) {
                    hashSet.add(bVar.c());
                }
            }
            if (hashSet.size() <= 1) {
                this.f6141a = com.google.android.gms.internal.play_billing.j.z(list);
                return this;
            }
            throw new IllegalArgumentException("All products should be of the same product type.");
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f6142a;

        /* renamed from: b  reason: collision with root package name */
        private final String f6143b;

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private String f6144a;

            /* renamed from: b  reason: collision with root package name */
            private String f6145b;

            /* synthetic */ a(c2.r0 r0Var) {
            }

            public b a() {
                if ("first_party".equals(this.f6145b)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f6144a != null) {
                    if (this.f6145b != null) {
                        return new b(this, null);
                    }
                    throw new IllegalArgumentException("Product type must be provided.");
                }
                throw new IllegalArgumentException("Product id must be provided.");
            }

            public a b(String str) {
                this.f6144a = str;
                return this;
            }

            public a c(String str) {
                this.f6145b = str;
                return this;
            }
        }

        /* synthetic */ b(a aVar, c2.s0 s0Var) {
            this.f6142a = aVar.f6144a;
            this.f6143b = aVar.f6145b;
        }

        public static a a() {
            return new a(null);
        }

        public final String b() {
            return this.f6142a;
        }

        public final String c() {
            return this.f6143b;
        }
    }

    /* synthetic */ j(a aVar, c2.t0 t0Var) {
        this.f6140a = aVar.f6141a;
    }

    public static a a() {
        return new a(null);
    }

    public final com.google.android.gms.internal.play_billing.j b() {
        return this.f6140a;
    }

    public final String c() {
        return ((b) this.f6140a.get(0)).c();
    }
}
