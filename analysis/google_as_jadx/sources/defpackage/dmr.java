package defpackage;

import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CompoundButton;
import android.widget.ImageView;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.CaptionsSettingsActivity;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dmr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dmr implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ dmr(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.b) {
            case 0:
                Optional of = Optional.of((dnl) obj);
                dnn dnnVar = (dnn) this.a;
                dnnVar.k = of;
                Intent intent = new Intent();
                intent.setFlags(268435456);
                intent.setClass(dnnVar.H(), CaptionsSettingsActivity.class);
                dnnVar.H().startActivity(intent);
                return;
            case 1:
                CompoundButton compoundButton = (CompoundButton) ((dnl) obj).a.findViewById(R.id.background_transparency_switch);
                boolean z = !compoundButton.isChecked();
                compoundButton.setChecked(z);
                ((dnn) this.a).c.p(z);
                return;
            case 2:
                dnl dnlVar = (dnl) obj;
                dnn dnnVar2 = (dnn) this.a;
                int ordinal = dnnVar2.j.ordinal();
                if (ordinal != 7 && ordinal != 8 && ordinal != 9) {
                    dnnVar2.L("onDownloadChipClicked");
                    return;
                } else {
                    dnnVar2.J(dnlVar);
                    return;
                }
            case 3:
                dnl dnlVar2 = (dnl) obj;
                dnn dnnVar3 = (dnn) this.a;
                dnnVar3.aa(dnlVar2, dnnVar3.H().getString(R.string.language_picker_title_captions_language), null, dnlVar2.e);
                return;
            case 4:
                dnl dnlVar3 = (dnl) obj;
                dnn dnnVar4 = (dnn) this.a;
                dnnVar4.V(dnlVar3);
                dnnVar4.P(dnm.DETECTED_LANGUAGE_NEEDS_DOWNLOAD_ASR_ONLY_AFTER_DISMISSAL, dnlVar3);
                dnnVar4.e.i();
                return;
            case Barcode.PRODUCT /* 5 */:
                dnl dnlVar4 = (dnl) obj;
                dnn dnnVar5 = (dnn) this.a;
                int ordinal2 = dnnVar5.j.ordinal();
                if (ordinal2 != 1 && ordinal2 != 2 && ordinal2 != 10) {
                    dnnVar5.L("onOverflowButtonClicked");
                    return;
                } else {
                    dnnVar5.P(dnm.OVERFLOW_ONLY_ASR, dnlVar4);
                    return;
                }
            case Barcode.SMS /* 6 */:
                ((dnn) this.a).I((dnl) obj);
                return;
            case Barcode.TEXT /* 7 */:
                dnn dnnVar6 = (dnn) this.a;
                ((lpe) ((lpe) dnn.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "onMoreLanguagesClicked", 878, "MultilangCaptionsBoxLayoutHelper.java")).v("onMoreLanguagesClicked(): Current state: %s", dnnVar6.j);
                dnnVar6.K((dnl) obj);
                return;
            case 8:
                dnl dnlVar5 = (dnl) obj;
                dnn dnnVar7 = (dnn) this.a;
                ((lpe) ((lpe) dnn.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "onLiveTranscribeButtonClicked", 884, "MultilangCaptionsBoxLayoutHelper.java")).v("onLiveTranscribeButtonClicked(): Current state: %s", dnnVar7.j);
                if (ws.x(dnnVar7.H())) {
                    dnnVar7.H().startActivity(ws.v());
                    dnnVar7.e.c(2);
                    return;
                }
                ((lpe) ((lpe) dnn.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper", "onLiveTranscribeButtonClicked", 889, "MultilangCaptionsBoxLayoutHelper.java")).s("Failed to start Scribe Activity");
                dnnVar7.X(dnlVar5);
                return;
            case Barcode.WIFI /* 9 */:
                dnn dnnVar8 = (dnn) this.a;
                dnnVar8.i.ifPresent(new dne(dnnVar8, (dnl) obj, 2));
                return;
            case Barcode.GEO /* 10 */:
                dnl dnlVar6 = (dnl) obj;
                Context H = ((dnn) this.a).H();
                Intent intent2 = new Intent("android.settings.CAPTIONING_SETTINGS");
                intent2.setFlags(335544320);
                H.startActivity(intent2);
                return;
            case Barcode.CALENDAR_EVENT /* 11 */:
                dnl dnlVar7 = (dnl) obj;
                dnn dnnVar9 = (dnn) this.a;
                int ordinal3 = dnnVar9.j.ordinal();
                if (ordinal3 != 3 && ordinal3 != 4) {
                    dnnVar9.L("onSourceDropdownClicked");
                    return;
                } else {
                    dnnVar9.P(dnm.LANGUAGE_PICKER_ONLY_ASR_OVERFLOW, dnlVar7);
                    return;
                }
            case Barcode.DRIVER_LICENSE /* 12 */:
                ((map) obj).cancel(false);
                ((dnn) this.a).l = Optional.empty();
                return;
            case Barcode.BOARDING_PASS /* 13 */:
                dor dorVar = (dor) obj;
                lph lphVar = dnn.a;
                ViewStub viewStub = (ViewStub) ((ViewGroup) this.a).findViewById(R.id.ec_toggle_view_stub);
                if (viewStub != null) {
                    viewStub.setLayoutResource(R.layout.ec_toggle_view);
                    viewStub.inflate();
                    return;
                }
                return;
            case 14:
                dnl dnlVar8 = (dnl) obj;
                dnn dnnVar10 = (dnn) this.a;
                dnnVar10.p();
                int ordinal4 = dnnVar10.j.ordinal();
                if (ordinal4 != 1 && ordinal4 != 2 && ordinal4 != 10) {
                    dnnVar10.L("onAsrDropdownClicked");
                    return;
                } else {
                    dnnVar10.P(dnm.LANGUAGE_PICKER_FOR_ONLY_ASR_CAPTIONS, dnlVar8);
                    return;
                }
            case 15:
                dnl dnlVar9 = (dnl) obj;
                dnn dnnVar11 = (dnn) this.a;
                if (dnnVar11.j != dnm.INITIAL_LANGUAGE_SELECTION_DROPDOWNS) {
                    dnnVar11.L("onDropdownsDoneClicked");
                    return;
                } else {
                    dnnVar11.O(dnlVar9);
                    return;
                }
            case 16:
                dnl dnlVar10 = (dnl) obj;
                dnn dnnVar12 = (dnn) this.a;
                if (dnnVar12.j != dnm.INITIAL_LANGUAGE_SELECTION_DROPDOWNS) {
                    dnnVar12.L("onDropdownsCancelClicked");
                    return;
                } else {
                    dnnVar12.O(dnlVar10);
                    return;
                }
            case 17:
                dnl dnlVar11 = (dnl) obj;
                dnn dnnVar13 = (dnn) this.a;
                if (dnnVar13.j.ordinal() != 4) {
                    dnnVar13.L("onOverflowDoneClicked");
                    return;
                } else {
                    dnnVar13.O(dnlVar11);
                    return;
                }
            default:
                dor dorVar2 = (dor) obj;
                dnj dnjVar = (dnj) this.a;
                ImageView d = dor.d(dnjVar.a.a);
                if (d != null) {
                    d.setSelected(dnjVar.b.c.H());
                    return;
                }
                return;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.b) {
            case 0:
                return Consumer$CC.$default$andThen(this, consumer);
            case 1:
                return Consumer$CC.$default$andThen(this, consumer);
            case 2:
                return Consumer$CC.$default$andThen(this, consumer);
            case 3:
                return Consumer$CC.$default$andThen(this, consumer);
            case 4:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.PRODUCT /* 5 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.SMS /* 6 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.TEXT /* 7 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case 8:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.WIFI /* 9 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.GEO /* 10 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.CALENDAR_EVENT /* 11 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.DRIVER_LICENSE /* 12 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.BOARDING_PASS /* 13 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case 14:
                return Consumer$CC.$default$andThen(this, consumer);
            case 15:
                return Consumer$CC.$default$andThen(this, consumer);
            case 16:
                return Consumer$CC.$default$andThen(this, consumer);
            case 17:
                return Consumer$CC.$default$andThen(this, consumer);
            default:
                return Consumer$CC.$default$andThen(this, consumer);
        }
    }
}
