package defpackage;

import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kyk  reason: default package */
/* loaded from: classes.dex */
public final class kyk extends kyt {
    private final char[] a;

    public kyk(CharSequence charSequence) {
        char[] charArray = charSequence.toString().toCharArray();
        this.a = charArray;
        Arrays.sort(charArray);
    }

    @Override // defpackage.kyt
    public final boolean b(char c) {
        if (Arrays.binarySearch(this.a, c) >= 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
        for (char c : this.a) {
            sb.append(kyt.e(c));
        }
        sb.append("\")");
        return sb.toString();
    }
}
