package defpackage;

import android.app.Person;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.icu.util.ULocale;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.textclassifier.ConversationAction;
import android.view.textclassifier.ConversationActions;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextLanguage;
import android.view.textclassifier.TextLinks;
import android.view.textclassifier.TextSelection;
import androidx.core.app.RemoteActionCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLibImpl;
import j$.time.TimeConversions;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: gou  reason: default package */
/* loaded from: classes.dex */
public final class gou implements gor {
    public static final /* synthetic */ int a = 0;
    private static final lph b = fmf.a;
    private final Context c;
    private boolean d = false;
    private mkd e = null;
    private final gri f;
    private final hdy g;
    private final mar h;
    private final ege i;

    public gou(Context context, gri griVar, hdy hdyVar, mar marVar, ege egeVar) {
        this.c = context;
        this.h = marVar;
        this.f = griVar;
        this.g = hdyVar;
        this.i = egeVar;
    }

    private final mkd h(boolean z) {
        boolean z2;
        if (z != this.d || this.e == null) {
            lpe lpeVar = (lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/tclib/impl/AiAiTextClassifierLibImpl", "getTextClassifier", 260, "AiAiTextClassifierLibImpl.java");
            boolean z3 = true;
            if (z != this.d) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.e != null) {
                z3 = false;
            }
            lpeVar.J("Initialize textClassifierLib, privileged changed = [%b], TC null = [%b]", z2, z3);
            this.d = z;
            f();
        }
        mkd mkdVar = this.e;
        if (mkdVar != null) {
            return mkdVar;
        }
        ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/tclib/impl/AiAiTextClassifierLibImpl", "getTextClassifier", 269, "AiAiTextClassifierLibImpl.java")).s("Fallback to TextClassifier.NO_OP");
        return mkd.b;
    }

    private final Optional i() {
        if (!((gnm) this.g.f()).J) {
            return Optional.empty();
        }
        return this.i.b().map(new Function() { // from class: got
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                lsf lsfVar = (lsf) obj;
                int i = gou.a;
                Location location = new Location("AiAiLocationTracker");
                location.setLatitude(lsfVar.a * 57.29577951308232d);
                location.setLongitude(lsfVar.b * 57.29577951308232d);
                return location;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }

    @Override // defpackage.gor
    public final ConversationActions a(bpc bpcVar, boolean z) {
        min a2;
        mio c;
        Object obj = bpcVar.d;
        if (obj == null) {
            ArrayList arrayList = new ArrayList();
            lgq lgqVar = bpcVar.a;
            int size = lgqVar.size();
            for (int i = 0; i < size; i++) {
                bpl bplVar = (bpl) lgqVar.get(i);
                Object obj2 = bplVar.f;
                if (obj2 == null) {
                    obj2 = new ConversationActions.Message.Builder(bplVar.c).setText(bplVar.b).setReferenceTime(TimeConversions.convert(bplVar.d)).setExtras(bplVar.e).build();
                }
                arrayList.add(obj2);
            }
            obj = new ConversationActions.Request.Builder(arrayList).setHints(bpcVar.b).setMaxSuggestions(bpcVar.c).build();
        }
        if (obj == null) {
            a2 = null;
        } else {
            final Context context = this.c;
            ConversationActions.Request request = (ConversationActions.Request) obj;
            mim mimVar = new mim((List) Collection.EL.stream(request.getConversation()).map(new Function() { // from class: mlc
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    ConversationActions.Message message = (ConversationActions.Message) obj3;
                    Person author = message.getAuthor();
                    tv tvVar = null;
                    IconCompat iconCompat = null;
                    if (author != null) {
                        tu tuVar = new tu();
                        tuVar.a = author.getName();
                        if (author.getIcon() != null) {
                            Context context2 = context;
                            Icon icon = author.getIcon();
                            wl.s(icon);
                            iconCompat = ta.I(context2, icon);
                        }
                        tuVar.b = iconCompat;
                        tuVar.c = author.getUri();
                        tuVar.d = author.getKey();
                        tuVar.e = author.isBot();
                        tuVar.f = author.isImportant();
                        tvVar = new tv(tuVar);
                    }
                    hgz.at(tvVar);
                    return mgb.v(tvVar, mic.B(TimeConversions.convert(message.getReferenceTime())), message.getText(), message.getExtras());
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toList()));
            mimVar.b = request.getHints();
            mimVar.b(request.getMaxSuggestions());
            mimVar.c = request.getExtras();
            mimVar.a = mic.A(request.getTypeConfig(), TextClassifierLibImpl.c);
            a2 = mimVar.a();
        }
        if (a2 == null) {
            ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/tclib/impl/AiAiTextClassifierLibImpl", "suggestConversationActions", 208, "AiAiTextClassifierLibImpl.java")).v("Failed to convert AiaiConversationActionsRequest [%s] to tclib.ConversationActions.Request", bpcVar);
            return null;
        }
        mkd h = h(z);
        if (h instanceof TextClassifierLib) {
            c = ((TextClassifierLib) h).c(a2);
        } else {
            c = h.c(a2);
        }
        if (c == null) {
            return null;
        }
        return new ConversationActions((List) Collection.EL.stream(c.a).map(new Function() { // from class: mlb
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj3) {
                mii miiVar = (mii) obj3;
                RemoteAction remoteAction = null;
                if (miiVar == null) {
                    return null;
                }
                ConversationAction.Builder builder = new ConversationAction.Builder(miiVar.a);
                RemoteActionCompat remoteActionCompat = miiVar.c;
                if (remoteActionCompat != null) {
                    remoteAction = remoteActionCompat.a();
                }
                return builder.setAction(remoteAction).setConfidenceScore(miiVar.d).setTextReply(miiVar.b).setExtras(miiVar.e).build();
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toList()), c.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0113  */
    @Override // defpackage.gor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TextClassification b(bpn bpnVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        mjz mjzVar;
        SpannableString spannableString;
        Uri parse;
        String scheme;
        String lowerCase;
        mka a2;
        CharSequence charSequence = bpnVar.a;
        if (charSequence != null && charSequence.toString().equals("58a75026d0684bce7a6e0c48ad22bc6c")) {
            ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/tclib/impl/AiAiTextClassifierLibImpl", "classifyText", 129, "AiAiTextClassifierLibImpl.java")).s("[AiAiTextClassifierLibImpl]: Handling a GTS case.");
            return new TextClassification.Builder().setEntityType("gts", 1.0f).build();
        }
        Object obj = bpnVar.f;
        if (obj == null) {
            obj = new TextClassification.Request.Builder(bpnVar.a, bpnVar.b, bpnVar.c).setDefaultLocales(bpnVar.d).setReferenceTime(TimeConversions.convert(bpnVar.e)).setExtras(bpnVar.g).build();
        }
        if (obj == null) {
            mjzVar = null;
        } else {
            TextClassification.Request request = (TextClassification.Request) obj;
            CharSequence text = request.getText();
            boolean z5 = true;
            if (text != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int startIndex = request.getStartIndex();
            int endIndex = request.getEndIndex();
            hgz.aa(z2);
            if (startIndex >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            hgz.aa(z3);
            if (endIndex <= text.length()) {
                z4 = true;
            } else {
                z4 = false;
            }
            hgz.aa(z4);
            if (endIndex <= startIndex) {
                z5 = false;
            }
            hgz.aa(z5);
            Long B = mic.B(TimeConversions.convert(request.getReferenceTime()));
            uu z6 = mic.z(request.getDefaultLocales());
            Bundle extras = request.getExtras();
            try {
                parse = Uri.parse(text.subSequence(startIndex, endIndex).toString());
                scheme = parse.getScheme();
                if (scheme == null) {
                    lowerCase = null;
                } else {
                    lowerCase = scheme.toLowerCase(Locale.ROOT);
                }
            } catch (Exception e) {
                Log.e("TextClassification", "Error fixing uri scheme", e);
            }
            if (lowerCase != null && !scheme.equals(lowerCase)) {
                String uri = parse.buildUpon().scheme(lowerCase).build().toString();
                if (uri.length() == endIndex - startIndex) {
                    spannableString = new SpannableString(new SpannableStringBuilder(text).replace(startIndex, endIndex, (CharSequence) uri));
                    if (extras != null) {
                        extras.deepCopy();
                    }
                    mjzVar = new mjz(spannableString, startIndex, endIndex, z6, B);
                }
            }
            spannableString = text;
            if (extras != null) {
            }
            mjzVar = new mjz(spannableString, startIndex, endIndex, z6, B);
        }
        if (mjzVar == null) {
            ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/tclib/impl/AiAiTextClassifierLibImpl", "classifyText", 141, "AiAiTextClassifierLibImpl.java")).v("Failed to convert AiaiTextClassificationRequest [%s] to tclib.TextClassification.Request", bpnVar);
            return null;
        }
        mkd h = h(z);
        if (h instanceof TextClassifierLib) {
            hdy hdyVar = this.g;
            kzi kziVar = kyi.a;
            boolean z7 = ((gnm) hdyVar.f()).I;
            Optional i = i();
            if (i.isPresent()) {
                kziVar = kzi.g((Location) i.get());
            }
            a2 = ((TextClassifierLib) h).l(new mjx(mjzVar, kziVar, z7));
        } else {
            a2 = h.a(mjzVar);
        }
        return mic.C(a2);
    }

    @Override // defpackage.gor
    public final TextLanguage c(bpr bprVar, boolean z) {
        mkd h = h(z);
        if (!(h instanceof TextClassifierLib)) {
            return null;
        }
        mku h2 = ((TextClassifierLib) h).h(new mkt(bprVar.a));
        TextLanguage.Builder builder = new TextLanguage.Builder();
        for (int i = 0; i < h2.b(); i++) {
            builder.putLocale(ULocale.forLocale(h2.c(i)), h2.a(i));
        }
        return builder.build();
    }

    @Override // defpackage.gor
    public final TextLinks d(bpx bpxVar, boolean z) {
        mpe mpeVar;
        mkw b2;
        TextClassifier.EntityConfig build;
        Object obj = bpxVar.d;
        if (obj == null) {
            TextLinks.Request.Builder defaultLocales = new TextLinks.Request.Builder(bpxVar.a).setDefaultLocales(bpxVar.c);
            bpj bpjVar = bpxVar.b;
            if (bpjVar == null) {
                build = null;
            } else {
                TextClassifier.EntityConfig.Builder includeTypesFromTextClassifier = new TextClassifier.EntityConfig.Builder().includeTypesFromTextClassifier(bpjVar.e);
                lgh lghVar = bpjVar.c;
                if (lghVar != null && !lghVar.isEmpty()) {
                    includeTypesFromTextClassifier.setIncludedTypes(lghVar);
                }
                lgh lghVar2 = bpjVar.d;
                if (lghVar2 != null && !lghVar2.isEmpty()) {
                    includeTypesFromTextClassifier.setExcludedTypes(lghVar2);
                }
                lgh lghVar3 = bpjVar.b;
                if (lghVar3 != null && !lghVar3.isEmpty()) {
                    includeTypesFromTextClassifier.setHints(lghVar3);
                }
                build = includeTypesFromTextClassifier.build();
            }
            if (build != null) {
                defaultLocales.setEntityConfig(build);
            }
            defaultLocales.setExtras(bpxVar.e);
            obj = defaultLocales.build();
        }
        if (obj == null) {
            mpeVar = null;
        } else {
            TextLinks.Request request = (TextLinks.Request) obj;
            CharSequence text = request.getText();
            hgz.at(text);
            uu z2 = mic.z(request.getDefaultLocales());
            mkc A = mic.A(request.getEntityConfig(), TextClassifierLibImpl.a);
            Bundle extras = request.getExtras();
            if (extras == null) {
                extras = Bundle.EMPTY;
            }
            mpeVar = new mpe(text, z2, A, extras);
        }
        if (mpeVar == null) {
            ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/tclib/impl/AiAiTextClassifierLibImpl", "generateLinks", 174, "AiAiTextClassifierLibImpl.java")).v("Failed to convert AiaiTextLinksRequest [%s] to tclib.TextLinks.Request", bpxVar);
            return null;
        }
        mkd h = h(z);
        if (h instanceof TextClassifierLib) {
            hdy hdyVar = this.g;
            kzi kziVar = kyi.a;
            boolean z3 = ((gnm) hdyVar.f()).I;
            Optional i = i();
            if (i.isPresent()) {
                kziVar = kzi.g((Location) i.get());
            }
            b2 = ((TextClassifierLib) h).i(new mjw(mpeVar, kziVar, z3));
        } else {
            b2 = h.b(mpeVar);
        }
        TextLinks.Builder builder = new TextLinks.Builder((String) b2.a);
        for (mkv mkvVar : b2.b) {
            int i2 = mkvVar.b;
            int i3 = mkvVar.c;
            int size = mkvVar.a.b().size();
            pt ptVar = new pt();
            for (int i4 = 0; i4 < size; i4++) {
                String str = (String) mkvVar.a.b().get(i4);
                ptVar.put(str, Float.valueOf(mkvVar.a.a(str)));
            }
            builder.addLink(i2, i3, ptVar);
        }
        builder.setExtras(b2.c.deepCopy());
        return builder.build();
    }

    @Override // defpackage.gor
    public final TextSelection e(bqa bqaVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        mkx mkxVar;
        mky d;
        Object obj = bqaVar.g;
        if (obj == null) {
            TextSelection.Request.Builder extras = new TextSelection.Request.Builder(bqaVar.a, bqaVar.b, bqaVar.c).setDefaultLocales(bqaVar.d).setExtras(bqaVar.h);
            int i = us.a;
            Boolean bool = bqaVar.f;
            if (bool != null) {
                extras.setIncludeTextClassification(bool.booleanValue());
            }
            obj = extras.build();
        }
        if (obj == null) {
            mkxVar = null;
        } else {
            TextClassificationContext textClassificationContext = bqaVar.j;
            TextSelection.Request request = (TextSelection.Request) obj;
            CharSequence text = request.getText();
            boolean z5 = true;
            if (text != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int startIndex = request.getStartIndex();
            int endIndex = request.getEndIndex();
            hgz.aa(z2);
            if (startIndex >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            hgz.aa(z3);
            if (endIndex <= text.length()) {
                z4 = true;
            } else {
                z4 = false;
            }
            hgz.aa(z4);
            if (endIndex <= startIndex) {
                z5 = false;
            }
            hgz.aa(z5);
            uu z6 = mic.z(request.getDefaultLocales());
            Bundle extras2 = request.getExtras();
            int i2 = us.a;
            boolean shouldIncludeTextClassification = request.shouldIncludeTextClassification();
            if (extras2 != null) {
                extras2.deepCopy();
            }
            mkxVar = new mkx(text, startIndex, endIndex, z6, shouldIncludeTextClassification, textClassificationContext);
        }
        if (mkxVar == null) {
            ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/tclib/impl/AiAiTextClassifierLibImpl", "suggestSelection", 99, "AiAiTextClassifierLibImpl.java")).v("Failed to convert AiaiTextSelectionRequest [%s] to tclib.TextSelection.Request", bqaVar);
            return null;
        }
        mkd h = h(z);
        if (h instanceof TextClassifierLib) {
            hdy hdyVar = this.g;
            kzi kziVar = kyi.a;
            boolean z7 = ((gnm) hdyVar.f()).I;
            Optional i3 = i();
            if (i3.isPresent()) {
                kziVar = kzi.g((Location) i3.get());
            }
            d = ((TextClassifierLib) h).j(new mjx(mkxVar, kziVar, z7));
        } else {
            d = h.d(mkxVar);
        }
        TextSelection.Builder builder = new TextSelection.Builder(d.a, d.b);
        int size = d.c.b().size();
        for (int i4 = 0; i4 < size; i4++) {
            String str = (String) d.c.b().get(i4);
            builder.setEntityType(str, d.c.a(str));
        }
        builder.setId(d.d);
        builder.setExtras(d.f.deepCopy());
        int i5 = us.a;
        builder.setTextClassification(mic.C(d.e));
        return builder.build();
    }

    public final void f() {
        try {
            this.e = this.f.a();
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) b.h()).i(e)).j("com/google/android/apps/miphone/aiai/textclassifier/impl/tclib/impl/AiAiTextClassifierLibImpl", "initializeTextClassifierBlocking", (char) 278, "AiAiTextClassifierLibImpl.java")).s("Error loading text classifier models. Using no-op text classifier instead");
        } catch (InterruptedException | ExecutionException e2) {
            ((lpe) ((lpe) ((lpe) b.h()).i(e2)).j("com/google/android/apps/miphone/aiai/textclassifier/impl/tclib/impl/AiAiTextClassifierLibImpl", "initializeTextClassifierBlocking", (char) 281, "AiAiTextClassifierLibImpl.java")).s("Error loading text classifier, timeout on initialization. Using no-op text classifier instead");
        }
    }

    public final void g() {
        this.h.execute(new Runnable() { // from class: gos
            @Override // java.lang.Runnable
            public final void run() {
                gou.this.f();
            }
        });
    }
}
