package com.mr.flutter.plugin.filepicker;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import f7.d;
import f7.k;
import f7.m;
import f7.p;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
/* loaded from: classes.dex */
public class b implements m, p {

    /* renamed from: o  reason: collision with root package name */
    private static final int f8265o = (FilePickerPlugin.class.hashCode() + 43) & 65535;

    /* renamed from: p  reason: collision with root package name */
    private static final int f8266p = (FilePickerPlugin.class.hashCode() + 83) & 65535;

    /* renamed from: e  reason: collision with root package name */
    private final Activity f8267e;

    /* renamed from: f  reason: collision with root package name */
    private final d f8268f;

    /* renamed from: g  reason: collision with root package name */
    private k.d f8269g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f8270h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f8271i;

    /* renamed from: j  reason: collision with root package name */
    private String f8272j;

    /* renamed from: k  reason: collision with root package name */
    private int f8273k;

    /* renamed from: l  reason: collision with root package name */
    private String[] f8274l;

    /* renamed from: m  reason: collision with root package name */
    private d.b f8275m;

    /* renamed from: n  reason: collision with root package name */
    private byte[] f8276n;

    /* loaded from: classes.dex */
    class a implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f8277a;

        a(Activity activity) {
            this.f8277a = activity;
        }

        @Override // com.mr.flutter.plugin.filepicker.b.d
        public void a(String str, int i10) {
            androidx.core.app.b.u(this.f8277a, new String[]{str}, i10);
        }

        @Override // com.mr.flutter.plugin.filepicker.b.d
        public boolean b(String str) {
            return androidx.core.content.a.a(this.f8277a, str) == 0;
        }
    }

    /* renamed from: com.mr.flutter.plugin.filepicker.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0101b implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Intent f8278e;

        RunnableC0101b(Intent intent) {
            this.f8278e = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar;
            String str;
            Uri uri;
            com.mr.flutter.plugin.filepicker.a m10;
            if (this.f8278e != null) {
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                if (this.f8278e.getClipData() != null) {
                    int itemCount = this.f8278e.getClipData().getItemCount();
                    while (i10 < itemCount) {
                        Uri uri2 = this.f8278e.getClipData().getItemAt(i10).getUri();
                        if (Objects.equals(b.this.f8272j, "image/*") && b.this.f8273k > 0) {
                            uri2 = com.mr.flutter.plugin.filepicker.c.b(uri2, b.this.f8273k, b.this.f8267e.getApplicationContext());
                        }
                        com.mr.flutter.plugin.filepicker.a m11 = com.mr.flutter.plugin.filepicker.c.m(b.this.f8267e, uri2, b.this.f8271i);
                        if (m11 != null) {
                            arrayList.add(m11);
                            Log.d("FilePickerDelegate", "[MultiFilePick] File #" + i10 + " - URI: " + uri2.getPath());
                        }
                        i10++;
                    }
                } else if (this.f8278e.getData() != null) {
                    Uri data = this.f8278e.getData();
                    if (Objects.equals(b.this.f8272j, "image/*") && b.this.f8273k > 0) {
                        data = com.mr.flutter.plugin.filepicker.c.b(data, b.this.f8273k, b.this.f8267e.getApplicationContext());
                    }
                    if (b.this.f8272j.equals("dir")) {
                        Uri buildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(data, DocumentsContract.getTreeDocumentId(data));
                        Log.d("FilePickerDelegate", "[SingleFilePick] File URI:" + buildDocumentUriUsingTree.toString());
                        String g10 = com.mr.flutter.plugin.filepicker.c.g(buildDocumentUriUsingTree, b.this.f8267e);
                        if (g10 != null) {
                            b.this.m(g10);
                            return;
                        } else {
                            b.this.l("unknown_path", "Failed to retrieve directory path.");
                            return;
                        }
                    }
                    com.mr.flutter.plugin.filepicker.a m12 = com.mr.flutter.plugin.filepicker.c.m(b.this.f8267e, data, b.this.f8271i);
                    if (m12 != null) {
                        arrayList.add(m12);
                    }
                    if (arrayList.isEmpty()) {
                        bVar = b.this;
                        str = "Failed to retrieve path.";
                        bVar.l("unknown_path", str);
                        return;
                    }
                    Log.d("FilePickerDelegate", "File path:" + arrayList.toString());
                } else if (this.f8278e.getExtras() != null) {
                    Bundle extras = this.f8278e.getExtras();
                    if (!extras.keySet().contains("selectedItems")) {
                        bVar = b.this;
                        str = "Failed to retrieve path from bundle.";
                        bVar.l("unknown_path", str);
                        return;
                    }
                    ArrayList n10 = b.this.n(extras);
                    if (n10 != null) {
                        Iterator it = n10.iterator();
                        while (it.hasNext()) {
                            Parcelable parcelable = (Parcelable) it.next();
                            if ((parcelable instanceof Uri) && (m10 = com.mr.flutter.plugin.filepicker.c.m(b.this.f8267e, (uri = (Uri) parcelable), b.this.f8271i)) != null) {
                                arrayList.add(m10);
                                Log.d("FilePickerDelegate", "[MultiFilePick] File #" + i10 + " - URI: " + uri.getPath());
                            }
                            i10++;
                        }
                    }
                }
                b.this.m(arrayList);
                return;
            }
            b.this.l("unknown_activity", "Unknown activity error, please fill an issue.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends Handler {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f8280a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Looper looper, boolean z9) {
            super(looper);
            this.f8280a = z9;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            b.this.f8275m.success(Boolean.valueOf(this.f8280a));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface d {
        void a(String str, int i10);

        boolean b(String str);
    }

    public b(Activity activity) {
        this(activity, null, new a(activity));
    }

    b(Activity activity, k.d dVar, d dVar2) {
        this.f8270h = false;
        this.f8271i = false;
        this.f8273k = 20;
        this.f8267e = activity;
        this.f8269g = dVar;
        this.f8268f = dVar2;
    }

    private void i() {
        this.f8269g = null;
    }

    private void j(boolean z9) {
        if (this.f8275m == null || this.f8272j.equals("dir")) {
            return;
        }
        new c(Looper.getMainLooper(), z9).obtainMessage().sendToTarget();
    }

    private static void k(k.d dVar) {
        dVar.error("already_active", "File picker is already active", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(String str, String str2) {
        if (this.f8269g == null) {
            return;
        }
        j(false);
        this.f8269g.error(str, str2, null);
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(Object obj) {
        j(false);
        if (this.f8269g != null) {
            if (obj != null && !(obj instanceof String)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add(((com.mr.flutter.plugin.filepicker.a) it.next()).a());
                }
                obj = arrayList;
            }
            this.f8269g.success(obj);
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<Parcelable> n(Bundle bundle) {
        return Build.VERSION.SDK_INT >= 33 ? bundle.getParcelableArrayList("selectedItems", Parcelable.class) : bundle.getParcelableArrayList("selectedItems");
    }

    private boolean q(k.d dVar) {
        if (this.f8269g != null) {
            return false;
        }
        this.f8269g = dVar;
        return true;
    }

    private void r() {
        Intent intent;
        String str = this.f8272j;
        if (str == null) {
            return;
        }
        if (str.equals("dir")) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        } else {
            if (this.f8272j.equals("image/*")) {
                intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            } else {
                intent = new Intent("android.intent.action.GET_CONTENT");
                intent.addCategory("android.intent.category.OPENABLE");
            }
            Uri parse = Uri.parse(Environment.getExternalStorageDirectory().getPath() + File.separator);
            Log.d("FilePickerDelegate", "Selected type " + this.f8272j);
            intent.setDataAndType(parse, this.f8272j);
            intent.setType(this.f8272j);
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", this.f8270h);
            intent.putExtra("multi-pick", this.f8270h);
            if (this.f8272j.contains(",")) {
                this.f8274l = this.f8272j.split(",");
            }
            String[] strArr = this.f8274l;
            if (strArr != null) {
                intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
            }
        }
        if (intent.resolveActivity(this.f8267e.getPackageManager()) != null) {
            this.f8267e.startActivityForResult(Intent.createChooser(intent, null), f8265o);
            return;
        }
        Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
        l("invalid_format_type", "Can't handle the provided file type.");
    }

    public void o(String str, String str2, String str3, String[] strArr, byte[] bArr, k.d dVar) {
        if (!q(dVar)) {
            k(dVar);
            return;
        }
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        if (str != null && !str.isEmpty()) {
            intent.putExtra("android.intent.extra.TITLE", str);
        }
        this.f8276n = bArr;
        if (str2 == null || "dir".equals(str2) || str2.split(",").length != 1) {
            intent.setType("*/*");
        } else {
            intent.setType(str2);
        }
        if (str3 != null && !str3.isEmpty() && Build.VERSION.SDK_INT >= 26) {
            intent.putExtra("android.provider.extra.INITIAL_URI", Uri.parse(str3));
        }
        if (strArr != null && strArr.length > 0) {
            intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
        }
        if (intent.resolveActivity(this.f8267e.getPackageManager()) != null) {
            this.f8267e.startActivityForResult(intent, f8266p);
            return;
        }
        Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
        l("invalid_format_type", "Can't handle the provided file type.");
    }

    @Override // f7.m
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        if (i10 != f8266p) {
            if (this.f8272j == null) {
                return false;
            }
            int i12 = f8265o;
            if (i10 == i12 && i11 == -1) {
                j(true);
                new Thread(new RunnableC0101b(intent)).start();
                return true;
            } else if (i10 == i12 && i11 == 0) {
                Log.i("FilePickerDelegate", "User cancelled the picker request");
                m(null);
                return true;
            } else {
                if (i10 == i12) {
                    l("unknown_activity", "Unknown activity error, please fill an issue.");
                }
                return false;
            }
        }
        if (i11 == -1) {
            j(true);
            Uri data = intent.getData();
            if (data != null) {
                String str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + File.separator + com.mr.flutter.plugin.filepicker.c.f(data, this.f8267e);
                try {
                    OutputStream openOutputStream = this.f8267e.getContentResolver().openOutputStream(data);
                    if (openOutputStream != null) {
                        openOutputStream.write(this.f8276n);
                        openOutputStream.flush();
                        openOutputStream.close();
                    }
                    m(str);
                    return true;
                } catch (IOException e10) {
                    Log.i("FilePickerDelegate", "Error while saving file", e10);
                    l("Error while saving file", e10.getMessage());
                }
            }
        }
        if (i11 == 0) {
            Log.i("FilePickerDelegate", "User cancelled the save request");
            m(null);
        }
        return false;
    }

    @Override // f7.p
    public boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        boolean z9 = false;
        if (f8265o != i10) {
            return false;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            z9 = true;
        }
        if (z9) {
            r();
        } else {
            l("read_external_storage_denied", "User did not allow reading external storage");
        }
        return true;
    }

    public void p(d.b bVar) {
        this.f8275m = bVar;
    }

    public void s(String str, boolean z9, boolean z10, String[] strArr, int i10, k.d dVar) {
        if (!q(dVar)) {
            k(dVar);
            return;
        }
        this.f8272j = str;
        this.f8270h = z9;
        this.f8271i = z10;
        this.f8274l = strArr;
        this.f8273k = i10;
        if (Build.VERSION.SDK_INT >= 33 || this.f8268f.b("android.permission.READ_EXTERNAL_STORAGE")) {
            r();
        } else {
            this.f8268f.a("android.permission.READ_EXTERNAL_STORAGE", f8265o);
        }
    }
}
