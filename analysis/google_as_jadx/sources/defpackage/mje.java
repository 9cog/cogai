package defpackage;

import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: mje  reason: default package */
/* loaded from: classes.dex */
public final class mje implements mjf {
    public final kza a;
    private final lab b;
    private final lab c;

    public mje(kza kzaVar, lab labVar, lab labVar2) {
        this.a = kzaVar;
        this.b = labVar;
        this.c = labVar2;
    }

    @Override // defpackage.mjf
    public final kzi a() {
        return (kzi) this.c.a();
    }

    @Override // defpackage.mjf
    public final String b(final CharSequence charSequence) {
        return (String) ((kzi) this.b.a()).a(new kza() { // from class: mjd
            @Override // defpackage.kza
            public final Object a(Object obj) {
                Float f = (Float) obj;
                if (f.floatValue() >= 0.0f && f.floatValue() <= 1.0f) {
                    CharSequence charSequence2 = charSequence;
                    mje mjeVar = mje.this;
                    Object a = mjeVar.a.a(new mkt(charSequence2));
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    while (true) {
                        mku mkuVar = (mku) a;
                        if (i >= mkuVar.b() || mkuVar.a(i) < f.floatValue()) {
                            break;
                        }
                        arrayList.add(mkuVar.c(i).getLanguage());
                        i++;
                    }
                    return TextUtils.join(",", arrayList);
                }
                Objects.toString(f);
                Log.w("LangIdLanguageDetector", "[detectLanguageTagsFromText] unexpected threshold is found: ".concat(String.valueOf(f)));
                return "";
            }
        }).c("");
    }
}
