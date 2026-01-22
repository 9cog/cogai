package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.as.R;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: djl  reason: default package */
/* loaded from: classes.dex */
public final class djl extends kp implements crc {
    private static final lph i = flc.a;
    public Typeface f;
    public float h;
    private final Context j;
    public int g = Integer.MIN_VALUE;
    final List d = new ArrayList();
    public final Map e = new HashMap();

    public djl(Context context) {
        this.j = context;
        this.f = dor.c(context);
        this.h = dor.b(context, null);
    }

    private final void w(djh djhVar, final int i2) {
        djhVar.e.ifPresent(new Consumer() { // from class: djj
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                djl.this.e.put(Long.valueOf(((Instant) obj).toEpochMilli()), Integer.valueOf(i2));
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.kp
    public final int b() {
        return this.d.size();
    }

    @Override // defpackage.kp
    public final /* bridge */ /* synthetic */ lk e(ViewGroup viewGroup, int i2) {
        ((lpe) ((lpe) i.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionsDisplayComponentsAdapter", "onCreateViewHolder", 51, "CallCaptionsDisplayComponentsAdapter.java")).E("CallCaptionsDisplayComponentsAdapter::onCreateViewHolder(%s), viewType: %s", viewGroup, i2);
        return new dji(LayoutInflater.from(this.j).inflate(R.layout.call_item, viewGroup, false), this.j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int f(djh djhVar) {
        this.d.add(djhVar);
        int b = b() - 1;
        w(djhVar, b);
        this.a.b(b, 1);
        return b;
    }

    @Override // defpackage.kp
    public final /* synthetic */ void h(lk lkVar, int i2) {
        boolean z;
        int i3;
        String str;
        dji djiVar = (dji) lkVar;
        if (i2 < this.d.size()) {
            z = true;
        } else {
            z = false;
        }
        hgz.aa(z);
        djh djhVar = (djh) this.d.get(i2);
        TextView textView = djiVar.s;
        CharSequence charSequence = djhVar.a;
        float f = this.h;
        Typeface typeface = this.f;
        int i4 = this.g;
        textView.setText(charSequence);
        djiVar.s.setGravity(djhVar.c);
        djiVar.s.setTextSize(0, f);
        djiVar.s.setTypeface(typeface);
        djiVar.s.setTextColor(i4);
        if (djhVar.d.isPresent()) {
            csx csxVar = djiVar.t;
            CharSequence charSequence2 = djhVar.a;
            Optional optional = djhVar.b;
            int intValue = ((Integer) djhVar.d.get()).intValue();
            Object obj = csxVar.a;
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence2;
            String charSequence3 = spannableStringBuilder.subSequence(0, spannableStringBuilder.length()).toString();
            chq[] values = chq.values();
            int length = values.length;
            int i5 = 0;
            while (true) {
                if (i5 < length) {
                    Context context = (Context) obj;
                    String f2 = djp.f(context, values[i5], optional);
                    if (laa.a(f2)) {
                        str = "";
                    } else {
                        str = djp.e(context) + f2 + djp.d(context);
                    }
                    if (!str.isEmpty() && charSequence3.startsWith(str)) {
                        i3 = str.length();
                        break;
                    }
                    i5++;
                } else {
                    i3 = 0;
                    break;
                }
            }
            CharSequence subSequence = spannableStringBuilder.subSequence(i3, spannableStringBuilder.length());
            int i6 = -1;
            int length2 = (subSequence.length() * intValue) / 100;
            if (length2 < subSequence.length() - 1) {
                while (true) {
                    if (length2 < 0) {
                        break;
                    }
                    char charAt = subSequence.charAt(length2);
                    char charAt2 = subSequence.charAt(length2 + 1);
                    if (Character.isAlphabetic(charAt) && !Character.isAlphabetic(charAt2) && charAt2 != '\'') {
                        i6 = length2;
                        break;
                    }
                    length2--;
                }
            } else {
                i6 = (-1) + subSequence.length();
            }
            ((TextView) csxVar.b).setTextColor(ws.o(i4));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), 0, i3 + i6 + 1, 33);
            ((TextView) csxVar.b).setText(charSequence2, TextView.BufferType.SPANNABLE);
        }
    }

    @Override // defpackage.crc
    public final void l(chq chqVar, Instant instant, final int i2) {
        final Integer num = (Integer) this.e.get(Long.valueOf(instant.toEpochMilli()));
        if (num != null) {
            dor.a(new Runnable() { // from class: djk
                @Override // java.lang.Runnable
                public final void run() {
                    Integer num2 = num;
                    djl djlVar = djl.this;
                    int intValue = num2.intValue();
                    djg djgVar = new djg((djh) djlVar.d.get(num2.intValue()));
                    djgVar.c(Optional.of(Integer.valueOf(i2)));
                    djlVar.v(intValue, djgVar.a());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void v(int i2, djh djhVar) {
        if (i2 >= 0 && i2 < this.d.size()) {
            this.d.set(i2, djhVar);
            w(djhVar, i2);
            p(i2);
            return;
        }
        ((lpe) ((lpe) i.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionsDisplayComponentsAdapter", "updateItem", 99, "CallCaptionsDisplayComponentsAdapter.java")).t("updateItem(): Tried to update an out of bounds index (%d), ignoring", i2);
    }
}
