package defpackage;

import android.app.assist.AssistStructure;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ContentParcelables$Contents;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ActionFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ActionGroupFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ActionMenuItem;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$Feedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$FeedbackBatch;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$OverviewFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ScreenshotActionFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ScreenshotFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ScreenshotOp;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ScreenshotOpFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ScreenshotOpStatus;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$SelectionDetail;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$SelectionFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$SuggestionAction;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$TaskSnapshotFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.InteractionContextParcelables$InteractionContext;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ParserParcelables$ParsedViewHierarchy;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ParserParcelables$ViewNode;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ParserParcelables$WindowNode;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$Action;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$ActionGroup;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$Entity;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$InteractionType;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generatedv2.EntitiesData;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* compiled from: PG */
/* renamed from: gcp  reason: default package */
/* loaded from: classes.dex */
public final class gcp implements gby {
    public static final lph a = fls.a;
    public final fqr b;
    public final egv c;
    public final egz d;
    public final fuk e;
    public final hdy f;
    public final nco g;
    public final gcr h;
    public gcq i;
    public gcg j = new gcg(-1, null, new Bundle());
    private final fus k;
    private final ftn l;
    private long m;
    private String n;
    private final ScheduledExecutorService o;
    private final hnd p;

    public gcp(fqr fqrVar, fus fusVar, egv egvVar, hnd hndVar, egz egzVar, fuk fukVar, ftn ftnVar, ScheduledExecutorService scheduledExecutorService, hdy hdyVar, nco ncoVar, gcr gcrVar) {
        this.b = fqrVar;
        this.k = fusVar;
        this.c = egvVar;
        this.p = hndVar;
        this.d = egzVar;
        this.e = fukVar;
        this.l = ftnVar;
        this.o = scheduledExecutorService;
        this.f = hdyVar;
        this.g = ncoVar;
        this.h = gcrVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04a6  */
    @Override // defpackage.gby
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final String str, Bundle bundle) {
        final ftc ftcVar;
        ftc ftcVar2;
        Iterator it;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        frw frwVar;
        boolean z14 = true;
        if (!((fte) this.f.f()).a) {
            ((lpe) ((lpe) a.l().g(1, TimeUnit.SECONDS)).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onNotifyInteraction", 297, "ContentSuggestionsConnectorImpl.java")).s("Overview is disabled in config.");
        } else if (bundle == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onNotifyInteraction", 301, "ContentSuggestionsConnectorImpl.java")).s("NotifyInteraction interaction is null");
        } else {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onNotifyInteraction", 305, "ContentSuggestionsConnectorImpl.java")).v("notifyInteraction: sessionId=%s", str);
            try {
                bundle.setClassLoader(ftc.class.getClassLoader());
            } catch (Throwable th) {
                Log.e("ExtractionUtils", "Could not unparcel FeedbackBundle", th);
            }
            if (doz.I(bundle.getInt("Version"))) {
                if (bundle.getBundle("FeedbackBatch") == null) {
                    frwVar = null;
                } else {
                    frwVar = new frw(bundle.getBundle("FeedbackBatch"));
                }
                ftcVar2 = new ftc(frwVar);
            } else {
                if (!doz.J(bundle, ftc.class.getClassLoader(), 6)) {
                    Log.e("ExtractionUtils", "Incorrect Version in FeedbackBundle.createWithVersionCheck");
                } else {
                    FeedbackParcelables$FeedbackBatch feedbackParcelables$FeedbackBatch = (FeedbackParcelables$FeedbackBatch) doz.H(bundle, "FeedbackBatch", FeedbackParcelables$FeedbackBatch.class);
                    if (feedbackParcelables$FeedbackBatch != null) {
                        frw frwVar2 = new frw();
                        if (feedbackParcelables$FeedbackBatch.feedback != null) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it2 = feedbackParcelables$FeedbackBatch.feedback.iterator();
                            while (it2.hasNext()) {
                                FeedbackParcelables$Feedback feedbackParcelables$Feedback = (FeedbackParcelables$Feedback) it2.next();
                                frv frvVar = new frv();
                                if (feedbackParcelables$Feedback.feedback != null && feedbackParcelables$Feedback.hasOverviewFeedback()) {
                                    FeedbackParcelables$OverviewFeedback overviewFeedback = feedbackParcelables$Feedback.getOverviewFeedback();
                                    frx frxVar = new frx();
                                    FeedbackParcelables$OverviewFeedback.OverviewInteraction overviewInteraction = overviewFeedback.userInteraction;
                                    if (overviewInteraction != null) {
                                        int M = dor.M(overviewInteraction.value);
                                        frxVar.m = M;
                                        if (M != 0) {
                                            z13 = z14;
                                        } else {
                                            z13 = false;
                                        }
                                        frxVar.a = z13;
                                    }
                                    frxVar.b = overviewFeedback.overviewPresentationMode;
                                    frxVar.c = overviewFeedback.numSelectionsSuggested;
                                    frxVar.d = overviewFeedback.numSelectionsInitialized;
                                    String str2 = overviewFeedback.overviewSessionId;
                                    if (str2 != null) {
                                        frxVar.f = str2;
                                        frxVar.e = z14;
                                    }
                                    String str3 = overviewFeedback.taskSnapshotSessionId;
                                    if (str3 != null) {
                                        frxVar.h = str3;
                                        frxVar.g = z14;
                                    }
                                    String str4 = overviewFeedback.primaryTaskAppComponentName;
                                    if (str4 != null) {
                                        frxVar.j = str4;
                                        frxVar.i = z14;
                                    }
                                    List list = overviewFeedback.taskAppComponentNameList;
                                    if (list != null) {
                                        frxVar.l = list;
                                        frxVar.k = z14;
                                    }
                                    frvVar.a(frxVar);
                                }
                                if (feedbackParcelables$Feedback.feedback != null && feedbackParcelables$Feedback.hasSelectionFeedback()) {
                                    FeedbackParcelables$SelectionFeedback selectionFeedback = feedbackParcelables$Feedback.getSelectionFeedback();
                                    fsd fsdVar = new fsd();
                                    FeedbackParcelables$SelectionFeedback.SelectionType selectionType = selectionFeedback.type;
                                    if (selectionType != null) {
                                        int c = fss.c(selectionType.value);
                                        fsdVar.u = c;
                                        if (c != 0) {
                                            z12 = z14;
                                        } else {
                                            z12 = false;
                                        }
                                        fsdVar.a = z12;
                                    }
                                    SuggestParcelables$Entity suggestParcelables$Entity = selectionFeedback.selectedEntity;
                                    if (suggestParcelables$Entity != null) {
                                        fsdVar.c = doz.V(suggestParcelables$Entity);
                                        fsdVar.b = z14;
                                    }
                                    FeedbackParcelables$SelectionDetail feedbackParcelables$SelectionDetail = selectionFeedback.selection;
                                    if (feedbackParcelables$SelectionDetail != null) {
                                        fsdVar.e = doz.P(feedbackParcelables$SelectionDetail);
                                        fsdVar.d = z14;
                                    }
                                    FeedbackParcelables$SelectionFeedback.SelectionInteraction selectionInteraction = selectionFeedback.userInteraction;
                                    if (selectionInteraction != null) {
                                        int d = fss.d(selectionInteraction.value);
                                        fsdVar.v = d;
                                        if (d != 0) {
                                            z11 = z14;
                                        } else {
                                            z11 = false;
                                        }
                                        fsdVar.f = z11;
                                    }
                                    fsdVar.g = selectionFeedback.selectionPresentationMode;
                                    String str5 = selectionFeedback.overviewSessionId;
                                    if (str5 != null) {
                                        fsdVar.i = str5;
                                        fsdVar.h = z14;
                                    }
                                    String str6 = selectionFeedback.taskSnapshotSessionId;
                                    if (str6 != null) {
                                        fsdVar.k = str6;
                                        fsdVar.j = z14;
                                    }
                                    String str7 = selectionFeedback.interactionSessionId;
                                    if (str7 != null) {
                                        fsdVar.m = str7;
                                        fsdVar.l = z14;
                                    }
                                    String str8 = selectionFeedback.selectionSessionId;
                                    if (str8 != null) {
                                        fsdVar.o = str8;
                                        fsdVar.n = z14;
                                    }
                                    ContentParcelables$Contents contentParcelables$Contents = selectionFeedback.screenContents;
                                    if (contentParcelables$Contents != null) {
                                        fsdVar.q = doz.N(contentParcelables$Contents);
                                        fsdVar.p = z14;
                                    }
                                    SuggestParcelables$InteractionType suggestParcelables$InteractionType = selectionFeedback.interactionType;
                                    if (suggestParcelables$InteractionType != null) {
                                        int aA = doz.aA(suggestParcelables$InteractionType.value);
                                        fsdVar.w = aA;
                                        if (aA != 0) {
                                            z10 = z14;
                                        } else {
                                            z10 = false;
                                        }
                                        fsdVar.r = z10;
                                    }
                                    frvVar.a(fsdVar);
                                }
                                if (feedbackParcelables$Feedback.feedback != null && feedbackParcelables$Feedback.hasActionFeedback()) {
                                    FeedbackParcelables$ActionFeedback actionFeedback = feedbackParcelables$Feedback.getActionFeedback();
                                    frq frqVar = new frq();
                                    FeedbackParcelables$SelectionFeedback.SelectionType selectionType2 = actionFeedback.selectionType;
                                    if (selectionType2 != null) {
                                        int c2 = fss.c(selectionType2.value);
                                        frqVar.A = c2;
                                        if (c2 != 0) {
                                            z9 = z14;
                                        } else {
                                            z9 = false;
                                        }
                                        frqVar.a = z9;
                                    }
                                    SuggestParcelables$Entity suggestParcelables$Entity2 = actionFeedback.selectedEntity;
                                    if (suggestParcelables$Entity2 != null) {
                                        frqVar.c = doz.V(suggestParcelables$Entity2);
                                        frqVar.b = z14;
                                    }
                                    if (actionFeedback.actionShown != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Iterator it3 = actionFeedback.actionShown.iterator(); it3.hasNext(); it3 = it3) {
                                            arrayList2.add(doz.S((SuggestParcelables$Action) it3.next()));
                                        }
                                        frqVar.e = arrayList2;
                                        frqVar.d = true;
                                    }
                                    SuggestParcelables$Action suggestParcelables$Action = actionFeedback.invokedAction;
                                    if (suggestParcelables$Action != null) {
                                        frqVar.g = doz.S(suggestParcelables$Action);
                                        frqVar.f = true;
                                    }
                                    FeedbackParcelables$ActionFeedback.ActionInteraction actionInteraction = actionFeedback.userInteraction;
                                    if (actionInteraction != null) {
                                        int b = fss.b(actionInteraction.value);
                                        frqVar.B = b;
                                        if (b != 0) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        frqVar.h = z8;
                                    }
                                    frqVar.i = actionFeedback.actionPresentationMode;
                                    FeedbackParcelables$SelectionDetail feedbackParcelables$SelectionDetail2 = actionFeedback.selection;
                                    if (feedbackParcelables$SelectionDetail2 != null) {
                                        frqVar.k = doz.P(feedbackParcelables$SelectionDetail2);
                                        frqVar.j = true;
                                    }
                                    String str9 = actionFeedback.overviewSessionId;
                                    if (str9 != null) {
                                        frqVar.m = str9;
                                        frqVar.l = true;
                                    }
                                    String str10 = actionFeedback.taskSnapshotSessionId;
                                    if (str10 != null) {
                                        frqVar.o = str10;
                                        frqVar.n = true;
                                    }
                                    String str11 = actionFeedback.interactionSessionId;
                                    if (str11 != null) {
                                        frqVar.q = str11;
                                        frqVar.p = true;
                                    }
                                    String str12 = actionFeedback.selectionSessionId;
                                    if (str12 != null) {
                                        frqVar.s = str12;
                                        frqVar.r = true;
                                    }
                                    String str13 = actionFeedback.verticalTypeName;
                                    if (str13 != null) {
                                        frqVar.u = str13;
                                        frqVar.t = true;
                                    }
                                    if (actionFeedback.actionMenuItems != null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (FeedbackParcelables$ActionMenuItem feedbackParcelables$ActionMenuItem : actionFeedback.actionMenuItems) {
                                            arrayList3.add(doz.O(feedbackParcelables$ActionMenuItem));
                                            it2 = it2;
                                        }
                                        it = it2;
                                        frqVar.w = arrayList3;
                                        frqVar.v = true;
                                    } else {
                                        it = it2;
                                    }
                                    FeedbackParcelables$ActionMenuItem feedbackParcelables$ActionMenuItem2 = actionFeedback.invokedActionMenuItem;
                                    if (feedbackParcelables$ActionMenuItem2 != null) {
                                        frqVar.y = doz.O(feedbackParcelables$ActionMenuItem2);
                                        frqVar.x = true;
                                    }
                                    SuggestParcelables$InteractionType suggestParcelables$InteractionType2 = actionFeedback.interactionType;
                                    if (suggestParcelables$InteractionType2 != null) {
                                        int aA2 = doz.aA(suggestParcelables$InteractionType2.value);
                                        frqVar.C = aA2;
                                        if (aA2 != 0) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        frqVar.z = z7;
                                    }
                                    frvVar.a(frqVar);
                                } else {
                                    it = it2;
                                }
                                if (feedbackParcelables$Feedback.feedback != null && feedbackParcelables$Feedback.hasActionGroupFeedback()) {
                                    FeedbackParcelables$ActionGroupFeedback actionGroupFeedback = feedbackParcelables$Feedback.getActionGroupFeedback();
                                    frr frrVar = new frr();
                                    FeedbackParcelables$SelectionFeedback.SelectionType selectionType3 = actionGroupFeedback.selectionType;
                                    if (selectionType3 != null) {
                                        int c3 = fss.c(selectionType3.value);
                                        frrVar.l = c3;
                                        if (c3 != 0) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        frrVar.a = z6;
                                    }
                                    SuggestParcelables$Entity suggestParcelables$Entity3 = actionGroupFeedback.selectedEntity;
                                    if (suggestParcelables$Entity3 != null) {
                                        frrVar.c = doz.V(suggestParcelables$Entity3);
                                        frrVar.b = true;
                                    }
                                    if (actionGroupFeedback.actionGroupShown != null) {
                                        ArrayList arrayList4 = new ArrayList();
                                        for (SuggestParcelables$ActionGroup suggestParcelables$ActionGroup : actionGroupFeedback.actionGroupShown) {
                                            arrayList4.add(doz.T(suggestParcelables$ActionGroup));
                                        }
                                        frrVar.e = arrayList4;
                                        frrVar.d = true;
                                    }
                                    SuggestParcelables$ActionGroup suggestParcelables$ActionGroup2 = actionGroupFeedback.actionGroup;
                                    if (suggestParcelables$ActionGroup2 != null) {
                                        frrVar.g = doz.T(suggestParcelables$ActionGroup2);
                                        frrVar.f = true;
                                    }
                                    FeedbackParcelables$ActionGroupFeedback.ActionGroupInteraction actionGroupInteraction = actionGroupFeedback.userInteraction;
                                    if (actionGroupInteraction != null) {
                                        int c4 = fss.c(actionGroupInteraction.value);
                                        frrVar.m = c4;
                                        if (c4 != 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        frrVar.h = z5;
                                    }
                                    frrVar.i = actionGroupFeedback.actionGroupPresentationMode;
                                    FeedbackParcelables$SelectionDetail feedbackParcelables$SelectionDetail3 = actionGroupFeedback.selection;
                                    if (feedbackParcelables$SelectionDetail3 != null) {
                                        frrVar.k = doz.P(feedbackParcelables$SelectionDetail3);
                                        frrVar.j = true;
                                    }
                                    frvVar.a(frrVar);
                                }
                                if (feedbackParcelables$Feedback.feedback != null && feedbackParcelables$Feedback.hasTaskSnapshotFeedback()) {
                                    FeedbackParcelables$TaskSnapshotFeedback taskSnapshotFeedback = feedbackParcelables$Feedback.getTaskSnapshotFeedback();
                                    fse fseVar = new fse();
                                    FeedbackParcelables$TaskSnapshotFeedback.TaskSnapshotInteraction taskSnapshotInteraction = taskSnapshotFeedback.userInteraction;
                                    if (taskSnapshotInteraction != null) {
                                        int K = dor.K(taskSnapshotInteraction.value);
                                        fseVar.j = K;
                                        if (K != 0) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        fseVar.a = z4;
                                    }
                                    String str14 = taskSnapshotFeedback.overviewSessionId;
                                    if (str14 != null) {
                                        fseVar.c = str14;
                                        fseVar.b = true;
                                    }
                                    String str15 = taskSnapshotFeedback.taskSnapshotSessionId;
                                    if (str15 != null) {
                                        fseVar.e = str15;
                                        fseVar.d = true;
                                    }
                                    String str16 = taskSnapshotFeedback.taskAppComponentName;
                                    if (str16 != null) {
                                        fseVar.g = str16;
                                        fseVar.f = true;
                                    }
                                    String str17 = taskSnapshotFeedback.interactionSessionId;
                                    if (str17 != null) {
                                        fseVar.i = str17;
                                        fseVar.h = true;
                                    }
                                    frvVar.a(fseVar);
                                }
                                if (feedbackParcelables$Feedback.feedback != null && feedbackParcelables$Feedback.hasScreenshotFeedback()) {
                                    FeedbackParcelables$ScreenshotFeedback screenshotFeedback = feedbackParcelables$Feedback.getScreenshotFeedback();
                                    fsa fsaVar = new fsa();
                                    if (screenshotFeedback.screenshotFeedback != null && screenshotFeedback.hasScreenshotOpFeedback()) {
                                        FeedbackParcelables$ScreenshotOpFeedback screenshotOpFeedback = screenshotFeedback.getScreenshotOpFeedback();
                                        fsb fsbVar = new fsb();
                                        FeedbackParcelables$ScreenshotOp feedbackParcelables$ScreenshotOp = screenshotOpFeedback.op;
                                        if (feedbackParcelables$ScreenshotOp != null) {
                                            int c5 = fss.c(feedbackParcelables$ScreenshotOp.value);
                                            fsbVar.d = c5;
                                            if (c5 != 0) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            fsbVar.a = z3;
                                        }
                                        FeedbackParcelables$ScreenshotOpStatus feedbackParcelables$ScreenshotOpStatus = screenshotOpFeedback.status;
                                        if (feedbackParcelables$ScreenshotOpStatus != null) {
                                            int c6 = fss.c(feedbackParcelables$ScreenshotOpStatus.value);
                                            fsbVar.e = c6;
                                            if (c6 != 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            fsbVar.b = z2;
                                        }
                                        fsbVar.c = screenshotOpFeedback.durationMs;
                                        fsaVar.a(fsbVar);
                                    }
                                    if (screenshotFeedback.screenshotFeedback != null && screenshotFeedback.hasScreenshotActionFeedback()) {
                                        FeedbackParcelables$ScreenshotActionFeedback screenshotActionFeedback = screenshotFeedback.getScreenshotActionFeedback();
                                        frz frzVar = new frz();
                                        String str18 = screenshotActionFeedback.actionType;
                                        if (str18 != null) {
                                            frzVar.b = str18;
                                            frzVar.a = true;
                                        }
                                        frzVar.c = screenshotActionFeedback.isSmartActions;
                                        fsaVar.a(frzVar);
                                    }
                                    String str19 = screenshotFeedback.screenshotId;
                                    if (str19 != null) {
                                        fsaVar.d = str19;
                                        fsaVar.c = true;
                                    }
                                    frvVar.a(fsaVar);
                                }
                                String str20 = feedbackParcelables$Feedback.id;
                                if (str20 != null) {
                                    frvVar.d = str20;
                                    frvVar.c = true;
                                }
                                frvVar.e = feedbackParcelables$Feedback.timestampMs;
                                FeedbackParcelables$SuggestionAction feedbackParcelables$SuggestionAction = feedbackParcelables$Feedback.suggestionAction;
                                if (feedbackParcelables$SuggestionAction != null) {
                                    int b2 = fss.b(feedbackParcelables$SuggestionAction.value);
                                    frvVar.i = b2;
                                    if (b2 != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    frvVar.f = z;
                                }
                                InteractionContextParcelables$InteractionContext interactionContextParcelables$InteractionContext = feedbackParcelables$Feedback.interactionContext;
                                if (interactionContextParcelables$InteractionContext != null) {
                                    frvVar.h = doz.Q(interactionContextParcelables$InteractionContext);
                                    frvVar.g = true;
                                }
                                arrayList.add(frvVar);
                                z14 = true;
                                it2 = it;
                            }
                            frwVar2.a = arrayList;
                        }
                        frwVar2.b = feedbackParcelables$FeedbackBatch.screenSessionId;
                        String str21 = feedbackParcelables$FeedbackBatch.overviewSessionId;
                        if (str21 != null) {
                            frwVar2.d = str21;
                            frwVar2.c = true;
                        }
                        ftcVar2 = new ftc(frwVar2);
                    }
                }
                ftcVar = null;
                if (ftcVar != null) {
                    ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onNotifyInteraction", 309, "ContentSuggestionsConnectorImpl.java")).s("Failed to extract data from notifyInteraction bundle due to version mismatch.");
                    return;
                } else {
                    dwy.e(new Runnable() { // from class: gch
                        @Override // java.lang.Runnable
                        public final void run() {
                            fsf fsfVar;
                            int i;
                            String str22;
                            Object obj;
                            List<frt> list2;
                            String str23;
                            String str24;
                            int i2;
                            Object obj2;
                            String str25;
                            Object obj3;
                            fry fryVar;
                            String str26;
                            String str27;
                            String str28;
                            String str29;
                            String str30;
                            Object obj4;
                            int i3;
                            int i4;
                            Object obj5;
                            String str31;
                            String str32;
                            String str33;
                            String str34;
                            int i5;
                            Object obj6;
                            fsc fscVar;
                            int i6;
                            fsm fsmVar;
                            List<fsm> list3;
                            fsp fspVar;
                            int i7;
                            Object obj7;
                            Object obj8;
                            String str35;
                            int i8;
                            frm frmVar;
                            String str36;
                            String str37;
                            String str38;
                            String str39;
                            int i9;
                            fsc fscVar2;
                            fsp fspVar2;
                            int i10;
                            Object obj9;
                            List list4;
                            String str40;
                            String str41;
                            String str42;
                            int i11;
                            String str43;
                            frw frwVar3 = (frw) ftcVar.a;
                            long j = frwVar3.b;
                            List<frv> list5 = frwVar3.a;
                            Long valueOf = Long.valueOf(j);
                            Integer valueOf2 = Integer.valueOf(list5.size());
                            String str44 = str;
                            ((lpe) gcp.a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "reportFeedbackInternal", 570, "ContentSuggestionsConnectorImpl.java")).K("feedback: screenSessionId=%s, sessionId=%s, count=%d", valueOf, str44, valueOf2);
                            if (frwVar3.c && (str43 = frwVar3.d) != null && !str43.isEmpty()) {
                                ((lpe) gcp.a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "reportFeedbackInternal", 577, "ContentSuggestionsConnectorImpl.java")).E("feedback-Q: OverviewSessionId=%s, count=%d", frwVar3.d, list5.size());
                            }
                            for (frv frvVar2 : list5) {
                                Object obj10 = frvVar2.b;
                                if (obj10 instanceof fsd) {
                                    if (obj10 != null) {
                                        fsd fsdVar2 = (fsd) obj10;
                                        if (fsdVar2.w == 4 && fsdVar2.c == null) {
                                        }
                                    } else {
                                        throw new NullPointerException("this.feedback is null.");
                                    }
                                }
                                mns createBuilder = foc.a.createBuilder();
                                if (frvVar2.a && (obj9 = frvVar2.b) != null && (obj9 instanceof frx)) {
                                    frx frxVar2 = (frx) obj9;
                                    mns createBuilder2 = fod.a.createBuilder();
                                    if (frxVar2.a && (i11 = frxVar2.m) != 0) {
                                        int i12 = i11 - 1;
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        int E = dor.E(i12);
                                        fod fodVar = (fod) createBuilder2.b;
                                        int i13 = E - 1;
                                        if (E != 0) {
                                            fodVar.c = i13;
                                            fodVar.b |= 1;
                                        } else {
                                            throw null;
                                        }
                                    }
                                    int i14 = frxVar2.b;
                                    if (!createBuilder2.b.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    mnz mnzVar = createBuilder2.b;
                                    fod fodVar2 = (fod) mnzVar;
                                    fodVar2.b |= 2;
                                    fodVar2.d = i14;
                                    int i15 = frxVar2.c;
                                    if (!mnzVar.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    mnz mnzVar2 = createBuilder2.b;
                                    fod fodVar3 = (fod) mnzVar2;
                                    fodVar3.b |= 4;
                                    fodVar3.e = i15;
                                    int i16 = frxVar2.d;
                                    if (!mnzVar2.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    mnz mnzVar3 = createBuilder2.b;
                                    fod fodVar4 = (fod) mnzVar3;
                                    fodVar4.b |= 8;
                                    fodVar4.f = i16;
                                    if (frxVar2.e && (str42 = frxVar2.f) != null) {
                                        if (!mnzVar3.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        fod fodVar5 = (fod) createBuilder2.b;
                                        fodVar5.b |= 16;
                                        fodVar5.g = str42;
                                    }
                                    if (frxVar2.g && (str41 = frxVar2.h) != null) {
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        fod fodVar6 = (fod) createBuilder2.b;
                                        fodVar6.b |= 32;
                                        fodVar6.h = str41;
                                    }
                                    if (frxVar2.i && (str40 = frxVar2.j) != null) {
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        fod fodVar7 = (fod) createBuilder2.b;
                                        fodVar7.b |= 64;
                                        fodVar7.i = str40;
                                    }
                                    if (frxVar2.k && (list4 = frxVar2.l) != null) {
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        fod fodVar8 = (fod) createBuilder2.b;
                                        moo mooVar = fodVar8.j;
                                        if (!mooVar.c()) {
                                            fodVar8.j = mnz.mutableCopy(mooVar);
                                        }
                                        mmh.addAll(list4, fodVar8.j);
                                    }
                                    fod fodVar9 = (fod) createBuilder2.m();
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    foc focVar = (foc) createBuilder.b;
                                    fodVar9.getClass();
                                    focVar.d = fodVar9;
                                    focVar.c = 6;
                                }
                                if (frvVar2.a && (obj8 = frvVar2.b) != null && (obj8 instanceof fsd)) {
                                    fsd fsdVar3 = (fsd) obj8;
                                    mns createBuilder3 = fok.a.createBuilder();
                                    if (fsdVar3.a && (i10 = fsdVar3.u) != 0) {
                                        int i17 = i10 - 1;
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        int B = dor.B(i17);
                                        fok fokVar = (fok) createBuilder3.b;
                                        int i18 = B - 1;
                                        if (B != 0) {
                                            fokVar.c = i18;
                                            fokVar.b |= 1;
                                        } else {
                                            throw null;
                                        }
                                    }
                                    if (fsdVar3.b && (fspVar2 = fsdVar3.c) != null) {
                                        foz ap = doz.ap(fspVar2);
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        fok fokVar2 = (fok) createBuilder3.b;
                                        ap.getClass();
                                        fokVar2.d = ap;
                                        fokVar2.b |= 2;
                                    }
                                    if (fsdVar3.d && (fscVar2 = fsdVar3.e) != null) {
                                        foj ai = doz.ai(fscVar2);
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        fok fokVar3 = (fok) createBuilder3.b;
                                        ai.getClass();
                                        fokVar3.e = ai;
                                        fokVar3.b |= 4;
                                    }
                                    if (fsdVar3.f && (i9 = fsdVar3.v) != 0) {
                                        int i19 = i9 - 1;
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        int D = dor.D(i19);
                                        fok fokVar4 = (fok) createBuilder3.b;
                                        int i20 = D - 1;
                                        if (D != 0) {
                                            fokVar4.f = i20;
                                            fokVar4.b |= 8;
                                        } else {
                                            throw null;
                                        }
                                    }
                                    int i21 = fsdVar3.g;
                                    if (!createBuilder3.b.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    mnz mnzVar4 = createBuilder3.b;
                                    fok fokVar5 = (fok) mnzVar4;
                                    fokVar5.b |= 16;
                                    fokVar5.g = i21;
                                    if (fsdVar3.h && (str39 = fsdVar3.i) != null) {
                                        if (!mnzVar4.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        fok fokVar6 = (fok) createBuilder3.b;
                                        fokVar6.b |= 32;
                                        fokVar6.h = str39;
                                    }
                                    if (fsdVar3.j && (str38 = fsdVar3.k) != null) {
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        fok fokVar7 = (fok) createBuilder3.b;
                                        fokVar7.b |= 64;
                                        fokVar7.i = str38;
                                    }
                                    if (fsdVar3.l && (str37 = fsdVar3.m) != null) {
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        fok fokVar8 = (fok) createBuilder3.b;
                                        fokVar8.b |= 128;
                                        fokVar8.j = str37;
                                    }
                                    if (fsdVar3.n && (str36 = fsdVar3.o) != null) {
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        fok fokVar9 = (fok) createBuilder3.b;
                                        fokVar9.b |= 256;
                                        fokVar9.k = str36;
                                    }
                                    if (fsdVar3.p && (frmVar = fsdVar3.q) != null) {
                                        fnq af = doz.af(frmVar);
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        fok fokVar10 = (fok) createBuilder3.b;
                                        af.getClass();
                                        fokVar10.l = af;
                                        fokVar10.b |= 512;
                                    }
                                    if (fsdVar3.r && (i8 = fsdVar3.w) != 0) {
                                        int i22 = i8 - 1;
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        int ac = dor.ac(i22);
                                        fok fokVar11 = (fok) createBuilder3.b;
                                        int i23 = ac - 1;
                                        if (ac != 0) {
                                            fokVar11.m = i23;
                                            fokVar11.b |= 1024;
                                        } else {
                                            throw null;
                                        }
                                    }
                                    if (fsdVar3.s && (str35 = fsdVar3.t) != null) {
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        fok fokVar12 = (fok) createBuilder3.b;
                                        fokVar12.b |= 2048;
                                        fokVar12.n = str35;
                                    }
                                    fok fokVar13 = (fok) createBuilder3.m();
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    foc focVar2 = (foc) createBuilder.b;
                                    fokVar13.getClass();
                                    focVar2.d = fokVar13;
                                    focVar2.c = 7;
                                }
                                if (frvVar2.a && (obj7 = frvVar2.b) != null && (obj7 instanceof frq)) {
                                    fnw ag = doz.ag((frq) obj7);
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    foc focVar3 = (foc) createBuilder.b;
                                    ag.getClass();
                                    focVar3.d = ag;
                                    focVar3.c = 8;
                                }
                                if (frvVar2.a && (obj6 = frvVar2.b) != null && (obj6 instanceof frr)) {
                                    frr frrVar2 = (frr) obj6;
                                    mns createBuilder4 = fny.a.createBuilder();
                                    if (frrVar2.a && (i7 = frrVar2.l) != 0) {
                                        int i24 = i7 - 1;
                                        if (!createBuilder4.b.isMutable()) {
                                            createBuilder4.o();
                                        }
                                        int B2 = dor.B(i24);
                                        fny fnyVar = (fny) createBuilder4.b;
                                        int i25 = B2 - 1;
                                        if (B2 != 0) {
                                            fnyVar.c = i25;
                                            fnyVar.b |= 1;
                                        } else {
                                            throw null;
                                        }
                                    }
                                    if (frrVar2.b && (fspVar = frrVar2.c) != null) {
                                        foz ap2 = doz.ap(fspVar);
                                        if (!createBuilder4.b.isMutable()) {
                                            createBuilder4.o();
                                        }
                                        fny fnyVar2 = (fny) createBuilder4.b;
                                        ap2.getClass();
                                        fnyVar2.d = ap2;
                                        fnyVar2.b |= 2;
                                    }
                                    if (frrVar2.d && (list3 = frrVar2.e) != null) {
                                        for (fsm fsmVar2 : list3) {
                                            if (fsmVar2 != null) {
                                                fov an = doz.an(fsmVar2);
                                                if (!createBuilder4.b.isMutable()) {
                                                    createBuilder4.o();
                                                }
                                                fny fnyVar3 = (fny) createBuilder4.b;
                                                an.getClass();
                                                moo mooVar2 = fnyVar3.e;
                                                if (!mooVar2.c()) {
                                                    fnyVar3.e = mnz.mutableCopy(mooVar2);
                                                }
                                                fnyVar3.e.add(an);
                                            }
                                        }
                                    }
                                    if (frrVar2.f && (fsmVar = frrVar2.g) != null) {
                                        fov an2 = doz.an(fsmVar);
                                        if (!createBuilder4.b.isMutable()) {
                                            createBuilder4.o();
                                        }
                                        fny fnyVar4 = (fny) createBuilder4.b;
                                        an2.getClass();
                                        fnyVar4.f = an2;
                                        fnyVar4.b |= 4;
                                    }
                                    if (frrVar2.h && (i6 = frrVar2.m) != 0) {
                                        int i26 = i6 - 1;
                                        if (!createBuilder4.b.isMutable()) {
                                            createBuilder4.o();
                                        }
                                        int B3 = dor.B(i26);
                                        fny fnyVar5 = (fny) createBuilder4.b;
                                        int i27 = B3 - 1;
                                        if (B3 != 0) {
                                            fnyVar5.g = i27;
                                            fnyVar5.b |= 8;
                                        } else {
                                            throw null;
                                        }
                                    }
                                    int i28 = frrVar2.i;
                                    if (!createBuilder4.b.isMutable()) {
                                        createBuilder4.o();
                                    }
                                    fny fnyVar6 = (fny) createBuilder4.b;
                                    fnyVar6.b |= 16;
                                    fnyVar6.h = i28;
                                    if (frrVar2.j && (fscVar = frrVar2.k) != null) {
                                        foj ai2 = doz.ai(fscVar);
                                        if (!createBuilder4.b.isMutable()) {
                                            createBuilder4.o();
                                        }
                                        fny fnyVar7 = (fny) createBuilder4.b;
                                        ai2.getClass();
                                        fnyVar7.i = ai2;
                                        fnyVar7.b |= 32;
                                    }
                                    fny fnyVar8 = (fny) createBuilder4.m();
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    foc focVar4 = (foc) createBuilder.b;
                                    fnyVar8.getClass();
                                    focVar4.d = fnyVar8;
                                    focVar4.c = 9;
                                }
                                if (frvVar2.a && (obj5 = frvVar2.b) != null && (obj5 instanceof fse)) {
                                    fse fseVar2 = (fse) obj5;
                                    mns createBuilder5 = fol.a.createBuilder();
                                    if (fseVar2.a && (i5 = fseVar2.j) != 0) {
                                        int i29 = i5 - 1;
                                        if (!createBuilder5.b.isMutable()) {
                                            createBuilder5.o();
                                        }
                                        int F = dor.F(i29);
                                        fol folVar = (fol) createBuilder5.b;
                                        int i30 = F - 1;
                                        if (F != 0) {
                                            folVar.c = i30;
                                            folVar.b |= 1;
                                        } else {
                                            throw null;
                                        }
                                    }
                                    if (fseVar2.b && (str34 = fseVar2.c) != null) {
                                        if (!createBuilder5.b.isMutable()) {
                                            createBuilder5.o();
                                        }
                                        fol folVar2 = (fol) createBuilder5.b;
                                        folVar2.b |= 2;
                                        folVar2.d = str34;
                                    }
                                    if (fseVar2.d && (str33 = fseVar2.e) != null) {
                                        if (!createBuilder5.b.isMutable()) {
                                            createBuilder5.o();
                                        }
                                        fol folVar3 = (fol) createBuilder5.b;
                                        folVar3.b |= 4;
                                        folVar3.e = str33;
                                    }
                                    if (fseVar2.f && (str32 = fseVar2.g) != null) {
                                        if (!createBuilder5.b.isMutable()) {
                                            createBuilder5.o();
                                        }
                                        fol folVar4 = (fol) createBuilder5.b;
                                        folVar4.b |= 8;
                                        folVar4.f = str32;
                                    }
                                    if (fseVar2.h && (str31 = fseVar2.i) != null) {
                                        if (!createBuilder5.b.isMutable()) {
                                            createBuilder5.o();
                                        }
                                        fol folVar5 = (fol) createBuilder5.b;
                                        folVar5.b |= 16;
                                        folVar5.g = str31;
                                    }
                                    fol folVar6 = (fol) createBuilder5.m();
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    foc focVar5 = (foc) createBuilder.b;
                                    folVar6.getClass();
                                    focVar5.d = folVar6;
                                    focVar5.c = 10;
                                }
                                if (frvVar2.a && (obj2 = frvVar2.b) != null && (obj2 instanceof fsa)) {
                                    fsa fsaVar2 = (fsa) obj2;
                                    mns createBuilder6 = fog.a.createBuilder();
                                    if (fsaVar2.a && (obj4 = fsaVar2.b) != null && (obj4 instanceof fsb)) {
                                        fsb fsbVar2 = (fsb) obj4;
                                        mns createBuilder7 = foi.a.createBuilder();
                                        if (fsbVar2.a && (i4 = fsbVar2.d) != 0) {
                                            foh b3 = foh.b(i4 - 1);
                                            if (!createBuilder7.b.isMutable()) {
                                                createBuilder7.o();
                                            }
                                            foi foiVar = (foi) createBuilder7.b;
                                            foiVar.c = b3.e;
                                            foiVar.b |= 1;
                                        }
                                        if (fsbVar2.b && (i3 = fsbVar2.e) != 0) {
                                            int i31 = i3 - 1;
                                            if (!createBuilder7.b.isMutable()) {
                                                createBuilder7.o();
                                            }
                                            int B4 = dor.B(i31);
                                            foi foiVar2 = (foi) createBuilder7.b;
                                            int i32 = B4 - 1;
                                            if (B4 != 0) {
                                                foiVar2.d = i32;
                                                foiVar2.b |= 2;
                                            } else {
                                                throw null;
                                            }
                                        }
                                        long j2 = fsbVar2.c;
                                        if (!createBuilder7.b.isMutable()) {
                                            createBuilder7.o();
                                        }
                                        foi foiVar3 = (foi) createBuilder7.b;
                                        foiVar3.b |= 4;
                                        foiVar3.e = j2;
                                        foi foiVar4 = (foi) createBuilder7.m();
                                        if (!createBuilder6.b.isMutable()) {
                                            createBuilder6.o();
                                        }
                                        fog fogVar = (fog) createBuilder6.b;
                                        foiVar4.getClass();
                                        fogVar.d = foiVar4;
                                        fogVar.c = 2;
                                    }
                                    if (fsaVar2.a && (obj3 = fsaVar2.b) != null && (obj3 instanceof frz)) {
                                        frz frzVar2 = (frz) obj3;
                                        mns createBuilder8 = fof.a.createBuilder();
                                        if (frzVar2.a && (str30 = frzVar2.b) != null) {
                                            if (!createBuilder8.b.isMutable()) {
                                                createBuilder8.o();
                                            }
                                            fof fofVar = (fof) createBuilder8.b;
                                            fofVar.b |= 1;
                                            fofVar.c = str30;
                                        }
                                        boolean z15 = frzVar2.c;
                                        if (!createBuilder8.b.isMutable()) {
                                            createBuilder8.o();
                                        }
                                        fof fofVar2 = (fof) createBuilder8.b;
                                        fofVar2.b |= 2;
                                        fofVar2.d = z15;
                                        if (frzVar2.d && (fryVar = frzVar2.e) != null) {
                                            mns createBuilder9 = foe.a.createBuilder();
                                            if (fryVar.a && (str29 = fryVar.b) != null) {
                                                if (!createBuilder9.b.isMutable()) {
                                                    createBuilder9.o();
                                                }
                                                foe foeVar = (foe) createBuilder9.b;
                                                foeVar.b |= 1;
                                                foeVar.c = str29;
                                            }
                                            if (fryVar.c && (str28 = fryVar.d) != null) {
                                                if (!createBuilder9.b.isMutable()) {
                                                    createBuilder9.o();
                                                }
                                                foe foeVar2 = (foe) createBuilder9.b;
                                                foeVar2.b |= 2;
                                                foeVar2.d = str28;
                                            }
                                            if (fryVar.e && (str27 = fryVar.f) != null) {
                                                if (!createBuilder9.b.isMutable()) {
                                                    createBuilder9.o();
                                                }
                                                foe foeVar3 = (foe) createBuilder9.b;
                                                foeVar3.b |= 4;
                                                foeVar3.e = str27;
                                            }
                                            if (fryVar.g && (str26 = fryVar.h) != null) {
                                                if (!createBuilder9.b.isMutable()) {
                                                    createBuilder9.o();
                                                }
                                                foe foeVar4 = (foe) createBuilder9.b;
                                                foeVar4.b |= 8;
                                                foeVar4.f = str26;
                                            }
                                            foe foeVar5 = (foe) createBuilder9.m();
                                            if (!createBuilder8.b.isMutable()) {
                                                createBuilder8.o();
                                            }
                                            fof fofVar3 = (fof) createBuilder8.b;
                                            foeVar5.getClass();
                                            fofVar3.e = foeVar5;
                                            fofVar3.b |= 4;
                                        }
                                        fof fofVar4 = (fof) createBuilder8.m();
                                        if (!createBuilder6.b.isMutable()) {
                                            createBuilder6.o();
                                        }
                                        fog fogVar2 = (fog) createBuilder6.b;
                                        fofVar4.getClass();
                                        fogVar2.d = fofVar4;
                                        fogVar2.c = 3;
                                    }
                                    if (fsaVar2.c && (str25 = fsaVar2.d) != null) {
                                        if (!createBuilder6.b.isMutable()) {
                                            createBuilder6.o();
                                        }
                                        fog fogVar3 = (fog) createBuilder6.b;
                                        fogVar3.b |= 1;
                                        fogVar3.e = str25;
                                    }
                                    fog fogVar4 = (fog) createBuilder6.m();
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    foc focVar6 = (foc) createBuilder.b;
                                    fogVar4.getClass();
                                    focVar6.d = fogVar4;
                                    focVar6.c = 11;
                                }
                                if (frvVar2.a && (obj = frvVar2.b) != null && (obj instanceof fru)) {
                                    fru fruVar = (fru) obj;
                                    mns createBuilder10 = fob.a.createBuilder();
                                    if (fruVar.a && (i2 = fruVar.g) != 0) {
                                        int i33 = i2 - 1;
                                        if (!createBuilder10.b.isMutable()) {
                                            createBuilder10.o();
                                        }
                                        int B5 = a.B(i33);
                                        fob fobVar = (fob) createBuilder10.b;
                                        int i34 = B5 - 1;
                                        if (B5 != 0) {
                                            fobVar.c = i34;
                                            fobVar.b |= 1;
                                        } else {
                                            throw null;
                                        }
                                    }
                                    int i35 = fruVar.b;
                                    if (!createBuilder10.b.isMutable()) {
                                        createBuilder10.o();
                                    }
                                    mnz mnzVar5 = createBuilder10.b;
                                    fob fobVar2 = (fob) mnzVar5;
                                    fobVar2.b |= 2;
                                    fobVar2.d = i35;
                                    if (fruVar.c && (str24 = fruVar.d) != null) {
                                        if (!mnzVar5.isMutable()) {
                                            createBuilder10.o();
                                        }
                                        fob fobVar3 = (fob) createBuilder10.b;
                                        fobVar3.b |= 4;
                                        fobVar3.e = str24;
                                    }
                                    if (fruVar.e && (list2 = fruVar.f) != null) {
                                        for (frt frtVar : list2) {
                                            if (frtVar != null) {
                                                mns createBuilder11 = foa.a.createBuilder();
                                                if (frtVar.a && (str23 = frtVar.b) != null) {
                                                    if (!createBuilder11.b.isMutable()) {
                                                        createBuilder11.o();
                                                    }
                                                    foa foaVar = (foa) createBuilder11.b;
                                                    foaVar.b |= 1;
                                                    foaVar.c = str23;
                                                }
                                                int i36 = frtVar.c;
                                                if (!createBuilder11.b.isMutable()) {
                                                    createBuilder11.o();
                                                }
                                                mnz mnzVar6 = createBuilder11.b;
                                                foa foaVar2 = (foa) mnzVar6;
                                                foaVar2.b |= 2;
                                                foaVar2.d = i36;
                                                boolean z16 = frtVar.d;
                                                if (!mnzVar6.isMutable()) {
                                                    createBuilder11.o();
                                                }
                                                mnz mnzVar7 = createBuilder11.b;
                                                foa foaVar3 = (foa) mnzVar7;
                                                foaVar3.b |= 4;
                                                foaVar3.e = z16;
                                                boolean z17 = frtVar.e;
                                                if (!mnzVar7.isMutable()) {
                                                    createBuilder11.o();
                                                }
                                                mnz mnzVar8 = createBuilder11.b;
                                                foa foaVar4 = (foa) mnzVar8;
                                                foaVar4.b |= 8;
                                                foaVar4.f = z17;
                                                boolean z18 = frtVar.f;
                                                if (!mnzVar8.isMutable()) {
                                                    createBuilder11.o();
                                                }
                                                mnz mnzVar9 = createBuilder11.b;
                                                foa foaVar5 = (foa) mnzVar9;
                                                foaVar5.b |= 16;
                                                foaVar5.g = z18;
                                                boolean z19 = frtVar.g;
                                                if (!mnzVar9.isMutable()) {
                                                    createBuilder11.o();
                                                }
                                                foa foaVar6 = (foa) createBuilder11.b;
                                                foaVar6.b |= 32;
                                                foaVar6.h = z19;
                                                foa foaVar7 = (foa) createBuilder11.m();
                                                if (!createBuilder10.b.isMutable()) {
                                                    createBuilder10.o();
                                                }
                                                fob fobVar4 = (fob) createBuilder10.b;
                                                foaVar7.getClass();
                                                moo mooVar3 = fobVar4.f;
                                                if (!mooVar3.c()) {
                                                    fobVar4.f = mnz.mutableCopy(mooVar3);
                                                }
                                                fobVar4.f.add(foaVar7);
                                            }
                                        }
                                    }
                                    fob fobVar5 = (fob) createBuilder10.m();
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    foc focVar7 = (foc) createBuilder.b;
                                    fobVar5.getClass();
                                    focVar7.d = fobVar5;
                                    focVar7.c = 12;
                                }
                                if (frvVar2.c && (str22 = frvVar2.d) != null) {
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    foc focVar8 = (foc) createBuilder.b;
                                    focVar8.b |= 1;
                                    focVar8.e = str22;
                                }
                                long j3 = frvVar2.e;
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                mnz mnzVar10 = createBuilder.b;
                                foc focVar9 = (foc) mnzVar10;
                                focVar9.b = 2 | focVar9.b;
                                focVar9.f = j3;
                                if (frvVar2.f && (i = frvVar2.i) != 0) {
                                    int i37 = i - 1;
                                    if (!mnzVar10.isMutable()) {
                                        createBuilder.o();
                                    }
                                    int E2 = a.E(i37);
                                    foc focVar10 = (foc) createBuilder.b;
                                    int i38 = E2 - 1;
                                    if (E2 != 0) {
                                        focVar10.g = i38;
                                        focVar10.b |= 4;
                                    } else {
                                        throw null;
                                    }
                                }
                                if (frvVar2.g && (fsfVar = frvVar2.h) != null) {
                                    foo aj = doz.aj(fsfVar);
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    foc focVar11 = (foc) createBuilder.b;
                                    aj.getClass();
                                    focVar11.h = aj;
                                    focVar11.b |= 8;
                                }
                                gcp gcpVar = gcp.this;
                                foc focVar12 = (foc) createBuilder.m();
                                gcpVar.b.b(j, str44, focVar12);
                                ((gdd) gcpVar.g.a()).a(gcpVar.d, focVar12);
                            }
                        }
                    });
                    return;
                }
            }
            ftcVar = ftcVar2;
            if (ftcVar != null) {
            }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return new Binder();
    }

    @Override // defpackage.gby
    public final void b(final int i, final Bitmap bitmap, final Bundle bundle) {
        final egy egyVar = new egy(this.d, msg.CONTENT_SUGGESTIONS_PROCESS_CONTEXT_IMAGE_CALL, null);
        lph lphVar = a;
        ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onProcessContextImage", 165, "ContentSuggestionsConnectorImpl.java")).K("processContextImage task %d for %s/%s", Integer.valueOf(i), doz.M(bundle), doz.K(bundle));
        if (!((fte) this.f.f()).a) {
            ((lpe) ((lpe) ((lpe) lphVar.f()).g(1, TimeUnit.SECONDS)).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onProcessContextImage", 171, "ContentSuggestionsConnectorImpl.java")).s("Overview is disabled in config.");
            egyVar.d();
        } else if (bundle == null) {
            egyVar.d();
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onProcessContextImage", 177, "ContentSuggestionsConnectorImpl.java")).s("ProcessContentImage extras is null");
        } else if (bitmap == null) {
            egyVar.d();
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onProcessContextImage", 182, "ContentSuggestionsConnectorImpl.java")).s("ProcessContentImage contextImage is null");
        } else {
            dwy.g(new Runnable() { // from class: gck
                @Override // java.lang.Runnable
                public final void run() {
                    gcp gcpVar = gcp.this;
                    boolean z = ((fte) gcpVar.f.f()).g;
                    int i2 = i;
                    Bitmap bitmap2 = bitmap;
                    Bundle bundle2 = bundle;
                    if (z) {
                        ((lpe) gcp.a.m().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "cacheBitmap", 934, "ContentSuggestionsConnectorImpl.java")).t("processContextImage in ScreenProcessor path found primary task %d", i2);
                        ((gdd) gcpVar.g.a()).b(i2, bitmap2, doz.L(bundle2), (Uri) bundle2.getParcelable("CONTEXT_IMAGE_BITMAP_URI_KEY"));
                        return;
                    }
                    synchronized (gcpVar) {
                        boolean h = gcpVar.h(i2);
                        egy egyVar2 = egyVar;
                        if (h) {
                            ((lpe) gcp.a.m().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onProcessContextImage", 197, "ContentSuggestionsConnectorImpl.java")).t("processContextImage: found primary task %d", i2);
                            gcpVar.g().a(bitmap2, doz.L(bundle2));
                            egyVar2.e();
                            return;
                        }
                        ((lpe) gcp.a.m().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onProcessContextImage", 204, "ContentSuggestionsConnectorImpl.java")).t("processContextImage: new primary task %d", i2);
                        gcg gcgVar = new gcg(i2, bitmap2, bundle2);
                        gcgVar.b();
                        gcpVar.j = gcgVar;
                        egyVar2.e();
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e0  */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Class<com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.InteractionContextParcelables$InteractionContext>, java.lang.Class] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // defpackage.gby
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Bundle bundle, final frd frdVar) {
        String str;
        String str2;
        fta ftaVar;
        String str3;
        int i;
        fsf Q;
        fsf fsfVar;
        frm frmVar;
        if (!((fte) this.f.f()).a) {
            ((lpe) ((lpe) a.l().g(1, TimeUnit.SECONDS)).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onClassifyContentSelections", 260, "ContentSuggestionsConnectorImpl.java")).s("Overview is disabled in config.");
        } else if (bundle == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onClassifyContentSelections", 264, "ContentSuggestionsConnectorImpl.java")).s("Classify content selections request is null");
        } else {
            ((lpe) a.m().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onClassifyContentSelections", 271, "ContentSuggestionsConnectorImpl.java")).s("Processing classify content request.");
            try {
                bundle.setClassLoader(ftb.class.getClassLoader());
                i = bundle.getInt("Version");
            } catch (Throwable th) {
                th = th;
                str = "onClassifyContentSelections";
            }
            if (doz.I(i)) {
                Bundle bundle2 = bundle.getBundle("InteractionContext");
                if (bundle2 == null) {
                    fsfVar = new fsf();
                } else {
                    fsfVar = new fsf(bundle2);
                }
                Bundle bundle3 = bundle.getBundle("Contents");
                if (bundle3 == null) {
                    frmVar = new frm();
                } else {
                    frmVar = new frm(bundle3);
                }
                ftaVar = new fta(bundle.getString("PackageName"), bundle.getString("ActivityName"), bundle.getInt("TaskId"), bundle.getLong("CaptureTimestampMs"), bundle.getBundle("AssistBundle"), frmVar, fsfVar, bundle.getInt("Version"));
                str3 = "onClassifyContentSelections";
            } else {
                if (!doz.J(bundle, fta.class.getClassLoader(), 3)) {
                    Log.e("ExtractionUtils", "Incorrect Version in ContentClassificationsBundle.createWithVersionCheck");
                } else {
                    ContentParcelables$Contents contentParcelables$Contents = (ContentParcelables$Contents) doz.H(bundle, "Contents", ContentParcelables$Contents.class);
                    if (contentParcelables$Contents != null) {
                        frm N = doz.N(contentParcelables$Contents);
                        str = InteractionContextParcelables$InteractionContext.class;
                        InteractionContextParcelables$InteractionContext interactionContextParcelables$InteractionContext = (InteractionContextParcelables$InteractionContext) doz.H(bundle, "InteractionContext", str);
                        try {
                            if (interactionContextParcelables$InteractionContext != null) {
                                str = "onClassifyContentSelections";
                                Q = doz.Q(interactionContextParcelables$InteractionContext);
                            } else {
                                Q = new fsf();
                                List list = N.e;
                                ftm.a(list);
                                if (!list.isEmpty()) {
                                    List list2 = N.e;
                                    ftm.a(list2);
                                    if (list2.get(0) != null) {
                                        List list3 = N.e;
                                        ftm.a(list3);
                                        frl frlVar = (frl) list3.get(0);
                                        ftm.a(frlVar);
                                        if (frlVar.d != null) {
                                            List list4 = N.e;
                                            ftm.a(list4);
                                            frl frlVar2 = (frl) list4.get(0);
                                            ftm.a(frlVar2);
                                            List list5 = frlVar2.d;
                                            ftm.a(list5);
                                            if (!list5.isEmpty()) {
                                                List list6 = N.e;
                                                ftm.a(list6);
                                                frl frlVar3 = (frl) list6.get(0);
                                                ftm.a(frlVar3);
                                                List list7 = frlVar3.d;
                                                ftm.a(list7);
                                                if (list7.get(0) != null) {
                                                    List list8 = N.e;
                                                    ftm.a(list8);
                                                    frl frlVar4 = (frl) list8.get(0);
                                                    ftm.a(frlVar4);
                                                    List list9 = frlVar4.d;
                                                    ftm.a(list9);
                                                    fro froVar = (fro) list9.get(0);
                                                    ftm.a(froVar);
                                                    Q.a(froVar.k);
                                                    str = "onClassifyContentSelections";
                                                    Q.a = N.c;
                                                    Q.p = true;
                                                }
                                            }
                                        }
                                    }
                                }
                                Q.a(1);
                                str = "onClassifyContentSelections";
                                Q.a = N.c;
                                Q.p = true;
                            }
                            ftaVar = new fta(bundle.getString("PackageName"), bundle.getString("ActivityName"), bundle.getInt("TaskId"), bundle.getLong("CaptureTimestampMs"), bundle.getBundle("AssistBundle"), N, Q, i);
                            str3 = str;
                        } catch (Throwable th2) {
                            th = th2;
                            Log.e("ExtractionUtils", "Could not unparcel ContentClassificationsBundle", th);
                            str2 = str;
                            ftaVar = null;
                            str3 = str2;
                            if (ftaVar != null) {
                            }
                        }
                    }
                }
                str2 = "onClassifyContentSelections";
                ftaVar = null;
                str3 = str2;
            }
            if (ftaVar != null) {
                this.c.b("Overview.onClassifyContentSelections.VersionMismatch");
                ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", str3, 276, "ContentSuggestionsConnectorImpl.java")).s("Failed to extract data from ClassifyContentSelections bundle due to version mismatch.");
                return;
            }
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "getEntitiesAsync", 505, "ContentSuggestionsConnectorImpl.java")).s("OverviewService.getEntitiesAsync");
            final frm frmVar2 = ftaVar.f;
            final String str4 = ftaVar.a;
            dwy.e(new Runnable() { // from class: gci
                @Override // java.lang.Runnable
                public final void run() {
                    mns createBuilder = fmz.a.createBuilder();
                    fmw fmwVar = fmw.a;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mnz mnzVar = createBuilder.b;
                    fmz fmzVar = (fmz) mnzVar;
                    fmwVar.getClass();
                    fmzVar.d = fmwVar;
                    fmzVar.c = 5;
                    if (!mnzVar.isMutable()) {
                        createBuilder.o();
                    }
                    frm frmVar3 = frmVar2;
                    String str5 = str4;
                    mnz mnzVar2 = createBuilder.b;
                    fmz fmzVar2 = (fmz) mnzVar2;
                    str5.getClass();
                    fmzVar2.b |= 8;
                    fmzVar2.g = str5;
                    String str6 = frmVar3.b;
                    if (!mnzVar2.isMutable()) {
                        createBuilder.o();
                    }
                    mnz mnzVar3 = createBuilder.b;
                    fmz fmzVar3 = (fmz) mnzVar3;
                    str6.getClass();
                    fmzVar3.b |= 2;
                    fmzVar3.e = str6;
                    long j = frmVar3.c;
                    if (!mnzVar3.isMutable()) {
                        createBuilder.o();
                    }
                    fmz fmzVar4 = (fmz) createBuilder.b;
                    fmzVar4.b |= 4;
                    fmzVar4.f = j;
                    fmz fmzVar5 = (fmz) createBuilder.m();
                }
            });
            final fsf fsfVar2 = ftaVar.g;
            final fon fonVar = new fon(doz.aj(fsfVar2));
            final int i2 = ftaVar.h;
            final long j = ftaVar.d;
            final Bundle bundle4 = ftaVar.e;
            final int i3 = ftaVar.c;
            final String str5 = ftaVar.b;
            dwy.g(new Runnable() { // from class: gcj
                @Override // java.lang.Runnable
                public final void run() {
                    gcp gcpVar = gcp.this;
                    boolean z = ((fte) gcpVar.f.f()).g;
                    int i4 = i2;
                    int i5 = i3;
                    Bundle bundle5 = bundle4;
                    frm frmVar3 = frmVar2;
                    frd frdVar2 = frdVar;
                    String str6 = str4;
                    String str7 = str5;
                    fon fonVar2 = fonVar;
                    if (z) {
                        fsf fsfVar3 = fsfVar2;
                        if (gcpVar.i(fsfVar3.q, fonVar2)) {
                            long j2 = j;
                            gbz gbzVar = new gbz();
                            gbzVar.d(str6);
                            gbzVar.b(str7);
                            gbzVar.e(i5);
                            gbzVar.e = Long.valueOf(j2);
                            gbzVar.c = gcpVar.f(bundle5);
                            gbzVar.c((fte) gcpVar.f.f());
                            gbzVar.g = Integer.valueOf(i4);
                            ((gdd) gcpVar.g.a()).c(doz.af(frmVar3), gbzVar.a(), doz.aj(fsfVar3), frdVar2);
                            return;
                        }
                    }
                    synchronized (gcpVar) {
                        if (!gcpVar.h(i5) && !fonVar2.b() && !fonVar2.c()) {
                            ((lpe) ((lpe) gcp.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "getEntitiesAsync", 550, "ContentSuggestionsConnectorImpl.java")).s("Passed in taskId does not match the <taskId, bitmap> pair");
                            return;
                        }
                        Bitmap bitmap = gcpVar.g().b;
                        egy egyVar = new egy(gcpVar.d, msg.OPERATION_CONTENT_SUGGESTIONS_CLASSIFY_CONTENT_CALL, null);
                        try {
                            fnk fnkVar = new fnk(doz.af(frmVar3));
                            fuk fukVar = gcpVar.e;
                            ComponentName componentName = new ComponentName(str6, str7);
                            gcpVar.f(bundle5);
                            fnv a2 = fukVar.a(componentName, bitmap, fnkVar, gcpVar.h.b().c);
                            frdVar2.b(doz.F(EntitiesData.create(doz.ab(a2.a), a2.b, a2.c), i4, false));
                            gcpVar.c.b(String.format("Overview.%s.Succeeded", "getEntities"));
                            egyVar.e();
                        } catch (RemoteException e) {
                            egyVar.b();
                            gcpVar.c.b(String.format("Overview.%s.RemoteException", "getEntities"));
                            ((lpe) ((lpe) ((lpe) gcp.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "getEntitiesAsyncInternal", (char) 876, "ContentSuggestionsConnectorImpl.java")).s("OverviewService#binder#getEntitiesAsync: remote failure.");
                        } catch (IOException e2) {
                            egyVar.f(5);
                            gcpVar.c.b("Overview.getEntities.IOException");
                            ((lpe) ((lpe) ((lpe) gcp.a.g()).i(e2)).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "getEntitiesAsyncInternal", (char) 872, "ContentSuggestionsConnectorImpl.java")).s("OverviewService#binder#getEntitiesAsync: IO Exception.");
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0620  */
    @Override // defpackage.gby
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Bundle bundle, frc frcVar) {
        ftb ftbVar;
        Boolean valueOf;
        fsi fsiVar;
        egy egyVar;
        boolean z;
        gcq gcqVar;
        fsi fsiVar2;
        long j;
        man manVar;
        Cfor cfor;
        fsi fsiVar3;
        fsf fsfVar;
        fsi fsiVar4;
        if (!((fte) this.f.f()).a) {
            ((lpe) ((lpe) a.l().g(1, TimeUnit.SECONDS)).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onSuggestContentSelections", 215, "ContentSuggestionsConnectorImpl.java")).s("Overview is disabled in config.");
        } else if (bundle == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onSuggestContentSelections", 219, "ContentSuggestionsConnectorImpl.java")).s("Suggest content selections request is null");
        } else {
            ((lpe) a.m().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onSuggestContentSelections", 226, "ContentSuggestionsConnectorImpl.java")).s("Processing suggest content request.");
            aag aagVar = null;
            try {
                bundle.setClassLoader(ftb.class.getClassLoader());
            } catch (Throwable th) {
                Log.e("ExtractionUtils", "Could not unparcel ContentSelectionBundle", th);
            }
            if (doz.I(bundle.getInt("Version"))) {
                Bundle bundle2 = bundle.getBundle("InteractionContext");
                if (bundle2 == null) {
                    fsfVar = null;
                } else {
                    fsfVar = new fsf(bundle2);
                }
                Bundle bundle3 = bundle.getBundle("ParsedViewHierarchy");
                if (bundle3 == null) {
                    fsiVar4 = null;
                } else {
                    fsiVar4 = new fsi(bundle3);
                }
                ftbVar = new ftb(bundle.getString("PackageName"), bundle.getString("ActivityName"), bundle.getInt("TaskId"), bundle.getLong("CaptureTimestampMs"), fsfVar, bundle.getBundle("AssistBundle"), fsiVar4, bundle.getInt("Version"));
            } else {
                if (!doz.J(bundle, ftb.class.getClassLoader(), 3)) {
                    Log.e("ExtractionUtils", "Incorrect Version in ContentSelectionBundle.createWithVersionCheck");
                } else {
                    InteractionContextParcelables$InteractionContext interactionContextParcelables$InteractionContext = (InteractionContextParcelables$InteractionContext) doz.H(bundle, "InteractionContext", InteractionContextParcelables$InteractionContext.class);
                    if (interactionContextParcelables$InteractionContext != null) {
                        fsf Q = doz.Q(interactionContextParcelables$InteractionContext);
                        ParserParcelables$ParsedViewHierarchy parserParcelables$ParsedViewHierarchy = (ParserParcelables$ParsedViewHierarchy) doz.H(bundle, "ParsedViewHierarchy", ParserParcelables$ParsedViewHierarchy.class);
                        if (parserParcelables$ParsedViewHierarchy == null) {
                            fsiVar3 = new fsi();
                        } else {
                            fsi fsiVar5 = new fsi();
                            fsiVar5.a = parserParcelables$ParsedViewHierarchy.acquisitionStartTime;
                            fsiVar5.b = parserParcelables$ParsedViewHierarchy.acquisitionEndTime;
                            fsiVar5.c = parserParcelables$ParsedViewHierarchy.isHomeActivity;
                            if (parserParcelables$ParsedViewHierarchy.windows != null) {
                                ArrayList arrayList = new ArrayList();
                                for (ParserParcelables$WindowNode parserParcelables$WindowNode : parserParcelables$ParsedViewHierarchy.windows) {
                                    fsk fskVar = new fsk();
                                    fskVar.a = parserParcelables$WindowNode.displayId;
                                    ParserParcelables$ViewNode parserParcelables$ViewNode = parserParcelables$WindowNode.rootViewNode;
                                    if (parserParcelables$ViewNode != null) {
                                        fskVar.g = doz.R(parserParcelables$ViewNode);
                                        fskVar.b = true;
                                    }
                                    fskVar.c = parserParcelables$WindowNode.left;
                                    fskVar.d = parserParcelables$WindowNode.top;
                                    fskVar.e = parserParcelables$WindowNode.width;
                                    fskVar.f = parserParcelables$WindowNode.height;
                                    arrayList.add(fskVar);
                                }
                                fsiVar5.e = arrayList;
                                fsiVar5.d = true;
                            }
                            fsiVar5.f = parserParcelables$ParsedViewHierarchy.hasKnownIssues;
                            String str = parserParcelables$ParsedViewHierarchy.packageName;
                            if (str != null) {
                                fsiVar5.h = str;
                                fsiVar5.g = true;
                            }
                            String str2 = parserParcelables$ParsedViewHierarchy.activityClassName;
                            if (str2 != null) {
                                fsiVar5.j = str2;
                                fsiVar5.i = true;
                            }
                            fsiVar3 = fsiVar5;
                        }
                        ftbVar = new ftb(bundle.getString("PackageName"), bundle.getString("ActivityName"), bundle.getInt("TaskId"), bundle.getLong("CaptureTimestampMs"), Q, bundle.getBundle("AssistBundle"), fsiVar3, bundle.getInt("Version"));
                    }
                }
                ftbVar = null;
            }
            if (ftbVar == null) {
                this.c.b("Overview.onSuggestContentSelections.VersionMismatch");
                ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onSuggestContentSelections", 231, "ContentSuggestionsConnectorImpl.java")).s("Failed to extract data from SuggestContentSelections bundle due to version mismatch.");
            } else if (ftbVar.e != null) {
                if (!bundle.containsKey("IsManagedProfile")) {
                    valueOf = null;
                } else {
                    valueOf = Boolean.valueOf(bundle.getBoolean("IsManagedProfile"));
                }
                UserHandle userHandle = (UserHandle) bundle.getParcelable("UserHandle");
                final String str3 = ftbVar.a;
                String str4 = ftbVar.b;
                int i = ftbVar.c;
                fsf fsfVar2 = ftbVar.e;
                long j2 = ftbVar.d;
                Bundle bundle4 = ftbVar.g;
                fsi fsiVar6 = ftbVar.f;
                int i2 = ftbVar.h;
                Bundle bundle5 = bundle4;
                egy egyVar2 = new egy(this.d, msg.OPERATION_CONTENT_SUGGESTIONS_SUGGEST_CONTENT_CALL, null);
                if (fsiVar6 != null && fsiVar6.e != null) {
                    fsiVar = fsiVar6;
                    bundle5 = null;
                } else {
                    fsiVar = null;
                }
                fon fonVar = new fon(doz.aj(fsfVar2));
                if (((fte) this.f.f()).g && i(fsfVar2.q, fonVar)) {
                    if (fsiVar != null) {
                        cfor = doz.ak(fsiVar);
                    } else {
                        cfor = null;
                    }
                    gbz gbzVar = new gbz();
                    gbzVar.d(str3);
                    gbzVar.b(str4);
                    gbzVar.e(i);
                    gbzVar.e = Long.valueOf(j2);
                    gbzVar.d = dor.ab("session_");
                    gbzVar.c = cfor;
                    gbzVar.b = null;
                    gbzVar.c((fte) this.f.f());
                    gbzVar.i = valueOf;
                    gbzVar.k = frcVar;
                    gbzVar.j = userHandle;
                    gbzVar.g = Integer.valueOf(i2);
                    ((gdd) this.g.a()).d(gbzVar.a(), doz.aj(fsfVar2), frcVar);
                    return;
                }
                synchronized (this) {
                    gcq gcqVar2 = this.i;
                    if (gcqVar2 != null && gcqVar2.c()) {
                        egyVar = egyVar2;
                        if (gcqVar2.f(i, str3, str4, frcVar, j2)) {
                            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentAsync", 437, "ContentSuggestionsConnectorImpl.java")).v("Duplicate request, updating ContentCallback in requestToken and returning.  %s", str3);
                            egyVar.a();
                            return;
                        }
                        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentAsync", 443, "ContentSuggestionsConnectorImpl.java")).v("Different request, updating requestToken. %s", str3);
                        j2 = j2;
                        this.i = gcq.i(i, new ComponentName(str3, str4), frcVar, j2);
                        hgz.aa(true);
                        if (fsfVar2 == null && (gcqVar = this.i) != null && gcqVar.c()) {
                            if (fsfVar2.k) {
                                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentSyncInternal", 627, "ContentSuggestionsConnectorImpl.java")).s("-- Copy paste is disallowed.");
                                return;
                            }
                            Locale locale = Locale.getDefault();
                            String[] strArr = efx.b;
                            int length = strArr.length;
                            int i3 = 0;
                            while (i3 < 10) {
                                if (new Locale(strArr[i3]).getLanguage().equals(locale.getLanguage())) {
                                    this.k.d();
                                    long j3 = j2;
                                    ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentSyncInternal", 643, "ContentSuggestionsConnectorImpl.java")).L(" -- Snapshot obtained @ %d ms for %s/%s taskId %d, ", Long.valueOf(j2), str3, str4, Integer.valueOf(i));
                                    final String ab = dor.ab("session_");
                                    long j4 = fsfVar2.a;
                                    if (j4 == 0) {
                                        String str5 = str3 + "_" + str4 + "_" + j3;
                                        String str6 = this.n;
                                        if (str6 == null || !str6.equals(str5)) {
                                            this.m = i;
                                            this.n = str5;
                                        }
                                        Bundle bundle6 = new Bundle();
                                        bundle6.putLong("screenSessionId", fsfVar2.a);
                                        fsv fsvVar = fsfVar2.c;
                                        if (fsvVar == null) {
                                            bundle6.putBundle("focusRect", null);
                                        } else {
                                            bundle6.putBundle("focusRect", fsvVar.a());
                                        }
                                        bundle6.putBoolean("expandFocusRect", fsfVar2.d);
                                        bundle6.putInt("focusRectExpandPx", fsfVar2.e);
                                        frm frmVar = fsfVar2.g;
                                        if (frmVar == null) {
                                            bundle6.putBundle("previousContents", null);
                                        } else {
                                            bundle6.putBundle("previousContents", frmVar.a());
                                        }
                                        bundle6.putBoolean("requestStats", fsfVar2.h);
                                        bundle6.putBoolean("requestDebugInfo", fsfVar2.i);
                                        bundle6.putBoolean("isRtlContent", fsfVar2.j);
                                        bundle6.putBoolean("disallowCopyPaste", fsfVar2.k);
                                        bundle6.putInt("versionCode", fsfVar2.l);
                                        List list = fsfVar2.n;
                                        if (list == null) {
                                            bundle6.putParcelableArrayList("interactionEvents", null);
                                            fsiVar2 = fsiVar;
                                        } else {
                                            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(list.size());
                                            Iterator it = fsfVar2.n.iterator();
                                            while (it.hasNext()) {
                                                fsg fsgVar = (fsg) it.next();
                                                if (fsgVar == null) {
                                                    arrayList2.add(aagVar);
                                                } else {
                                                    Bundle bundle7 = new Bundle();
                                                    Iterator it2 = it;
                                                    bundle7.putInt("action", fsgVar.a);
                                                    bundle7.putInt("actionButton", fsgVar.b);
                                                    bundle7.putInt("actionIndex", fsgVar.c);
                                                    bundle7.putInt("actionMasked", fsgVar.d);
                                                    bundle7.putInt("buttonState", fsgVar.e);
                                                    bundle7.putInt("deviceId", fsgVar.f);
                                                    fsi fsiVar7 = fsiVar;
                                                    bundle7.putLong("downTimeMs", fsgVar.g);
                                                    bundle7.putInt("edgeFlags", fsgVar.h);
                                                    bundle7.putInt("motionEventFlags", fsgVar.i);
                                                    bundle7.putFloat("orientation", fsgVar.j);
                                                    bundle7.putFloat("rawX", fsgVar.k);
                                                    bundle7.putFloat("rawY", fsgVar.l);
                                                    bundle7.putInt("source", fsgVar.m);
                                                    bundle7.putFloat("toolMajor", fsgVar.n);
                                                    bundle7.putFloat("toolMinor", fsgVar.o);
                                                    bundle7.putFloat("x", fsgVar.p);
                                                    bundle7.putFloat("y", fsgVar.q);
                                                    bundle7.putFloat("xPrecision", fsgVar.r);
                                                    bundle7.putFloat("yPrecision", fsgVar.s);
                                                    fsv fsvVar2 = fsgVar.u;
                                                    if (fsvVar2 == null) {
                                                        bundle7.putBundle("bitmapCropRect", null);
                                                    } else {
                                                        bundle7.putBundle("bitmapCropRect", fsvVar2.a());
                                                    }
                                                    bundle7.putFloat("bitmapScaleX", fsgVar.v);
                                                    bundle7.putFloat("bitmapScaleY", fsgVar.w);
                                                    bundle7.putLong("eventTimeMs", fsgVar.x);
                                                    arrayList2.add(bundle7);
                                                    it = it2;
                                                    fsiVar = fsiVar7;
                                                    aagVar = null;
                                                }
                                            }
                                            fsiVar2 = fsiVar;
                                            bundle6.putParcelableArrayList("interactionEvents", arrayList2);
                                        }
                                        int i4 = fsfVar2.q;
                                        if (i4 == 0) {
                                            bundle6.putBundle("interactionType", null);
                                        } else {
                                            bundle6.putBundle("interactionType", doz.az(i4));
                                        }
                                        bundle6.putBoolean("isPrimaryTask", fsfVar2.p);
                                        fsf fsfVar3 = new fsf(bundle6);
                                        long j5 = this.m;
                                        fsfVar3.a = j5;
                                        fsfVar2 = fsfVar3;
                                        j = j5;
                                    } else {
                                        fsiVar2 = fsiVar;
                                        j = j4;
                                    }
                                    this.b.a(new ComponentName(str3, str4), j, ab);
                                    final Bundle bundle8 = bundle5;
                                    final long j6 = j;
                                    dwy.e(new Runnable() { // from class: gcl
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z2;
                                            mns createBuilder = fmz.a.createBuilder();
                                            mns createBuilder2 = fmv.a.createBuilder();
                                            if (!createBuilder2.b.isMutable()) {
                                                createBuilder2.o();
                                            }
                                            if (bundle8 != null) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            fmv fmvVar = (fmv) createBuilder2.b;
                                            fmvVar.b |= 16;
                                            fmvVar.c = z2;
                                            fmv fmvVar2 = (fmv) createBuilder2.m();
                                            if (!createBuilder.b.isMutable()) {
                                                createBuilder.o();
                                            }
                                            mnz mnzVar = createBuilder.b;
                                            fmz fmzVar = (fmz) mnzVar;
                                            fmvVar2.getClass();
                                            fmzVar.d = fmvVar2;
                                            fmzVar.c = 3;
                                            if (!mnzVar.isMutable()) {
                                                createBuilder.o();
                                            }
                                            String str7 = str3;
                                            mnz mnzVar2 = createBuilder.b;
                                            fmz fmzVar2 = (fmz) mnzVar2;
                                            str7.getClass();
                                            fmzVar2.b |= 8;
                                            fmzVar2.g = str7;
                                            if (!mnzVar2.isMutable()) {
                                                createBuilder.o();
                                            }
                                            String str8 = ab;
                                            mnz mnzVar3 = createBuilder.b;
                                            fmz fmzVar3 = (fmz) mnzVar3;
                                            fmzVar3.b |= 2;
                                            fmzVar3.e = str8;
                                            if (!mnzVar3.isMutable()) {
                                                createBuilder.o();
                                            }
                                            long j7 = j6;
                                            fmz fmzVar4 = (fmz) createBuilder.b;
                                            fmzVar4.b |= 4;
                                            fmzVar4.f = j7;
                                            fmz fmzVar5 = (fmz) createBuilder.m();
                                        }
                                    });
                                    gcq gcqVar3 = this.i;
                                    if (gcqVar3 != null && gcqVar3.d(i, str3, str4)) {
                                        if (g().c(j3, i)) {
                                            manVar = mgb.I(null);
                                        } else {
                                            manVar = g().c;
                                        }
                                        mgb.Q(lxz.h(lxz.h(maf.q(manVar).r(100L, TimeUnit.MILLISECONDS, this.o), TimeoutException.class, new lzc() { // from class: gcm
                                            @Override // defpackage.lzc
                                            public final man a(Object obj) {
                                                if (r1 != 0) {
                                                    TimeoutException timeoutException = (TimeoutException) obj;
                                                    ((lpe) ((lpe) gcp.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentSyncInternal", 700, "ContentSuggestionsConnectorImpl.java")).s("Timed out waiting for Bitmap ContentInfo to be updated.");
                                                    return mgb.I(null);
                                                }
                                                CancellationException cancellationException = (CancellationException) obj;
                                                lph lphVar = gcp.a;
                                                return mgb.I(null);
                                            }
                                        }, this.o), CancellationException.class, new lzc() { // from class: gcm
                                            @Override // defpackage.lzc
                                            public final man a(Object obj) {
                                                if (r1 != 0) {
                                                    TimeoutException timeoutException = (TimeoutException) obj;
                                                    ((lpe) ((lpe) gcp.a.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentSyncInternal", 700, "ContentSuggestionsConnectorImpl.java")).s("Timed out waiting for Bitmap ContentInfo to be updated.");
                                                    return mgb.I(null);
                                                }
                                                CancellationException cancellationException = (CancellationException) obj;
                                                lph lphVar = gcp.a;
                                                return mgb.I(null);
                                            }
                                        }, this.o), new gco(this, j3, i, str3, str4, bundle5, fsiVar2, egyVar, ab, fsfVar2, i2), this.o);
                                        return;
                                    }
                                    return;
                                }
                                i3++;
                                j2 = j2;
                            }
                            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentSyncInternal", 632, "ContentSuggestionsConnectorImpl.java")).v("-- Locale is not supported. %s", Locale.getDefault());
                            return;
                        }
                        lpe lpeVar = (lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentSyncInternal", 618, "ContentSuggestionsConnectorImpl.java");
                        if (fsfVar2 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        lpeVar.J("-- Interaction context is null? %s / requestToken has callback? %s", z, this.i.c());
                    }
                    egyVar = egyVar2;
                    ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentAsync", 427, "ContentSuggestionsConnectorImpl.java")).v("New request, creating requestToken. %s", str3);
                    this.i = gcq.i(i, new ComponentName(str3, str4), frcVar, j2);
                    hgz.aa(true);
                    if (fsfVar2 == null) {
                    }
                    lpe lpeVar2 = (lpe) a.l().j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "extractContentSyncInternal", 618, "ContentSuggestionsConnectorImpl.java");
                    if (fsfVar2 != null) {
                    }
                    lpeVar2.J("-- Interaction context is null? %s / requestToken has callback? %s", z, this.i.c());
                }
            } else {
                ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "onSuggestContentSelections", 237, "ContentSuggestionsConnectorImpl.java")).s("InteractionContext is null");
            }
        }
    }

    @Override // defpackage.gby
    public final String e() {
        StringWriter stringWriter = new StringWriter();
        ((gdd) this.g.a()).e(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public final Cfor f(Bundle bundle) {
        AssistStructure a2;
        if (bundle != null && (a2 = this.l.a(bundle)) != null) {
            return this.l.b(a2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized gcg g() {
        gcg gcgVar;
        gcgVar = this.j;
        hgz.at(gcgVar);
        return gcgVar;
    }

    public final synchronized boolean h(int i) {
        gcg gcgVar = this.j;
        if (gcgVar != null) {
            if (gcgVar.a == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean i(int i, fon fonVar) {
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3 && i2 != 4) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            if (i2 != 9) {
                                if (i2 != 11) {
                                    ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "isScenarioEnabled", 490, "ContentSuggestionsConnectorImpl.java")).s("Scenario undefined.");
                                }
                                return true;
                            }
                            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "isScenarioEnabled", 482, "ContentSuggestionsConnectorImpl.java")).s("Processing Scenario OCR_SMART_REPLY.");
                        }
                        return true;
                    }
                    return ((fte) this.f.f()).h;
                } else if (!((fte) this.f.f()).b && !this.h.b().e && !((fte) this.f.f()).j) {
                    return false;
                } else {
                    return fonVar.a();
                }
            }
            return ((fte) this.f.f()).e;
        }
        ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl", "isScenarioEnabled", 487, "ContentSuggestionsConnectorImpl.java")).s("Scenario unknown.");
        return false;
    }
}
