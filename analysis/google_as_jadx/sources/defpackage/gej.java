package defpackage;

import android.graphics.Bitmap;
import java.util.List;
/* compiled from: PG */
/* renamed from: gej  reason: default package */
/* loaded from: classes.dex */
public final class gej implements gcb {
    private static final lph a = flx.a;
    private final ftc b;

    public gej(ftc ftcVar) {
        this.b = ftcVar;
    }

    @Override // defpackage.gcb
    public final gcc a() {
        return new gcc(msg.SCREENSHOT_INTELLIGENCE_OCR_PARSE_CONTENTS, null);
    }

    @Override // defpackage.gcb
    public final String b() {
        return "OcrScreenProcessor";
    }

    @Override // defpackage.gcb
    public final /* synthetic */ lgq d(gca gcaVar) {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final lgq e(nzn nznVar, gca gcaVar, foo fooVar) {
        out outVar;
        if (nznVar.A(gdz.a) != null) {
            Bitmap bitmap = gcaVar.a;
            mns createBuilder = fnp.a.createBuilder();
            if (bitmap == null) {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/OcrScreenProcessor", "getContentGroupWrapper", 66, "OcrScreenProcessor.java")).s("Bitmap not provided, returning empty ContentGroupWrapper.");
                outVar = new out(createBuilder);
            } else {
                fon fonVar = new fon(fooVar);
                lph lphVar = a;
                ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/OcrScreenProcessor", "getContentGroupWrapper", 74, "OcrScreenProcessor.java")).s("Starting OCR.");
                List a2 = this.b.a().a(bitmap, fonVar);
                ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/OcrScreenProcessor", "getContentGroupWrapper", 76, "OcrScreenProcessor.java")).s("OCR completed.");
                lnr listIterator = ((lgq) a2).listIterator();
                while (listIterator.hasNext()) {
                    createBuilder.t(((fnp) listIterator.next()).c);
                }
                outVar = new out(createBuilder);
            }
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screenshot/boardingpass/OcrScreenProcessor", "parseContents", 43, "OcrScreenProcessor.java")).s("--OcrScreenProcessor#parseContents done.");
            return lgq.m(outVar);
        }
        int i = lgq.d;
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
