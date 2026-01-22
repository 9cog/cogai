package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.view.textclassifier.ConversationAction;
import android.view.textclassifier.ConversationActions;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextLinks;
import android.view.textclassifier.TextSelection;
import androidx.core.app.RemoteActionCompat;
import j$.time.TimeConversions;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: mjm  reason: default package */
/* loaded from: classes.dex */
final class mjm extends mkd {
    private final TextClassifier a;

    public mjm(Context context, TextClassifier textClassifier) {
        hgz.at(textClassifier);
        this.a = textClassifier;
        if (mjh.a == null) {
            mjh.a = new mjh(new mjg(context.getApplicationContext()));
        }
    }

    @Override // defpackage.mkd
    public final mka a(mjz mjzVar) {
        e();
        TextClassification classifyText = this.a.classifyText(new TextClassification.Request.Builder(mjzVar.a, mjzVar.b, mjzVar.c).setDefaultLocales(mgb.t(mjzVar.d)).setReferenceTime(TimeConversions.convert(mgb.u(mjzVar.e))).build());
        int i = mka.g;
        hgz.at(classifyText);
        mjy mjyVar = new mjy();
        mjyVar.d(classifyText.getText());
        mjyVar.a = classifyText.getId();
        int entityCount = classifyText.getEntityCount();
        for (int i2 = 0; i2 < entityCount; i2++) {
            String entity = classifyText.getEntity(i2);
            mjyVar.c(entity, classifyText.getConfidenceScore(entity));
        }
        for (RemoteAction remoteAction : classifyText.getActions()) {
            mjyVar.b(RemoteActionCompat.b(remoteAction));
        }
        return mjyVar.a();
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.CharSequence, java.lang.Object] */
    @Override // defpackage.mkd
    public final mkw b(mpe mpeVar) {
        e();
        TextLinks generateLinks = this.a.generateLinks(new TextLinks.Request.Builder(mpeVar.b).setDefaultLocales(mgb.t((uu) mpeVar.c)).setEntityConfig(((mkc) mpeVar.d).a()).build());
        int i = mkw.d;
        hgz.at(generateLinks);
        ?? r10 = mpeVar.b;
        hgz.at(r10);
        Collection<TextLinks.TextLink> links = generateLinks.getLinks();
        String charSequence = r10.toString();
        hgz.at(charSequence);
        ArrayList arrayList = new ArrayList();
        for (TextLinks.TextLink textLink : links) {
            int start = textLink.getStart();
            int end = textLink.getEnd();
            hgz.at(textLink);
            int entityCount = textLink.getEntityCount();
            pt ptVar = new pt(entityCount);
            for (int i2 = 0; i2 < entityCount; i2++) {
                String entity = textLink.getEntity(i2);
                ptVar.put(entity, Float.valueOf(textLink.getConfidenceScore(entity)));
            }
            mgb.q(start, end, ptVar, arrayList);
        }
        return mgb.p(charSequence, arrayList, null);
    }

    @Override // defpackage.mkd
    public final mio c(min minVar) {
        e();
        ConversationActions.Request.Builder typeConfig = new ConversationActions.Request.Builder((List) Collection.EL.stream(minVar.a).map(new Function() { // from class: mil
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                if (r1 != 0) {
                    ConversationAction conversationAction = (ConversationAction) obj;
                    RemoteActionCompat remoteActionCompat = null;
                    if (conversationAction == null) {
                        return null;
                    }
                    String type = conversationAction.getType();
                    hgz.at(type);
                    if (conversationAction.getAction() != null) {
                        remoteActionCompat = RemoteActionCompat.b(conversationAction.getAction());
                    }
                    return mgb.w(type, remoteActionCompat, conversationAction.getTextReply(), conversationAction.getConfidenceScore(), conversationAction.getExtras(), null);
                }
                mik mikVar = (mik) obj;
                return new ConversationActions.Message.Builder(a.k(mikVar.c)).setText(mikVar.e).setReferenceTime(TimeConversions.convert(mgb.u(mikVar.d))).setExtras(mikVar.f).build();
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toList())).setHints(minVar.d).setExtras(minVar.e).setTypeConfig(minVar.b.a());
        int i = minVar.c;
        if (i >= 0) {
            typeConfig.setMaxSuggestions(i);
        }
        ConversationActions suggestConversationActions = this.a.suggestConversationActions(typeConfig.build());
        if (suggestConversationActions == null) {
            return null;
        }
        mij a = mio.a((List) Collection.EL.stream(suggestConversationActions.getConversationActions()).map(new Function() { // from class: mil
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                if (r1 != 0) {
                    ConversationAction conversationAction = (ConversationAction) obj;
                    RemoteActionCompat remoteActionCompat = null;
                    if (conversationAction == null) {
                        return null;
                    }
                    String type = conversationAction.getType();
                    hgz.at(type);
                    if (conversationAction.getAction() != null) {
                        remoteActionCompat = RemoteActionCompat.b(conversationAction.getAction());
                    }
                    return mgb.w(type, remoteActionCompat, conversationAction.getTextReply(), conversationAction.getConfidenceScore(), conversationAction.getExtras(), null);
                }
                mik mikVar = (mik) obj;
                return new ConversationActions.Message.Builder(a.k(mikVar.c)).setText(mikVar.e).setReferenceTime(TimeConversions.convert(mgb.u(mikVar.d))).setExtras(mikVar.f).build();
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toList()));
        a.b = suggestConversationActions.getId();
        return a.a();
    }

    @Override // defpackage.mkd
    public final mky d(mkx mkxVar) {
        boolean z;
        e();
        TextSelection suggestSelection = this.a.suggestSelection(new TextSelection.Request.Builder(mkxVar.a, mkxVar.b, mkxVar.c).setDefaultLocales(mgb.t(mkxVar.d)).build());
        hgz.at(suggestSelection);
        int selectionStartIndex = suggestSelection.getSelectionStartIndex();
        int selectionEndIndex = suggestSelection.getSelectionEndIndex();
        pt ptVar = new pt();
        boolean z2 = true;
        if (selectionStartIndex >= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.aa(z);
        if (selectionEndIndex <= selectionStartIndex) {
            z2 = false;
        }
        hgz.aa(z2);
        String id = suggestSelection.getId();
        int entityCount = suggestSelection.getEntityCount();
        for (int i = 0; i < entityCount; i++) {
            String entity = suggestSelection.getEntity(i);
            mgb.o(entity, suggestSelection.getConfidenceScore(entity), ptVar);
        }
        return mgb.n(selectionStartIndex, selectionEndIndex, ptVar, id, null, null);
    }
}
