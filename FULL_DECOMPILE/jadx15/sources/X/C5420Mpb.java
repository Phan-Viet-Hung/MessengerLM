package X;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Mpb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5420Mpb implements TextWatcher {
    public boolean A00;
    public boolean A01;
    public final String A02;
    public final ArrayList A03 = 001.A0z();
    public final EditText A04;

    @NeverInline
    public C5420Mpb(EditText editText, String str) {
        this.A04 = editText;
        this.A02 = str;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != '#') {
                001.A1M(this.A03, i);
            }
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        csz.A0q(editable, 0);
        EditText editText = this.A04;
        int selectionStart = editText.getSelectionStart();
        if (this.A01) {
            return;
        }
        this.A01 = true;
        if (this.A00 && this.A03.contains(Integer.valueOf(selectionStart))) {
            while (selectionStart > 0) {
                int i = selectionStart - 1;
                if (this.A02.charAt(i) == '#') {
                    editable.delete(i, selectionStart);
                    selectionStart = i;
                    break;
                } else {
                    editable.delete(i, selectionStart);
                    selectionStart--;
                }
            }
        }
        StringBuilder sbA0q = 001.A0q();
        int length = editable.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (Character.isDigit(editable.charAt(i3))) {
                sbA0q.append(editable.charAt(i3));
                if (i3 < selectionStart) {
                    i2++;
                }
            }
        }
        StringBuilder sbA0q2 = 001.A0q();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < sbA0q.length()) {
            String str = this.A02;
            if (i5 >= str.length()) {
                break;
            }
            if (str.charAt(i5) == '#') {
                sbA0q2.append(sbA0q.charAt(i4));
                if (i4 < i2) {
                    i6++;
                }
                i4++;
            } else {
                sbA0q2.append(str.charAt(i5));
                if (i4 <= i2) {
                    i6++;
                }
            }
            i5++;
        }
        String strSubstring = this.A02.substring(i5);
        int length2 = strSubstring.length();
        if (length2 > 0 && !QJX.A1K(strSubstring, String.valueOf('#'), false)) {
            sbA0q2.append(strSubstring);
            if (i4 <= i2) {
                i6 += length2;
            }
        }
        editable.replace(0, editable.length(), sbA0q2);
        editText.setSelection(i6);
        this.A01 = false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.A00 = ANS.A1S(i3, i2);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
