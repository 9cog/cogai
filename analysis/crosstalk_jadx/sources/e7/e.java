package e7;

import android.view.KeyEvent;
import e7.e;
import f7.a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public final f7.a<Object> f8414a;

    /* loaded from: classes.dex */
    public interface a {
        void a(boolean z9);
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final KeyEvent f8415a;

        /* renamed from: b  reason: collision with root package name */
        public final Character f8416b;

        public b(KeyEvent keyEvent, Character ch) {
            this.f8415a = keyEvent;
            this.f8416b = ch;
        }
    }

    public e(f7.c cVar) {
        this.f8414a = new f7.a<>(cVar, "flutter/keyevent", f7.f.f8861a);
    }

    private static a.e<Object> b(final a aVar) {
        return new a.e() { // from class: e7.d
            @Override // f7.a.e
            public final void a(Object obj) {
                e.d(e.a.this, obj);
            }
        };
    }

    private Map<String, Object> c(b bVar, boolean z9) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", z9 ? "keyup" : "keydown");
        hashMap.put("keymap", "android");
        hashMap.put("flags", Integer.valueOf(bVar.f8415a.getFlags()));
        hashMap.put("plainCodePoint", Integer.valueOf(bVar.f8415a.getUnicodeChar(0)));
        hashMap.put("codePoint", Integer.valueOf(bVar.f8415a.getUnicodeChar()));
        hashMap.put("keyCode", Integer.valueOf(bVar.f8415a.getKeyCode()));
        hashMap.put("scanCode", Integer.valueOf(bVar.f8415a.getScanCode()));
        hashMap.put("metaState", Integer.valueOf(bVar.f8415a.getMetaState()));
        Character ch = bVar.f8416b;
        if (ch != null) {
            hashMap.put("character", ch.toString());
        }
        hashMap.put("source", Integer.valueOf(bVar.f8415a.getSource()));
        hashMap.put("deviceId", Integer.valueOf(bVar.f8415a.getDeviceId()));
        hashMap.put("repeatCount", Integer.valueOf(bVar.f8415a.getRepeatCount()));
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(a aVar, Object obj) {
        boolean z9 = false;
        if (obj != null) {
            try {
                z9 = ((JSONObject) obj).getBoolean("handled");
            } catch (JSONException e10) {
                r6.b.b("KeyEventChannel", "Unable to unpack JSON message: " + e10);
            }
        }
        aVar.a(z9);
    }

    public void e(b bVar, boolean z9, a aVar) {
        this.f8414a.d(c(bVar, z9), b(aVar));
    }
}
