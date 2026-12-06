package X;

import android.text.Spannable;

/* JADX INFO: renamed from: X.Mye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5977Mye implements Vhk {
    public final /* synthetic */ 1PS A00;

    public C5977Mye(1PS r1) {
        this.A00 = r1;
    }

    public void EsE(CharSequence charSequence) {
        5nA r2;
        1PS r3 = this.A00;
        C3770LyT c3770LyT = r3.A01;
        if (c3770LyT != null && (r2 = c3770LyT.A0M) != null) {
            String string = charSequence.toString();
            MWX mwx = new MWX();
            mwx.A00 = string;
            r2.A00(mwx);
        }
        if (charSequence instanceof Spannable) {
            charSequence = charSequence.toString();
        }
        C3770LyT.A06(r3, charSequence);
    }
}
