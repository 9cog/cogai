package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.util.Log;
import b3.r;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.ArrayList;
import java.util.List;
import q3.dd;
import q3.m;
import q3.o;
import q3.rh;
import q3.uh;
/* loaded from: classes.dex */
final class l implements j {

    /* renamed from: a  reason: collision with root package name */
    private boolean f8211a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f8212b;

    /* renamed from: c  reason: collision with root package name */
    private final q3.i f8213c;

    /* renamed from: d  reason: collision with root package name */
    private final rh f8214d;

    /* renamed from: e  reason: collision with root package name */
    private q3.k f8215e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Context context, z5.b bVar, rh rhVar) {
        q3.i iVar = new q3.i();
        this.f8213c = iVar;
        this.f8212b = context;
        iVar.f13139e = bVar.a();
        this.f8214d = rhVar;
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final boolean a() {
        if (this.f8215e != null) {
            return false;
        }
        try {
            q3.k a12 = m.g(DynamiteModule.d(this.f8212b, DynamiteModule.f6462b, "com.google.android.gms.vision.dynamite").c("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).a1(k3.b.G1(this.f8212b), this.f8213c);
            this.f8215e = a12;
            if (a12 == null && !this.f8211a) {
                Log.d("LegacyBarcodeScanner", "Request optional module download.");
                x5.m.c(this.f8212b, "barcode");
                this.f8211a = true;
                b.e(this.f8214d, dd.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new t5.a("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            b.e(this.f8214d, dd.NO_ERROR);
            return false;
        } catch (RemoteException e10) {
            throw new t5.a("Failed to create legacy barcode detector.", 13, e10);
        } catch (DynamiteModule.a e11) {
            throw new t5.a("Failed to load deprecated vision dynamite module.", 13, e11);
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final List b(e6.a aVar) {
        uh[] H1;
        k3.a G1;
        if (this.f8215e == null) {
            a();
        }
        q3.k kVar = this.f8215e;
        if (kVar != null) {
            q3.k kVar2 = (q3.k) r.k(kVar);
            o oVar = new o(aVar.k(), aVar.g(), 0, 0L, f6.b.a(aVar.j()));
            try {
                int f10 = aVar.f();
                if (f10 != -1) {
                    if (f10 == 17) {
                        G1 = k3.b.G1(aVar.d());
                    } else if (f10 == 35) {
                        Image.Plane[] planeArr = (Image.Plane[]) r.k(aVar.i());
                        oVar.f13383e = planeArr[0].getRowStride();
                        G1 = k3.b.G1(planeArr[0].getBuffer());
                    } else if (f10 != 842094169) {
                        throw new t5.a("Unsupported image format: " + aVar.f(), 3);
                    } else {
                        G1 = k3.b.G1(f6.c.d().c(aVar, false));
                    }
                    H1 = kVar2.G1(G1, oVar);
                } else {
                    H1 = kVar2.H1(k3.b.G1(aVar.c()), oVar);
                }
                ArrayList arrayList = new ArrayList();
                for (uh uhVar : H1) {
                    arrayList.add(new b6.a(new d6.c(uhVar), aVar.e()));
                }
                return arrayList;
            } catch (RemoteException e10) {
                throw new t5.a("Failed to detect with legacy barcode detector", 13, e10);
            }
        }
        throw new t5.a("Error initializing the legacy barcode scanner.", 14);
    }

    @Override // com.google.mlkit.vision.barcode.internal.j
    public final void zzb() {
        q3.k kVar = this.f8215e;
        if (kVar != null) {
            try {
                kVar.c();
            } catch (RemoteException e10) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e10);
            }
            this.f8215e = null;
        }
    }
}
