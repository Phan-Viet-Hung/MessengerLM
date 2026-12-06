package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L87 {
    public FbUserSession A00;
    public 19I A01;
    public 0V3 A02;
    public 0V3 A03;
    public 0V3 A04;

    /* JADX WARN: Code duplicated, block: B:34:0x0108  */
    public EnumC4093MBn A00() {
        EnumC4093MBn enumC4093MBn;
        if (!18m.A1a(this.A04) && !18m.A1a(this.A03) && !18m.A1a(this.A02)) {
            return EnumC4093MBn.NONE;
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContextA09 = 1B2.A09();
        boolean zBA3 = mobileConfigUnsafeContextA09.BA3(36319497585900357L);
        boolean zBA4 = mobileConfigUnsafeContextA09.BA3(36319497585965894L);
        boolean zBA5 = mobileConfigUnsafeContextA09.BA3(36319497585834820L);
        long jC7V = mobileConfigUnsafeContextA09.C7V(36600972562994741L);
        long jC7V2 = mobileConfigUnsafeContextA09.C7V(36600972563060278L);
        long jC7V3 = mobileConfigUnsafeContextA09.C7V(36600972563125815L) * 86400;
        long jC7V4 = mobileConfigUnsafeContextA09.C7V(36600972563191352L) * 86400;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FbSharedPreferences fbSharedPreferencesA0C = 19I.A0C(this.A01);
        1Dh r7 = 847.A0b;
        int iBzP = fbSharedPreferencesA0C.BzP(r7, 0);
        FbSharedPreferences fbSharedPreferencesA0C2 = 19I.A0C(this.A01);
        1Dh r8 = 847.A0Z;
        int iBzP2 = fbSharedPreferencesA0C2.BzP(r8, 0);
        long jC7Z = 19I.A0C(this.A01).C7Z(847.A0c, jCurrentTimeMillis);
        long jC7Z2 = (jCurrentTimeMillis - 19I.A0C(this.A01).C7Z(847.A0a, jCurrentTimeMillis)) / 1000;
        long j = (jCurrentTimeMillis - jC7Z) / 1000;
        if (18m.A1a(this.A02) && zBA5) {
            enumC4093MBn = EnumC4093MBn.HARD_BLOCK;
        } else if (18m.A1a(this.A03) && zBA4) {
            if (iBzP2 < jC7V2) {
                enumC4093MBn = EnumC4093MBn.SOFT_BLOCK;
            } else if (jC7Z2 >= jC7V4) {
                5jn r0 = 19I.A0B(this.A01);
                r0.FOt(r8, 0);
                r0.commitImmediately();
                enumC4093MBn = EnumC4093MBn.SOFT_BLOCK;
            } else {
                enumC4093MBn = EnumC4093MBn.NONE;
            }
        } else if (!18m.A1a(this.A04) || !zBA3) {
            enumC4093MBn = EnumC4093MBn.NONE;
        } else if (iBzP < jC7V) {
            enumC4093MBn = EnumC4093MBn.SOFT_NUDGE;
        } else if (j >= jC7V3) {
            5jn r1 = 19I.A0B(this.A01);
            r1.FOt(r7, 0);
            r1.commitImmediately();
            enumC4093MBn = EnumC4093MBn.SOFT_NUDGE;
        } else {
            enumC4093MBn = EnumC4093MBn.NONE;
        }
        4df.A01("MsgrRtcUpgradePolicyDeprecationUtil", 002.A0N("RUP Block determined: ", enumC4093MBn), new Object[0]);
        return enumC4093MBn;
    }
}
