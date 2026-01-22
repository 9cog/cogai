package defpackage;

import android.graphics.Rect;
import android.text.TextUtils;
import j$.util.Collection;
import java.util.List;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: hao  reason: default package */
/* loaded from: classes.dex */
public final class hao {
    public static final lph a = flh.a;
    private static final Integer h = 1740;
    public final bra b;
    public final bqq c;
    public final Rect d;
    public final mfj e;
    public int f;
    public final icq g;
    private final mfp i;
    private final mfk j;

    public hao(bra braVar, icq icqVar, bqq bqqVar, Rect rect, mfp mfpVar, mfk mfkVar) {
        this.b = braVar;
        this.g = icqVar;
        this.c = bqqVar;
        this.d = rect;
        this.i = mfpVar;
        this.j = mfkVar;
        mfj mfjVar = mfj.SINGLE_VIEW;
        int width = rect.width();
        Integer num = h;
        num.intValue();
        if (width >= 1740) {
            int height = rect.height();
            num.intValue();
            if (height >= 1740) {
                mfjVar = mfj.SPLIT_VIEW;
            }
        }
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "getConversationViewType", 496, "ViewTypeAnalyzer.java")).G("[ViewTypeAnalyzer] ConversationViewType: %s for rect: %s", mfjVar, rect);
        this.e = mfjVar;
    }

    public static final hak d(List list) {
        return new hak(false, (lgy) Collection.EL.stream(list).collect(led.a(new hah(2), new hah(3))));
    }

    public final lgy a(java.util.Collection collection) {
        return (lgy) Collection.EL.stream(collection).collect(led.a(new hah(2), new hai(this, 0)));
    }

    public final mft b(hal halVar) {
        int i;
        if ((this.j.b & 1) != 0) {
            float centerX = halVar.e.centerX();
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 && this.i.v) {
                centerX = this.d.width() - centerX;
            }
            int width = this.d.width();
            int i2 = this.f + ((int) ((width - i) * this.j.c));
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "getMessageViewType", 267, "ViewTypeAnalyzer.java")).w("[ViewTypeAnalyzer] messageCenterX: %f, dividerLine: %d", centerX, i2);
            if (centerX <= i2) {
                return mft.RECEIVED_MESSAGE_TEXT;
            }
            return mft.SENT_MESSAGE_TEXT;
        }
        ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "getMessageViewType", 255, "ViewTypeAnalyzer.java")).s("Heuristic hints not set for sent/received message detection.");
        return mft.RECEIVED_MESSAGE_TEXT;
    }

    public final hal c(hdg hdgVar) {
        int i;
        int round = Math.round(hdgVar.b.a());
        List h2 = this.g.h(hdgVar);
        int size = h2.size() - 1;
        int i2 = 0;
        int i3 = -1;
        while (true) {
            if (i2 <= size) {
                hdg hdgVar2 = (hdg) h2.get(i2);
                if (grx.d(hdgVar2) >= this.d.width()) {
                    i = i2;
                    break;
                }
                if (this.e == mfj.SPLIT_VIEW) {
                    i3 = hdgVar2.b.e();
                    int q = hdgVar2.b.q() + i3;
                    if ((i3 + q) / 2 < this.d.width() / 2) {
                        i3 = q;
                    }
                }
                i2++;
            } else {
                i = -1;
                break;
            }
        }
        return new hal(hdgVar, (hdg) h2.get(size), i3, size, i, round, grx.u(this.g, hdgVar));
    }
}
