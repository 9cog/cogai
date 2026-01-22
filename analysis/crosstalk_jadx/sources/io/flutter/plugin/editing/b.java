package io.flutter.plugin.editing;

import android.annotation.TargetApi;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.DynamicLayout;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import e7.s;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.editing.c;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
/* loaded from: classes.dex */
public class b extends BaseInputConnection implements c.b {

    /* renamed from: a  reason: collision with root package name */
    private final View f10085a;

    /* renamed from: b  reason: collision with root package name */
    private final int f10086b;

    /* renamed from: c  reason: collision with root package name */
    private final s f10087c;

    /* renamed from: d  reason: collision with root package name */
    private final c f10088d;

    /* renamed from: e  reason: collision with root package name */
    private final EditorInfo f10089e;

    /* renamed from: f  reason: collision with root package name */
    private ExtractedTextRequest f10090f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10091g;

    /* renamed from: h  reason: collision with root package name */
    private CursorAnchorInfo.Builder f10092h;

    /* renamed from: i  reason: collision with root package name */
    private ExtractedText f10093i;

    /* renamed from: j  reason: collision with root package name */
    private InputMethodManager f10094j;

    /* renamed from: k  reason: collision with root package name */
    private final Layout f10095k;

    /* renamed from: l  reason: collision with root package name */
    private io.flutter.plugin.editing.a f10096l;

    /* renamed from: m  reason: collision with root package name */
    private final a f10097m;

    /* renamed from: n  reason: collision with root package name */
    private int f10098n;

    /* loaded from: classes.dex */
    public interface a {
        boolean a(KeyEvent keyEvent);
    }

    public b(View view, int i10, s sVar, a aVar, c cVar, EditorInfo editorInfo) {
        this(view, i10, sVar, aVar, cVar, editorInfo, new FlutterJNI());
    }

    public b(View view, int i10, s sVar, a aVar, c cVar, EditorInfo editorInfo, FlutterJNI flutterJNI) {
        super(view, true);
        this.f10091g = false;
        this.f10093i = new ExtractedText();
        this.f10098n = 0;
        this.f10085a = view;
        this.f10086b = i10;
        this.f10087c = sVar;
        this.f10088d = cVar;
        cVar.a(this);
        this.f10089e = editorInfo;
        this.f10097m = aVar;
        this.f10096l = new io.flutter.plugin.editing.a(flutterJNI);
        this.f10095k = new DynamicLayout(cVar, new TextPaint(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f10094j = (InputMethodManager) view.getContext().getSystemService("input_method");
    }

    private boolean b(int i10) {
        if (i10 == 16908319) {
            setSelection(0, this.f10088d.length());
            return true;
        } else if (i10 == 16908320) {
            int selectionStart = Selection.getSelectionStart(this.f10088d);
            int selectionEnd = Selection.getSelectionEnd(this.f10088d);
            if (selectionStart != selectionEnd) {
                int min = Math.min(selectionStart, selectionEnd);
                int max = Math.max(selectionStart, selectionEnd);
                ((ClipboardManager) this.f10085a.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", this.f10088d.subSequence(min, max)));
                this.f10088d.delete(min, max);
                setSelection(min, min);
            }
            return true;
        } else if (i10 == 16908321) {
            int selectionStart2 = Selection.getSelectionStart(this.f10088d);
            int selectionEnd2 = Selection.getSelectionEnd(this.f10088d);
            if (selectionStart2 != selectionEnd2) {
                ((ClipboardManager) this.f10085a.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", this.f10088d.subSequence(Math.min(selectionStart2, selectionEnd2), Math.max(selectionStart2, selectionEnd2))));
            }
            return true;
        } else if (i10 == 16908322) {
            ClipData primaryClip = ((ClipboardManager) this.f10085a.getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null) {
                CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(this.f10085a.getContext());
                int max2 = Math.max(0, Selection.getSelectionStart(this.f10088d));
                int max3 = Math.max(0, Selection.getSelectionEnd(this.f10088d));
                int min2 = Math.min(max2, max3);
                int max4 = Math.max(max2, max3);
                if (min2 != max4) {
                    this.f10088d.delete(min2, max4);
                }
                this.f10088d.insert(min2, coerceToText);
                int length = min2 + coerceToText.length();
                setSelection(length, length);
            }
            return true;
        } else {
            return false;
        }
    }

    private CursorAnchorInfo c() {
        CursorAnchorInfo.Builder builder = this.f10092h;
        if (builder == null) {
            this.f10092h = new CursorAnchorInfo.Builder();
        } else {
            builder.reset();
        }
        this.f10092h.setSelectionRange(this.f10088d.i(), this.f10088d.h());
        int g10 = this.f10088d.g();
        int f10 = this.f10088d.f();
        if (g10 < 0 || f10 <= g10) {
            this.f10092h.setComposingText(-1, "");
        } else {
            this.f10092h.setComposingText(g10, this.f10088d.toString().subSequence(g10, f10));
        }
        return this.f10092h.build();
    }

    private ExtractedText d(ExtractedTextRequest extractedTextRequest) {
        ExtractedText extractedText = this.f10093i;
        extractedText.startOffset = 0;
        extractedText.partialStartOffset = -1;
        extractedText.partialEndOffset = -1;
        extractedText.selectionStart = this.f10088d.i();
        this.f10093i.selectionEnd = this.f10088d.h();
        this.f10093i.text = (extractedTextRequest == null || (extractedTextRequest.flags & 1) == 0) ? this.f10088d.toString() : this.f10088d;
        return this.f10093i;
    }

    private boolean e(boolean z9, boolean z10) {
        int selectionStart = Selection.getSelectionStart(this.f10088d);
        int selectionEnd = Selection.getSelectionEnd(this.f10088d);
        boolean z11 = false;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        int max = z9 ? Math.max(this.f10096l.b(this.f10088d, selectionEnd), 0) : Math.min(this.f10096l.a(this.f10088d, selectionEnd), this.f10088d.length());
        if (selectionStart == selectionEnd && !z10) {
            z11 = true;
        }
        if (z11) {
            setSelection(max, max);
        } else {
            setSelection(selectionStart, max);
        }
        return true;
    }

    private boolean g(boolean z9, boolean z10) {
        int selectionStart = Selection.getSelectionStart(this.f10088d);
        int selectionEnd = Selection.getSelectionEnd(this.f10088d);
        boolean z11 = false;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        if (selectionStart == selectionEnd && !z10) {
            z11 = true;
        }
        beginBatchEdit();
        if (z11) {
            if (z9) {
                Selection.moveUp(this.f10088d, this.f10095k);
            } else {
                Selection.moveDown(this.f10088d, this.f10095k);
            }
            int selectionStart2 = Selection.getSelectionStart(this.f10088d);
            setSelection(selectionStart2, selectionStart2);
        } else {
            if (z9) {
                Selection.extendUp(this.f10088d, this.f10095k);
            } else {
                Selection.extendDown(this.f10088d, this.f10095k);
            }
            setSelection(Selection.getSelectionStart(this.f10088d), Selection.getSelectionEnd(this.f10088d));
        }
        endBatchEdit();
        return true;
    }

    private byte[] h(InputStream inputStream, int i10) {
        int i11;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[i10];
        while (true) {
            try {
                i11 = inputStream.read(bArr);
            } catch (IOException unused) {
                i11 = -1;
            }
            if (i11 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    @Override // io.flutter.plugin.editing.c.b
    public void a(boolean z9, boolean z10, boolean z11) {
        this.f10094j.updateSelection(this.f10085a, this.f10088d.i(), this.f10088d.h(), this.f10088d.g(), this.f10088d.f());
        ExtractedTextRequest extractedTextRequest = this.f10090f;
        if (extractedTextRequest != null) {
            this.f10094j.updateExtractedText(this.f10085a, extractedTextRequest.token, d(extractedTextRequest));
        }
        if (this.f10091g) {
            this.f10094j.updateCursorAnchorInfo(this.f10085a, c());
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        this.f10088d.b();
        this.f10098n++;
        return super.beginBatchEdit();
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i10) {
        return super.clearMetaKeyStates(i10);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public void closeConnection() {
        super.closeConnection();
        this.f10088d.l(this);
        while (this.f10098n > 0) {
            endBatchEdit();
            this.f10098n--;
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    @TargetApi(25)
    public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i10 & 1) != 0) {
            try {
                inputContentInfo.requestPermission();
                if (inputContentInfo.getDescription().getMimeTypeCount() > 0) {
                    inputContentInfo.requestPermission();
                    Uri contentUri = inputContentInfo.getContentUri();
                    String mimeType = inputContentInfo.getDescription().getMimeType(0);
                    Context context = this.f10085a.getContext();
                    if (contentUri != null) {
                        try {
                            InputStream openInputStream = context.getContentResolver().openInputStream(contentUri);
                            if (openInputStream != null) {
                                byte[] h10 = h(openInputStream, 65536);
                                HashMap hashMap = new HashMap();
                                hashMap.put("mimeType", mimeType);
                                hashMap.put("data", h10);
                                hashMap.put("uri", contentUri.toString());
                                this.f10087c.b(this.f10086b, hashMap);
                                inputContentInfo.releasePermission();
                                return true;
                            }
                        } catch (FileNotFoundException unused) {
                            inputContentInfo.releasePermission();
                            return false;
                        }
                    }
                    inputContentInfo.releasePermission();
                }
            } catch (Exception unused2) {
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i10) {
        return super.commitText(charSequence, i10);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        if (this.f10088d.i() == -1) {
            return true;
        }
        return super.deleteSurroundingText(i10, i11);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        return super.deleteSurroundingTextInCodePoints(i10, i11);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        boolean endBatchEdit = super.endBatchEdit();
        this.f10098n--;
        this.f10088d.d();
        return endBatchEdit;
    }

    public boolean f(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            if (keyEvent.getKeyCode() == 21) {
                return e(true, keyEvent.isShiftPressed());
            }
            if (keyEvent.getKeyCode() == 22) {
                return e(false, keyEvent.isShiftPressed());
            }
            if (keyEvent.getKeyCode() == 19) {
                return g(true, keyEvent.isShiftPressed());
            }
            if (keyEvent.getKeyCode() == 20) {
                return g(false, keyEvent.isShiftPressed());
            }
            if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) {
                EditorInfo editorInfo = this.f10089e;
                if ((131072 & editorInfo.inputType) == 0) {
                    performEditorAction(editorInfo.imeOptions & 255);
                    return true;
                }
            }
            int selectionStart = Selection.getSelectionStart(this.f10088d);
            int selectionEnd = Selection.getSelectionEnd(this.f10088d);
            int unicodeChar = keyEvent.getUnicodeChar();
            if (selectionStart >= 0 && selectionEnd >= 0 && unicodeChar != 0) {
                int min = Math.min(selectionStart, selectionEnd);
                int max = Math.max(selectionStart, selectionEnd);
                beginBatchEdit();
                if (min != max) {
                    this.f10088d.delete(min, max);
                }
                this.f10088d.insert(min, (CharSequence) String.valueOf((char) unicodeChar));
                int i10 = min + 1;
                setSelection(i10, i10);
                endBatchEdit();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        return super.finishComposingText();
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public Editable getEditable() {
        return this.f10088d;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z9 = (i10 & 1) != 0;
        if (z9 == (this.f10090f == null)) {
            StringBuilder sb = new StringBuilder();
            sb.append("The input method toggled text monitoring ");
            sb.append(z9 ? "on" : "off");
            r6.b.a("InputConnectionAdaptor", sb.toString());
        }
        this.f10090f = z9 ? extractedTextRequest : null;
        return d(extractedTextRequest);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i10) {
        beginBatchEdit();
        boolean b10 = b(i10);
        endBatchEdit();
        return b10;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i10) {
        if (i10 == 0) {
            this.f10087c.o(this.f10086b);
        } else if (i10 == 1) {
            this.f10087c.g(this.f10086b);
        } else if (i10 == 2) {
            this.f10087c.f(this.f10086b);
        } else if (i10 == 3) {
            this.f10087c.l(this.f10086b);
        } else if (i10 == 4) {
            this.f10087c.m(this.f10086b);
        } else if (i10 == 5) {
            this.f10087c.h(this.f10086b);
        } else if (i10 != 7) {
            this.f10087c.e(this.f10086b);
        } else {
            this.f10087c.j(this.f10086b);
        }
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        this.f10087c.i(this.f10086b, str, bundle);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i10) {
        if ((i10 & 1) != 0) {
            this.f10094j.updateCursorAnchorInfo(this.f10085a, c());
        }
        boolean z9 = (i10 & 2) != 0;
        if (z9 != this.f10091g) {
            StringBuilder sb = new StringBuilder();
            sb.append("The input method toggled cursor monitoring ");
            sb.append(z9 ? "on" : "off");
            r6.b.a("InputConnectionAdaptor", sb.toString());
        }
        this.f10091g = z9;
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        return this.f10097m.a(keyEvent);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i10, int i11) {
        return super.setComposingRegion(i10, i11);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i10) {
        beginBatchEdit();
        boolean commitText = charSequence.length() == 0 ? super.commitText(charSequence, i10) : super.setComposingText(charSequence, i10);
        endBatchEdit();
        return commitText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean setSelection(int i10, int i11) {
        beginBatchEdit();
        boolean selection = super.setSelection(i10, i11);
        endBatchEdit();
        return selection;
    }
}
