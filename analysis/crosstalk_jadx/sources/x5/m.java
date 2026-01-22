package x5;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public static final y2.c[] f16364a = new y2.c[0];

    /* renamed from: b  reason: collision with root package name */
    public static final y2.c f16365b;

    /* renamed from: c  reason: collision with root package name */
    public static final y2.c f16366c;

    /* renamed from: d  reason: collision with root package name */
    public static final y2.c f16367d;

    /* renamed from: e  reason: collision with root package name */
    public static final y2.c f16368e;

    /* renamed from: f  reason: collision with root package name */
    public static final y2.c f16369f;

    /* renamed from: g  reason: collision with root package name */
    public static final y2.c f16370g;

    /* renamed from: h  reason: collision with root package name */
    public static final y2.c f16371h;

    /* renamed from: i  reason: collision with root package name */
    public static final y2.c f16372i;

    /* renamed from: j  reason: collision with root package name */
    public static final y2.c f16373j;

    /* renamed from: k  reason: collision with root package name */
    public static final y2.c f16374k;

    /* renamed from: l  reason: collision with root package name */
    public static final y2.c f16375l;

    /* renamed from: m  reason: collision with root package name */
    public static final y2.c f16376m;

    /* renamed from: n  reason: collision with root package name */
    public static final y2.c f16377n;

    /* renamed from: o  reason: collision with root package name */
    public static final y2.c f16378o;

    /* renamed from: p  reason: collision with root package name */
    public static final y2.c f16379p;

    /* renamed from: q  reason: collision with root package name */
    public static final y2.c f16380q;

    /* renamed from: r  reason: collision with root package name */
    public static final y2.c f16381r;

    /* renamed from: s  reason: collision with root package name */
    public static final y2.c f16382s;

    /* renamed from: t  reason: collision with root package name */
    public static final y2.c f16383t;

    /* renamed from: u  reason: collision with root package name */
    public static final y2.c f16384u;

    /* renamed from: v  reason: collision with root package name */
    public static final y2.c f16385v;

    /* renamed from: w  reason: collision with root package name */
    private static final p3.q f16386w;

    /* renamed from: x  reason: collision with root package name */
    private static final p3.q f16387x;

    static {
        y2.c cVar = new y2.c("vision.barcode", 1L);
        f16365b = cVar;
        y2.c cVar2 = new y2.c("vision.custom.ica", 1L);
        f16366c = cVar2;
        y2.c cVar3 = new y2.c("vision.face", 1L);
        f16367d = cVar3;
        y2.c cVar4 = new y2.c("vision.ica", 1L);
        f16368e = cVar4;
        y2.c cVar5 = new y2.c("vision.ocr", 1L);
        f16369f = cVar5;
        f16370g = new y2.c("mlkit.ocr.chinese", 1L);
        f16371h = new y2.c("mlkit.ocr.common", 1L);
        f16372i = new y2.c("mlkit.ocr.devanagari", 1L);
        f16373j = new y2.c("mlkit.ocr.japanese", 1L);
        f16374k = new y2.c("mlkit.ocr.korean", 1L);
        y2.c cVar6 = new y2.c("mlkit.langid", 1L);
        f16375l = cVar6;
        y2.c cVar7 = new y2.c("mlkit.nlclassifier", 1L);
        f16376m = cVar7;
        y2.c cVar8 = new y2.c("tflite_dynamite", 1L);
        f16377n = cVar8;
        y2.c cVar9 = new y2.c("mlkit.barcode.ui", 1L);
        f16378o = cVar9;
        y2.c cVar10 = new y2.c("mlkit.smartreply", 1L);
        f16379p = cVar10;
        f16380q = new y2.c("mlkit.image.caption", 1L);
        f16381r = new y2.c("mlkit.docscan.detect", 1L);
        f16382s = new y2.c("mlkit.docscan.crop", 1L);
        f16383t = new y2.c("mlkit.docscan.enhance", 1L);
        f16384u = new y2.c("mlkit.quality.aesthetic", 1L);
        f16385v = new y2.c("mlkit.quality.technical", 1L);
        p3.p pVar = new p3.p();
        pVar.a("barcode", cVar);
        pVar.a("custom_ica", cVar2);
        pVar.a("face", cVar3);
        pVar.a("ica", cVar4);
        pVar.a("ocr", cVar5);
        pVar.a("langid", cVar6);
        pVar.a("nlclassifier", cVar7);
        pVar.a("tflite_dynamite", cVar8);
        pVar.a("barcode_ui", cVar9);
        pVar.a("smart_reply", cVar10);
        f16386w = pVar.b();
        p3.p pVar2 = new p3.p();
        pVar2.a("com.google.android.gms.vision.barcode", cVar);
        pVar2.a("com.google.android.gms.vision.custom.ica", cVar2);
        pVar2.a("com.google.android.gms.vision.face", cVar3);
        pVar2.a("com.google.android.gms.vision.ica", cVar4);
        pVar2.a("com.google.android.gms.vision.ocr", cVar5);
        pVar2.a("com.google.android.gms.mlkit.langid", cVar6);
        pVar2.a("com.google.android.gms.mlkit.nlclassifier", cVar7);
        pVar2.a("com.google.android.gms.tflite_dynamite", cVar8);
        pVar2.a("com.google.android.gms.mlkit_smartreply", cVar10);
        f16387x = pVar2.b();
    }

    @Deprecated
    public static boolean a(Context context, List<String> list) {
        if (y2.e.f().a(context) >= 221500000) {
            return b(context, f(f16387x, list));
        }
        try {
            for (String str : list) {
                DynamiteModule.d(context, DynamiteModule.f6462b, str);
            }
            return true;
        } catch (DynamiteModule.a unused) {
            return false;
        }
    }

    public static boolean b(Context context, final y2.c[] cVarArr) {
        try {
            return ((e3.b) w3.o.a(e3.c.a(context).f(new z2.g() { // from class: x5.b0
                @Override // z2.g
                public final y2.c[] a() {
                    y2.c[] cVarArr2 = cVarArr;
                    y2.c[] cVarArr3 = m.f16364a;
                    return cVarArr2;
                }
            }).e(new w3.g() { // from class: x5.c0
                @Override // w3.g
                public final void d(Exception exc) {
                    Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
                }
            }))).b();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e10);
            return false;
        }
    }

    @Deprecated
    public static void c(Context context, String str) {
        d(context, p3.n.w(str));
    }

    @Deprecated
    public static void d(Context context, List<String> list) {
        if (y2.e.f().a(context) >= 221500000) {
            e(context, f(f16386w, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void e(Context context, final y2.c[] cVarArr) {
        e3.c.a(context).d(e3.f.d().a(new z2.g() { // from class: x5.d0
            @Override // z2.g
            public final y2.c[] a() {
                y2.c[] cVarArr2 = cVarArr;
                y2.c[] cVarArr3 = m.f16364a;
                return cVarArr2;
            }
        }).b()).e(new w3.g() { // from class: x5.e0
            @Override // w3.g
            public final void d(Exception exc) {
                Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
            }
        });
    }

    private static y2.c[] f(Map map, List list) {
        y2.c[] cVarArr = new y2.c[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            cVarArr[i10] = (y2.c) b3.r.k((y2.c) map.get(list.get(i10)));
        }
        return cVarArr;
    }
}
