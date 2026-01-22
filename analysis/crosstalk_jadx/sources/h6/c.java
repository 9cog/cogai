package h6;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import f7.d;
import f7.k;
import f7.n;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.g;
import org.json.JSONArray;
import org.json.JSONObject;
import p7.j;
import p7.m;
import x6.a;
/* loaded from: classes.dex */
public final class c implements x6.a, y6.a, k.c, d.InterfaceC0126d, n {

    /* renamed from: e  reason: collision with root package name */
    private JSONArray f9614e;

    /* renamed from: f  reason: collision with root package name */
    private JSONArray f9615f;

    /* renamed from: g  reason: collision with root package name */
    private d.b f9616g;

    /* renamed from: h  reason: collision with root package name */
    private y6.c f9617h;

    /* renamed from: i  reason: collision with root package name */
    private Context f9618i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes.dex */
    public static final class a {
        private static final /* synthetic */ s7.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final C0135a Companion;
        private final String value;
        public static final a IMAGE = new a("IMAGE", 0, "image");
        public static final a VIDEO = new a("VIDEO", 1, "video");
        public static final a TEXT = new a("TEXT", 2, "text");
        public static final a FILE = new a("FILE", 3, "file");
        public static final a URL = new a("URL", 4, "url");

        /* renamed from: h6.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0135a {
            private C0135a() {
            }

            public /* synthetic */ C0135a(g gVar) {
                this();
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
                if (r6 == true) goto L20;
             */
            /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final a a(String str) {
                boolean z9;
                boolean z10;
                boolean p10;
                boolean p11;
                boolean p12;
                boolean z11 = true;
                if (str != null) {
                    p12 = h8.n.p(str, "image", false, 2, null);
                    if (p12) {
                        z9 = true;
                        if (!z9) {
                            return a.IMAGE;
                        }
                        if (str != null) {
                            p11 = h8.n.p(str, "video", false, 2, null);
                            if (p11) {
                                z10 = true;
                                if (z10) {
                                    if (str != null) {
                                        p10 = h8.n.p(str, "text", false, 2, null);
                                    }
                                    z11 = false;
                                    return z11 ? a.TEXT : a.FILE;
                                }
                                return a.VIDEO;
                            }
                        }
                        z10 = false;
                        if (z10) {
                        }
                    }
                }
                z9 = false;
                if (!z9) {
                }
            }
        }

        static {
            a[] g10 = g();
            $VALUES = g10;
            $ENTRIES = s7.b.a(g10);
            Companion = new C0135a(null);
        }

        private a(String str, int i10, String str2) {
            this.value = str2;
        }

        private static final /* synthetic */ a[] g() {
            return new a[]{IMAGE, VIDEO, TEXT, FILE, URL};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final String i() {
            return this.value;
        }
    }

    private final JSONArray c(Intent intent) {
        String action;
        Parcelable parcelable;
        List b10;
        JSONObject h10;
        List b11;
        String str;
        Object n10;
        if (intent == null || (action = intent.getAction()) == null) {
            return null;
        }
        int hashCode = action.hashCode();
        if (hashCode == -1173264947) {
            if (action.equals("android.intent.action.SEND")) {
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelable = (Parcelable) intent.getParcelableExtra("android.intent.extra.STREAM", Uri.class);
                } else {
                    Parcelable parcelableExtra = intent.getParcelableExtra("android.intent.extra.STREAM");
                    if (!(parcelableExtra instanceof Uri)) {
                        parcelableExtra = null;
                    }
                    parcelable = (Uri) parcelableExtra;
                }
                JSONObject h11 = h((Uri) parcelable, intent.getStringExtra("android.intent.extra.TEXT"), intent.getType());
                if (h11 != null) {
                    b10 = m.b(h11);
                    return new JSONArray((Collection) b10);
                }
                return null;
            }
            return null;
        } else if (hashCode == -1173171990) {
            if (action.equals("android.intent.action.VIEW") && (h10 = h(intent.getData(), null, intent.getType())) != null) {
                b11 = m.b(h10);
                return new JSONArray((Collection) b11);
            }
            return null;
        } else if (hashCode == -58484670 && action.equals("android.intent.action.SEND_MULTIPLE")) {
            ArrayList parcelableArrayListExtra = Build.VERSION.SDK_INT >= 33 ? intent.getParcelableArrayListExtra("android.intent.extra.STREAM", Uri.class) : intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
            String[] stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.MIME_TYPES");
            if (parcelableArrayListExtra != null) {
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                for (Object obj : parcelableArrayListExtra) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        p7.n.h();
                    }
                    Uri uri = (Uri) obj;
                    if (stringArrayExtra != null) {
                        n10 = j.n(stringArrayExtra, i10);
                        str = (String) n10;
                    } else {
                        str = null;
                    }
                    JSONObject h12 = h(uri, null, str);
                    if (h12 != null) {
                        arrayList.add(h12);
                    }
                    i10 = i11;
                }
                return new JSONArray((Collection) arrayList);
            }
            return null;
        } else {
            return null;
        }
    }

    private final o7.j<String, Long> e(String str, a aVar) {
        Bitmap scaledFrameAtTime;
        if (aVar != a.VIDEO) {
            return new o7.j<>(null, null);
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
        Long f10 = extractMetadata != null ? h8.m.f(extractMetadata) : null;
        scaledFrameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(-1L, 2, 360, 360);
        mediaMetadataRetriever.release();
        if (scaledFrameAtTime == null) {
            return new o7.j<>(null, null);
        }
        Context context = this.f9618i;
        if (context == null) {
            kotlin.jvm.internal.k.o("applicationContext");
            context = null;
        }
        File file = new File(context.getCacheDir(), new File(str).getName() + ".png");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            scaledFrameAtTime.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            w7.b.a(fileOutputStream, null);
            scaledFrameAtTime.recycle();
            return new o7.j<>(file.getPath(), f10);
        } finally {
        }
    }

    private final void f(Intent intent, boolean z9) {
        List b10;
        if (intent.getType() != null && (kotlin.jvm.internal.k.a(intent.getAction(), "android.intent.action.VIEW") || kotlin.jvm.internal.k.a(intent.getAction(), "android.intent.action.SEND") || kotlin.jvm.internal.k.a(intent.getAction(), "android.intent.action.SEND_MULTIPLE"))) {
            JSONArray c10 = c(intent);
            if (z9) {
                this.f9614e = c10;
            }
            this.f9615f = c10;
            d.b bVar = this.f9616g;
            if (bVar != null) {
                bVar.success(c10 != null ? c10.toString() : null);
            }
        } else if (kotlin.jvm.internal.k.a(intent.getAction(), "android.intent.action.VIEW")) {
            b10 = m.b(new JSONObject().put("path", intent.getDataString()).put("type", a.URL.i()));
            JSONArray jSONArray = new JSONArray((Collection) b10);
            if (z9) {
                this.f9614e = jSONArray;
            }
            this.f9615f = jSONArray;
            d.b bVar2 = this.f9616g;
            if (bVar2 != null) {
                bVar2.success(jSONArray.toString());
            }
        }
    }

    private final void g(f7.c cVar) {
        new k(cVar, "receive_sharing_intent/messages").e(this);
        new d(cVar, "receive_sharing_intent/events-media").d(this);
        new d(cVar, "receive_sharing_intent/events-text").d(this);
    }

    private final JSONObject h(Uri uri, String str, String str2) {
        String str3;
        o7.j<String, Long> jVar;
        if (uri != null) {
            h6.a aVar = h6.a.f9613a;
            Context context = this.f9618i;
            if (context == null) {
                kotlin.jvm.internal.k.o("applicationContext");
                context = null;
            }
            str3 = aVar.a(context, uri);
        } else {
            str3 = null;
        }
        if (str2 == null) {
            str2 = str3 != null ? URLConnection.guessContentTypeFromName(str3) : null;
        }
        a a10 = a.Companion.a(str2);
        if (str3 == null || (jVar = e(str3, a10)) == null) {
            jVar = new o7.j<>(null, null);
        }
        String a11 = jVar.a();
        Long b10 = jVar.b();
        JSONObject jSONObject = new JSONObject();
        if (str3 != null) {
            str = str3;
        }
        return jSONObject.put("path", str).put("type", a10.i()).put("mimeType", str2).put("thumbnail", a11).put("duration", b10);
    }

    @Override // f7.d.InterfaceC0126d
    public void a(Object obj) {
        this.f9616g = null;
    }

    @Override // f7.d.InterfaceC0126d
    public void b(Object obj, d.b events) {
        kotlin.jvm.internal.k.e(events, "events");
        this.f9616g = events;
    }

    @Override // f7.n
    public boolean d(Intent intent) {
        kotlin.jvm.internal.k.e(intent, "intent");
        f(intent, false);
        return false;
    }

    @Override // y6.a
    public void onAttachedToActivity(y6.c binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        this.f9617h = binding;
        binding.f(this);
        Intent intent = binding.getActivity().getIntent();
        kotlin.jvm.internal.k.d(intent, "getIntent(...)");
        f(intent, true);
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        Context a10 = binding.a();
        kotlin.jvm.internal.k.d(a10, "getApplicationContext(...)");
        this.f9618i = a10;
        f7.c b10 = binding.b();
        kotlin.jvm.internal.k.d(b10, "getBinaryMessenger(...)");
        g(b10);
    }

    @Override // y6.a
    public void onDetachedFromActivity() {
        y6.c cVar = this.f9617h;
        if (cVar != null) {
            cVar.d(this);
        }
    }

    @Override // y6.a
    public void onDetachedFromActivityForConfigChanges() {
        y6.c cVar = this.f9617h;
        if (cVar != null) {
            cVar.d(this);
        }
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
    }

    @Override // f7.k.c
    public void onMethodCall(f7.j call, k.d result) {
        kotlin.jvm.internal.k.e(call, "call");
        kotlin.jvm.internal.k.e(result, "result");
        String str = call.f8863a;
        String str2 = null;
        if (kotlin.jvm.internal.k.a(str, "getInitialMedia")) {
            JSONArray jSONArray = this.f9614e;
            if (jSONArray != null) {
                str2 = jSONArray.toString();
            }
        } else if (!kotlin.jvm.internal.k.a(str, "reset")) {
            result.notImplemented();
            return;
        } else {
            this.f9614e = null;
            this.f9615f = null;
        }
        result.success(str2);
    }

    @Override // y6.a
    public void onReattachedToActivityForConfigChanges(y6.c binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        this.f9617h = binding;
        binding.f(this);
    }
}
