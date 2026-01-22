package defpackage;

import android.os.Parcel;
import android.view.textclassifier.SelectionEvent;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationSessionId;
import android.view.textclassifier.TextClassifierEvent;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: gox  reason: default package */
/* loaded from: classes.dex */
public final class gox implements gov {
    public static final /* synthetic */ int a = 0;
    private static final lph b = fmf.a;
    private final gri c;
    private final nzn d;

    public gox(gri griVar, nzn nznVar) {
        this.c = griVar;
        this.d = nznVar;
    }

    @Override // defpackage.gov
    public final void a(TextClassificationSessionId textClassificationSessionId, SelectionEvent selectionEvent) {
        String str;
        Parcel obtain;
        int i;
        int i2;
        TextClassificationContext textClassificationContext;
        nzn nznVar = this.d;
        synchronized (nznVar.c) {
            str = (String) ((LinkedHashMap) nznVar.b).get(selectionEvent.getResultId());
        }
        Object obj = null;
        if (str == null) {
            obtain = null;
        } else {
            Parcel obtain2 = Parcel.obtain();
            selectionEvent.writeToParcel(obtain2, 0);
            obtain2.setDataPosition(0);
            int readInt = obtain2.readInt();
            int readInt2 = obtain2.readInt();
            obtain2.recycle();
            obtain = Parcel.obtain();
            obtain.writeInt(readInt);
            obtain.writeInt(readInt2);
            obtain.writeInt(selectionEvent.getEventType());
            obtain.writeString(selectionEvent.getEntityType());
            if (selectionEvent.getWidgetVersion() != null) {
                i = 1;
            } else {
                i = 0;
            }
            obtain.writeInt(i);
            String widgetVersion = selectionEvent.getWidgetVersion();
            if (widgetVersion != null) {
                obtain.writeString(widgetVersion);
            }
            obtain.writeString(selectionEvent.getPackageName());
            obtain.writeString(selectionEvent.getWidgetType());
            obtain.writeInt(selectionEvent.getInvocationMethod());
            obtain.writeString(str);
            obtain.writeLong(selectionEvent.getEventTime());
            obtain.writeLong(selectionEvent.getDurationSinceSessionStart());
            obtain.writeLong(selectionEvent.getDurationSincePreviousEvent());
            obtain.writeInt(selectionEvent.getEventIndex());
            if (selectionEvent.getSessionId() != null) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            obtain.writeInt(i2);
            TextClassificationSessionId sessionId = selectionEvent.getSessionId();
            if (sessionId != null) {
                sessionId.writeToParcel(obtain, 0);
            }
            obtain.writeInt(selectionEvent.getStart());
            obtain.writeInt(selectionEvent.getEnd());
            obtain.writeInt(selectionEvent.getSmartStart());
            obtain.writeInt(selectionEvent.getSmartEnd());
        }
        if (obtain != null) {
            obtain.setDataPosition(0);
            selectionEvent = (SelectionEvent) SelectionEvent.CREATOR.createFromParcel(obtain);
            obtain.recycle();
        }
        if (selectionEvent.getPackageName() != null && selectionEvent.getWidgetType() != null) {
            textClassificationContext = new TextClassificationContext.Builder(selectionEvent.getPackageName(), selectionEvent.getWidgetType()).setWidgetVersion(selectionEvent.getWidgetVersion()).build();
        } else {
            textClassificationContext = null;
        }
        if (selectionEvent.getInvocationMethod() == 2) {
            obj = ((TextClassifierEvent.TextLinkifyEvent.Builder) ((TextClassifierEvent.TextLinkifyEvent.Builder) ((TextClassifierEvent.TextLinkifyEvent.Builder) ((TextClassifierEvent.TextLinkifyEvent.Builder) new TextClassifierEvent.TextLinkifyEvent.Builder(mic.j(selectionEvent.getEventType())).setEventContext(textClassificationContext)).setResultId(selectionEvent.getResultId())).setEventIndex(selectionEvent.getEventIndex())).setEntityTypes(selectionEvent.getEntityType())).build();
        } else if (selectionEvent.getInvocationMethod() == 1) {
            obj = ((TextClassifierEvent.TextSelectionEvent.Builder) ((TextClassifierEvent.TextSelectionEvent.Builder) ((TextClassifierEvent.TextSelectionEvent.Builder) ((TextClassifierEvent.TextSelectionEvent.Builder) new TextClassifierEvent.TextSelectionEvent.Builder(mic.j(selectionEvent.getEventType())).setEventContext(textClassificationContext)).setResultId(selectionEvent.getResultId())).setEventIndex(selectionEvent.getEventIndex())).setEntityTypes(selectionEvent.getEntityType())).setRelativeWordStartIndex(selectionEvent.getStart()).setRelativeWordEndIndex(selectionEvent.getEnd()).setRelativeSuggestedWordStartIndex(selectionEvent.getSmartStart()).setRelativeSuggestedWordEndIndex(selectionEvent.getSmartEnd()).build();
        }
        if (obj == null) {
            return;
        }
        b(textClassificationSessionId, obj);
    }

    @Override // defpackage.gov
    public final void b(final TextClassificationSessionId textClassificationSessionId, Object obj) {
        Optional empty;
        mhw mhrVar;
        final mhw mhwVar = null;
        if (obj != null) {
            if (obj instanceof TextClassifierEvent.TextSelectionEvent) {
                TextClassifierEvent.TextSelectionEvent textSelectionEvent = (TextClassifierEvent.TextSelectionEvent) obj;
                mhu mhuVar = new mhu(textSelectionEvent.getEventType());
                mic.i(textSelectionEvent, mhuVar);
                mhuVar.k = textSelectionEvent.getRelativeWordStartIndex();
                mhuVar.l = textSelectionEvent.getRelativeWordEndIndex();
                mhuVar.m = textSelectionEvent.getRelativeSuggestedWordStartIndex();
                mhuVar.n = textSelectionEvent.getRelativeSuggestedWordEndIndex();
                mhrVar = new mhv(mhuVar);
            } else if (obj instanceof TextClassifierEvent.TextLinkifyEvent) {
                TextClassifierEvent.TextLinkifyEvent textLinkifyEvent = (TextClassifierEvent.TextLinkifyEvent) obj;
                mhq mhqVar = new mhq(textLinkifyEvent.getEventType(), (char[]) null);
                mic.i(textLinkifyEvent, mhqVar);
                mhwVar = new mht(mhqVar);
            } else if (obj instanceof TextClassifierEvent.ConversationActionsEvent) {
                TextClassifierEvent.ConversationActionsEvent conversationActionsEvent = (TextClassifierEvent.ConversationActionsEvent) obj;
                mhq mhqVar2 = new mhq(conversationActionsEvent.getEventType());
                mic.i(conversationActionsEvent, mhqVar2);
                mhrVar = new mhr(mhqVar2);
            } else if (obj instanceof TextClassifierEvent.LanguageDetectionEvent) {
                TextClassifierEvent.LanguageDetectionEvent languageDetectionEvent = (TextClassifierEvent.LanguageDetectionEvent) obj;
                mhq mhqVar3 = new mhq(languageDetectionEvent.getEventType(), (byte[]) null);
                mic.i(languageDetectionEvent, mhqVar3);
                mhwVar = new mhs(mhqVar3);
            } else {
                mic.m("Unexpected event: ".concat(obj.toString()));
            }
            mhwVar = mhrVar;
        }
        if (mhwVar == null) {
            return;
        }
        try {
            empty = Optional.of(this.c.a());
        } catch (IOException | InterruptedException | ExecutionException e) {
            ((lpe) ((lpe) ((lpe) b.h()).i(e)).j("com/google/android/apps/miphone/aiai/textclassifier/logging/impl/TcLibEventProcessor", "getTextClassifierLib", 'A', "TcLibEventProcessor.java")).s("[TcLibEventProcessor]: Error loading tclib");
            empty = Optional.empty();
        }
        empty.ifPresent(new Consumer() { // from class: gow
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                mhp mhpVar;
                TextClassifierLib textClassifierLib = (TextClassifierLib) obj2;
                int i = gox.a;
                TextClassificationSessionId textClassificationSessionId2 = textClassificationSessionId;
                if (textClassificationSessionId2 == null) {
                    mhpVar = null;
                } else {
                    mhpVar = new mhp(textClassificationSessionId2.getValue());
                }
                textClassifierLib.k(mhpVar, mhwVar);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }
}
