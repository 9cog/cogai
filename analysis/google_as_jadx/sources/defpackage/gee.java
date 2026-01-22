package defpackage;

import android.graphics.Bitmap;
import com.google.android.libraries.barhopper.RecognitionOptions;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: gee  reason: default package */
/* loaded from: classes.dex */
public final class gee implements gcb {
    private static final lph a = flx.a;
    private static final RecognitionOptions b;
    private final gdy c;

    static {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        recognitionOptions.setBarcodeFormats(6416);
        b = recognitionOptions;
    }

    public gee(gdy gdyVar) {
        this.c = gdyVar;
    }

    @Override // defpackage.gcb
    public final gcc a() {
        return new gcc(msg.SCREENSHOT_INTELLIGENCE_BARCODE_EXTRACT_PARSE_CONTENTS, null);
    }

    @Override // defpackage.gcb
    public final String b() {
        return "BarcodeExtractScreenProcessor";
    }

    @Override // defpackage.gcb
    public final /* synthetic */ lgq d(gca gcaVar) {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final lgq e(nzn nznVar, gca gcaVar, foo fooVar) {
        if (dyv.a.equals((dyv) nznVar.A(gef.a))) {
            Bitmap bitmap = gcaVar.a;
            if (bitmap == null) {
                ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/BarcodeExtractScreenProcessor", "parseContents", 52, "BarcodeExtractScreenProcessor.java")).s("Bitmap not provided.");
                int i = lgq.d;
                return lmc.a;
            }
            lgq a2 = this.c.a(bitmap, b);
            lph lphVar = a;
            ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/BarcodeExtractScreenProcessor", "parseContents", 57, "BarcodeExtractScreenProcessor.java")).t("--BarcodeExtractScreenProcessor#parseContents: %d barcodes extracted.", a2.size());
            if (a2.size() > 1) {
                ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/BarcodeExtractScreenProcessor", "parseContents", 61, "BarcodeExtractScreenProcessor.java")).s("--BarcodeExtractScreenProcessor#parseContents: Found more than 1 barcodes, skip processing.");
                return lmc.a;
            }
            if (Collection.EL.stream(a2).anyMatch(new Predicate() { // from class: ged
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    if ((((mlu) obj).b & 16384) != 0) {
                        return true;
                    }
                    return false;
                }
            })) {
                ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/BarcodeExtractScreenProcessor", "parseContents", 68, "BarcodeExtractScreenProcessor.java")).s("--BarcodeExtractScreenProcessor#parseContents: Found boarding pass barcode, update annotation.");
                nznVar.D(gdz.a, new gdz(a2));
            }
            return lmc.a;
        }
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/BarcodeExtractScreenProcessor", "parseContents", 46, "BarcodeExtractScreenProcessor.java")).s("Boarding pass validation annotation not present.");
        int i2 = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final /* synthetic */ lgq f(nzn nznVar, fnq fnqVar, gca gcaVar, foo fooVar) {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final /* synthetic */ void c(egz egzVar, foc focVar) {
    }
}
