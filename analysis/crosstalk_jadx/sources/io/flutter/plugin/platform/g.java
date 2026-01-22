package io.flutter.plugin.platform;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.p3;
import e7.k;
import io.flutter.plugin.platform.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final Activity f10168a;

    /* renamed from: b  reason: collision with root package name */
    private final e7.k f10169b;

    /* renamed from: c  reason: collision with root package name */
    private final d f10170c;

    /* renamed from: d  reason: collision with root package name */
    private k.j f10171d;

    /* renamed from: e  reason: collision with root package name */
    private int f10172e;

    /* renamed from: f  reason: collision with root package name */
    final k.h f10173f;

    /* loaded from: classes.dex */
    class a implements k.h {
        a() {
        }

        @Override // e7.k.h
        public void a() {
            g.this.t();
        }

        @Override // e7.k.h
        public void f(boolean z9) {
            g.this.w(z9);
        }

        @Override // e7.k.h
        public CharSequence g(k.e eVar) {
            return g.this.r(eVar);
        }

        @Override // e7.k.h
        public void h(k.i iVar) {
            g.this.s(iVar);
        }

        @Override // e7.k.h
        public void i(List<k.l> list) {
            g.this.A(list);
        }

        @Override // e7.k.h
        public void j(k.j jVar) {
            g.this.C(jVar);
        }

        @Override // e7.k.h
        public void k(k.g gVar) {
            g.this.F(gVar);
        }

        @Override // e7.k.h
        public void l(String str) {
            g.this.v(str);
        }

        @Override // e7.k.h
        public void m(String str) {
            g.this.D(str);
        }

        @Override // e7.k.h
        public void n(k.c cVar) {
            g.this.x(cVar);
        }

        @Override // e7.k.h
        public void o(k.EnumC0113k enumC0113k) {
            g.this.z(enumC0113k);
        }

        @Override // e7.k.h
        public void p() {
            g.this.y();
        }

        @Override // e7.k.h
        public void q() {
            g.this.u();
        }

        @Override // e7.k.h
        public void r(int i10) {
            g.this.B(i10);
        }

        @Override // e7.k.h
        public boolean s() {
            return g.this.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements View.OnSystemUiVisibilityChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f10175a;

        b(View view) {
            this.f10175a = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i10) {
            e7.k kVar;
            boolean z9;
            if ((i10 & 4) == 0) {
                kVar = g.this.f10169b;
                z9 = true;
            } else {
                kVar = g.this.f10169b;
                z9 = false;
            }
            kVar.m(z9);
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(final int i10) {
            this.f10175a.post(new Runnable() { // from class: io.flutter.plugin.platform.h
                @Override // java.lang.Runnable
                public final void run() {
                    g.b.this.b(i10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10177a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f10178b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f10179c;

        static {
            int[] iArr = new int[k.d.values().length];
            f10179c = iArr;
            try {
                iArr[k.d.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10179c[k.d.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[k.l.values().length];
            f10178b = iArr2;
            try {
                iArr2[k.l.TOP_OVERLAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10178b[k.l.BOTTOM_OVERLAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr3 = new int[k.g.values().length];
            f10177a = iArr3;
            try {
                iArr3[k.g.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10177a[k.g.LIGHT_IMPACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10177a[k.g.MEDIUM_IMPACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10177a[k.g.HEAVY_IMPACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10177a[k.g.SELECTION_CLICK.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        boolean a();

        void f(boolean z9);
    }

    public g(Activity activity, e7.k kVar, d dVar) {
        a aVar = new a();
        this.f10173f = aVar;
        this.f10168a = activity;
        this.f10169b = kVar;
        kVar.l(aVar);
        this.f10170c = dVar;
        this.f10172e = 1280;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(List<k.l> list) {
        int i10 = list.size() == 0 ? 5894 : 1798;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int i12 = c.f10178b[list.get(i11).ordinal()];
            if (i12 == 1) {
                i10 &= -5;
            } else if (i12 == 2) {
                i10 = i10 & (-513) & (-3);
            }
        }
        this.f10172e = i10;
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(int i10) {
        this.f10168a.setRequestedOrientation(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(k.j jVar) {
        Window window = this.f10168a.getWindow();
        p3 p3Var = new p3(window, window.getDecorView());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        if (i10 >= 23) {
            k.d dVar = jVar.f8448b;
            if (dVar != null) {
                int i11 = c.f10179c[dVar.ordinal()];
                if (i11 == 1) {
                    p3Var.b(true);
                } else if (i11 == 2) {
                    p3Var.b(false);
                }
            }
            Integer num = jVar.f8447a;
            if (num != null) {
                window.setStatusBarColor(num.intValue());
            }
        }
        Boolean bool = jVar.f8449c;
        if (bool != null && i10 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i10 >= 26) {
            k.d dVar2 = jVar.f8451e;
            if (dVar2 != null) {
                int i12 = c.f10179c[dVar2.ordinal()];
                if (i12 == 1) {
                    p3Var.a(true);
                } else if (i12 == 2) {
                    p3Var.a(false);
                }
            }
            Integer num2 = jVar.f8450d;
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = jVar.f8452f;
        if (num3 != null && i10 >= 28) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = jVar.f8453g;
        if (bool2 != null && i10 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f10171d = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        this.f10168a.startActivity(Intent.createChooser(intent, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        ClipDescription primaryClipDescription;
        ClipboardManager clipboardManager = (ClipboardManager) this.f10168a.getSystemService("clipboard");
        if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CharSequence r(k.e eVar) {
        ClipboardManager clipboardManager = (ClipboardManager) this.f10168a.getSystemService("clipboard");
        CharSequence charSequence = null;
        if (!clipboardManager.hasPrimaryClip()) {
            return null;
        }
        try {
            try {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                if (primaryClip == null) {
                    return null;
                }
                if (eVar != null && eVar != k.e.PLAIN_TEXT) {
                    return null;
                }
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                CharSequence text = itemAt.getText();
                if (text == null) {
                    try {
                        Uri uri = itemAt.getUri();
                        if (uri == null) {
                            r6.b.g("PlatformPlugin", "Clipboard item contained no textual content nor a URI to retrieve it from.");
                            return null;
                        }
                        String scheme = uri.getScheme();
                        if (!scheme.equals("content")) {
                            r6.b.g("PlatformPlugin", "Clipboard item contains a Uri with scheme '" + scheme + "'that is unhandled.");
                            return null;
                        }
                        AssetFileDescriptor openTypedAssetFileDescriptor = this.f10168a.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                        text = itemAt.coerceToText(this.f10168a);
                        if (openTypedAssetFileDescriptor != null) {
                            openTypedAssetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        e = e10;
                        charSequence = text;
                        r6.b.h("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", e);
                        return charSequence;
                    }
                }
                return text;
            } catch (IOException e11) {
                e = e11;
            }
        } catch (FileNotFoundException unused) {
            r6.b.g("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
            return null;
        } catch (SecurityException e12) {
            r6.b.h("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e12);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(k.i iVar) {
        if (iVar == k.i.CLICK) {
            this.f10168a.getWindow().getDecorView().playSoundEffect(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        d dVar = this.f10170c;
        if (dVar == null || !dVar.a()) {
            Activity activity = this.f10168a;
            if (activity instanceof androidx.activity.v) {
                ((androidx.activity.v) activity).getOnBackPressedDispatcher().k();
            } else {
                activity.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(String str) {
        ((ClipboardManager) this.f10168a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(boolean z9) {
        d dVar = this.f10170c;
        if (dVar != null) {
            dVar.f(z9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(k.c cVar) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f10168a.setTaskDescription(new ActivityManager.TaskDescription(cVar.f8446b, (Bitmap) null, cVar.f8445a));
            return;
        }
        this.f10168a.setTaskDescription(new ActivityManager.TaskDescription(cVar.f8446b, 0, cVar.f8445a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        View decorView = this.f10168a.getWindow().getDecorView();
        decorView.setOnSystemUiVisibilityChangeListener(new b(decorView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(k.EnumC0113k enumC0113k) {
        int i10;
        if (enumC0113k == k.EnumC0113k.LEAN_BACK) {
            i10 = 1798;
        } else if (enumC0113k == k.EnumC0113k.IMMERSIVE) {
            i10 = 3846;
        } else if (enumC0113k == k.EnumC0113k.IMMERSIVE_STICKY) {
            i10 = 5894;
        } else if (enumC0113k != k.EnumC0113k.EDGE_TO_EDGE || Build.VERSION.SDK_INT < 29) {
            return;
        } else {
            i10 = 1792;
        }
        this.f10172e = i10;
        E();
    }

    public void E() {
        this.f10168a.getWindow().getDecorView().setSystemUiVisibility(this.f10172e);
        k.j jVar = this.f10171d;
        if (jVar != null) {
            C(jVar);
        }
    }

    void F(k.g gVar) {
        int i10;
        View decorView = this.f10168a.getWindow().getDecorView();
        int i11 = c.f10177a[gVar.ordinal()];
        int i12 = 1;
        if (i11 != 1) {
            if (i11 != 2) {
                i12 = 3;
                if (i11 != 3) {
                    i12 = 4;
                    if (i11 != 4) {
                        if (i11 != 5) {
                            return;
                        }
                    } else if (Build.VERSION.SDK_INT < 23) {
                        return;
                    } else {
                        i10 = 6;
                    }
                }
            }
            decorView.performHapticFeedback(i12);
            return;
        }
        i10 = 0;
        decorView.performHapticFeedback(i10);
    }

    public void q() {
        this.f10169b.l(null);
    }
}
