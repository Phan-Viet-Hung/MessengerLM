package X;

import app.hushmessenger.extension.TonePalette;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MeX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4963MeX {
    public static final EnumC4245MHu A00(Integer num) {
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
                return EnumC4245MHu.A09;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return EnumC4245MHu.A0B;
            case 3:
                return EnumC4245MHu.A0I;
            case 4:
                return EnumC4245MHu.A0L;
            case 5:
            default:
                return EnumC4245MHu.A14;
            case 6:
            case 7:
            case 25:
                return EnumC4245MHu.A0F;
            case 8:
                return EnumC4245MHu.A0n;
            case 9:
                return EnumC4245MHu.A0o;
            case 10:
                return EnumC4245MHu.A0k;
            case 11:
                return EnumC4245MHu.A0Y;
            case 12:
                return EnumC4245MHu.A0V;
            case 13:
                return EnumC4245MHu.A0W;
            case 14:
                return EnumC4245MHu.A0X;
            case 15:
                return EnumC4245MHu.A0Q;
            case 16:
                return EnumC4245MHu.A0m;
            case 17:
                return EnumC4245MHu.A0h;
            case 18:
                return EnumC4245MHu.A0P;
            case 19:
                return EnumC4245MHu.A01;
            case 20:
                return EnumC4245MHu.A0p;
            case 21:
                return EnumC4245MHu.A0b;
            case 22:
                return EnumC4245MHu.A0q;
            case 23:
                return EnumC4245MHu.A0r;
            case 24:
                return EnumC4245MHu.A0j;
        }
    }

    public static final InterfaceC6719NSn A01(C4437MPm c4437MPm) {
        InterfaceC6719NSn interfaceC6719NSn;
        csz.A0n(c4437MPm);
        MO2 mo2 = c4437MPm.A01;
        String str = c4437MPm.A05;
        if (mo2 != null) {
            if (str == null) {
                str = "";
            }
            String str2 = mo2.A01;
            MBD mbd = MBD.SUGGESTED_PROMPT;
            C6230N7i c6230N7i = new C6230N7i();
            c6230N7i.A03 = str;
            c6230N7i.A01 = null;
            c6230N7i.A02 = str2;
            c6230N7i.A00 = mbd;
            interfaceC6719NSn = c6230N7i;
        } else {
            String str3 = str != null ? str : "";
            C6229N7h c6229N7h = new C6229N7h();
            c6229N7h.A00 = str3;
            interfaceC6719NSn = c6229N7h;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return interfaceC6719NSn;
    }
}
