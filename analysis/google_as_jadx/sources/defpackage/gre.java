package defpackage;

import android.app.RemoteAction;
import android.icu.util.ULocale;
import android.service.textclassifier.TextClassifierService;
import android.view.textclassifier.ConversationAction;
import android.view.textclassifier.ConversationActions;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextLanguage;
import android.view.textclassifier.TextLinks;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: gre  reason: default package */
/* loaded from: classes.dex */
final class gre implements TextClassifierService.Callback {
    final /* synthetic */ TextClassifierService.Callback a;
    private final /* synthetic */ int b;

    public gre(TextClassifierService.Callback callback, int i) {
        this.b = i;
        this.a = callback;
    }

    public final void onFailure(CharSequence charSequence) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                TextClassifierService.Callback callback = this.a;
                if (i != 2) {
                    callback.onFailure(charSequence);
                    return;
                } else {
                    callback.onFailure(charSequence);
                    return;
                }
            }
            this.a.onFailure(charSequence);
            return;
        }
        this.a.onFailure(charSequence);
    }

    public final /* synthetic */ void onSuccess(Object obj) {
        String str;
        String str2;
        int i = this.b;
        int i2 = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    bpt bptVar = (bpt) obj;
                    TextLanguage.Builder builder = new TextLanguage.Builder();
                    lgq lgqVar = bptVar.b;
                    int i3 = ((lmc) lgqVar).c;
                    while (i2 < i3) {
                        bpg bpgVar = (bpg) lgqVar.get(i2);
                        builder.putLocale(new ULocale(bpgVar.a), bpgVar.b);
                        i2++;
                    }
                    this.a.onSuccess(builder.setId(bptVar.a).setExtras(bptVar.c).build());
                    return;
                }
                bpe bpeVar = (bpe) obj;
                ArrayList arrayList = new ArrayList();
                lgq lgqVar2 = bpeVar.a;
                int i4 = ((lmc) lgqVar2).c;
                while (i2 < i4) {
                    bpb bpbVar = (bpb) lgqVar2.get(i2);
                    ConversationAction.Builder builder2 = new ConversationAction.Builder(bpbVar.a);
                    builder2.setAction(bpbVar.c).setConfidenceScore(bpbVar.d).setExtras(bpbVar.e).setTextReply(bpbVar.b);
                    arrayList.add(builder2.build());
                    i2++;
                }
                this.a.onSuccess(new ConversationActions(arrayList, bpeVar.b));
                return;
            }
            bpp bppVar = (bpp) obj;
            TextClassification.Builder id = new TextClassification.Builder().setText((String) Optional.ofNullable(bppVar.a).map(new Function() { // from class: grf
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    int i5 = r1;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    int i5 = r1;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            return Float.valueOf(((bpg) obj2).b);
                        }
                        return ((CharSequence) obj2).toString();
                    }
                    bpg bpgVar2 = (bpg) obj2;
                    if (bpgVar2.a.equals("entity")) {
                        return gkb.h(bpgVar2);
                    }
                    return bpgVar2.a;
                }

                public final /* synthetic */ Function compose(Function function) {
                    int i5 = r1;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
            }).orElse(null)).setId(bppVar.e);
            lgq lgqVar3 = bppVar.d;
            int i5 = ((lmc) lgqVar3).c;
            for (int i6 = 0; i6 < i5; i6++) {
                bpg bpgVar2 = (bpg) lgqVar3.get(i6);
                if (bpgVar2.a.equals("entity")) {
                    str2 = gkb.h(bpgVar2);
                } else {
                    str2 = bpgVar2.a;
                }
                id.setEntityType(str2, bpgVar2.b);
            }
            lgq lgqVar4 = bppVar.c;
            int size = lgqVar4.size();
            while (i2 < size) {
                id.addAction((RemoteAction) lgqVar4.get(i2));
                i2++;
            }
            id.setExtras(bppVar.b);
            this.a.onSuccess(id.build());
            return;
        }
        bpy bpyVar = (bpy) obj;
        CharSequence charSequence = bpyVar.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = "";
        }
        TextLinks.Builder builder3 = new TextLinks.Builder(str);
        lgq lgqVar5 = bpyVar.b;
        int size2 = lgqVar5.size();
        for (int i7 = 0; i7 < size2; i7++) {
            bpv bpvVar = (bpv) lgqVar5.get(i7);
            builder3.addLink(bpvVar.a, bpvVar.b, (Map) Collection.EL.stream(bpvVar.c).collect(Collectors.toMap(new Function() { // from class: grf
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    int i52 = r1;
                    if (i52 != 0) {
                        if (i52 != 1) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    int i52 = r1;
                    if (i52 != 0) {
                        if (i52 != 1) {
                            return Float.valueOf(((bpg) obj2).b);
                        }
                        return ((CharSequence) obj2).toString();
                    }
                    bpg bpgVar22 = (bpg) obj2;
                    if (bpgVar22.a.equals("entity")) {
                        return gkb.h(bpgVar22);
                    }
                    return bpgVar22.a;
                }

                public final /* synthetic */ Function compose(Function function) {
                    int i52 = r1;
                    if (i52 != 0) {
                        if (i52 != 1) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
            }, new Function() { // from class: grf
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    int i52 = r1;
                    if (i52 != 0) {
                        if (i52 != 1) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    int i52 = r1;
                    if (i52 != 0) {
                        if (i52 != 1) {
                            return Float.valueOf(((bpg) obj2).b);
                        }
                        return ((CharSequence) obj2).toString();
                    }
                    bpg bpgVar22 = (bpg) obj2;
                    if (bpgVar22.a.equals("entity")) {
                        return gkb.h(bpgVar22);
                    }
                    return bpgVar22.a;
                }

                public final /* synthetic */ Function compose(Function function) {
                    int i52 = r1;
                    if (i52 != 0) {
                        if (i52 != 1) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
            })));
        }
        this.a.onSuccess(builder3.build());
    }
}
