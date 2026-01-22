package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: chy  reason: default package */
/* loaded from: classes.dex */
public final class chy {
    public static int c;
    public Object a;
    public final Object b;

    public chy(ajj ajjVar) {
        this.b = ajjVar;
    }

    public final int a(chu chuVar) {
        chq j = chuVar.j();
        chq chqVar = chq.TRANSCRIPTION;
        if (j == chqVar) {
            this.a = chqVar;
            return 2;
        }
        chq j2 = chuVar.j();
        chq chqVar2 = chq.SONG_EVENT;
        if (j2 == chqVar2) {
            ((chx) this.b).d();
            this.a = chq.SONG_EVENT;
            return 2;
        } else if (chuVar.j() == chq.SOUND_EVENT) {
            Object obj = this.a;
            if (obj != null && obj == chqVar2 && ((chj) chuVar).a.equals(chz.MUSIC)) {
                chx chxVar = (chx) this.b;
                if (!chxVar.e()) {
                    chxVar.b();
                    return 3;
                }
            }
            this.a = chq.SOUND_EVENT;
            return 2;
        } else {
            this.a = chuVar.j();
            return 2;
        }
    }

    public final Bundle b(String str) {
        Bundle bundle;
        ajj ajjVar = (ajj) this.b;
        if (ajjVar.e) {
            Bundle bundle2 = ajjVar.d;
            if (bundle2 == null) {
                return null;
            }
            if (bundle2.containsKey(str)) {
                if (bundle2.containsKey(str)) {
                    bundle = bundle2.getBundle(str);
                    if (bundle == null) {
                        throw new IllegalStateException(a.am(str, "The saved state value associated with the key '", "' is either null or not of the expected type. This might happen if the value was saved with a different type or if the saved state has been modified unexpectedly."));
                    }
                } else {
                    throw new IllegalArgumentException(a.am(str, "No saved state was found associated with the key '", "'."));
                }
            } else {
                bundle = null;
            }
            ajh.a(bundle2);
            bundle2.remove(str);
            if (bundle2.isEmpty()) {
                ajjVar.d = null;
                return bundle;
            }
            return bundle;
        }
        throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
    }

    public final void c(String str, aje ajeVar) {
        ogo.e(ajeVar, "provider");
        ogo.e(ajeVar, "provider");
        Object obj = this.b;
        synchronized (((ajj) obj).g) {
            if (!((ajj) obj).b.containsKey(str)) {
                ((ajj) obj).b.put(str, ajeVar);
            } else {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
        }
    }

    public final void d(Class cls) {
        if (((ajj) this.b).f) {
            Object obj = this.a;
            if (obj == null) {
                obj = new ajb(this);
            }
            this.a = obj;
            try {
                cls.getDeclaredConstructor(null);
                Object obj2 = this.a;
                if (obj2 != null) {
                    String name = cls.getName();
                    ogo.d(name, "getName(...)");
                    ogo.e(name, "className");
                    ((ajb) obj2).a.add(name);
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
            }
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    public final aje e() {
        aje ajeVar;
        Object obj = this.b;
        synchronized (((ajj) obj).g) {
            Iterator it = ((ajj) obj).b.entrySet().iterator();
            do {
                ajeVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                aje ajeVar2 = (aje) entry.getValue();
                if (true == ogo.i((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    ajeVar = ajeVar2;
                    continue;
                }
            } while (ajeVar == null);
        }
        return ajeVar;
    }

    public final void f(int i) {
        View decorView = ((Window) this.a).getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void g(int i) {
        View decorView = ((Window) this.a).getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    public final long h(ru ruVar, long j) {
        sc scVar = ruVar.d;
        if (scVar instanceof ry) {
            return j;
        }
        int size = ruVar.j.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            rs rsVar = (rs) ruVar.j.get(i);
            if (rsVar instanceof ru) {
                ru ruVar2 = (ru) rsVar;
                if (ruVar2.d != scVar) {
                    j2 = Math.min(j2, h(ruVar2, ruVar2.e + j));
                }
            }
        }
        if (ruVar == scVar.i) {
            long a = j - scVar.a();
            return Math.min(Math.min(j2, h(scVar.h, a)), a - scVar.h.e);
        }
        return j2;
    }

    public final long i(ru ruVar, long j) {
        sc scVar = ruVar.d;
        if (scVar instanceof ry) {
            return j;
        }
        int size = ruVar.j.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            rs rsVar = (rs) ruVar.j.get(i);
            if (rsVar instanceof ru) {
                ru ruVar2 = (ru) rsVar;
                if (ruVar2.d != scVar) {
                    j2 = Math.max(j2, i(ruVar2, ruVar2.e + j));
                }
            }
        }
        if (ruVar == scVar.h) {
            long a = j + scVar.a();
            return Math.max(Math.max(j2, i(scVar.i, a)), a - scVar.i.e);
        }
        return j2;
    }

    public chy(bkc bkcVar) {
        this.b = bkcVar;
    }

    public chy(byte[] bArr) {
    }

    public chy() {
        this.b = new chx(30);
    }

    public chy(sc scVar) {
        this.a = null;
        this.b = new ArrayList();
        c++;
        this.a = scVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public chy(Window window) {
        this((byte[]) null);
        WindowInsetsController insetsController = window.getInsetsController();
        new qa();
        this.b = insetsController;
        this.a = window;
    }
}
