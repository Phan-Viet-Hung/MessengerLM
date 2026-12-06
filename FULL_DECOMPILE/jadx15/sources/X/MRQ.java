package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRQ {
    public static final 1NX A00(FbUserSession fbUserSession, 5nA r9, 1Rt r10, 96v r11, boolean z) {
        if (!z) {
            CharSequence charSequence = r11.A03;
            CharSequence charSequence2 = r11.A02;
            return new GZB(fbUserSession, (1i4) null, r9, r10, 9A8.A03, 8fq.A02, r11.A00, charSequence, charSequence2, true);
        }
        CharSequence charSequence3 = r11.A05;
        CharSequence charSequence4 = r11.A04;
        MigColorScheme migColorScheme = r11.A00;
        return new G1v(fbUserSession, (1i4) null, r9, r10, 9A8.A03, 8fq.A02, EnumC1667L9i.DEFAULT, migColorScheme, charSequence3, charSequence4, Integer.MIN_VALUE, true);
    }
}
