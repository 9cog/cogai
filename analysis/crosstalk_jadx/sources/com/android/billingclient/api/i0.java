package com.android.billingclient.api;

import com.android.billingclient.api.h;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class i0 {
    static final h A;
    static final h B;
    static final h C;
    static final h D;
    static final h E;
    static final h F;

    /* renamed from: a  reason: collision with root package name */
    static final h f6112a;

    /* renamed from: b  reason: collision with root package name */
    static final h f6113b;

    /* renamed from: c  reason: collision with root package name */
    static final h f6114c;

    /* renamed from: d  reason: collision with root package name */
    static final h f6115d;

    /* renamed from: e  reason: collision with root package name */
    static final h f6116e;

    /* renamed from: f  reason: collision with root package name */
    static final h f6117f;

    /* renamed from: g  reason: collision with root package name */
    static final h f6118g;

    /* renamed from: h  reason: collision with root package name */
    static final h f6119h;

    /* renamed from: i  reason: collision with root package name */
    static final h f6120i;

    /* renamed from: j  reason: collision with root package name */
    static final h f6121j;

    /* renamed from: k  reason: collision with root package name */
    static final h f6122k;

    /* renamed from: l  reason: collision with root package name */
    static final h f6123l;

    /* renamed from: m  reason: collision with root package name */
    static final h f6124m;

    /* renamed from: n  reason: collision with root package name */
    static final h f6125n;

    /* renamed from: o  reason: collision with root package name */
    static final h f6126o;

    /* renamed from: p  reason: collision with root package name */
    static final h f6127p;

    /* renamed from: q  reason: collision with root package name */
    static final h f6128q;

    /* renamed from: r  reason: collision with root package name */
    static final h f6129r;

    /* renamed from: s  reason: collision with root package name */
    static final h f6130s;

    /* renamed from: t  reason: collision with root package name */
    static final h f6131t;

    /* renamed from: u  reason: collision with root package name */
    static final h f6132u;

    /* renamed from: v  reason: collision with root package name */
    static final h f6133v;

    /* renamed from: w  reason: collision with root package name */
    static final h f6134w;

    /* renamed from: x  reason: collision with root package name */
    static final h f6135x;

    /* renamed from: y  reason: collision with root package name */
    static final h f6136y;

    /* renamed from: z  reason: collision with root package name */
    static final h f6137z;

    static {
        h.a c10 = h.c();
        c10.c(3);
        c10.b("Google Play In-app Billing API version is less than 3");
        f6112a = c10.a();
        h.a c11 = h.c();
        c11.c(3);
        c11.b("Google Play In-app Billing API version is less than 9");
        f6113b = c11.a();
        h.a c12 = h.c();
        c12.c(3);
        c12.b("Billing service unavailable on device.");
        f6114c = c12.a();
        h.a c13 = h.c();
        c13.c(5);
        c13.b("Client is already in the process of connecting to billing service.");
        f6115d = c13.a();
        h.a c14 = h.c();
        c14.c(5);
        c14.b("The list of SKUs can't be empty.");
        f6116e = c14.a();
        h.a c15 = h.c();
        c15.c(5);
        c15.b("SKU type can't be empty.");
        f6117f = c15.a();
        h.a c16 = h.c();
        c16.c(5);
        c16.b("Product type can't be empty.");
        f6118g = c16.a();
        h.a c17 = h.c();
        c17.c(-2);
        c17.b("Client does not support extra params.");
        f6119h = c17.a();
        h.a c18 = h.c();
        c18.c(5);
        c18.b("Invalid purchase token.");
        f6120i = c18.a();
        h.a c19 = h.c();
        c19.c(6);
        c19.b("An internal error occurred.");
        f6121j = c19.a();
        h.a c20 = h.c();
        c20.c(5);
        c20.b("SKU can't be null.");
        f6122k = c20.a();
        h.a c21 = h.c();
        c21.c(0);
        f6123l = c21.a();
        h.a c22 = h.c();
        c22.c(-1);
        c22.b("Service connection is disconnected.");
        f6124m = c22.a();
        h.a c23 = h.c();
        c23.c(2);
        c23.b("Timeout communicating with service.");
        f6125n = c23.a();
        h.a c24 = h.c();
        c24.c(-2);
        c24.b("Client does not support subscriptions.");
        f6126o = c24.a();
        h.a c25 = h.c();
        c25.c(-2);
        c25.b("Client does not support subscriptions update.");
        f6127p = c25.a();
        h.a c26 = h.c();
        c26.c(-2);
        c26.b("Client does not support get purchase history.");
        f6128q = c26.a();
        h.a c27 = h.c();
        c27.c(-2);
        c27.b("Client does not support price change confirmation.");
        f6129r = c27.a();
        h.a c28 = h.c();
        c28.c(-2);
        c28.b("Play Store version installed does not support cross selling products.");
        f6130s = c28.a();
        h.a c29 = h.c();
        c29.c(-2);
        c29.b("Client does not support multi-item purchases.");
        f6131t = c29.a();
        h.a c30 = h.c();
        c30.c(-2);
        c30.b("Client does not support offer_id_token.");
        f6132u = c30.a();
        h.a c31 = h.c();
        c31.c(-2);
        c31.b("Client does not support ProductDetails.");
        f6133v = c31.a();
        h.a c32 = h.c();
        c32.c(-2);
        c32.b("Client does not support in-app messages.");
        f6134w = c32.a();
        h.a c33 = h.c();
        c33.c(-2);
        c33.b("Client does not support user choice billing.");
        f6135x = c33.a();
        h.a c34 = h.c();
        c34.c(-2);
        c34.b("Play Store version installed does not support external offer.");
        f6136y = c34.a();
        h.a c35 = h.c();
        c35.c(5);
        c35.b("Unknown feature");
        f6137z = c35.a();
        h.a c36 = h.c();
        c36.c(-2);
        c36.b("Play Store version installed does not support get billing config.");
        A = c36.a();
        h.a c37 = h.c();
        c37.c(-2);
        c37.b("Query product details with serialized docid is not supported.");
        B = c37.a();
        h.a c38 = h.c();
        c38.c(4);
        c38.b("Item is unavailable for purchase.");
        C = c38.a();
        h.a c39 = h.c();
        c39.c(-2);
        c39.b("Query product details with developer specified account is not supported.");
        D = c39.a();
        h.a c40 = h.c();
        c40.c(-2);
        c40.b("Play Store version installed does not support alternative billing only.");
        E = c40.a();
        h.a c41 = h.c();
        c41.c(5);
        c41.b("To use this API you must specify a PurchasesUpdateListener when initializing a BillingClient.");
        F = c41.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h a(int i10, String str) {
        h.a c10 = h.c();
        c10.c(i10);
        c10.b(str);
        return c10.a();
    }
}
