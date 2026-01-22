package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import b3.r;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.List;
import q3.dd;
import q3.gj;
import q3.ij;
import q3.jj;
import q3.k1;
import q3.qj;
import q3.rh;
import q3.wi;
import q3.yi;
import x5.m;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class k implements j {

    /* renamed from: h  reason: collision with root package name */
    private static final k1 f8203h = k1.x("com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite");

    /* renamed from: a  reason: collision with root package name */
    private boolean f8204a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f8205b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f8206c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f8207d;

    /* renamed from: e  reason: collision with root package name */
    private final z5.b f8208e;

    /* renamed from: f  reason: collision with root package name */
    private final rh f8209f;

    /* renamed from: g  reason: collision with root package name */
    private gj f8210g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Context context, z5.b bVar, rh rhVar) {
        this.f8207d = context;
        this.f8208e = bVar;
        this.f8209f = rhVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(Context context) {
        return DynamiteModule.a(context, ModuleDescriptor.MODULE_ID) > 0;
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final boolean a() {
        if (this.f8210g != null) {
            return this.f8205b;
        }
        if (c(this.f8207d)) {
            this.f8205b = true;
            try {
                this.f8210g = d(DynamiteModule.f6463c, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e10) {
                throw new t5.a("Failed to create thick barcode scanner.", 13, e10);
            } catch (DynamiteModule.a e11) {
                throw new t5.a("Failed to load the bundled barcode module.", 13, e11);
            }
        } else {
            this.f8205b = false;
            if (!m.a(this.f8207d, f8203h)) {
                if (!this.f8206c) {
                    m.d(this.f8207d, k1.x("barcode", "tflite_dynamite"));
                    this.f8206c = true;
                }
                b.e(this.f8209f, dd.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new t5.a("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.f8210g = d(DynamiteModule.f6462b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | DynamiteModule.a e12) {
                b.e(this.f8209f, dd.OPTIONAL_MODULE_INIT_ERROR);
                throw new t5.a("Failed to create thin barcode scanner.", 13, e12);
            }
        }
        b.e(this.f8209f, dd.NO_ERROR);
        return this.f8205b;
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final List b(e6.a aVar) {
        if (this.f8210g == null) {
            a();
        }
        gj gjVar = (gj) r.k(this.f8210g);
        if (!this.f8204a) {
            try {
                gjVar.b();
                this.f8204a = true;
            } catch (RemoteException e10) {
                throw new t5.a("Failed to init barcode scanner.", 13, e10);
            }
        }
        int k10 = aVar.k();
        if (aVar.f() == 35) {
            k10 = ((Image.Plane[]) r.k(aVar.i()))[0].getRowStride();
        }
        try {
            List<wi> G1 = gjVar.G1(f6.d.b().a(aVar), new qj(aVar.f(), k10, aVar.g(), f6.b.a(aVar.j()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            for (wi wiVar : G1) {
                arrayList.add(new b6.a(new d6.b(wiVar), aVar.e()));
            }
            return arrayList;
        } catch (RemoteException e11) {
            throw new t5.a("Failed to run barcode scanner.", 13, e11);
        }
    }

    final gj d(DynamiteModule.b bVar, String str, String str2) {
        boolean z9;
        jj g10 = ij.g(DynamiteModule.d(this.f8207d, bVar, str).c(str2));
        k3.a G1 = k3.b.G1(this.f8207d);
        int a10 = this.f8208e.a();
        if (this.f8208e.d()) {
            z9 = true;
        } else {
            this.f8208e.b();
            z9 = false;
        }
        return g10.q1(G1, new yi(a10, z9));
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final void zzb() {
        gj gjVar = this.f8210g;
        if (gjVar != null) {
            try {
                gjVar.e();
            } catch (RemoteException e10) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e10);
            }
            this.f8210g = null;
            this.f8204a = false;
        }
    }
}
