package X;

import android.text.InputFilter;
import android.text.Spanned;

/* JADX INFO: renamed from: X.MpS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5411MpS implements InputFilter {
    public final /* synthetic */ fum A00;

    public C5411MpS(fum fumVar) {
        this.A00 = fumVar;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        String string = spanned.toString();
        StringBuilder sbA0v = 001.A0v(string);
        sbA0v.replace(i3, i4, charSequence.toString());
        if (001.A1V(this.A00.invoke(string, sbA0v.toString()))) {
            return null;
        }
        return spanned.subSequence(i3, i4);
    }
}
