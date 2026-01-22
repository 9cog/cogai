package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.app.assist.AssistStructure;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.StatsEvent;
import android.util.StatsLog;
import android.view.autofill.AutofillId;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ContentParcelables$ContentGroup;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ContentParcelables$Contents;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ContentParcelables$Selection;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ActionMenuItem;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$SelectionDetail;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.InteractionContextParcelables$InteractionContext;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.InteractionContextParcelables$InteractionEvent;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ParserParcelables$ViewNode;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$Action;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$ActionGroup;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$ContentRect;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$ContentType;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$DebugInfo;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$Entities;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$Entity;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$EntitySpan;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$ExtrasInfo;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$IntentInfo;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$IntentParam;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$IntentParamType;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$IntentType;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$InteractionType;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$OnScreenRect;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$Stats;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generatedv2.EntitiesData;
import com.google.android.libraries.barhopper.Barcode;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: doz  reason: default package */
/* loaded from: classes.dex */
public class doz {
    public doz() {
    }

    public static String A(AssistStructure assistStructure) {
        if (assistStructure.getActivityComponent() == null) {
            return "";
        }
        return assistStructure.getActivityComponent().getPackageName();
    }

    public static boolean B(AssistStructure.ViewNode viewNode, String str) {
        String idEntry = viewNode.getIdEntry();
        if (idEntry != null && idEntry.equals(str)) {
            return true;
        }
        return false;
    }

    public static boolean C(AssistStructure.ViewNode viewNode) {
        if (viewNode.getVisibility() == 0 && viewNode.getAlpha() > 0.0f) {
            return true;
        }
        return false;
    }

    public static mns D(AssistStructure.ViewNode viewNode, int i, int i2) {
        CharSequence text = viewNode.getText();
        int autofillType = viewNode.getAutofillType();
        mns createBuilder = fos.a.createBuilder();
        int id = viewNode.getId();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar = (fos) createBuilder.b;
        fosVar.b |= 8192;
        fosVar.r = id;
        int left = viewNode.getLeft();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar2 = (fos) createBuilder.b;
        fosVar2.b |= 512;
        fosVar2.n = left;
        int top = viewNode.getTop();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar3 = (fos) createBuilder.b;
        fosVar3.b |= 1024;
        fosVar3.o = top;
        int width = viewNode.getWidth();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar4 = (fos) createBuilder.b;
        fosVar4.b |= 8;
        fosVar4.h = width;
        int height = viewNode.getHeight();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fos fosVar5 = (fos) mnzVar;
        fosVar5.b |= 16;
        fosVar5.i = height;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        fos fosVar6 = (fos) mnzVar2;
        fosVar6.b |= 2;
        fosVar6.f = i;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        fos fosVar7 = (fos) createBuilder.b;
        fosVar7.b |= 4;
        fosVar7.g = i2;
        int visibility = viewNode.getVisibility();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar8 = (fos) createBuilder.b;
        fosVar8.b |= 32;
        fosVar8.j = visibility;
        String ax = hgz.ax(viewNode.getClassName());
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar9 = (fos) createBuilder.b;
        fosVar9.b |= 64;
        fosVar9.k = ax;
        String ax2 = hgz.ax(viewNode.getIdEntry());
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar10 = (fos) createBuilder.b;
        fosVar10.b |= 256;
        fosVar10.m = ax2;
        int scrollX = viewNode.getScrollX();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar11 = (fos) createBuilder.b;
        fosVar11.b |= 16384;
        fosVar11.s = scrollX;
        int scrollY = viewNode.getScrollY();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar12 = (fos) createBuilder.b;
        fosVar12.b |= 32768;
        fosVar12.t = scrollY;
        boolean isAssistBlocked = viewNode.isAssistBlocked();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar13 = (fos) createBuilder.b;
        fosVar13.b |= 65536;
        fosVar13.u = isAssistBlocked;
        boolean isEnabled = viewNode.isEnabled();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar14 = (fos) createBuilder.b;
        fosVar14.b |= 131072;
        fosVar14.v = isEnabled;
        boolean isClickable = viewNode.isClickable();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar15 = (fos) createBuilder.b;
        fosVar15.b |= 262144;
        fosVar15.w = isClickable;
        boolean isLongClickable = viewNode.isLongClickable();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar16 = (fos) createBuilder.b;
        fosVar16.b |= 524288;
        fosVar16.x = isLongClickable;
        boolean isContextClickable = viewNode.isContextClickable();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar17 = (fos) createBuilder.b;
        fosVar17.b |= 1048576;
        fosVar17.y = isContextClickable;
        boolean isFocusable = viewNode.isFocusable();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar18 = (fos) createBuilder.b;
        fosVar18.b |= 2097152;
        fosVar18.z = isFocusable;
        boolean isFocused = viewNode.isFocused();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar19 = (fos) createBuilder.b;
        fosVar19.b |= 4194304;
        fosVar19.A = isFocused;
        boolean isAccessibilityFocused = viewNode.isAccessibilityFocused();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar20 = (fos) createBuilder.b;
        fosVar20.b |= 8388608;
        fosVar20.B = isAccessibilityFocused;
        boolean isCheckable = viewNode.isCheckable();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar21 = (fos) createBuilder.b;
        fosVar21.b |= 16777216;
        fosVar21.C = isCheckable;
        boolean isChecked = viewNode.isChecked();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar22 = (fos) createBuilder.b;
        fosVar22.b |= 33554432;
        fosVar22.D = isChecked;
        boolean isSelected = viewNode.isSelected();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar23 = (fos) createBuilder.b;
        fosVar23.b |= 67108864;
        fosVar23.E = isSelected;
        boolean isActivated = viewNode.isActivated();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar24 = (fos) createBuilder.b;
        fosVar24.b |= 134217728;
        fosVar24.F = isActivated;
        boolean isOpaque = viewNode.isOpaque();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        fos fosVar25 = (fos) mnzVar3;
        fosVar25.b |= 268435456;
        fosVar25.G = isOpaque;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        fos fosVar26 = (fos) createBuilder.b;
        fosVar26.c |= 512;
        fosVar26.V = autofillType;
        int inputType = viewNode.getInputType();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar27 = (fos) createBuilder.b;
        fosVar27.c |= 16;
        fosVar27.Q = inputType;
        if (text != null) {
            String charSequence = text.toString();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar28 = (fos) createBuilder.b;
            charSequence.getClass();
            fosVar28.b |= 128;
            fosVar28.l = charSequence;
            int textSelectionStart = viewNode.getTextSelectionStart();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar29 = (fos) createBuilder.b;
            fosVar29.b |= 1073741824;
            fosVar29.I = textSelectionStart;
            int textSelectionEnd = viewNode.getTextSelectionEnd();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar30 = (fos) createBuilder.b;
            fosVar30.b |= Integer.MIN_VALUE;
            fosVar30.J = textSelectionEnd;
            int textColor = viewNode.getTextColor();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar31 = (fos) createBuilder.b;
            fosVar31.c |= 1;
            fosVar31.K = textColor;
            int textBackgroundColor = viewNode.getTextBackgroundColor();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar32 = (fos) createBuilder.b;
            fosVar32.c |= 2;
            fosVar32.L = textBackgroundColor;
            float textSize = viewNode.getTextSize();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar33 = (fos) createBuilder.b;
            fosVar33.c |= 4;
            fosVar33.M = textSize;
            int textStyle = viewNode.getTextStyle();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar34 = (fos) createBuilder.b;
            fosVar34.c |= 8;
            fosVar34.N = textStyle;
            if (viewNode.getTextLineCharOffsets() != null) {
                createBuilder.C(mgb.aa(viewNode.getTextLineCharOffsets()));
            }
            if (viewNode.getTextLineBaselines() != null) {
                createBuilder.B(mgb.aa(viewNode.getTextLineBaselines()));
            }
        }
        if (autofillType != 0) {
            int minTextEms = viewNode.getMinTextEms();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar35 = (fos) createBuilder.b;
            fosVar35.c |= 32;
            fosVar35.R = minTextEms;
            int maxTextEms = viewNode.getMaxTextEms();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar36 = (fos) createBuilder.b;
            fosVar36.c |= 64;
            fosVar36.S = maxTextEms;
            int maxTextLength = viewNode.getMaxTextLength();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar37 = (fos) createBuilder.b;
            fosVar37.c |= 128;
            fosVar37.T = maxTextLength;
            if (viewNode.getTextIdEntry() != null) {
                String textIdEntry = viewNode.getTextIdEntry();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                fos fosVar38 = (fos) createBuilder.b;
                textIdEntry.getClass();
                fosVar38.c |= 256;
                fosVar38.U = textIdEntry;
            }
            if (viewNode.getAutofillHints() != null) {
                createBuilder.z(Arrays.asList(viewNode.getAutofillHints()));
            }
            if (viewNode.getAutofillOptions() != null) {
                createBuilder.A((Iterable) DesugarArrays.stream(viewNode.getAutofillOptions()).map(new Function() { // from class: fua
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((CharSequence) obj).toString();
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(Collectors.toCollection(new Supplier() { // from class: fub
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new ArrayList();
                    }
                })));
            }
            if (viewNode.getAutofillValue() != null) {
                String n = dph.n(viewNode.getAutofillValue(), autofillType);
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                fos fosVar39 = (fos) createBuilder.b;
                n.getClass();
                fosVar39.c |= 1024;
                fosVar39.X = n;
            }
            AutofillId autofillId = viewNode.getAutofillId();
            if (autofillId != null) {
                String autofillId2 = autofillId.toString();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                fos fosVar40 = (fos) createBuilder.b;
                autofillId2.getClass();
                fosVar40.c |= 4096;
                fosVar40.aa = autofillId2;
            }
        }
        CharSequence contentDescription = viewNode.getContentDescription();
        if (contentDescription != null) {
            String charSequence2 = contentDescription.toString();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar41 = (fos) createBuilder.b;
            charSequence2.getClass();
            fosVar41.b |= 4096;
            fosVar41.q = charSequence2;
        }
        if (viewNode.getHint() != null) {
            String hint = viewNode.getHint();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar42 = (fos) createBuilder.b;
            hint.getClass();
            fosVar42.b |= 536870912;
            fosVar42.H = hint;
        }
        LocaleList localeList = viewNode.getLocaleList();
        if (localeList != null) {
            String languageTags = localeList.toLanguageTags();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar43 = (fos) createBuilder.b;
            languageTags.getClass();
            fosVar43.c |= 2048;
            fosVar43.Z = languageTags;
        }
        return createBuilder;
    }

    public static Bundle E(frm frmVar, int i) {
        Bundle bundle = new Bundle();
        if (I(i)) {
            bundle.putBundle("Contents", frmVar.a());
        } else {
            fnq af = af(frmVar);
            ContentParcelables$Contents create = ContentParcelables$Contents.create();
            create.id = af.c;
            create.screenSessionId = af.d;
            create.contentGroups = hie.S(af.e, new fsy(3));
            fpi fpiVar = af.f;
            if (fpiVar == null) {
                fpiVar = fpi.a;
            }
            create.stats = ay(fpiVar);
            if (af.g == null) {
                fox foxVar = fox.a;
            }
            create.debugInfo = SuggestParcelables$DebugInfo.create();
            create.opaquePayload = af.h;
            bundle.putParcelable("Contents", create);
        }
        return bundle;
    }

    public static Bundle F(EntitiesData entitiesData, int i, boolean z) {
        fsw fswVar;
        String str;
        fsr fsrVar;
        fsx fsxVar;
        List<fsp> list;
        String str2;
        String str3;
        String str4;
        String str5;
        Bundle bundle = new Bundle();
        if (I(i)) {
            bundle.putParcelable("EntitiesData", entitiesData);
            if (z) {
                ArrayList arrayList = new ArrayList();
                if (entitiesData.entities() != null && entitiesData.entities().e != null) {
                    List<fsp> list2 = entitiesData.entities().e;
                    ftm.a(list2);
                    for (fsp fspVar : list2) {
                        List list3 = fspVar.d;
                        Notification.Action action = null;
                        Icon icon = null;
                        action = null;
                        action = null;
                        action = null;
                        action = null;
                        action = null;
                        action = null;
                        if (list3 != null && !list3.isEmpty()) {
                            List list4 = fspVar.d;
                            ftm.a(list4);
                            int i2 = 0;
                            fsl fslVar = ((fsm) list4.get(0)).f;
                            if (fslVar != null && (str3 = fslVar.b) != null) {
                                Bitmap bitmap = entitiesData.getBitmap(str3);
                                String str6 = fslVar.b;
                                ftm.a(str6);
                                PendingIntent pendingIntent = entitiesData.getPendingIntent(str6);
                                if (pendingIntent != null && bitmap != null) {
                                    String str7 = fslVar.d;
                                    ftm.a(str7);
                                    String str8 = fslVar.h;
                                    ftm.a(str8);
                                    String str9 = fspVar.h;
                                    ftm.a(str9);
                                    String[] strArr = {str7, str8, str9};
                                    while (true) {
                                        if (i2 < 3) {
                                            str4 = strArr[i2];
                                            if (!TextUtils.isEmpty(str4)) {
                                                break;
                                            }
                                            i2++;
                                        } else {
                                            str4 = null;
                                            break;
                                        }
                                    }
                                    if (str4 != null) {
                                        RemoteAction remoteAction = new RemoteAction(Icon.createWithBitmap(bitmap), str4, str4, pendingIntent);
                                        if (TextUtils.isEmpty(fspVar.h)) {
                                            str5 = "Smart Action";
                                        } else {
                                            str5 = fspVar.h;
                                        }
                                        ftm.a(str5);
                                        if (remoteAction.shouldShowIcon()) {
                                            icon = remoteAction.getIcon();
                                        }
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putString("action_type", str5);
                                        bundle2.putFloat("action_score", 1.0f);
                                        action = new Notification.Action.Builder(icon, remoteAction.getTitle(), remoteAction.getActionIntent()).setContextual(true).addExtras(bundle2).build();
                                    }
                                }
                            }
                        }
                        if (action != null) {
                            arrayList.add(action);
                        }
                    }
                }
                bundle.putParcelableArrayList("Actions", new ArrayList<>(arrayList));
            }
        } else {
            fso entities = entitiesData.entities();
            mns createBuilder = foy.a.createBuilder();
            if (entities.a && (str2 = entities.b) != null) {
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                foy foyVar = (foy) createBuilder.b;
                foyVar.b |= 1;
                foyVar.c = str2;
            }
            boolean z2 = entities.c;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            foy foyVar2 = (foy) createBuilder.b;
            foyVar2.b |= 2;
            foyVar2.d = z2;
            if (entities.d && (list = entities.e) != null) {
                for (fsp fspVar2 : list) {
                    if (fspVar2 != null) {
                        createBuilder.E(ap(fspVar2));
                    }
                }
            }
            if (entities.f && (fsxVar = entities.g) != null) {
                fpi at = at(fsxVar);
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                foy foyVar3 = (foy) createBuilder.b;
                at.getClass();
                foyVar3.f = at;
                foyVar3.b |= 4;
            }
            if (entities.h && entities.o != null) {
                fox au = au();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                foy foyVar4 = (foy) createBuilder.b;
                au.getClass();
                foyVar4.g = au;
                foyVar4.b |= 8;
            }
            if (entities.i && (fsrVar = entities.j) != null) {
                mns createBuilder2 = fpc.a.createBuilder();
                boolean z3 = fsrVar.a;
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                mnz mnzVar = createBuilder2.b;
                fpc fpcVar = (fpc) mnzVar;
                fpcVar.b |= 1;
                fpcVar.c = z3;
                boolean z4 = fsrVar.b;
                if (!mnzVar.isMutable()) {
                    createBuilder2.o();
                }
                fpc fpcVar2 = (fpc) createBuilder2.b;
                fpcVar2.b |= 2;
                fpcVar2.d = z4;
                fpc fpcVar3 = (fpc) createBuilder2.m();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                foy foyVar5 = (foy) createBuilder.b;
                fpcVar3.getClass();
                foyVar5.h = fpcVar3;
                foyVar5.b |= 16;
            }
            if (entities.k && (str = entities.l) != null) {
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                foy foyVar6 = (foy) createBuilder.b;
                foyVar6.b |= 32;
                foyVar6.i = str;
            }
            if (entities.m && (fswVar = entities.n) != null) {
                fph as = as(fswVar);
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                foy foyVar7 = (foy) createBuilder.b;
                as.getClass();
                foyVar7.j = as;
                foyVar7.b |= 64;
            }
            foy foyVar8 = (foy) createBuilder.m();
            SuggestParcelables$Entities create = SuggestParcelables$Entities.create();
            create.id = foyVar8.c;
            create.success = foyVar8.d;
            create.entities = hie.S(foyVar8.e, new fsy(1));
            fpi fpiVar = foyVar8.f;
            if (fpiVar == null) {
                fpiVar = fpi.a;
            }
            create.stats = ay(fpiVar);
            if (foyVar8.g == null) {
                fox foxVar = fox.a;
            }
            create.debugInfo = SuggestParcelables$DebugInfo.create();
            fpc fpcVar4 = foyVar8.h;
            if (fpcVar4 == null) {
                fpcVar4 = fpc.a;
            }
            SuggestParcelables$ExtrasInfo create2 = SuggestParcelables$ExtrasInfo.create();
            create2.containsPendingIntents = fpcVar4.c;
            create2.containsBitmaps = fpcVar4.d;
            create.extrasInfo = create2;
            create.opaquePayload = foyVar8.i;
            bundle.putParcelable("EntitiesData", com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.EntitiesData.create(create, entitiesData.getBitmapMap(), entitiesData.getPendingIntentMap()));
        }
        return bundle;
    }

    public static mjc G(AssistStructure assistStructure, Predicate predicate) {
        mjc mjcVar = null;
        for (int i = 0; i < assistStructure.getWindowNodeCount() && mjcVar == null; i++) {
            mjcVar = aD(assistStructure.getWindowNodeAt(i).getRootViewNode(), predicate, true);
        }
        return mjcVar;
    }

    public static Parcelable H(Bundle bundle, String str, Class cls) {
        bundle.setClassLoader(cls.getClassLoader());
        return bundle.getParcelable(str);
    }

    public static boolean I(int i) {
        if (i >= 4) {
            return true;
        }
        return false;
    }

    public static boolean J(Bundle bundle, ClassLoader classLoader, Integer num) {
        int intValue;
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
            if (bundle.containsKey("Version")) {
                int i = bundle.getInt("Version");
                if (bundle.containsKey("BundleTypedVersion")) {
                    intValue = bundle.getInt("BundleTypedVersion");
                } else {
                    intValue = num.intValue();
                }
                Integer valueOf = Integer.valueOf(intValue);
                Objects.toString(valueOf);
                Objects.toString(num);
                if (i != 3 || !j$.util.Objects.equals(num, valueOf)) {
                    return false;
                }
                return true;
            }
        }
        Log.i("BundleUtils", "No version found but, expected version: 3");
        return false;
    }

    public static String K(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return bundle.getString("CONTEXT_IMAGE_ACTIVITY_NAME_KEY", null);
    }

    public static long L(Bundle bundle) {
        return bundle.getLong("CONTEXT_IMAGE_CAPTURE_TIME_MS_KEY", -1L);
    }

    public static String M(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return bundle.getString("CONTEXT_IMAGE_PACKAGE_NAME_KEY", null);
    }

    public static frm N(ContentParcelables$Contents contentParcelables$Contents) {
        frm frmVar = new frm();
        String str = contentParcelables$Contents.id;
        if (str != null) {
            frmVar.c(str);
        }
        frmVar.c = contentParcelables$Contents.screenSessionId;
        if (contentParcelables$Contents.contentGroups != null) {
            ArrayList arrayList = new ArrayList();
            for (ContentParcelables$ContentGroup contentParcelables$ContentGroup : contentParcelables$Contents.contentGroups) {
                frl frlVar = new frl();
                if (contentParcelables$ContentGroup.contentRects != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (SuggestParcelables$ContentRect suggestParcelables$ContentRect : contentParcelables$ContentGroup.contentRects) {
                        arrayList2.add(U(suggestParcelables$ContentRect));
                    }
                    frlVar.a(arrayList2);
                }
                if (contentParcelables$ContentGroup.selections != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (ContentParcelables$Selection contentParcelables$Selection : contentParcelables$ContentGroup.selections) {
                        fro froVar = new fro();
                        List list = contentParcelables$Selection.rectIndices;
                        if (list != null) {
                            froVar.c(list);
                        }
                        String str2 = contentParcelables$Selection.id;
                        if (str2 != null) {
                            froVar.a(str2);
                        }
                        froVar.e = contentParcelables$Selection.isSmartSelection;
                        froVar.f = contentParcelables$Selection.suggestedPresentationMode;
                        String str3 = contentParcelables$Selection.opaquePayload;
                        if (str3 != null) {
                            froVar.b(str3);
                        }
                        SuggestParcelables$InteractionType suggestParcelables$InteractionType = contentParcelables$Selection.interactionType;
                        if (suggestParcelables$InteractionType != null) {
                            froVar.d(aA(suggestParcelables$InteractionType.value));
                        }
                        arrayList3.add(froVar);
                    }
                    frlVar.b(arrayList3);
                }
                arrayList.add(frlVar);
            }
            frmVar.b(arrayList);
        }
        SuggestParcelables$Stats suggestParcelables$Stats = contentParcelables$Contents.stats;
        if (suggestParcelables$Stats != null) {
            fsx fsxVar = new fsx();
            fsxVar.a = suggestParcelables$Stats.startTimestampMs;
            fsxVar.b = suggestParcelables$Stats.endTimestampMs;
            fsxVar.c = suggestParcelables$Stats.ocrMs;
            fsxVar.d = suggestParcelables$Stats.ocrDetectionMs;
            fsxVar.e = suggestParcelables$Stats.entityExtractionMs;
            frmVar.e(fsxVar);
        }
        if (contentParcelables$Contents.debugInfo != null) {
            frmVar.f(new doz());
        }
        String str4 = contentParcelables$Contents.opaquePayload;
        if (str4 != null) {
            frmVar.d(str4);
        }
        return frmVar;
    }

    public static frs O(FeedbackParcelables$ActionMenuItem feedbackParcelables$ActionMenuItem) {
        boolean z;
        frs frsVar = new frs();
        String str = feedbackParcelables$ActionMenuItem.id;
        if (str != null) {
            frsVar.b = str;
            frsVar.a = true;
        }
        String str2 = feedbackParcelables$ActionMenuItem.displayName;
        if (str2 != null) {
            frsVar.d = str2;
            frsVar.c = true;
        }
        frsVar.e = feedbackParcelables$ActionMenuItem.invokeRankIndex;
        FeedbackParcelables$ActionMenuItem.ActionMenuItemDisplayMode actionMenuItemDisplayMode = feedbackParcelables$ActionMenuItem.displayMode;
        if (actionMenuItemDisplayMode != null) {
            int N = dor.N(actionMenuItemDisplayMode.value);
            frsVar.i = N;
            if (N != 0) {
                z = true;
            } else {
                z = false;
            }
            frsVar.f = z;
        }
        SuggestParcelables$IntentInfo suggestParcelables$IntentInfo = feedbackParcelables$ActionMenuItem.actionIntent;
        if (suggestParcelables$IntentInfo != null) {
            frsVar.h = W(suggestParcelables$IntentInfo);
            frsVar.g = true;
        }
        return frsVar;
    }

    public static fsc P(FeedbackParcelables$SelectionDetail feedbackParcelables$SelectionDetail) {
        fsc fscVar = new fsc();
        fscVar.a = feedbackParcelables$SelectionDetail.smartSelectionSingleWord;
        fscVar.b = feedbackParcelables$SelectionDetail.userSelectionSingleWord;
        fscVar.c = feedbackParcelables$SelectionDetail.selectionModified;
        fscVar.d = feedbackParcelables$SelectionDetail.smartSelectionRangeStart;
        fscVar.e = feedbackParcelables$SelectionDetail.smartSelectionRangeEnd;
        fscVar.f = feedbackParcelables$SelectionDetail.userSelectionRangeStart;
        fscVar.g = feedbackParcelables$SelectionDetail.userSelectionRangeEnd;
        return fscVar;
    }

    public static fsf Q(InteractionContextParcelables$InteractionContext interactionContextParcelables$InteractionContext) {
        fsf fsfVar = new fsf();
        fsfVar.a = interactionContextParcelables$InteractionContext.screenSessionId;
        SuggestParcelables$OnScreenRect suggestParcelables$OnScreenRect = interactionContextParcelables$InteractionContext.focusRect;
        if (suggestParcelables$OnScreenRect != null) {
            fsfVar.c = X(suggestParcelables$OnScreenRect);
            fsfVar.b = true;
        }
        fsfVar.d = interactionContextParcelables$InteractionContext.expandFocusRect;
        fsfVar.e = interactionContextParcelables$InteractionContext.focusRectExpandPx;
        ContentParcelables$Contents contentParcelables$Contents = interactionContextParcelables$InteractionContext.previousContents;
        if (contentParcelables$Contents != null) {
            fsfVar.g = N(contentParcelables$Contents);
            fsfVar.f = true;
        }
        fsfVar.h = interactionContextParcelables$InteractionContext.requestStats;
        fsfVar.i = interactionContextParcelables$InteractionContext.requestDebugInfo;
        fsfVar.j = interactionContextParcelables$InteractionContext.isRtlContent;
        fsfVar.k = interactionContextParcelables$InteractionContext.disallowCopyPaste;
        fsfVar.l = interactionContextParcelables$InteractionContext.versionCode;
        if (interactionContextParcelables$InteractionContext.interactionEvents != null) {
            ArrayList arrayList = new ArrayList();
            for (InteractionContextParcelables$InteractionEvent interactionContextParcelables$InteractionEvent : interactionContextParcelables$InteractionContext.interactionEvents) {
                fsg fsgVar = new fsg();
                fsgVar.a = interactionContextParcelables$InteractionEvent.action;
                fsgVar.b = interactionContextParcelables$InteractionEvent.actionButton;
                fsgVar.c = interactionContextParcelables$InteractionEvent.actionIndex;
                fsgVar.d = interactionContextParcelables$InteractionEvent.actionMasked;
                fsgVar.e = interactionContextParcelables$InteractionEvent.buttonState;
                fsgVar.f = interactionContextParcelables$InteractionEvent.deviceId;
                fsgVar.g = interactionContextParcelables$InteractionEvent.downTimeMs;
                fsgVar.h = interactionContextParcelables$InteractionEvent.edgeFlags;
                fsgVar.i = interactionContextParcelables$InteractionEvent.motionEventFlags;
                fsgVar.j = interactionContextParcelables$InteractionEvent.orientation;
                fsgVar.k = interactionContextParcelables$InteractionEvent.rawX;
                fsgVar.l = interactionContextParcelables$InteractionEvent.rawY;
                fsgVar.m = interactionContextParcelables$InteractionEvent.source;
                fsgVar.n = interactionContextParcelables$InteractionEvent.toolMajor;
                fsgVar.o = interactionContextParcelables$InteractionEvent.toolMinor;
                fsgVar.p = interactionContextParcelables$InteractionEvent.x;
                fsgVar.q = interactionContextParcelables$InteractionEvent.y;
                fsgVar.r = interactionContextParcelables$InteractionEvent.xPrecision;
                fsgVar.s = interactionContextParcelables$InteractionEvent.yPrecision;
                SuggestParcelables$OnScreenRect suggestParcelables$OnScreenRect2 = interactionContextParcelables$InteractionEvent.bitmapCropRect;
                if (suggestParcelables$OnScreenRect2 != null) {
                    fsgVar.u = X(suggestParcelables$OnScreenRect2);
                    fsgVar.t = true;
                }
                fsgVar.v = interactionContextParcelables$InteractionEvent.bitmapScaleX;
                fsgVar.w = interactionContextParcelables$InteractionEvent.bitmapScaleY;
                fsgVar.x = interactionContextParcelables$InteractionEvent.eventTimeMs;
                arrayList.add(fsgVar);
            }
            fsfVar.n = arrayList;
            fsfVar.m = true;
        }
        SuggestParcelables$InteractionType suggestParcelables$InteractionType = interactionContextParcelables$InteractionContext.interactionType;
        if (suggestParcelables$InteractionType != null) {
            fsfVar.a(aA(suggestParcelables$InteractionType.value));
        }
        fsfVar.p = interactionContextParcelables$InteractionContext.isPrimaryTask;
        return fsfVar;
    }

    public static fsj R(ParserParcelables$ViewNode parserParcelables$ViewNode) {
        fsj fsjVar = new fsj();
        fsjVar.a = parserParcelables$ViewNode.id;
        if (parserParcelables$ViewNode.children != null) {
            ArrayList arrayList = new ArrayList();
            for (ParserParcelables$ViewNode parserParcelables$ViewNode2 : parserParcelables$ViewNode.children) {
                arrayList.add(R(parserParcelables$ViewNode2));
            }
            fsjVar.c = arrayList;
            fsjVar.b = true;
        }
        fsjVar.d = parserParcelables$ViewNode.left;
        fsjVar.e = parserParcelables$ViewNode.top;
        fsjVar.f = parserParcelables$ViewNode.width;
        fsjVar.g = parserParcelables$ViewNode.height;
        fsjVar.h = parserParcelables$ViewNode.visibility;
        String str = parserParcelables$ViewNode.className;
        if (str != null) {
            fsjVar.j = str;
            fsjVar.i = true;
        }
        String str2 = parserParcelables$ViewNode.text;
        if (str2 != null) {
            fsjVar.l = str2;
            fsjVar.k = true;
        }
        String str3 = parserParcelables$ViewNode.idEntry;
        if (str3 != null) {
            fsjVar.n = str3;
            fsjVar.m = true;
        }
        fsjVar.o = parserParcelables$ViewNode.leftWrtParent;
        fsjVar.p = parserParcelables$ViewNode.topWrtParent;
        fsjVar.q = parserParcelables$ViewNode.autofillId;
        String str4 = parserParcelables$ViewNode.contentDescription;
        if (str4 != null) {
            fsjVar.s = str4;
            fsjVar.r = true;
        }
        fsjVar.t = parserParcelables$ViewNode.resourceId;
        fsjVar.u = parserParcelables$ViewNode.scrollX;
        fsjVar.v = parserParcelables$ViewNode.scrollY;
        fsjVar.w = parserParcelables$ViewNode.isAssistBlocked;
        fsjVar.x = parserParcelables$ViewNode.isEnabled;
        fsjVar.y = parserParcelables$ViewNode.isClickable;
        fsjVar.z = parserParcelables$ViewNode.isLongClickable;
        fsjVar.A = parserParcelables$ViewNode.isContextClickable;
        fsjVar.B = parserParcelables$ViewNode.isFocusable;
        fsjVar.C = parserParcelables$ViewNode.isFocused;
        fsjVar.D = parserParcelables$ViewNode.isAccessibilityFocused;
        fsjVar.E = parserParcelables$ViewNode.isCheckable;
        fsjVar.F = parserParcelables$ViewNode.isChecked;
        fsjVar.G = parserParcelables$ViewNode.isSelected;
        fsjVar.H = parserParcelables$ViewNode.isActivated;
        fsjVar.I = parserParcelables$ViewNode.isOpaque;
        String str5 = parserParcelables$ViewNode.hint;
        if (str5 != null) {
            fsjVar.K = str5;
            fsjVar.J = true;
        }
        fsjVar.L = parserParcelables$ViewNode.textSelectionStart;
        fsjVar.M = parserParcelables$ViewNode.textSelectionEnd;
        fsjVar.N = parserParcelables$ViewNode.textColor;
        fsjVar.O = parserParcelables$ViewNode.textBackgroundColor;
        fsjVar.P = parserParcelables$ViewNode.textSize;
        fsjVar.Q = parserParcelables$ViewNode.textStyle;
        List list = parserParcelables$ViewNode.textLineCharOffsets;
        if (list != null) {
            fsjVar.S = list;
            fsjVar.R = true;
        }
        List list2 = parserParcelables$ViewNode.textLineBaseLines;
        if (list2 != null) {
            fsjVar.U = list2;
            fsjVar.T = true;
        }
        fsjVar.V = parserParcelables$ViewNode.inputType;
        fsjVar.W = parserParcelables$ViewNode.minTextEms;
        fsjVar.X = parserParcelables$ViewNode.maxTextEms;
        fsjVar.Y = parserParcelables$ViewNode.maxTextLength;
        String str6 = parserParcelables$ViewNode.textIdEntry;
        if (str6 != null) {
            fsjVar.aa = str6;
            fsjVar.Z = true;
        }
        fsjVar.ab = parserParcelables$ViewNode.autofillType;
        List list3 = parserParcelables$ViewNode.autofillHints;
        if (list3 != null) {
            fsjVar.ad = list3;
            fsjVar.ac = true;
        }
        String str7 = parserParcelables$ViewNode.autofillValue;
        if (str7 != null) {
            fsjVar.af = str7;
            fsjVar.ae = true;
        }
        List list4 = parserParcelables$ViewNode.autofillOptions;
        if (list4 != null) {
            fsjVar.ah = list4;
            fsjVar.ag = true;
        }
        String str8 = parserParcelables$ViewNode.localeList;
        if (str8 != null) {
            fsjVar.aj = str8;
            fsjVar.ai = true;
        }
        String str9 = parserParcelables$ViewNode.autofillIdStr;
        if (str9 != null) {
            fsjVar.al = str9;
            fsjVar.ak = true;
        }
        return fsjVar;
    }

    public static fsl S(SuggestParcelables$Action suggestParcelables$Action) {
        fsl fslVar = new fsl();
        String str = suggestParcelables$Action.id;
        if (str != null) {
            fslVar.f(str);
        }
        String str2 = suggestParcelables$Action.displayName;
        if (str2 != null) {
            fslVar.d(str2);
        }
        String str3 = suggestParcelables$Action.dEPRECATEDIconBitmapId;
        if (str3 != null) {
            fslVar.b(str3);
        }
        String str4 = suggestParcelables$Action.fullDisplayName;
        if (str4 != null) {
            fslVar.e(str4);
        }
        SuggestParcelables$IntentInfo suggestParcelables$IntentInfo = suggestParcelables$Action.dEPRECATEDIntentInfo;
        if (suggestParcelables$IntentInfo != null) {
            fslVar.c(W(suggestParcelables$IntentInfo));
        }
        SuggestParcelables$IntentInfo suggestParcelables$IntentInfo2 = suggestParcelables$Action.proxiedIntentInfo;
        if (suggestParcelables$IntentInfo2 != null) {
            fslVar.h(W(suggestParcelables$IntentInfo2));
        }
        String str5 = suggestParcelables$Action.opaquePayload;
        if (str5 != null) {
            fslVar.g(str5);
        }
        return fslVar;
    }

    public static fsm T(SuggestParcelables$ActionGroup suggestParcelables$ActionGroup) {
        fsm fsmVar = new fsm();
        String str = suggestParcelables$ActionGroup.id;
        if (str != null) {
            fsmVar.c(str);
        }
        String str2 = suggestParcelables$ActionGroup.displayName;
        if (str2 != null) {
            fsmVar.b(str2);
        }
        SuggestParcelables$Action suggestParcelables$Action = suggestParcelables$ActionGroup.mainAction;
        if (suggestParcelables$Action != null) {
            fsmVar.d(S(suggestParcelables$Action));
        }
        if (suggestParcelables$ActionGroup.alternateActions != null) {
            ArrayList arrayList = new ArrayList();
            for (SuggestParcelables$Action suggestParcelables$Action2 : suggestParcelables$ActionGroup.alternateActions) {
                arrayList.add(S(suggestParcelables$Action2));
            }
            fsmVar.a(arrayList);
        }
        fsmVar.i = suggestParcelables$ActionGroup.isHiddenAction;
        String str3 = suggestParcelables$ActionGroup.opaquePayload;
        if (str3 != null) {
            fsmVar.e(str3);
        }
        return fsmVar;
    }

    public static fsn U(SuggestParcelables$ContentRect suggestParcelables$ContentRect) {
        fsn fsnVar = new fsn();
        SuggestParcelables$OnScreenRect suggestParcelables$OnScreenRect = suggestParcelables$ContentRect.rect;
        if (suggestParcelables$OnScreenRect != null) {
            fsnVar.c(X(suggestParcelables$OnScreenRect));
        }
        String str = suggestParcelables$ContentRect.text;
        if (str != null) {
            fsnVar.d(str);
        }
        SuggestParcelables$ContentType suggestParcelables$ContentType = suggestParcelables$ContentRect.contentType;
        if (suggestParcelables$ContentType != null) {
            fsnVar.e(fss.c(suggestParcelables$ContentType.value));
        }
        fsnVar.f = suggestParcelables$ContentRect.lineId;
        String str2 = suggestParcelables$ContentRect.contentUri;
        if (str2 != null) {
            fsnVar.b(str2);
        }
        fsnVar.i = suggestParcelables$ContentRect.contentGroupIndex;
        return fsnVar;
    }

    public static fsp V(SuggestParcelables$Entity suggestParcelables$Entity) {
        fsp fspVar = new fsp();
        String str = suggestParcelables$Entity.id;
        if (str != null) {
            fspVar.e(str);
        }
        if (suggestParcelables$Entity.actions != null) {
            ArrayList arrayList = new ArrayList();
            for (SuggestParcelables$ActionGroup suggestParcelables$ActionGroup : suggestParcelables$Entity.actions) {
                arrayList.add(T(suggestParcelables$ActionGroup));
            }
            fspVar.a(arrayList);
        }
        if (suggestParcelables$Entity.entitySpans != null) {
            ArrayList arrayList2 = new ArrayList();
            for (SuggestParcelables$EntitySpan suggestParcelables$EntitySpan : suggestParcelables$Entity.entitySpans) {
                fsq fsqVar = new fsq();
                if (suggestParcelables$EntitySpan.rects != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (SuggestParcelables$ContentRect suggestParcelables$ContentRect : suggestParcelables$EntitySpan.rects) {
                        arrayList3.add(U(suggestParcelables$ContentRect));
                    }
                    fsqVar.b(arrayList3);
                }
                String str2 = suggestParcelables$EntitySpan.selectionId;
                if (str2 != null) {
                    fsqVar.c(str2);
                }
                List list = suggestParcelables$EntitySpan.rectIndices;
                if (list != null) {
                    fsqVar.a(list);
                }
                arrayList2.add(fsqVar);
            }
            fspVar.d(arrayList2);
        }
        String str3 = suggestParcelables$Entity.searchQueryHint;
        if (str3 != null) {
            fspVar.g(str3);
        }
        String str4 = suggestParcelables$Entity.annotationTypeName;
        if (str4 != null) {
            fspVar.c(str4);
        }
        String str5 = suggestParcelables$Entity.annotationSourceName;
        if (str5 != null) {
            fspVar.b(str5);
        }
        String str6 = suggestParcelables$Entity.verticalTypeName;
        if (str6 != null) {
            fspVar.h(str6);
        }
        fspVar.o = suggestParcelables$Entity.annotationScore;
        fspVar.p = suggestParcelables$Entity.contentGroupIndex;
        fspVar.q = suggestParcelables$Entity.selectionIndex;
        fspVar.r = suggestParcelables$Entity.isSmartSelection;
        fspVar.s = suggestParcelables$Entity.suggestedPresentationMode;
        fspVar.t = suggestParcelables$Entity.numWords;
        fspVar.u = suggestParcelables$Entity.startIndex;
        fspVar.v = suggestParcelables$Entity.endIndex;
        String str7 = suggestParcelables$Entity.opaquePayload;
        if (str7 != null) {
            fspVar.f(str7);
        }
        SuggestParcelables$InteractionType suggestParcelables$InteractionType = suggestParcelables$Entity.interactionType;
        if (suggestParcelables$InteractionType != null) {
            fspVar.i(aA(suggestParcelables$InteractionType.value));
        }
        return fspVar;
    }

    public static fst W(SuggestParcelables$IntentInfo suggestParcelables$IntentInfo) {
        fst fstVar = new fst();
        if (suggestParcelables$IntentInfo.intentParams != null) {
            ArrayList arrayList = new ArrayList();
            for (SuggestParcelables$IntentParam suggestParcelables$IntentParam : suggestParcelables$IntentInfo.intentParams) {
                fsu fsuVar = new fsu();
                String str = suggestParcelables$IntentParam.name;
                if (str != null) {
                    fsuVar.c(str);
                }
                SuggestParcelables$IntentParamType suggestParcelables$IntentParamType = suggestParcelables$IntentParam.type;
                if (suggestParcelables$IntentParamType != null) {
                    fsuVar.e(fss.d(suggestParcelables$IntentParamType.value));
                }
                String str2 = suggestParcelables$IntentParam.strValue;
                if (str2 != null) {
                    fsuVar.d(str2);
                }
                fsuVar.f = suggestParcelables$IntentParam.intValue;
                fsuVar.g = suggestParcelables$IntentParam.floatValue;
                fsuVar.h = suggestParcelables$IntentParam.longValue;
                SuggestParcelables$IntentInfo suggestParcelables$IntentInfo2 = suggestParcelables$IntentParam.intentValue;
                if (suggestParcelables$IntentInfo2 != null) {
                    fsuVar.b(W(suggestParcelables$IntentInfo2));
                }
                String str3 = suggestParcelables$IntentParam.contentUri;
                if (str3 != null) {
                    fsuVar.a(str3);
                }
                arrayList.add(fsuVar);
            }
            fstVar.d(arrayList);
        }
        String str4 = suggestParcelables$IntentInfo.packageName;
        if (str4 != null) {
            fstVar.f(str4);
        }
        String str5 = suggestParcelables$IntentInfo.className;
        if (str5 != null) {
            fstVar.c(str5);
        }
        String str6 = suggestParcelables$IntentInfo.action;
        if (str6 != null) {
            fstVar.b(str6);
        }
        String str7 = suggestParcelables$IntentInfo.uri;
        if (str7 != null) {
            fstVar.g(str7);
        }
        String str8 = suggestParcelables$IntentInfo.mimeType;
        if (str8 != null) {
            fstVar.e(str8);
        }
        fstVar.m = suggestParcelables$IntentInfo.flags;
        SuggestParcelables$IntentType suggestParcelables$IntentType = suggestParcelables$IntentInfo.intentType;
        if (suggestParcelables$IntentType != null) {
            fstVar.h(aC(suggestParcelables$IntentType.value));
        }
        return fstVar;
    }

    public static fsv X(SuggestParcelables$OnScreenRect suggestParcelables$OnScreenRect) {
        fsv fsvVar = new fsv();
        fsvVar.a = suggestParcelables$OnScreenRect.left;
        fsvVar.b = suggestParcelables$OnScreenRect.top;
        fsvVar.c = suggestParcelables$OnScreenRect.width;
        fsvVar.d = suggestParcelables$OnScreenRect.height;
        return fsvVar;
    }

    public static frm Y(fnq fnqVar) {
        frm frmVar = new frm();
        frmVar.c(fnqVar.c);
        frmVar.c = fnqVar.d;
        frmVar.b(hie.S(fnqVar.e, new fsz(5)));
        fpi fpiVar = fnqVar.f;
        if (fpiVar == null) {
            fpiVar = fpi.a;
        }
        frmVar.e(ae(fpiVar));
        if (fnqVar.g == null) {
            fox foxVar = fox.a;
        }
        frmVar.f(new doz());
        frmVar.d(fnqVar.h);
        fph fphVar = fnqVar.i;
        if (fphVar == null) {
            fphVar = fph.a;
        }
        frmVar.l = ad(fphVar);
        boolean z = true;
        frmVar.k = true;
        String str = fnqVar.j;
        frmVar.n = str;
        if (str == null) {
            z = false;
        }
        frmVar.m = z;
        return frmVar;
    }

    public static fsl Z(fou fouVar) {
        fsl fslVar = new fsl();
        fslVar.f(fouVar.c);
        fslVar.d(fouVar.d);
        fslVar.b(fouVar.e);
        fslVar.e(fouVar.f);
        fpe fpeVar = fouVar.g;
        if (fpeVar == null) {
            fpeVar = fpe.a;
        }
        fslVar.c(ac(fpeVar));
        fpe fpeVar2 = fouVar.h;
        if (fpeVar2 == null) {
            fpeVar2 = fpe.a;
        }
        fslVar.h(ac(fpeVar2));
        fslVar.g(fouVar.i);
        return fslVar;
    }

    public static int aA(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (i == 5) {
            return 6;
        }
        if (i == 6) {
            return 7;
        }
        if (i == 7) {
            return 8;
        }
        if (i == 8) {
            return 9;
        }
        if (i == 9) {
            return 10;
        }
        if (i == 10) {
            return 11;
        }
        if (i == 11) {
            return 12;
        }
        if (i == 12) {
            return 13;
        }
        return 0;
    }

    public static int aB(Bundle bundle) {
        return aA(bundle.getInt("value"));
    }

    public static int aC(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (i == 5) {
            return 6;
        }
        if (i == 6) {
            return 7;
        }
        if (i == 7) {
            return 8;
        }
        if (i == 8) {
            return 9;
        }
        if (i == 9) {
            return 10;
        }
        return 0;
    }

    private static mjc aD(AssistStructure.ViewNode viewNode, Predicate predicate, boolean z) {
        boolean C = z & C(viewNode);
        mjc mjcVar = null;
        if (!predicate.test(viewNode)) {
            for (int i = 0; i < viewNode.getChildCount() && mjcVar == null; i++) {
                mjcVar = aD(viewNode.getChildAt(i), predicate, C);
            }
            return mjcVar;
        }
        mjc mjcVar2 = new mjc((byte[]) null);
        mjcVar2.b = viewNode;
        mjcVar2.a = C;
        return mjcVar2;
    }

    public static fsn aa(fow fowVar) {
        fsn fsnVar = new fsn();
        fpg fpgVar = fowVar.c;
        if (fpgVar == null) {
            fpgVar = fpg.a;
        }
        fsv fsvVar = new fsv();
        fsvVar.a = fpgVar.c;
        fsvVar.b = fpgVar.d;
        fsvVar.c = fpgVar.e;
        fsvVar.d = fpgVar.f;
        fsnVar.c(fsvVar);
        fsnVar.d(fowVar.d);
        int B = dor.B(fowVar.e);
        if (B == 0) {
            B = 1;
        }
        fsnVar.e(fss.c(B - 1));
        fsnVar.f = fowVar.f;
        fsnVar.b(fowVar.g);
        fsnVar.i = fowVar.h;
        fsnVar.j = fowVar.i;
        fsnVar.k = fowVar.j;
        return fsnVar;
    }

    public static fso ab(foy foyVar) {
        boolean z;
        fso fsoVar = new fso();
        String str = foyVar.c;
        fsoVar.b = str;
        boolean z2 = false;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        fsoVar.a = z;
        fsoVar.c = foyVar.d;
        fsoVar.e = hie.S(foyVar.e, new fsz(1));
        fsoVar.d = true;
        fpi fpiVar = foyVar.f;
        if (fpiVar == null) {
            fpiVar = fpi.a;
        }
        fsoVar.g = ae(fpiVar);
        fsoVar.f = true;
        if (foyVar.g == null) {
            fox foxVar = fox.a;
        }
        fsoVar.o = new doz();
        fsoVar.h = true;
        fpc fpcVar = foyVar.h;
        if (fpcVar == null) {
            fpcVar = fpc.a;
        }
        fsr fsrVar = new fsr();
        fsrVar.a = fpcVar.c;
        fsrVar.b = fpcVar.d;
        fsoVar.j = fsrVar;
        fsoVar.i = true;
        String str2 = foyVar.i;
        fsoVar.l = str2;
        if (str2 != null) {
            z2 = true;
        }
        fsoVar.k = z2;
        fph fphVar = foyVar.j;
        if (fphVar == null) {
            fphVar = fph.a;
        }
        fsoVar.n = ad(fphVar);
        fsoVar.m = true;
        return fsoVar;
    }

    public static fst ac(fpe fpeVar) {
        fst fstVar = new fst();
        fstVar.d(hie.S(fpeVar.c, new fsz(7)));
        fstVar.f(fpeVar.d);
        fstVar.c(fpeVar.e);
        fstVar.b(fpeVar.f);
        fstVar.g(fpeVar.g);
        fstVar.e(fpeVar.h);
        fstVar.m = fpeVar.i;
        int G = dor.G(fpeVar.j);
        if (G == 0) {
            G = 1;
        }
        fstVar.h(aC(G - 1));
        return fstVar;
    }

    public static fsw ad(fph fphVar) {
        boolean z;
        fsw fswVar = new fsw();
        int E = a.E(fphVar.c);
        if (E == 0) {
            E = 1;
        }
        int b = fss.b(E - 1);
        fswVar.d = b;
        boolean z2 = false;
        if (b != 0) {
            z = true;
        } else {
            z = false;
        }
        fswVar.a = z;
        String str = fphVar.d;
        fswVar.e = str;
        if (str != null) {
            z2 = true;
        }
        fswVar.b = z2;
        fswVar.f = hie.S(fphVar.e, new fsz(3));
        fswVar.c = true;
        return fswVar;
    }

    public static fsx ae(fpi fpiVar) {
        fsx fsxVar = new fsx();
        fsxVar.a = fpiVar.c;
        fsxVar.b = fpiVar.d;
        fsxVar.c = fpiVar.e;
        fsxVar.d = fpiVar.f;
        fsxVar.e = fpiVar.g;
        return fsxVar;
    }

    public static fnq af(frm frmVar) {
        String str;
        fsw fswVar;
        String str2;
        fsx fsxVar;
        List<frl> list;
        List<frn> list2;
        mjc mjcVar;
        Object obj;
        fsw fswVar2;
        int i;
        Object obj2;
        Object obj3;
        Object obj4;
        fss fssVar;
        String str3;
        String str4;
        String str5;
        List<fro> list3;
        int i2;
        String str6;
        String str7;
        List list4;
        List<fsn> list5;
        String str8;
        mns createBuilder = fnq.a.createBuilder();
        if (frmVar.a && (str8 = frmVar.b) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnq fnqVar = (fnq) createBuilder.b;
            fnqVar.b |= 1;
            fnqVar.c = str8;
        }
        long j = frmVar.c;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fnq fnqVar2 = (fnq) createBuilder.b;
        fnqVar2.b |= 2;
        fnqVar2.d = j;
        if (frmVar.d && (list = frmVar.e) != null) {
            for (frl frlVar : list) {
                if (frlVar != null) {
                    mns createBuilder2 = fnp.a.createBuilder();
                    if (frlVar.a && (list5 = frlVar.b) != null) {
                        for (fsn fsnVar : list5) {
                            if (fsnVar != null) {
                                createBuilder2.u(ao(fsnVar));
                            }
                        }
                    }
                    if (frlVar.c && (list3 = frlVar.d) != null) {
                        for (fro froVar : list3) {
                            if (froVar != null) {
                                mns createBuilder3 = fnt.a.createBuilder();
                                if (froVar.a && (list4 = froVar.b) != null) {
                                    createBuilder3.x(list4);
                                }
                                if (froVar.c && (str7 = froVar.d) != null) {
                                    if (!createBuilder3.b.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    fnt fntVar = (fnt) createBuilder3.b;
                                    fntVar.b |= 1;
                                    fntVar.d = str7;
                                }
                                boolean z = froVar.e;
                                if (!createBuilder3.b.isMutable()) {
                                    createBuilder3.o();
                                }
                                mnz mnzVar = createBuilder3.b;
                                fnt fntVar2 = (fnt) mnzVar;
                                fntVar2.b |= 2;
                                fntVar2.e = z;
                                int i3 = froVar.f;
                                if (!mnzVar.isMutable()) {
                                    createBuilder3.o();
                                }
                                mnz mnzVar2 = createBuilder3.b;
                                fnt fntVar3 = (fnt) mnzVar2;
                                fntVar3.b |= 4;
                                fntVar3.f = i3;
                                if (froVar.g && (str6 = froVar.h) != null) {
                                    if (!mnzVar2.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    fnt fntVar4 = (fnt) createBuilder3.b;
                                    fntVar4.b |= 8;
                                    fntVar4.g = str6;
                                }
                                if (froVar.i && (i2 = froVar.k) != 0) {
                                    int i4 = i2 - 1;
                                    if (!createBuilder3.b.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    int ac = dor.ac(i4);
                                    fnt fntVar5 = (fnt) createBuilder3.b;
                                    int i5 = ac - 1;
                                    if (ac != 0) {
                                        fntVar5.h = i5;
                                        fntVar5.b |= 16;
                                    } else {
                                        throw null;
                                    }
                                }
                                int i6 = froVar.j;
                                if (!createBuilder3.b.isMutable()) {
                                    createBuilder3.o();
                                }
                                fnt fntVar6 = (fnt) createBuilder3.b;
                                fntVar6.b |= 32;
                                fntVar6.i = i6;
                                fnt fntVar7 = (fnt) createBuilder3.m();
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                fnp fnpVar = (fnp) createBuilder2.b;
                                fntVar7.getClass();
                                fnpVar.b();
                                fnpVar.d.add(fntVar7);
                            }
                        }
                    }
                    if (frlVar.e && (str5 = frlVar.f) != null) {
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fnp fnpVar2 = (fnp) createBuilder2.b;
                        fnpVar2.b |= 1;
                        fnpVar2.e = str5;
                    }
                    int i7 = frlVar.g;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    fnp fnpVar3 = (fnp) createBuilder2.b;
                    fnpVar3.b |= 2;
                    fnpVar3.f = i7;
                    if (frlVar.h && (list2 = frlVar.i) != null) {
                        for (frn frnVar : list2) {
                            if (frnVar != null) {
                                mns createBuilder4 = fns.a.createBuilder();
                                if (frnVar.a && (fssVar = frnVar.e) != null) {
                                    mns createBuilder5 = fnl.a.createBuilder();
                                    if (fssVar.a && (str4 = fssVar.b) != null) {
                                        if (!createBuilder5.b.isMutable()) {
                                            createBuilder5.o();
                                        }
                                        fnl fnlVar = (fnl) createBuilder5.b;
                                        fnlVar.b |= 1;
                                        fnlVar.c = str4;
                                    }
                                    if (fssVar.c && (str3 = fssVar.d) != null) {
                                        if (!createBuilder5.b.isMutable()) {
                                            createBuilder5.o();
                                        }
                                        fnl fnlVar2 = (fnl) createBuilder5.b;
                                        fnlVar2.b |= 2;
                                        fnlVar2.d = str3;
                                    }
                                    fnl fnlVar3 = (fnl) createBuilder5.m();
                                    if (!createBuilder4.b.isMutable()) {
                                        createBuilder4.o();
                                    }
                                    fns fnsVar = (fns) createBuilder4.b;
                                    fnlVar3.getClass();
                                    fnsVar.c = fnlVar3;
                                    fnsVar.b |= 1;
                                }
                                if (frnVar.b && (fswVar2 = frnVar.f) != null) {
                                    mns createBuilder6 = fnm.a.createBuilder();
                                    if (fswVar2.c && (obj4 = fswVar2.f) != null) {
                                        if (!createBuilder6.b.isMutable()) {
                                            createBuilder6.o();
                                        }
                                        fnm fnmVar = (fnm) createBuilder6.b;
                                        fnmVar.b |= 1;
                                        fnmVar.c = (String) obj4;
                                    }
                                    if (fswVar2.b && (obj2 = fswVar2.e) != null) {
                                        mns createBuilder7 = fno.a.createBuilder();
                                        mjc mjcVar2 = (mjc) obj2;
                                        if (mjcVar2.a && (obj3 = mjcVar2.b) != null) {
                                            if (!createBuilder7.b.isMutable()) {
                                                createBuilder7.o();
                                            }
                                            fno fnoVar = (fno) createBuilder7.b;
                                            fnoVar.b |= 1;
                                            fnoVar.c = (String) obj3;
                                        }
                                        fno fnoVar2 = (fno) createBuilder7.m();
                                        if (!createBuilder6.b.isMutable()) {
                                            createBuilder6.o();
                                        }
                                        fnm fnmVar2 = (fnm) createBuilder6.b;
                                        fnoVar2.getClass();
                                        fnmVar2.d = fnoVar2;
                                        fnmVar2.b |= 2;
                                    }
                                    if (fswVar2.a && (i = fswVar2.d) != 0) {
                                        int i8 = i - 1;
                                        if (!createBuilder6.b.isMutable()) {
                                            createBuilder6.o();
                                        }
                                        int C = a.C(i8);
                                        fnm fnmVar3 = (fnm) createBuilder6.b;
                                        int i9 = C - 1;
                                        if (C != 0) {
                                            fnmVar3.e = i9;
                                            fnmVar3.b |= 4;
                                        } else {
                                            throw null;
                                        }
                                    }
                                    fnm fnmVar4 = (fnm) createBuilder6.m();
                                    if (!createBuilder4.b.isMutable()) {
                                        createBuilder4.o();
                                    }
                                    fns fnsVar2 = (fns) createBuilder4.b;
                                    fnmVar4.getClass();
                                    fnsVar2.d = fnmVar4;
                                    fnsVar2.b |= 2;
                                }
                                if (frnVar.c && (mjcVar = frnVar.g) != null) {
                                    mns createBuilder8 = fnr.a.createBuilder();
                                    if (mjcVar.a && (obj = mjcVar.b) != null) {
                                        if (!createBuilder8.b.isMutable()) {
                                            createBuilder8.o();
                                        }
                                        fnr fnrVar = (fnr) createBuilder8.b;
                                        fnrVar.b |= 1;
                                        fnrVar.c = (String) obj;
                                    }
                                    fnr fnrVar2 = (fnr) createBuilder8.m();
                                    if (!createBuilder4.b.isMutable()) {
                                        createBuilder4.o();
                                    }
                                    fns fnsVar3 = (fns) createBuilder4.b;
                                    fnrVar2.getClass();
                                    fnsVar3.e = fnrVar2;
                                    fnsVar3.b |= 4;
                                }
                                float f = frnVar.d;
                                if (!createBuilder4.b.isMutable()) {
                                    createBuilder4.o();
                                }
                                fns fnsVar4 = (fns) createBuilder4.b;
                                fnsVar4.b |= 8;
                                fnsVar4.f = f;
                                fns fnsVar5 = (fns) createBuilder4.m();
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                fnp fnpVar4 = (fnp) createBuilder2.b;
                                fnsVar5.getClass();
                                moo mooVar = fnpVar4.g;
                                if (!mooVar.c()) {
                                    fnpVar4.g = mnz.mutableCopy(mooVar);
                                }
                                fnpVar4.g.add(fnsVar5);
                            }
                        }
                    }
                    createBuilder.w((fnp) createBuilder2.m());
                }
            }
        }
        if (frmVar.f && (fsxVar = frmVar.g) != null) {
            fpi at = at(fsxVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnq fnqVar3 = (fnq) createBuilder.b;
            at.getClass();
            fnqVar3.f = at;
            fnqVar3.b |= 4;
        }
        if (frmVar.h && frmVar.o != null) {
            fox au = au();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnq fnqVar4 = (fnq) createBuilder.b;
            au.getClass();
            fnqVar4.g = au;
            fnqVar4.b |= 8;
        }
        if (frmVar.i && (str2 = frmVar.j) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnq fnqVar5 = (fnq) createBuilder.b;
            fnqVar5.b |= 16;
            fnqVar5.h = str2;
        }
        if (frmVar.k && (fswVar = frmVar.l) != null) {
            fph as = as(fswVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnq fnqVar6 = (fnq) createBuilder.b;
            as.getClass();
            fnqVar6.i = as;
            fnqVar6.b |= 32;
        }
        if (frmVar.m && (str = frmVar.n) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnq fnqVar7 = (fnq) createBuilder.b;
            fnqVar7.b |= 64;
            fnqVar7.j = str;
        }
        return (fnq) createBuilder.m();
    }

    public static fnw ag(frq frqVar) {
        int i;
        frs frsVar;
        List<frs> list;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        fsc fscVar;
        int i2;
        fsl fslVar;
        List<fsl> list2;
        fsp fspVar;
        int i3;
        mns createBuilder = fnw.a.createBuilder();
        if (frqVar.a && (i3 = frqVar.A) != 0) {
            int i4 = i3 - 1;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            int B = dor.B(i4);
            fnw fnwVar = (fnw) createBuilder.b;
            int i5 = B - 1;
            if (B != 0) {
                fnwVar.c = i5;
                fnwVar.b |= 1;
            } else {
                throw null;
            }
        }
        if (frqVar.b && (fspVar = frqVar.c) != null) {
            foz ap = ap(fspVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnw fnwVar2 = (fnw) createBuilder.b;
            ap.getClass();
            fnwVar2.d = ap;
            fnwVar2.b |= 2;
        }
        if (frqVar.d && (list2 = frqVar.e) != null) {
            for (fsl fslVar2 : list2) {
                if (fslVar2 != null) {
                    fou am = am(fslVar2);
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fnw fnwVar3 = (fnw) createBuilder.b;
                    am.getClass();
                    fnwVar3.a();
                    fnwVar3.e.add(am);
                }
            }
        }
        if (frqVar.f && (fslVar = frqVar.g) != null) {
            fou am2 = am(fslVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnw fnwVar4 = (fnw) createBuilder.b;
            am2.getClass();
            fnwVar4.f = am2;
            fnwVar4.b |= 4;
        }
        if (frqVar.h && (i2 = frqVar.B) != 0) {
            int i6 = i2 - 1;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            int E = a.E(i6);
            fnw fnwVar5 = (fnw) createBuilder.b;
            int i7 = E - 1;
            if (E != 0) {
                fnwVar5.g = i7;
                fnwVar5.b |= 8;
            } else {
                throw null;
            }
        }
        int i8 = frqVar.i;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fnw fnwVar6 = (fnw) createBuilder.b;
        fnwVar6.b |= 16;
        fnwVar6.h = i8;
        if (frqVar.j && (fscVar = frqVar.k) != null) {
            foj ai = ai(fscVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnw fnwVar7 = (fnw) createBuilder.b;
            ai.getClass();
            fnwVar7.i = ai;
            fnwVar7.b |= 32;
        }
        if (frqVar.l && (str5 = frqVar.m) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnw fnwVar8 = (fnw) createBuilder.b;
            fnwVar8.b |= 64;
            fnwVar8.j = str5;
        }
        if (frqVar.n && (str4 = frqVar.o) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnw fnwVar9 = (fnw) createBuilder.b;
            fnwVar9.b |= 128;
            fnwVar9.k = str4;
        }
        if (frqVar.p && (str3 = frqVar.q) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnw fnwVar10 = (fnw) createBuilder.b;
            fnwVar10.b |= 256;
            fnwVar10.l = str3;
        }
        if (frqVar.r && (str2 = frqVar.s) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnw fnwVar11 = (fnw) createBuilder.b;
            fnwVar11.b |= 512;
            fnwVar11.m = str2;
        }
        if (frqVar.t && (str = frqVar.u) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnw fnwVar12 = (fnw) createBuilder.b;
            fnwVar12.b |= 1024;
            fnwVar12.n = str;
        }
        if (frqVar.v && (list = frqVar.w) != null) {
            for (frs frsVar2 : list) {
                if (frsVar2 != null) {
                    fnz ah = ah(frsVar2);
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fnw fnwVar13 = (fnw) createBuilder.b;
                    ah.getClass();
                    moo mooVar = fnwVar13.o;
                    if (!mooVar.c()) {
                        fnwVar13.o = mnz.mutableCopy(mooVar);
                    }
                    fnwVar13.o.add(ah);
                }
            }
        }
        if (frqVar.x && (frsVar = frqVar.y) != null) {
            fnz ah2 = ah(frsVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnw fnwVar14 = (fnw) createBuilder.b;
            ah2.getClass();
            fnwVar14.p = ah2;
            fnwVar14.b |= 2048;
        }
        if (frqVar.z && (i = frqVar.C) != 0) {
            int i9 = i - 1;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            int ac = dor.ac(i9);
            fnw fnwVar15 = (fnw) createBuilder.b;
            int i10 = ac - 1;
            if (ac != 0) {
                fnwVar15.q = i10;
                fnwVar15.b |= 4096;
            } else {
                throw null;
            }
        }
        return (fnw) createBuilder.m();
    }

    public static fnz ah(frs frsVar) {
        fst fstVar;
        int i;
        String str;
        String str2;
        mns createBuilder = fnz.a.createBuilder();
        if (frsVar.a && (str2 = frsVar.b) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnz fnzVar = (fnz) createBuilder.b;
            fnzVar.b |= 1;
            fnzVar.c = str2;
        }
        if (frsVar.c && (str = frsVar.d) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnz fnzVar2 = (fnz) createBuilder.b;
            fnzVar2.b |= 2;
            fnzVar2.d = str;
        }
        int i2 = frsVar.e;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fnz fnzVar3 = (fnz) mnzVar;
        fnzVar3.b |= 4;
        fnzVar3.e = i2;
        if (frsVar.f && (i = frsVar.i) != 0) {
            int i3 = i - 1;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            int C = a.C(i3);
            fnz fnzVar4 = (fnz) createBuilder.b;
            int i4 = C - 1;
            if (C != 0) {
                fnzVar4.f = i4;
                fnzVar4.b |= 8;
            } else {
                throw null;
            }
        }
        if (frsVar.g && (fstVar = frsVar.h) != null) {
            fpe aq = aq(fstVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnz fnzVar5 = (fnz) createBuilder.b;
            aq.getClass();
            fnzVar5.g = aq;
            fnzVar5.b |= 16;
        }
        return (fnz) createBuilder.m();
    }

    public static foj ai(fsc fscVar) {
        mns createBuilder = foj.a.createBuilder();
        boolean z = fscVar.a;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        foj fojVar = (foj) mnzVar;
        fojVar.b |= 1;
        fojVar.c = z;
        boolean z2 = fscVar.b;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        foj fojVar2 = (foj) mnzVar2;
        fojVar2.b |= 2;
        fojVar2.d = z2;
        boolean z3 = fscVar.c;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        foj fojVar3 = (foj) mnzVar3;
        fojVar3.b |= 4;
        fojVar3.e = z3;
        int i = fscVar.d;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        foj fojVar4 = (foj) mnzVar4;
        fojVar4.b |= 8;
        fojVar4.f = i;
        int i2 = fscVar.e;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        foj fojVar5 = (foj) mnzVar5;
        fojVar5.b |= 16;
        fojVar5.g = i2;
        int i3 = fscVar.f;
        if (!mnzVar5.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar6 = createBuilder.b;
        foj fojVar6 = (foj) mnzVar6;
        fojVar6.b |= 32;
        fojVar6.h = i3;
        int i4 = fscVar.g;
        if (!mnzVar6.isMutable()) {
            createBuilder.o();
        }
        foj fojVar7 = (foj) createBuilder.b;
        fojVar7.b |= 64;
        fojVar7.i = i4;
        return (foj) createBuilder.m();
    }

    public static foo aj(fsf fsfVar) {
        int i;
        List<fsg> list;
        fsv fsvVar;
        frm frmVar;
        fsv fsvVar2;
        mns createBuilder = foo.a.createBuilder();
        long j = fsfVar.a;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        foo fooVar = (foo) createBuilder.b;
        fooVar.b |= 1;
        fooVar.c = j;
        if (fsfVar.b && (fsvVar2 = fsfVar.c) != null) {
            fpg ar = ar(fsvVar2);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            foo fooVar2 = (foo) createBuilder.b;
            ar.getClass();
            fooVar2.d = ar;
            fooVar2.b |= 2;
        }
        boolean z = fsfVar.d;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        foo fooVar3 = (foo) mnzVar;
        fooVar3.b |= 4;
        fooVar3.e = z;
        int i2 = fsfVar.e;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        foo fooVar4 = (foo) createBuilder.b;
        fooVar4.b |= 8;
        fooVar4.f = i2;
        if (fsfVar.f && (frmVar = fsfVar.g) != null) {
            fnq af = af(frmVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            foo fooVar5 = (foo) createBuilder.b;
            af.getClass();
            fooVar5.g = af;
            fooVar5.b |= 16;
        }
        boolean z2 = fsfVar.h;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        foo fooVar6 = (foo) mnzVar2;
        fooVar6.b |= 32;
        fooVar6.h = z2;
        boolean z3 = fsfVar.i;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        foo fooVar7 = (foo) mnzVar3;
        fooVar7.b |= 64;
        fooVar7.i = z3;
        boolean z4 = fsfVar.j;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        foo fooVar8 = (foo) mnzVar4;
        fooVar8.b |= 128;
        fooVar8.j = z4;
        boolean z5 = fsfVar.k;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        foo fooVar9 = (foo) mnzVar5;
        fooVar9.b |= 256;
        fooVar9.k = z5;
        int i3 = fsfVar.l;
        if (!mnzVar5.isMutable()) {
            createBuilder.o();
        }
        foo fooVar10 = (foo) createBuilder.b;
        fooVar10.b |= 512;
        fooVar10.l = i3;
        if (fsfVar.m && (list = fsfVar.n) != null) {
            for (fsg fsgVar : list) {
                if (fsgVar != null) {
                    mns createBuilder2 = fop.a.createBuilder();
                    int i4 = fsgVar.a;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar6 = createBuilder2.b;
                    fop fopVar = (fop) mnzVar6;
                    fopVar.b |= 1;
                    fopVar.c = i4;
                    int i5 = fsgVar.b;
                    if (!mnzVar6.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar7 = createBuilder2.b;
                    fop fopVar2 = (fop) mnzVar7;
                    fopVar2.b |= 2;
                    fopVar2.d = i5;
                    int i6 = fsgVar.c;
                    if (!mnzVar7.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar8 = createBuilder2.b;
                    fop fopVar3 = (fop) mnzVar8;
                    fopVar3.b |= 4;
                    fopVar3.e = i6;
                    int i7 = fsgVar.d;
                    if (!mnzVar8.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar9 = createBuilder2.b;
                    fop fopVar4 = (fop) mnzVar9;
                    fopVar4.b |= 8;
                    fopVar4.f = i7;
                    int i8 = fsgVar.e;
                    if (!mnzVar9.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar10 = createBuilder2.b;
                    fop fopVar5 = (fop) mnzVar10;
                    fopVar5.b |= 16;
                    fopVar5.g = i8;
                    int i9 = fsgVar.f;
                    if (!mnzVar10.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar11 = createBuilder2.b;
                    fop fopVar6 = (fop) mnzVar11;
                    fopVar6.b |= 32;
                    fopVar6.h = i9;
                    long j2 = fsgVar.g;
                    if (!mnzVar11.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar12 = createBuilder2.b;
                    fop fopVar7 = (fop) mnzVar12;
                    fopVar7.b |= 64;
                    fopVar7.i = j2;
                    int i10 = fsgVar.h;
                    if (!mnzVar12.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar13 = createBuilder2.b;
                    fop fopVar8 = (fop) mnzVar13;
                    fopVar8.b |= 128;
                    fopVar8.j = i10;
                    int i11 = fsgVar.i;
                    if (!mnzVar13.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar14 = createBuilder2.b;
                    fop fopVar9 = (fop) mnzVar14;
                    fopVar9.b |= 256;
                    fopVar9.k = i11;
                    float f = fsgVar.j;
                    if (!mnzVar14.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar15 = createBuilder2.b;
                    fop fopVar10 = (fop) mnzVar15;
                    fopVar10.b |= 512;
                    fopVar10.l = f;
                    float f2 = fsgVar.k;
                    if (!mnzVar15.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar16 = createBuilder2.b;
                    fop fopVar11 = (fop) mnzVar16;
                    fopVar11.b |= 1024;
                    fopVar11.m = f2;
                    float f3 = fsgVar.l;
                    if (!mnzVar16.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar17 = createBuilder2.b;
                    fop fopVar12 = (fop) mnzVar17;
                    fopVar12.b |= 2048;
                    fopVar12.n = f3;
                    int i12 = fsgVar.m;
                    if (!mnzVar17.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar18 = createBuilder2.b;
                    fop fopVar13 = (fop) mnzVar18;
                    fopVar13.b |= 4096;
                    fopVar13.o = i12;
                    float f4 = fsgVar.n;
                    if (!mnzVar18.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar19 = createBuilder2.b;
                    fop fopVar14 = (fop) mnzVar19;
                    fopVar14.b |= 8192;
                    fopVar14.p = f4;
                    float f5 = fsgVar.o;
                    if (!mnzVar19.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar20 = createBuilder2.b;
                    fop fopVar15 = (fop) mnzVar20;
                    fopVar15.b |= 16384;
                    fopVar15.q = f5;
                    float f6 = fsgVar.p;
                    if (!mnzVar20.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar21 = createBuilder2.b;
                    fop fopVar16 = (fop) mnzVar21;
                    fopVar16.b |= 32768;
                    fopVar16.r = f6;
                    float f7 = fsgVar.q;
                    if (!mnzVar21.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar22 = createBuilder2.b;
                    fop fopVar17 = (fop) mnzVar22;
                    fopVar17.b |= 65536;
                    fopVar17.s = f7;
                    float f8 = fsgVar.r;
                    if (!mnzVar22.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar23 = createBuilder2.b;
                    fop fopVar18 = (fop) mnzVar23;
                    fopVar18.b |= 131072;
                    fopVar18.t = f8;
                    float f9 = fsgVar.s;
                    if (!mnzVar23.isMutable()) {
                        createBuilder2.o();
                    }
                    fop fopVar19 = (fop) createBuilder2.b;
                    fopVar19.b |= 262144;
                    fopVar19.u = f9;
                    if (fsgVar.t && (fsvVar = fsgVar.u) != null) {
                        fpg ar2 = ar(fsvVar);
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fop fopVar20 = (fop) createBuilder2.b;
                        ar2.getClass();
                        fopVar20.v = ar2;
                        fopVar20.b |= 524288;
                    }
                    float f10 = fsgVar.v;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar24 = createBuilder2.b;
                    fop fopVar21 = (fop) mnzVar24;
                    fopVar21.b |= 1048576;
                    fopVar21.w = f10;
                    float f11 = fsgVar.w;
                    if (!mnzVar24.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar25 = createBuilder2.b;
                    fop fopVar22 = (fop) mnzVar25;
                    fopVar22.b |= 2097152;
                    fopVar22.x = f11;
                    long j3 = fsgVar.x;
                    if (!mnzVar25.isMutable()) {
                        createBuilder2.o();
                    }
                    fop fopVar23 = (fop) createBuilder2.b;
                    fopVar23.b |= 4194304;
                    fopVar23.y = j3;
                    fop fopVar24 = (fop) createBuilder2.m();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    foo fooVar11 = (foo) createBuilder.b;
                    fopVar24.getClass();
                    moo mooVar = fooVar11.m;
                    if (!mooVar.c()) {
                        fooVar11.m = mnz.mutableCopy(mooVar);
                    }
                    fooVar11.m.add(fopVar24);
                }
            }
        }
        if (fsfVar.o && (i = fsfVar.q) != 0) {
            int i13 = i - 1;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            int ac = dor.ac(i13);
            foo fooVar12 = (foo) createBuilder.b;
            int i14 = ac - 1;
            if (ac != 0) {
                fooVar12.n = i14;
                fooVar12.b |= 1024;
            } else {
                throw null;
            }
        }
        boolean z6 = fsfVar.p;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        foo fooVar13 = (foo) createBuilder.b;
        fooVar13.b |= 2048;
        fooVar13.o = z6;
        return (foo) createBuilder.m();
    }

    public static Cfor ak(fsi fsiVar) {
        fsh fshVar;
        String str;
        String str2;
        List<fsk> list;
        Object obj;
        mns createBuilder = Cfor.a.createBuilder();
        long j = fsiVar.a;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        Cfor cfor = (Cfor) mnzVar;
        cfor.b |= 1;
        cfor.c = j;
        long j2 = fsiVar.b;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        Cfor cfor2 = (Cfor) mnzVar2;
        cfor2.b |= 2;
        cfor2.d = j2;
        boolean z = fsiVar.c;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        Cfor cfor3 = (Cfor) createBuilder.b;
        cfor3.b |= 4;
        cfor3.e = z;
        if (fsiVar.d && (list = fsiVar.e) != null) {
            for (fsk fskVar : list) {
                if (fskVar != null) {
                    mns createBuilder2 = fot.a.createBuilder();
                    int i = fskVar.a;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    fot fotVar = (fot) createBuilder2.b;
                    fotVar.b |= 1;
                    fotVar.c = i;
                    if (fskVar.b && (obj = fskVar.g) != null) {
                        fos al = al((fsj) obj);
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fot fotVar2 = (fot) createBuilder2.b;
                        al.getClass();
                        fotVar2.d = al;
                        fotVar2.b |= 2;
                    }
                    int i2 = fskVar.c;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar3 = createBuilder2.b;
                    fot fotVar3 = (fot) mnzVar3;
                    fotVar3.b |= 4;
                    fotVar3.e = i2;
                    int i3 = fskVar.d;
                    if (!mnzVar3.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar4 = createBuilder2.b;
                    fot fotVar4 = (fot) mnzVar4;
                    fotVar4.b |= 8;
                    fotVar4.f = i3;
                    int i4 = fskVar.e;
                    if (!mnzVar4.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar5 = createBuilder2.b;
                    fot fotVar5 = (fot) mnzVar5;
                    fotVar5.b |= 16;
                    fotVar5.g = i4;
                    int i5 = fskVar.f;
                    if (!mnzVar5.isMutable()) {
                        createBuilder2.o();
                    }
                    fot fotVar6 = (fot) createBuilder2.b;
                    fotVar6.b |= 32;
                    fotVar6.h = i5;
                    createBuilder.y((fot) createBuilder2.m());
                }
            }
        }
        boolean z2 = fsiVar.f;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar6 = createBuilder.b;
        Cfor cfor4 = (Cfor) mnzVar6;
        cfor4.b |= 8;
        cfor4.g = z2;
        if (fsiVar.g && (str2 = fsiVar.h) != null) {
            if (!mnzVar6.isMutable()) {
                createBuilder.o();
            }
            Cfor cfor5 = (Cfor) createBuilder.b;
            cfor5.b |= 16;
            cfor5.h = str2;
        }
        if (fsiVar.i && (str = fsiVar.j) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            Cfor cfor6 = (Cfor) createBuilder.b;
            cfor6.b |= 32;
            cfor6.i = str;
        }
        if (fsiVar.k && (fshVar = fsiVar.l) != null) {
            mns createBuilder3 = foq.a.createBuilder();
            int i6 = fshVar.a;
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            mnz mnzVar7 = createBuilder3.b;
            foq foqVar = (foq) mnzVar7;
            foqVar.b |= 1;
            foqVar.c = i6;
            int i7 = fshVar.b;
            if (!mnzVar7.isMutable()) {
                createBuilder3.o();
            }
            mnz mnzVar8 = createBuilder3.b;
            foq foqVar2 = (foq) mnzVar8;
            foqVar2.b |= 2;
            foqVar2.d = i7;
            int i8 = fshVar.c;
            if (!mnzVar8.isMutable()) {
                createBuilder3.o();
            }
            mnz mnzVar9 = createBuilder3.b;
            foq foqVar3 = (foq) mnzVar9;
            foqVar3.b |= 4;
            foqVar3.e = i8;
            int i9 = fshVar.d;
            if (!mnzVar9.isMutable()) {
                createBuilder3.o();
            }
            foq foqVar4 = (foq) createBuilder3.b;
            foqVar4.b |= 8;
            foqVar4.f = i9;
            foq foqVar5 = (foq) createBuilder3.m();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            Cfor cfor7 = (Cfor) createBuilder.b;
            foqVar5.getClass();
            cfor7.j = foqVar5;
            cfor7.b |= 64;
        }
        return (Cfor) createBuilder.m();
    }

    public static fos al(fsj fsjVar) {
        String str;
        String str2;
        List list;
        String str3;
        List list2;
        String str4;
        List list3;
        List list4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        List<fsj> list5;
        mns createBuilder = fos.a.createBuilder();
        int i = fsjVar.a;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar = (fos) createBuilder.b;
        fosVar.b |= 1;
        fosVar.d = i;
        if (fsjVar.b && (list5 = fsjVar.c) != null) {
            for (fsj fsjVar2 : list5) {
                if (fsjVar2 != null) {
                    createBuilder.D(al(fsjVar2));
                }
            }
        }
        int i2 = fsjVar.d;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fos fosVar2 = (fos) mnzVar;
        fosVar2.b |= 2;
        fosVar2.f = i2;
        int i3 = fsjVar.e;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        fos fosVar3 = (fos) mnzVar2;
        fosVar3.b |= 4;
        fosVar3.g = i3;
        int i4 = fsjVar.f;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        fos fosVar4 = (fos) mnzVar3;
        fosVar4.b |= 8;
        fosVar4.h = i4;
        int i5 = fsjVar.g;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        fos fosVar5 = (fos) mnzVar4;
        fosVar5.b |= 16;
        fosVar5.i = i5;
        int i6 = fsjVar.h;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        fos fosVar6 = (fos) mnzVar5;
        fosVar6.b |= 32;
        fosVar6.j = i6;
        if (fsjVar.i && (str9 = fsjVar.j) != null) {
            if (!mnzVar5.isMutable()) {
                createBuilder.o();
            }
            fos fosVar7 = (fos) createBuilder.b;
            fosVar7.b |= 64;
            fosVar7.k = str9;
        }
        if (fsjVar.k && (str8 = fsjVar.l) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar8 = (fos) createBuilder.b;
            fosVar8.b |= 128;
            fosVar8.l = str8;
        }
        if (fsjVar.m && (str7 = fsjVar.n) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar9 = (fos) createBuilder.b;
            fosVar9.b |= 256;
            fosVar9.m = str7;
        }
        int i7 = fsjVar.o;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar6 = createBuilder.b;
        fos fosVar10 = (fos) mnzVar6;
        fosVar10.b |= 512;
        fosVar10.n = i7;
        int i8 = fsjVar.p;
        if (!mnzVar6.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar7 = createBuilder.b;
        fos fosVar11 = (fos) mnzVar7;
        fosVar11.b |= 1024;
        fosVar11.o = i8;
        int i9 = fsjVar.q;
        if (!mnzVar7.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar8 = createBuilder.b;
        fos fosVar12 = (fos) mnzVar8;
        fosVar12.b |= 2048;
        fosVar12.p = i9;
        if (fsjVar.r && (str6 = fsjVar.s) != null) {
            if (!mnzVar8.isMutable()) {
                createBuilder.o();
            }
            fos fosVar13 = (fos) createBuilder.b;
            fosVar13.b |= 4096;
            fosVar13.q = str6;
        }
        int i10 = fsjVar.t;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar9 = createBuilder.b;
        fos fosVar14 = (fos) mnzVar9;
        fosVar14.b |= 8192;
        fosVar14.r = i10;
        int i11 = fsjVar.u;
        if (!mnzVar9.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar10 = createBuilder.b;
        fos fosVar15 = (fos) mnzVar10;
        fosVar15.b |= 16384;
        fosVar15.s = i11;
        int i12 = fsjVar.v;
        if (!mnzVar10.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar11 = createBuilder.b;
        fos fosVar16 = (fos) mnzVar11;
        fosVar16.b |= 32768;
        fosVar16.t = i12;
        boolean z = fsjVar.w;
        if (!mnzVar11.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar12 = createBuilder.b;
        fos fosVar17 = (fos) mnzVar12;
        fosVar17.b |= 65536;
        fosVar17.u = z;
        boolean z2 = fsjVar.x;
        if (!mnzVar12.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar13 = createBuilder.b;
        fos fosVar18 = (fos) mnzVar13;
        fosVar18.b |= 131072;
        fosVar18.v = z2;
        boolean z3 = fsjVar.y;
        if (!mnzVar13.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar14 = createBuilder.b;
        fos fosVar19 = (fos) mnzVar14;
        fosVar19.b |= 262144;
        fosVar19.w = z3;
        boolean z4 = fsjVar.z;
        if (!mnzVar14.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar15 = createBuilder.b;
        fos fosVar20 = (fos) mnzVar15;
        fosVar20.b |= 524288;
        fosVar20.x = z4;
        boolean z5 = fsjVar.A;
        if (!mnzVar15.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar16 = createBuilder.b;
        fos fosVar21 = (fos) mnzVar16;
        fosVar21.b |= 1048576;
        fosVar21.y = z5;
        boolean z6 = fsjVar.B;
        if (!mnzVar16.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar17 = createBuilder.b;
        fos fosVar22 = (fos) mnzVar17;
        fosVar22.b |= 2097152;
        fosVar22.z = z6;
        boolean z7 = fsjVar.C;
        if (!mnzVar17.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar18 = createBuilder.b;
        fos fosVar23 = (fos) mnzVar18;
        fosVar23.b |= 4194304;
        fosVar23.A = z7;
        boolean z8 = fsjVar.D;
        if (!mnzVar18.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar19 = createBuilder.b;
        fos fosVar24 = (fos) mnzVar19;
        fosVar24.b |= 8388608;
        fosVar24.B = z8;
        boolean z9 = fsjVar.E;
        if (!mnzVar19.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar20 = createBuilder.b;
        fos fosVar25 = (fos) mnzVar20;
        fosVar25.b |= 16777216;
        fosVar25.C = z9;
        boolean z10 = fsjVar.F;
        if (!mnzVar20.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar21 = createBuilder.b;
        fos fosVar26 = (fos) mnzVar21;
        fosVar26.b |= 33554432;
        fosVar26.D = z10;
        boolean z11 = fsjVar.G;
        if (!mnzVar21.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar22 = createBuilder.b;
        fos fosVar27 = (fos) mnzVar22;
        fosVar27.b |= 67108864;
        fosVar27.E = z11;
        boolean z12 = fsjVar.H;
        if (!mnzVar22.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar23 = createBuilder.b;
        fos fosVar28 = (fos) mnzVar23;
        fosVar28.b |= 134217728;
        fosVar28.F = z12;
        boolean z13 = fsjVar.I;
        if (!mnzVar23.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar24 = createBuilder.b;
        fos fosVar29 = (fos) mnzVar24;
        fosVar29.b |= 268435456;
        fosVar29.G = z13;
        if (fsjVar.J && (str5 = fsjVar.K) != null) {
            if (!mnzVar24.isMutable()) {
                createBuilder.o();
            }
            fos fosVar30 = (fos) createBuilder.b;
            fosVar30.b |= 536870912;
            fosVar30.H = str5;
        }
        int i13 = fsjVar.L;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar25 = createBuilder.b;
        fos fosVar31 = (fos) mnzVar25;
        fosVar31.b |= 1073741824;
        fosVar31.I = i13;
        int i14 = fsjVar.M;
        if (!mnzVar25.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar26 = createBuilder.b;
        fos fosVar32 = (fos) mnzVar26;
        fosVar32.b |= Integer.MIN_VALUE;
        fosVar32.J = i14;
        int i15 = fsjVar.N;
        if (!mnzVar26.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar27 = createBuilder.b;
        fos fosVar33 = (fos) mnzVar27;
        fosVar33.c |= 1;
        fosVar33.K = i15;
        int i16 = fsjVar.O;
        if (!mnzVar27.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar28 = createBuilder.b;
        fos fosVar34 = (fos) mnzVar28;
        fosVar34.c |= 2;
        fosVar34.L = i16;
        float f = fsjVar.P;
        if (!mnzVar28.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar29 = createBuilder.b;
        fos fosVar35 = (fos) mnzVar29;
        fosVar35.c |= 4;
        fosVar35.M = f;
        int i17 = fsjVar.Q;
        if (!mnzVar29.isMutable()) {
            createBuilder.o();
        }
        fos fosVar36 = (fos) createBuilder.b;
        fosVar36.c |= 8;
        fosVar36.N = i17;
        if (fsjVar.R && (list4 = fsjVar.S) != null) {
            createBuilder.C(list4);
        }
        if (fsjVar.T && (list3 = fsjVar.U) != null) {
            createBuilder.B(list3);
        }
        int i18 = fsjVar.V;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar30 = createBuilder.b;
        fos fosVar37 = (fos) mnzVar30;
        fosVar37.c |= 16;
        fosVar37.Q = i18;
        int i19 = fsjVar.W;
        if (!mnzVar30.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar31 = createBuilder.b;
        fos fosVar38 = (fos) mnzVar31;
        fosVar38.c |= 32;
        fosVar38.R = i19;
        int i20 = fsjVar.X;
        if (!mnzVar31.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar32 = createBuilder.b;
        fos fosVar39 = (fos) mnzVar32;
        fosVar39.c |= 64;
        fosVar39.S = i20;
        int i21 = fsjVar.Y;
        if (!mnzVar32.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar33 = createBuilder.b;
        fos fosVar40 = (fos) mnzVar33;
        fosVar40.c |= 128;
        fosVar40.T = i21;
        if (fsjVar.Z && (str4 = fsjVar.aa) != null) {
            if (!mnzVar33.isMutable()) {
                createBuilder.o();
            }
            fos fosVar41 = (fos) createBuilder.b;
            fosVar41.c |= 256;
            fosVar41.U = str4;
        }
        int i22 = fsjVar.ab;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fos fosVar42 = (fos) createBuilder.b;
        fosVar42.c |= 512;
        fosVar42.V = i22;
        if (fsjVar.ac && (list2 = fsjVar.ad) != null) {
            createBuilder.z(list2);
        }
        if (fsjVar.ae && (str3 = fsjVar.af) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar43 = (fos) createBuilder.b;
            fosVar43.c |= 1024;
            fosVar43.X = str3;
        }
        if (fsjVar.ag && (list = fsjVar.ah) != null) {
            createBuilder.A(list);
        }
        if (fsjVar.ai && (str2 = fsjVar.aj) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar44 = (fos) createBuilder.b;
            fosVar44.c |= 2048;
            fosVar44.Z = str2;
        }
        if (fsjVar.ak && (str = fsjVar.al) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fos fosVar45 = (fos) createBuilder.b;
            fosVar45.c |= 4096;
            fosVar45.aa = str;
        }
        return (fos) createBuilder.m();
    }

    public static fou am(fsl fslVar) {
        String str;
        fst fstVar;
        fst fstVar2;
        String str2;
        String str3;
        String str4;
        String str5;
        mns createBuilder = fou.a.createBuilder();
        if (fslVar.a && (str5 = fslVar.b) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fou fouVar = (fou) createBuilder.b;
            fouVar.b |= 1;
            fouVar.c = str5;
        }
        if (fslVar.c && (str4 = fslVar.d) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fou fouVar2 = (fou) createBuilder.b;
            fouVar2.b |= 2;
            fouVar2.d = str4;
        }
        if (fslVar.e && (str3 = fslVar.f) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fou fouVar3 = (fou) createBuilder.b;
            fouVar3.b |= 4;
            fouVar3.e = str3;
        }
        if (fslVar.g && (str2 = fslVar.h) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fou fouVar4 = (fou) createBuilder.b;
            fouVar4.b |= 8;
            fouVar4.f = str2;
        }
        if (fslVar.i && (fstVar2 = fslVar.j) != null) {
            fpe aq = aq(fstVar2);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fou fouVar5 = (fou) createBuilder.b;
            aq.getClass();
            fouVar5.g = aq;
            fouVar5.b |= 16;
        }
        if (fslVar.k && (fstVar = fslVar.l) != null) {
            fpe aq2 = aq(fstVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fou fouVar6 = (fou) createBuilder.b;
            aq2.getClass();
            fouVar6.h = aq2;
            fouVar6.b |= 32;
        }
        if (fslVar.m && (str = fslVar.n) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fou fouVar7 = (fou) createBuilder.b;
            fouVar7.b |= 64;
            fouVar7.i = str;
        }
        return (fou) createBuilder.m();
    }

    public static fov an(fsm fsmVar) {
        String str;
        List<fsl> list;
        fsl fslVar;
        String str2;
        String str3;
        mns createBuilder = fov.a.createBuilder();
        if (fsmVar.a && (str3 = fsmVar.b) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fov fovVar = (fov) createBuilder.b;
            fovVar.b |= 1;
            fovVar.c = str3;
        }
        if (fsmVar.c && (str2 = fsmVar.d) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fov fovVar2 = (fov) createBuilder.b;
            fovVar2.b |= 2;
            fovVar2.d = str2;
        }
        if (fsmVar.e && (fslVar = fsmVar.f) != null) {
            fou am = am(fslVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fov fovVar3 = (fov) createBuilder.b;
            am.getClass();
            fovVar3.e = am;
            fovVar3.b |= 4;
        }
        if (fsmVar.g && (list = fsmVar.h) != null) {
            for (fsl fslVar2 : list) {
                if (fslVar2 != null) {
                    fou am2 = am(fslVar2);
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fov fovVar4 = (fov) createBuilder.b;
                    am2.getClass();
                    moo mooVar = fovVar4.f;
                    if (!mooVar.c()) {
                        fovVar4.f = mnz.mutableCopy(mooVar);
                    }
                    fovVar4.f.add(am2);
                }
            }
        }
        boolean z = fsmVar.i;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fov fovVar5 = (fov) mnzVar;
        fovVar5.b |= 8;
        fovVar5.g = z;
        if (fsmVar.j && (str = fsmVar.k) != null) {
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            fov fovVar6 = (fov) createBuilder.b;
            fovVar6.b |= 16;
            fovVar6.h = str;
        }
        return (fov) createBuilder.m();
    }

    public static fow ao(fsn fsnVar) {
        String str;
        int i;
        String str2;
        fsv fsvVar;
        mns createBuilder = fow.a.createBuilder();
        if (fsnVar.a && (fsvVar = fsnVar.b) != null) {
            fpg ar = ar(fsvVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fow fowVar = (fow) createBuilder.b;
            ar.getClass();
            fowVar.c = ar;
            fowVar.b |= 1;
        }
        if (fsnVar.c && (str2 = fsnVar.d) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fow fowVar2 = (fow) createBuilder.b;
            fowVar2.b |= 2;
            fowVar2.d = str2;
        }
        if (fsnVar.e && (i = fsnVar.l) != 0) {
            int i2 = i - 1;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            int B = dor.B(i2);
            fow fowVar3 = (fow) createBuilder.b;
            int i3 = B - 1;
            if (B != 0) {
                fowVar3.e = i3;
                fowVar3.b |= 4;
            } else {
                throw null;
            }
        }
        int i4 = fsnVar.f;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fow fowVar4 = (fow) mnzVar;
        fowVar4.b |= 8;
        fowVar4.f = i4;
        if (fsnVar.g && (str = fsnVar.h) != null) {
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            fow fowVar5 = (fow) createBuilder.b;
            fowVar5.b |= 16;
            fowVar5.g = str;
        }
        int i5 = fsnVar.i;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        fow fowVar6 = (fow) mnzVar2;
        fowVar6.b |= 32;
        fowVar6.h = i5;
        int i6 = fsnVar.j;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        fow fowVar7 = (fow) mnzVar3;
        fowVar7.b |= 64;
        fowVar7.i = i6;
        int i7 = fsnVar.k;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        fow fowVar8 = (fow) createBuilder.b;
        fowVar8.b |= 128;
        fowVar8.j = i7;
        return (fow) createBuilder.m();
    }

    public static foz ap(fsp fspVar) {
        List list;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        List<fsq> list2;
        List list3;
        String str6;
        List<fsn> list4;
        List<fsm> list5;
        String str7;
        mns createBuilder = foz.a.createBuilder();
        if (fspVar.a && (str7 = fspVar.b) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            foz fozVar = (foz) createBuilder.b;
            fozVar.b |= 1;
            fozVar.c = str7;
        }
        if (fspVar.c && (list5 = fspVar.d) != null) {
            for (fsm fsmVar : list5) {
                if (fsmVar != null) {
                    createBuilder.F(an(fsmVar));
                }
            }
        }
        if (fspVar.e && (list2 = fspVar.f) != null) {
            for (fsq fsqVar : list2) {
                if (fsqVar != null) {
                    mns createBuilder2 = fpa.a.createBuilder();
                    if (fsqVar.a && (list4 = fsqVar.b) != null) {
                        for (fsn fsnVar : list4) {
                            if (fsnVar != null) {
                                createBuilder2.I(ao(fsnVar));
                            }
                        }
                    }
                    if (fsqVar.c && (str6 = fsqVar.d) != null) {
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fpa fpaVar = (fpa) createBuilder2.b;
                        fpaVar.b |= 1;
                        fpaVar.d = str6;
                    }
                    if (fsqVar.e && (list3 = fsqVar.f) != null) {
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fpa fpaVar2 = (fpa) createBuilder2.b;
                        fpaVar2.a();
                        mmh.addAll(list3, fpaVar2.e);
                    }
                    createBuilder.G((fpa) createBuilder2.m());
                }
            }
        }
        if (fspVar.g && (str5 = fspVar.h) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            foz fozVar2 = (foz) createBuilder.b;
            fozVar2.b |= 2;
            fozVar2.f = str5;
        }
        if (fspVar.i && (str4 = fspVar.j) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            foz fozVar3 = (foz) createBuilder.b;
            fozVar3.b |= 4;
            fozVar3.g = str4;
        }
        if (fspVar.k && (str3 = fspVar.l) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            foz fozVar4 = (foz) createBuilder.b;
            fozVar4.b |= 8;
            fozVar4.h = str3;
        }
        if (fspVar.m && (str2 = fspVar.n) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            foz fozVar5 = (foz) createBuilder.b;
            fozVar5.b |= 16;
            fozVar5.i = str2;
        }
        float f = fspVar.o;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        foz fozVar6 = (foz) mnzVar;
        fozVar6.b |= 32;
        fozVar6.j = f;
        int i2 = fspVar.p;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        foz fozVar7 = (foz) mnzVar2;
        fozVar7.b |= 64;
        fozVar7.k = i2;
        int i3 = fspVar.q;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        foz fozVar8 = (foz) mnzVar3;
        fozVar8.b |= 128;
        fozVar8.l = i3;
        boolean z = fspVar.r;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        foz fozVar9 = (foz) mnzVar4;
        fozVar9.b |= 256;
        fozVar9.m = z;
        int i4 = fspVar.s;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar5 = createBuilder.b;
        foz fozVar10 = (foz) mnzVar5;
        fozVar10.b |= 512;
        fozVar10.n = i4;
        int i5 = fspVar.t;
        if (!mnzVar5.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar6 = createBuilder.b;
        foz fozVar11 = (foz) mnzVar6;
        fozVar11.b |= 1024;
        fozVar11.o = i5;
        int i6 = fspVar.u;
        if (!mnzVar6.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar7 = createBuilder.b;
        foz fozVar12 = (foz) mnzVar7;
        fozVar12.b |= 2048;
        fozVar12.p = i6;
        int i7 = fspVar.v;
        if (!mnzVar7.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar8 = createBuilder.b;
        foz fozVar13 = (foz) mnzVar8;
        fozVar13.b |= 4096;
        fozVar13.q = i7;
        if (fspVar.w && (str = fspVar.x) != null) {
            if (!mnzVar8.isMutable()) {
                createBuilder.o();
            }
            foz fozVar14 = (foz) createBuilder.b;
            fozVar14.b |= 8192;
            fozVar14.r = str;
        }
        if (fspVar.y && (i = fspVar.C) != 0) {
            int i8 = i - 1;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            int ac = dor.ac(i8);
            foz fozVar15 = (foz) createBuilder.b;
            int i9 = ac - 1;
            if (ac != 0) {
                fozVar15.s = i9;
                fozVar15.b |= 16384;
            } else {
                throw null;
            }
        }
        boolean z2 = fspVar.z;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar9 = createBuilder.b;
        foz fozVar16 = (foz) mnzVar9;
        fozVar16.b |= 32768;
        fozVar16.t = z2;
        if (fspVar.A && (list = fspVar.B) != null) {
            if (!mnzVar9.isMutable()) {
                createBuilder.o();
            }
            foz fozVar17 = (foz) createBuilder.b;
            moo mooVar = fozVar17.u;
            if (!mooVar.c()) {
                fozVar17.u = mnz.mutableCopy(mooVar);
            }
            mmh.addAll(list, fozVar17.u);
        }
        return (foz) createBuilder.m();
    }

    public static fpe aq(fst fstVar) {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        List<fsu> list;
        String str6;
        fst fstVar2;
        String str7;
        int i2;
        String str8;
        mns createBuilder = fpe.a.createBuilder();
        if (fstVar.a && (list = fstVar.b) != null) {
            for (fsu fsuVar : list) {
                if (fsuVar != null) {
                    mns createBuilder2 = fpf.a.createBuilder();
                    if (fsuVar.a && (str8 = fsuVar.b) != null) {
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fpf fpfVar = (fpf) createBuilder2.b;
                        fpfVar.b |= 1;
                        fpfVar.c = str8;
                    }
                    if (fsuVar.c && (i2 = fsuVar.n) != 0) {
                        int i3 = i2 - 1;
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        int D = dor.D(i3);
                        fpf fpfVar2 = (fpf) createBuilder2.b;
                        int i4 = D - 1;
                        if (D != 0) {
                            fpfVar2.d = i4;
                            fpfVar2.b |= 2;
                        } else {
                            throw null;
                        }
                    }
                    if (fsuVar.d && (str7 = fsuVar.e) != null) {
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fpf fpfVar3 = (fpf) createBuilder2.b;
                        fpfVar3.b |= 4;
                        fpfVar3.e = str7;
                    }
                    int i5 = fsuVar.f;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar = createBuilder2.b;
                    fpf fpfVar4 = (fpf) mnzVar;
                    fpfVar4.b |= 8;
                    fpfVar4.f = i5;
                    float f = fsuVar.g;
                    if (!mnzVar.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar2 = createBuilder2.b;
                    fpf fpfVar5 = (fpf) mnzVar2;
                    fpfVar5.b |= 16;
                    fpfVar5.g = f;
                    long j = fsuVar.h;
                    if (!mnzVar2.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar3 = createBuilder2.b;
                    fpf fpfVar6 = (fpf) mnzVar3;
                    fpfVar6.b |= 32;
                    fpfVar6.h = j;
                    boolean z = fsuVar.i;
                    if (!mnzVar3.isMutable()) {
                        createBuilder2.o();
                    }
                    fpf fpfVar7 = (fpf) createBuilder2.b;
                    fpfVar7.b |= 64;
                    fpfVar7.i = z;
                    if (fsuVar.j && (fstVar2 = fsuVar.k) != null) {
                        fpe aq = aq(fstVar2);
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fpf fpfVar8 = (fpf) createBuilder2.b;
                        aq.getClass();
                        fpfVar8.j = aq;
                        fpfVar8.b |= 128;
                    }
                    if (fsuVar.l && (str6 = fsuVar.m) != null) {
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fpf fpfVar9 = (fpf) createBuilder2.b;
                        fpfVar9.b |= 256;
                        fpfVar9.k = str6;
                    }
                    fpf fpfVar10 = (fpf) createBuilder2.m();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fpe fpeVar = (fpe) createBuilder.b;
                    fpfVar10.getClass();
                    fpeVar.a();
                    fpeVar.c.add(fpfVar10);
                }
            }
        }
        if (fstVar.c && (str5 = fstVar.d) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fpe fpeVar2 = (fpe) createBuilder.b;
            fpeVar2.b |= 1;
            fpeVar2.d = str5;
        }
        if (fstVar.e && (str4 = fstVar.f) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fpe fpeVar3 = (fpe) createBuilder.b;
            fpeVar3.b |= 2;
            fpeVar3.e = str4;
        }
        if (fstVar.g && (str3 = fstVar.h) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fpe fpeVar4 = (fpe) createBuilder.b;
            fpeVar4.b |= 4;
            fpeVar4.f = str3;
        }
        if (fstVar.i && (str2 = fstVar.j) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fpe fpeVar5 = (fpe) createBuilder.b;
            fpeVar5.b |= 8;
            fpeVar5.g = str2;
        }
        if (fstVar.k && (str = fstVar.l) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fpe fpeVar6 = (fpe) createBuilder.b;
            fpeVar6.b |= 16;
            fpeVar6.h = str;
        }
        int i6 = fstVar.m;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        fpe fpeVar7 = (fpe) mnzVar4;
        fpeVar7.b |= 32;
        fpeVar7.i = i6;
        if (fstVar.n && (i = fstVar.o) != 0) {
            int i7 = i - 1;
            if (!mnzVar4.isMutable()) {
                createBuilder.o();
            }
            int G = dor.G(i7);
            fpe fpeVar8 = (fpe) createBuilder.b;
            int i8 = G - 1;
            if (G != 0) {
                fpeVar8.j = i8;
                fpeVar8.b |= 64;
            } else {
                throw null;
            }
        }
        return (fpe) createBuilder.m();
    }

    public static fpg ar(fsv fsvVar) {
        mns createBuilder = fpg.a.createBuilder();
        float f = fsvVar.a;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fpg fpgVar = (fpg) mnzVar;
        fpgVar.b |= 1;
        fpgVar.c = f;
        float f2 = fsvVar.b;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        fpg fpgVar2 = (fpg) mnzVar2;
        fpgVar2.b |= 2;
        fpgVar2.d = f2;
        float f3 = fsvVar.c;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        fpg fpgVar3 = (fpg) mnzVar3;
        fpgVar3.b |= 4;
        fpgVar3.e = f3;
        float f4 = fsvVar.d;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        fpg fpgVar4 = (fpg) createBuilder.b;
        fpgVar4.b |= 8;
        fpgVar4.f = f4;
        return (fpg) createBuilder.m();
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List, java.lang.Object] */
    public static fph as(fsw fswVar) {
        ?? r6;
        String str;
        String str2;
        Object obj;
        int i;
        mns createBuilder = fph.a.createBuilder();
        if (fswVar.a && (i = fswVar.d) != 0) {
            int i2 = i - 1;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            int E = a.E(i2);
            fph fphVar = (fph) createBuilder.b;
            int i3 = E - 1;
            if (E != 0) {
                fphVar.c = i3;
                fphVar.b |= 1;
            } else {
                throw null;
            }
        }
        if (fswVar.b && (obj = fswVar.e) != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fph fphVar2 = (fph) createBuilder.b;
            fphVar2.b |= 2;
            fphVar2.d = (String) obj;
        }
        if (fswVar.c && (r6 = fswVar.f) != 0) {
            for (fss fssVar : r6) {
                if (fssVar != null) {
                    mns createBuilder2 = fpd.a.createBuilder();
                    if (fssVar.a && (str2 = fssVar.b) != null) {
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fpd fpdVar = (fpd) createBuilder2.b;
                        fpdVar.b |= 1;
                        fpdVar.c = str2;
                    }
                    if (fssVar.c && (str = fssVar.d) != null) {
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fpd fpdVar2 = (fpd) createBuilder2.b;
                        fpdVar2.b |= 2;
                        fpdVar2.d = str;
                    }
                    fpd fpdVar3 = (fpd) createBuilder2.m();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fph fphVar3 = (fph) createBuilder.b;
                    fpdVar3.getClass();
                    fphVar3.a();
                    fphVar3.e.add(fpdVar3);
                }
            }
        }
        return (fph) createBuilder.m();
    }

    public static fpi at(fsx fsxVar) {
        mns createBuilder = fpi.a.createBuilder();
        long j = fsxVar.a;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fpi fpiVar = (fpi) mnzVar;
        fpiVar.b |= 1;
        fpiVar.c = j;
        long j2 = fsxVar.b;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        fpi fpiVar2 = (fpi) mnzVar2;
        fpiVar2.b |= 2;
        fpiVar2.d = j2;
        long j3 = fsxVar.c;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        fpi fpiVar3 = (fpi) mnzVar3;
        fpiVar3.b |= 4;
        fpiVar3.e = j3;
        long j4 = fsxVar.d;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        fpi fpiVar4 = (fpi) mnzVar4;
        fpiVar4.b |= 8;
        fpiVar4.f = j4;
        long j5 = fsxVar.e;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        fpi fpiVar5 = (fpi) createBuilder.b;
        fpiVar5.b |= 16;
        fpiVar5.g = j5;
        return (fpi) createBuilder.m();
    }

    public static fox au() {
        return (fox) fox.a.createBuilder().m();
    }

    public static SuggestParcelables$Action av(fou fouVar) {
        SuggestParcelables$Action create = SuggestParcelables$Action.create();
        create.id = fouVar.c;
        create.displayName = fouVar.d;
        create.dEPRECATEDIconBitmapId = fouVar.e;
        create.fullDisplayName = fouVar.f;
        fpe fpeVar = fouVar.g;
        if (fpeVar == null) {
            fpeVar = fpe.a;
        }
        create.dEPRECATEDIntentInfo = ax(fpeVar);
        fpe fpeVar2 = fouVar.h;
        if (fpeVar2 == null) {
            fpeVar2 = fpe.a;
        }
        create.proxiedIntentInfo = ax(fpeVar2);
        create.opaquePayload = fouVar.i;
        return create;
    }

    public static SuggestParcelables$ContentRect aw(fow fowVar) {
        SuggestParcelables$ContentRect create = SuggestParcelables$ContentRect.create();
        fpg fpgVar = fowVar.c;
        if (fpgVar == null) {
            fpgVar = fpg.a;
        }
        SuggestParcelables$OnScreenRect create2 = SuggestParcelables$OnScreenRect.create();
        create2.left = fpgVar.c;
        create2.top = fpgVar.d;
        create2.width = fpgVar.e;
        create2.height = fpgVar.f;
        create.rect = create2;
        create.text = fowVar.d;
        int B = dor.B(fowVar.e);
        if (B == 0) {
            B = 1;
        }
        create.contentType = SuggestParcelables$ContentType.create(B - 1);
        create.lineId = fowVar.f;
        create.contentUri = fowVar.g;
        create.contentGroupIndex = fowVar.h;
        return create;
    }

    public static SuggestParcelables$IntentInfo ax(fpe fpeVar) {
        SuggestParcelables$IntentInfo create = SuggestParcelables$IntentInfo.create();
        create.intentParams = hie.S(fpeVar.c, new fsy(4));
        create.packageName = fpeVar.d;
        create.className = fpeVar.e;
        create.action = fpeVar.f;
        create.uri = fpeVar.g;
        create.mimeType = fpeVar.h;
        create.flags = fpeVar.i;
        int G = dor.G(fpeVar.j);
        if (G == 0) {
            G = 1;
        }
        create.intentType = SuggestParcelables$IntentType.create(G - 1);
        return create;
    }

    public static SuggestParcelables$Stats ay(fpi fpiVar) {
        SuggestParcelables$Stats create = SuggestParcelables$Stats.create();
        create.startTimestampMs = fpiVar.c;
        create.endTimestampMs = fpiVar.d;
        create.ocrMs = fpiVar.e;
        create.ocrDetectionMs = fpiVar.f;
        create.entityExtractionMs = fpiVar.g;
        return create;
    }

    public static Bundle az(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("value", i - 1);
        return bundle;
    }

    public static boolean b(Context context, String str) {
        if (tx.b(context, str) == 0) {
            return true;
        }
        return false;
    }

    public static int c(String str, Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = str.length();
            if (i < length) {
                if (str.charAt(i) != '%') {
                    sb.append(str.charAt(i));
                } else if (i != length - 1) {
                    int i3 = i + 1;
                    if (str.charAt(i3) == '%') {
                        sb.append('%');
                    } else if (str.charAt(i3) != '{') {
                        sb.append('%');
                        sb.append(str.charAt(i3));
                    } else {
                        if (sb.length() > 0) {
                            int i4 = i2 + 1;
                            if (objArr.length > 0) {
                                objArr[i2] = sb.toString().intern();
                            }
                            sb.setLength(0);
                            i2 = i4;
                        }
                        int i5 = i + 2;
                        if (i5 != length) {
                            if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789_".indexOf(str.charAt(i5)) >= 0) {
                                i += 3;
                                while (i < length && str.charAt(i) != '}') {
                                    if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789_".indexOf(str.charAt(i)) >= 0) {
                                        i++;
                                    } else {
                                        throw new IllegalArgumentException("Character `" + str.charAt(i) + "' is not allowed in keys");
                                    }
                                }
                                if (i != length) {
                                    if (objArr.length > 0) {
                                        objArr[i2] = new dyp(str.substring(i5, i));
                                    }
                                    i2++;
                                } else {
                                    throw new IllegalArgumentException("MapSubstitution template is missing '}' for key `" + str.substring(i5) + "' starting at index = " + i5);
                                }
                            } else {
                                throw new IllegalArgumentException("Character `" + str.charAt(i5) + "' is not allowed as first character of key");
                            }
                        } else {
                            throw new IllegalArgumentException("MapSubstitution template may not end in `%{'");
                        }
                    }
                    i = i3;
                } else {
                    throw new IllegalArgumentException("MapSubstitution template may not end in `%'");
                }
                i++;
            } else if (sb.length() > 0) {
                int i6 = i2 + 1;
                if (objArr.length <= 0) {
                    return i6;
                }
                objArr[i2] = sb.toString().intern();
                return i6;
            } else {
                return i2;
            }
        }
    }

    public static edn d(edh edhVar, final jio jioVar) {
        ogo.e(edhVar, "configFlagReader");
        ogo.e(jioVar, "deviceConfigFlags");
        final edn ednVar = new edn(jioVar);
        if (edn.a.l().S()) {
            Iterator g = ogl.g(jioVar.c());
            while (g.hasNext()) {
                edn.a.l().v(" - Flag declared: %s", (String) g.next());
            }
        }
        ((hen) edhVar.a()).d.x(new hea() { // from class: edm
            @Override // defpackage.hea
            public final void a(List list) {
                jio jioVar2 = jio.this;
                if (hfc.h(list, jioVar2.b())) {
                    edn ednVar2 = ednVar;
                    edn.a.l().v(" - Refreshing flag: %s", jioVar2.b());
                    ednVar2.d();
                }
            }
        });
        return ednVar;
    }

    public static edj e(edn ednVar, edl edlVar) {
        final edj edjVar = new edj(ednVar, edlVar);
        edjVar.f();
        edjVar.a.g(new hel() { // from class: edi
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                edj.this.d();
            }
        });
        return edjVar;
    }

    public static ecm f(List list, List list2) {
        if (list.isEmpty()) {
            return ecm.a;
        }
        final lhz d = hie.s((Set) Collection.EL.stream(list).flatMap(new Function() { // from class: eck
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Collection.EL.stream(((ecm) obj).c);
                        }
                        return Collection.EL.stream(((ecm) obj).c);
                    }
                    return Collection.EL.stream(((ecm) obj).b);
                }
                return Collection.EL.stream(((ecm) obj).b);
            }

            public final /* synthetic */ Function compose(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).collect(led.b), (Set) Collection.EL.stream(list2).flatMap(new Function() { // from class: eck
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Collection.EL.stream(((ecm) obj).c);
                        }
                        return Collection.EL.stream(((ecm) obj).c);
                    }
                    return Collection.EL.stream(((ecm) obj).b);
                }
                return Collection.EL.stream(((ecm) obj).b);
            }

            public final /* synthetic */ Function compose(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).collect(led.b)).d();
        return ecm.b(d, hie.s((Set) Collection.EL.stream(list).flatMap(new Function() { // from class: eck
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Collection.EL.stream(((ecm) obj).c);
                        }
                        return Collection.EL.stream(((ecm) obj).c);
                    }
                    return Collection.EL.stream(((ecm) obj).b);
                }
                return Collection.EL.stream(((ecm) obj).b);
            }

            public final /* synthetic */ Function compose(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: ecl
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
                if (!lhz.this.contains(((ComponentName) obj).getPackageName())) {
                    return true;
                }
                return false;
            }
        }).collect(led.b), (Set) Collection.EL.stream(list2).flatMap(new Function() { // from class: eck
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Collection.EL.stream(((ecm) obj).c);
                        }
                        return Collection.EL.stream(((ecm) obj).c);
                    }
                    return Collection.EL.stream(((ecm) obj).b);
                }
                return Collection.EL.stream(((ecm) obj).b);
            }

            public final /* synthetic */ Function compose(Function function) {
                int i = r1;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).collect(led.b)).d());
    }

    public static void g(ecm ecmVar, List list) {
        list.add(ecmVar);
    }

    public static void h(java.util.Collection collection, List list) {
        list.addAll(collection);
    }

    public static oft i(lph lphVar, String str) {
        ogo.e(lphVar, "<this>");
        return new ebx(lphVar, str);
    }

    public static void j(lph lphVar, man manVar, String str, maq maqVar) {
        ogo.e(lphVar, "<this>");
        mgb.Q(manVar, new eby(lphVar, str), maqVar);
    }

    public static SettingsFragment k(int i, int i2, oft oftVar, oft oftVar2) {
        enc encVar = new enc(i2, 1);
        SettingsFragment settingsFragment = new SettingsFragment();
        settingsFragment.ae = encVar;
        settingsFragment.d = i;
        settingsFragment.af = oftVar;
        settingsFragment.ag = oftVar2;
        return settingsFragment;
    }

    public static void m(List list, List list2) {
        list2.clear();
        list2.addAll(list);
    }

    public static boolean n(SharedPreferences sharedPreferences, Resources resources, int i, int i2, boolean z) {
        ogo.e(sharedPreferences, "prefs");
        ogo.e(resources, "res");
        try {
            return sharedPreferences.getBoolean(resources.getString(i), resources.getBoolean(i2));
        } catch (Exception unused) {
            return z;
        }
    }

    public static int o(SharedPreferences sharedPreferences, Resources resources, int i, int i2, int i3) {
        ogo.e(sharedPreferences, "prefs");
        ogo.e(resources, "res");
        try {
            String string = sharedPreferences.getString(resources.getString(i), resources.getString(i2));
            ogo.b(string);
            return Integer.parseInt(string);
        } catch (Exception unused) {
            return i3;
        }
    }

    public static int p(SharedPreferences sharedPreferences, Resources resources, int i, int i2, int i3) {
        ogo.e(sharedPreferences, "prefs");
        ogo.e(resources, "res");
        try {
            String string = sharedPreferences.getString(resources.getString(i), resources.getString(i2));
            ogo.b(string);
            return Integer.parseInt(string);
        } catch (NumberFormatException e) {
            ((lpe) ((lpe) ekv.b.g()).i(e)).v("Error parsing preference %s", resources.getString(i));
            return i3;
        } catch (Exception unused) {
            return i3;
        }
    }

    public static void r(int i, int i2) {
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(i);
        newBuilder.writeInt(i2);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    public static void s(int i, int i2, int i3) {
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(i);
        newBuilder.writeInt(i2);
        newBuilder.writeInt(i3);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    public static void t(int i, int i2, int i3, long j) {
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(i);
        newBuilder.writeInt(i2);
        newBuilder.writeInt(i3);
        newBuilder.writeLong(j);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    public static void u(int i, String str, String str2, long j, long j2, long j3, int i2) {
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(i);
        newBuilder.writeString(str);
        newBuilder.writeString(str2);
        newBuilder.writeLong(j);
        newBuilder.writeLong(j2);
        newBuilder.writeLong(j3);
        newBuilder.writeInt(i2);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    public static void v(int i, String str, String str2, long j, long j2, long j3, long j4) {
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(i);
        newBuilder.writeString(str);
        newBuilder.writeString(str2);
        newBuilder.writeLong(j);
        newBuilder.writeLong(j2);
        newBuilder.writeLong(j3);
        newBuilder.writeLong(j4);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    public static emp w(Context context, aaz aazVar, Runnable runnable, CharSequence charSequence, CharSequence charSequence2, List list, hnd hndVar) {
        return new emp(aazVar, charSequence2, charSequence, new emj(context, hndVar, list, runnable));
    }

    public static void x(fwi fwiVar) {
        ogo.e(fwiVar, "connector");
    }

    public static mfa y(bpg bpgVar) {
        mfa z = z(bpgVar.a);
        if (!z.equals(mfa.UNKNOWN_VERTICAL_TYPE)) {
            return z;
        }
        return (mfa) Collection.EL.stream(bpgVar.d).map(new Function() { // from class: fut
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return doz.z((String) obj);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: fuu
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
                if (!((mfa) obj).equals(mfa.UNKNOWN_VERTICAL_TYPE)) {
                    return true;
                }
                return false;
            }
        }).findFirst().orElse(mfa.UNKNOWN_VERTICAL_TYPE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static mfa z(String str) {
        char c;
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        switch (lowerCase.hashCode()) {
            case -1271823248:
                if (lowerCase.equals("flight")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 0:
                if (lowerCase.equals("")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 116079:
                if (lowerCase.equals("url")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 3076014:
                if (lowerCase.equals("date")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 104079552:
                if (lowerCase.equals("money")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 106642798:
                if (lowerCase.equals("phone")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 447049878:
                if (lowerCase.equals("dictionary")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 1793702779:
                if (lowerCase.equals("datetime")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                break;
            case 1:
                return mfa.PHONE_NUMBER;
            case 2:
            case 4:
                return mfa.DATE_TIME;
            case 3:
                return mfa.FLIGHT_NUMBER;
            case Barcode.PRODUCT /* 5 */:
                return mfa.WEB_URL;
            case Barcode.SMS /* 6 */:
                return mfa.DICTIONARY;
            case Barcode.TEXT /* 7 */:
                return mfa.MONEY;
            default:
                try {
                    return mfa.c(str.toUpperCase(Locale.ENGLISH));
                } catch (IllegalArgumentException unused) {
                    break;
                }
        }
        return mfa.UNKNOWN_VERTICAL_TYPE;
    }

    public final synchronized void q() {
    }

    public doz(String str, String str2, String str3, String str4, Instant instant) {
        ogo.e(str, "eventId");
        ogo.e(str2, "packageName");
        ogo.e(str3, "dataSource");
        ogo.e(str4, "userActivity");
        ogo.e(instant, "timestamp");
    }

    public doz(short[] sArr) {
    }
}
