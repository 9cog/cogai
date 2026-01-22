package k7;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k7.b;
import x6.a;
/* loaded from: classes.dex */
public class a implements x6.a, b.InterfaceC0162b {

    /* renamed from: e  reason: collision with root package name */
    private SharedPreferences f11215e;

    /* renamed from: f  reason: collision with root package name */
    private c0 f11216f;

    /* renamed from: k7.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0161a implements c0 {
        C0161a() {
        }

        @Override // k7.c0
        public String a(List<String> list) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                objectOutputStream.writeObject(list);
                objectOutputStream.flush();
                return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // k7.c0
        public List<String> b(String str) {
            try {
                return (List) new ObjectInputStream(new ByteArrayInputStream(Base64.decode(str, 0))).readObject();
            } catch (IOException | ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public a() {
        this(new C0161a());
    }

    a(c0 c0Var) {
        this.f11216f = c0Var;
    }

    private Map<String, Object> h(String str, Set<String> set) {
        Map<String, ?> all = this.f11215e.getAll();
        HashMap hashMap = new HashMap();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (set == null || set.contains(str2))) {
                hashMap.put(str2, j(str2, all.get(str2)));
            }
        }
        return hashMap;
    }

    private void i(f7.c cVar, Context context) {
        this.f11215e = context.getSharedPreferences("FlutterSharedPreferences", 0);
        try {
            k.j(cVar, this);
        } catch (Exception e10) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e10);
        }
    }

    private Object j(String str, Object obj) {
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
                return this.f11216f.b(str2.substring(40));
            }
            if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy")) {
                return new BigInteger(str2.substring(44), 36);
            }
            if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                return Double.valueOf(str2.substring(40));
            }
        } else if (obj instanceof Set) {
            ArrayList arrayList = new ArrayList((Set) obj);
            SharedPreferences.Editor remove = this.f11215e.edit().remove(str);
            remove.putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + this.f11216f.a(arrayList)).apply();
            return arrayList;
        }
        return obj;
    }

    @Override // k7.b.InterfaceC0162b
    public Map<String, Object> a(String str, List<String> list) {
        return h(str, list == null ? null : new HashSet(list));
    }

    @Override // k7.b.InterfaceC0162b
    public Boolean b(String str, List<String> list) {
        SharedPreferences.Editor edit = this.f11215e.edit();
        Map<String, ?> all = this.f11215e.getAll();
        ArrayList arrayList = new ArrayList();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (list == null || list.contains(str2))) {
                arrayList.add(str2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            edit.remove((String) it.next());
        }
        return Boolean.valueOf(edit.commit());
    }

    @Override // k7.b.InterfaceC0162b
    public Boolean c(String str, List<String> list) {
        SharedPreferences.Editor edit = this.f11215e.edit();
        return Boolean.valueOf(edit.putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + this.f11216f.a(list)).commit());
    }

    @Override // k7.b.InterfaceC0162b
    public Boolean d(String str, Long l10) {
        return Boolean.valueOf(this.f11215e.edit().putLong(str, l10.longValue()).commit());
    }

    @Override // k7.b.InterfaceC0162b
    public Boolean e(String str, String str2) {
        if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
            throw new RuntimeException("StorageError: This string cannot be stored as it clashes with special identifier prefixes");
        }
        return Boolean.valueOf(this.f11215e.edit().putString(str, str2).commit());
    }

    @Override // k7.b.InterfaceC0162b
    public Boolean f(String str, Boolean bool) {
        return Boolean.valueOf(this.f11215e.edit().putBoolean(str, bool.booleanValue()).commit());
    }

    @Override // k7.b.InterfaceC0162b
    public Boolean g(String str, Double d10) {
        String d11 = Double.toString(d10.doubleValue());
        SharedPreferences.Editor edit = this.f11215e.edit();
        return Boolean.valueOf(edit.putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d11).commit());
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b bVar) {
        i(bVar.b(), bVar.a());
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b bVar) {
        k.j(bVar.b(), null);
    }

    @Override // k7.b.InterfaceC0162b
    public Boolean remove(String str) {
        return Boolean.valueOf(this.f11215e.edit().remove(str).commit());
    }
}
