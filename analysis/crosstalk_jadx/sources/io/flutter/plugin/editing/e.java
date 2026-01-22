package io.flutter.plugin.editing;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private CharSequence f10117a;

    /* renamed from: b  reason: collision with root package name */
    private CharSequence f10118b;

    /* renamed from: c  reason: collision with root package name */
    private int f10119c;

    /* renamed from: d  reason: collision with root package name */
    private int f10120d;

    /* renamed from: e  reason: collision with root package name */
    private int f10121e;

    /* renamed from: f  reason: collision with root package name */
    private int f10122f;

    /* renamed from: g  reason: collision with root package name */
    private int f10123g;

    /* renamed from: h  reason: collision with root package name */
    private int f10124h;

    public e(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        this.f10121e = i10;
        this.f10122f = i11;
        this.f10123g = i12;
        this.f10124h = i13;
        a(charSequence, "", -1, -1);
    }

    public e(CharSequence charSequence, int i10, int i11, CharSequence charSequence2, int i12, int i13, int i14, int i15) {
        this.f10121e = i12;
        this.f10122f = i13;
        this.f10123g = i14;
        this.f10124h = i15;
        a(charSequence, charSequence2.toString(), i10, i11);
    }

    private void a(CharSequence charSequence, CharSequence charSequence2, int i10, int i11) {
        this.f10117a = charSequence;
        this.f10118b = charSequence2;
        this.f10119c = i10;
        this.f10120d = i11;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oldText", this.f10117a.toString());
            jSONObject.put("deltaText", this.f10118b.toString());
            jSONObject.put("deltaStart", this.f10119c);
            jSONObject.put("deltaEnd", this.f10120d);
            jSONObject.put("selectionBase", this.f10121e);
            jSONObject.put("selectionExtent", this.f10122f);
            jSONObject.put("composingBase", this.f10123g);
            jSONObject.put("composingExtent", this.f10124h);
        } catch (JSONException e10) {
            r6.b.b("TextEditingDelta", "unable to create JSONObject: " + e10);
        }
        return jSONObject;
    }
}
