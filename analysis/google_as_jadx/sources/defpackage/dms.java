package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: dms  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dms implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ dms(dnn dnnVar, Object obj, int i) {
        this.c = i;
        this.a = dnnVar;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.c) {
            case 0:
                ((dnn) this.a).W((dnl) this.b);
                return;
            case 1:
                Object obj = this.b;
                dnn dnnVar = (dnn) this.a;
                dor.a(new dms(dnnVar, obj, 3));
                dnnVar.M((dnl) obj);
                return;
            case 2:
                dnn dnnVar2 = (dnn) this.a;
                AtomicBoolean atomicBoolean = dnnVar2.g;
                ViewGroup viewGroup = (ViewGroup) this.b;
                viewGroup.findViewById(R.id.asr_dropdown).setClickable(atomicBoolean.get());
                viewGroup.findViewById(R.id.multilang_top_bar_overflow_button).setClickable(dnnVar2.g.get());
                return;
            case 3:
                ((dnn) this.a).U((dnl) this.b);
                return;
            case 4:
                dor.a(new dms((dnn) this.a, this.b, 7));
                return;
            case Barcode.PRODUCT /* 5 */:
                dnl dnlVar = (dnl) this.b;
                ((TextView) dnlVar.a.findViewById(R.id.downloading_chip_title)).setText(((dnn) this.a).H().getString(R.string.downloading_chip_error_message));
                dnlVar.a.findViewById(R.id.download_progress_bar).setVisibility(8);
                dnlVar.a.findViewById(R.id.download_error_icon).setVisibility(0);
                return;
            case Barcode.SMS /* 6 */:
                ((lpe) ((lpe) dnn.a.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "onDownloadCancelled", 1252, "MultilangCaptionsBoxLayoutHelper.java")).s("onDownloadCancelled(): Pending download cancelled externally, exiting language picking");
                ((dnn) this.a).I((dnl) this.b);
                return;
            case Barcode.TEXT /* 7 */:
                dnn dnnVar3 = (dnn) this.a;
                dnnVar3.b.p();
                dnnVar3.c.k();
                if (dnnVar3.c.a() >= 3) {
                    dnnVar3.c.s(false);
                    dnnVar3.e.q();
                }
                dnl dnlVar2 = (dnl) this.b;
                dnlVar2.a.findViewById(R.id.multilang_top_bar).setVisibility(8);
                dnnVar3.P(dnm.CAPTIONS_ONLY_ASR_WITHOUT_CHIP, dnlVar2);
                return;
            case 8:
                ((dnn) this.a).X((dnl) this.b);
                return;
            case Barcode.WIFI /* 9 */:
                dni dniVar = (dni) this.b;
                dniVar.b.R((Locale) this.a, dniVar.a);
                return;
            case Barcode.GEO /* 10 */:
                lgy lgyVar = (lgy) this.a;
                ((lpe) dnn.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$MultilangLanguageManagerListener", "onLanguageStatesChanged", 1730, "MultilangCaptionsBoxLayoutHelper.java")).t("onLanguageStatesChanged: %d languages", lgyVar.size());
                lnq it = lgyVar.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    ((lpe) dnn.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$MultilangLanguageManagerListener", "onLanguageStatesChanged", 1732, "MultilangCaptionsBoxLayoutHelper.java")).G("  %s: %s", entry.getKey(), entry.getValue());
                }
                ((dnk) this.b).b.o.aY(lgyVar);
                return;
            default:
                Object obj2 = this.a;
                ((lpe) dnn.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$MultilangLanguageManagerListener", "onUserSelectedAudioLanguageChanged", 1718, "MultilangCaptionsBoxLayoutHelper.java")).v("Active language changed: %s", obj2);
                ((dnk) this.b).e((Locale) obj2, false);
                return;
        }
    }

    public /* synthetic */ dms(Object obj, Object obj2, int i) {
        this.c = i;
        this.b = obj;
        this.a = obj2;
    }
}
