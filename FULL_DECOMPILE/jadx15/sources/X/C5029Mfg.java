package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.model.ImagineSource;

/* JADX INFO: renamed from: X.Mfg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5029Mfg {
    public InterfaceC6738NTg A00;
    public EnumC4132MDb A01;
    public String A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final EnumC4237MHm A00(C5029Mfg c5029Mfg) throws 0Up {
        switch (c5029Mfg.A01.ordinal()) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
                return EnumC4237MHm.CREATE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 6:
                return EnumC4237MHm.WRITE;
            case 4:
            case 5:
                return EnumC4237MHm.EDIT;
            case 8:
                return EnumC4237MHm.MUSIC;
            case 15:
                return EnumC4237MHm.AI_VOICE;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final EnumC4245MHu A01(C5029Mfg c5029Mfg) throws 0Up {
        switch (c5029Mfg.A01.ordinal()) {
            case 0:
            case 4:
            case 5:
                return AbstractC5295Mlp.A00(ImagineSource.valueOf(c5029Mfg.A02));
            case TonePalette.NEUTRAL /* 1 */:
                return EnumC4245MHu.A0C;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 6:
                return AbstractC4963MeX.A00(AbstractC4964MeY.A00(c5029Mfg.A02));
            case 7:
            case 13:
            case 14:
                return EnumC4245MHu.A0n;
            case 8:
                String str = c5029Mfg.A02;
                if (str.equals("FB_STORIES_CREATION")) {
                    return EnumC4245MHu.A0A;
                }
                throw 001.A0O(str);
            case 9:
            case 10:
            case 11:
            case 12:
            case 15:
            case 18:
                return EnumC4245MHu.A0B;
            case 16:
                return EnumC4245MHu.A11;
            case 17:
                return EnumC4245MHu.A08;
            default:
                throw 18k.A1A();
        }
    }
}
