package defpackage;

import android.os.Bundle;
import android.speech.RecognitionPart;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: jvb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jvb implements Function {
    private final /* synthetic */ int a;

    public /* synthetic */ jvb(int i) {
        this.a = i;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return Function$CC.$default$andThen(this, function);
            }
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                jtq jtqVar = (jtq) obj;
                RecognitionPart.Builder builder = new RecognitionPart.Builder((String) jtqVar.c.get(jtqVar.c.size() - 1));
                if (jtqVar.c.size() == 2) {
                    builder.setFormattedText((String) jtqVar.c.get(0));
                }
                if ((jtqVar.b & 1) != 0) {
                    builder.setTimestampMillis(jtqVar.d);
                }
                if ((jtqVar.b & 2) != 0) {
                    int B = a.B(jtqVar.e);
                    if (B == 0) {
                        B = 1;
                    }
                    int i3 = B - 1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                i2 = 3;
                                if (i3 != 3) {
                                    i2 = 4;
                                    if (i3 != 4) {
                                        i2 = 5;
                                    }
                                }
                            } else {
                                i2 = 2;
                            }
                        }
                    } else {
                        i2 = 0;
                    }
                    builder.setConfidenceLevel(i2);
                }
                return builder.build();
            }
            mxq mxqVar = (mxq) obj;
            return new jss(mxqVar.b, mxqVar.c, new ArrayList(mxqVar.d));
        }
        Stream map = Collection.EL.stream(((mxr) obj).c).map(new jvb(1));
        int i4 = lgq.d;
        int i5 = jsv.b;
        jsv jsvVar = new jsv((lgq) map.collect(led.a));
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("alternative_spans", (ArrayList) Collection.EL.stream(jsvVar.a).map(new Function() { // from class: jst
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                jss jssVar = (jss) obj2;
                Bundle bundle2 = new Bundle();
                bundle2.putInt("start", jssVar.a);
                bundle2.putInt("end", jssVar.b);
                bundle2.putStringArrayList("alternatives", jssVar.c);
                return bundle2;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toCollection(new Supplier() { // from class: jsu
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ArrayList();
            }
        })));
        return bundle;
    }

    public final /* synthetic */ Function compose(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
