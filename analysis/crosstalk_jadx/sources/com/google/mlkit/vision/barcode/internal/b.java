package com.google.mlkit.vision.barcode.internal;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import q3.bh;
import q3.cd;
import q3.dd;
import q3.ed;
import q3.fd;
import q3.gh;
import q3.h1;
import q3.pd;
import q3.qd;
import q3.qh;
import q3.rh;
import q3.vd;
import q3.vh;
import q3.yg;
import q3.zg;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final SparseArray f8176a;

    /* renamed from: b  reason: collision with root package name */
    private static final SparseArray f8177b;

    /* renamed from: c  reason: collision with root package name */
    static final AtomicReference f8178c;
    @SuppressLint({"UseSparseArrays"})

    /* renamed from: d  reason: collision with root package name */
    private static final Map f8179d;

    static {
        SparseArray sparseArray = new SparseArray();
        f8176a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        f8177b = sparseArray2;
        f8178c = new AtomicReference();
        sparseArray.put(-1, pd.FORMAT_UNKNOWN);
        sparseArray.put(1, pd.FORMAT_CODE_128);
        sparseArray.put(2, pd.FORMAT_CODE_39);
        sparseArray.put(4, pd.FORMAT_CODE_93);
        sparseArray.put(8, pd.FORMAT_CODABAR);
        sparseArray.put(16, pd.FORMAT_DATA_MATRIX);
        sparseArray.put(32, pd.FORMAT_EAN_13);
        sparseArray.put(64, pd.FORMAT_EAN_8);
        sparseArray.put(RecognitionOptions.ITF, pd.FORMAT_ITF);
        sparseArray.put(RecognitionOptions.QR_CODE, pd.FORMAT_QR_CODE);
        sparseArray.put(RecognitionOptions.UPC_A, pd.FORMAT_UPC_A);
        sparseArray.put(RecognitionOptions.UPC_E, pd.FORMAT_UPC_E);
        sparseArray.put(RecognitionOptions.PDF417, pd.FORMAT_PDF417);
        sparseArray.put(RecognitionOptions.AZTEC, pd.FORMAT_AZTEC);
        sparseArray2.put(0, qd.TYPE_UNKNOWN);
        sparseArray2.put(1, qd.TYPE_CONTACT_INFO);
        sparseArray2.put(2, qd.TYPE_EMAIL);
        sparseArray2.put(3, qd.TYPE_ISBN);
        sparseArray2.put(4, qd.TYPE_PHONE);
        sparseArray2.put(5, qd.TYPE_PRODUCT);
        sparseArray2.put(6, qd.TYPE_SMS);
        sparseArray2.put(7, qd.TYPE_TEXT);
        sparseArray2.put(8, qd.TYPE_URL);
        sparseArray2.put(9, qd.TYPE_WIFI);
        sparseArray2.put(10, qd.TYPE_GEO);
        sparseArray2.put(11, qd.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, qd.TYPE_DRIVER_LICENSE);
        HashMap hashMap = new HashMap();
        f8179d = hashMap;
        hashMap.put(1, yg.CODE_128);
        hashMap.put(2, yg.CODE_39);
        hashMap.put(4, yg.CODE_93);
        hashMap.put(8, yg.CODABAR);
        hashMap.put(16, yg.DATA_MATRIX);
        hashMap.put(32, yg.EAN_13);
        hashMap.put(64, yg.EAN_8);
        hashMap.put(Integer.valueOf((int) RecognitionOptions.ITF), yg.ITF);
        hashMap.put(Integer.valueOf((int) RecognitionOptions.QR_CODE), yg.QR_CODE);
        hashMap.put(Integer.valueOf((int) RecognitionOptions.UPC_A), yg.UPC_A);
        hashMap.put(Integer.valueOf((int) RecognitionOptions.UPC_E), yg.UPC_E);
        hashMap.put(Integer.valueOf((int) RecognitionOptions.PDF417), yg.PDF417);
        hashMap.put(Integer.valueOf((int) RecognitionOptions.AZTEC), yg.AZTEC);
    }

    public static pd a(int i10) {
        pd pdVar = (pd) f8176a.get(i10);
        return pdVar == null ? pd.FORMAT_UNKNOWN : pdVar;
    }

    public static qd b(int i10) {
        qd qdVar = (qd) f8177b.get(i10);
        return qdVar == null ? qd.TYPE_UNKNOWN : qdVar;
    }

    public static bh c(z5.b bVar) {
        int a10 = bVar.a();
        h1 h1Var = new h1();
        if (a10 == 0) {
            h1Var.f(f8179d.values());
        } else {
            for (Map.Entry entry : f8179d.entrySet()) {
                if ((((Integer) entry.getKey()).intValue() & a10) != 0) {
                    h1Var.e((yg) entry.getValue());
                }
            }
        }
        zg zgVar = new zg();
        zgVar.b(h1Var.g());
        return zgVar.c();
    }

    public static String d() {
        return true != f() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(rh rhVar, final dd ddVar) {
        rhVar.f(new qh() { // from class: com.google.mlkit.vision.barcode.internal.a
            @Override // q3.qh
            public final gh zza() {
                dd ddVar2 = dd.this;
                fd fdVar = new fd();
                fdVar.e(b.f() ? cd.TYPE_THICK : cd.TYPE_THIN);
                vd vdVar = new vd();
                vdVar.b(ddVar2);
                fdVar.h(vdVar.c());
                return vh.e(fdVar);
            }
        }, ed.ON_DEVICE_BARCODE_LOAD);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f() {
        AtomicReference atomicReference = f8178c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean c10 = k.c(x5.i.c().b());
        atomicReference.set(Boolean.valueOf(c10));
        return c10;
    }
}
