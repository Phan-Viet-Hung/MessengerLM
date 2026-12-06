package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mjm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5210Mjm {
    public InterfaceC6740NTi A00;
    public CharSequence A01;

    public static C5210Mjm A00(InterfaceC6740NTi interfaceC6740NTi, CharSequence charSequence) {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5210Mjm c5210Mjm = new C5210Mjm();
        c5210Mjm.A00 = interfaceC6740NTi;
        c5210Mjm.A01 = charSequence;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5210Mjm;
    }

    public static final C5210Mjm A01(C1845LHy c1845LHy) {
        c1845LHy.A0V();
        c1845LHy.A0Y(EnumC4248MHx.SIZE_20);
        c1845LHy.A0a(c1845LHy.A00.iconColor);
        return A00(c1845LHy, null);
    }

    public static final C5210Mjm A02(LI2 li2) {
        CharSequence charSequence = li2.A0F;
        if (charSequence == null || charSequence.equals("FDS_PROFILE_PHOTO_AX_LABEL_FIX_ME")) {
            charSequence = null;
        }
        return A00(li2, charSequence);
    }
}
