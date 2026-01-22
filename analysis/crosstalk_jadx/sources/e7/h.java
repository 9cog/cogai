package e7;

import f7.k;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public final f7.k f8427a;

    /* renamed from: b  reason: collision with root package name */
    private b f8428b;

    /* renamed from: c  reason: collision with root package name */
    public final k.c f8429c;

    /* loaded from: classes.dex */
    class a implements k.c {
        a() {
        }

        @Override // f7.k.c
        public void onMethodCall(f7.j jVar, k.d dVar) {
            if (h.this.f8428b == null) {
                return;
            }
            String str = jVar.f8863a;
            str.hashCode();
            if (!str.equals("Localization.getStringResource")) {
                dVar.notImplemented();
                return;
            }
            JSONObject jSONObject = (JSONObject) jVar.b();
            try {
                dVar.success(h.this.f8428b.a(jSONObject.getString("key"), jSONObject.has("locale") ? jSONObject.getString("locale") : null));
            } catch (JSONException e10) {
                dVar.error("error", e10.getMessage(), null);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        String a(String str, String str2);
    }

    public h(t6.a aVar) {
        a aVar2 = new a();
        this.f8429c = aVar2;
        f7.k kVar = new f7.k(aVar, "flutter/localization", f7.g.f8862a);
        this.f8427a = kVar;
        kVar.e(aVar2);
    }

    public void b(List<Locale> list) {
        r6.b.f("LocalizationChannel", "Sending Locales to Flutter.");
        ArrayList arrayList = new ArrayList();
        for (Locale locale : list) {
            r6.b.f("LocalizationChannel", "Locale (Language: " + locale.getLanguage() + ", Country: " + locale.getCountry() + ", Variant: " + locale.getVariant() + ")");
            arrayList.add(locale.getLanguage());
            arrayList.add(locale.getCountry());
            arrayList.add(locale.getScript());
            arrayList.add(locale.getVariant());
        }
        this.f8427a.c("setLocale", arrayList);
    }

    public void c(b bVar) {
        this.f8428b = bVar;
    }
}
