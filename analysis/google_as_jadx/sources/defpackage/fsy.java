package defpackage;

import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ContentParcelables$ContentGroup;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ContentParcelables$Selection;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$ActionGroup;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$Entity;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$EntitySpan;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$IntentParam;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$IntentParamType;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$InteractionType;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: fsy  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fsy implements kza {
    private final /* synthetic */ int a;

    public /* synthetic */ fsy(int i) {
        this.a = i;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = 1;
        switch (this.a) {
            case 0:
                return doz.aw((fow) obj);
            case 1:
                foz fozVar = (foz) obj;
                SuggestParcelables$Entity create = SuggestParcelables$Entity.create();
                create.id = fozVar.c;
                create.actions = hie.S(fozVar.d, new fsy(7));
                create.entitySpans = hie.S(fozVar.e, new fsy(8));
                create.searchQueryHint = fozVar.f;
                create.annotationTypeName = fozVar.g;
                create.annotationSourceName = fozVar.h;
                create.verticalTypeName = fozVar.i;
                create.annotationScore = fozVar.j;
                create.contentGroupIndex = fozVar.k;
                create.selectionIndex = fozVar.l;
                create.isSmartSelection = fozVar.m;
                create.suggestedPresentationMode = fozVar.n;
                create.numWords = fozVar.o;
                create.startIndex = fozVar.p;
                create.endIndex = fozVar.q;
                create.opaquePayload = fozVar.r;
                int ac = dor.ac(fozVar.s);
                if (ac != 0) {
                    i = ac;
                }
                create.interactionType = SuggestParcelables$InteractionType.create(i - 1);
                return create;
            case 2:
                fnt fntVar = (fnt) obj;
                ContentParcelables$Selection create2 = ContentParcelables$Selection.create();
                create2.rectIndices = fntVar.c;
                create2.id = fntVar.d;
                create2.isSmartSelection = fntVar.e;
                create2.suggestedPresentationMode = fntVar.f;
                create2.opaquePayload = fntVar.g;
                int ac2 = dor.ac(fntVar.h);
                if (ac2 != 0) {
                    i = ac2;
                }
                create2.interactionType = SuggestParcelables$InteractionType.create(i - 1);
                return create2;
            case 3:
                fnp fnpVar = (fnp) obj;
                ContentParcelables$ContentGroup create3 = ContentParcelables$ContentGroup.create();
                create3.contentRects = hie.S(fnpVar.c, new fsy(0));
                create3.selections = hie.S(fnpVar.d, new fsy(2));
                return create3;
            case 4:
                fpf fpfVar = (fpf) obj;
                SuggestParcelables$IntentParam create4 = SuggestParcelables$IntentParam.create();
                create4.name = fpfVar.c;
                int D = dor.D(fpfVar.d);
                if (D != 0) {
                    i = D;
                }
                create4.type = SuggestParcelables$IntentParamType.create(i - 1);
                create4.strValue = fpfVar.e;
                create4.intValue = fpfVar.f;
                create4.floatValue = fpfVar.g;
                create4.longValue = fpfVar.h;
                fpe fpeVar = fpfVar.j;
                if (fpeVar == null) {
                    fpeVar = fpe.a;
                }
                create4.intentValue = doz.ax(fpeVar);
                create4.contentUri = fpfVar.k;
                return create4;
            case Barcode.PRODUCT /* 5 */:
                return doz.av((fou) obj);
            case Barcode.SMS /* 6 */:
                return doz.aw((fow) obj);
            case Barcode.TEXT /* 7 */:
                fov fovVar = (fov) obj;
                SuggestParcelables$ActionGroup create5 = SuggestParcelables$ActionGroup.create();
                create5.id = fovVar.c;
                create5.displayName = fovVar.d;
                fou fouVar = fovVar.e;
                if (fouVar == null) {
                    fouVar = fou.a;
                }
                create5.mainAction = doz.av(fouVar);
                create5.alternateActions = hie.S(fovVar.f, new fsy(5));
                create5.isHiddenAction = fovVar.g;
                create5.opaquePayload = fovVar.h;
                return create5;
            default:
                fpa fpaVar = (fpa) obj;
                SuggestParcelables$EntitySpan create6 = SuggestParcelables$EntitySpan.create();
                create6.rects = hie.S(fpaVar.c, new fsy(6));
                create6.selectionId = fpaVar.d;
                create6.rectIndices = fpaVar.e;
                return create6;
        }
    }
}
