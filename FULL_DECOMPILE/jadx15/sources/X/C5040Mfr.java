package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.shared.model.MetaAILoggingParams;

/* JADX INFO: renamed from: X.Mfr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5040Mfr {
    public InterfaceC6707NSb A00;
    public InterfaceC6738NTg A01;
    public MJ9 A02;
    public MetaAILoggingParams A03;
    public Integer A04;
    public String A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final EnumC4237MHm A00(Integer num) throws 0Up {
        switch (num.intValue()) {
            case 0:
                return EnumC4237MHm.WRITE;
            case TonePalette.NEUTRAL /* 1 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
                return EnumC4237MHm.RESPONSE_CARD;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return EnumC4237MHm.AI_LOOKUP;
            case 3:
                return EnumC4237MHm.AI_VOICE;
            case 4:
                return EnumC4237MHm.THREAD_DETERMINISTIC;
            case 9:
            case 10:
                return EnumC4237MHm.VOWEL;
            case 12:
                return EnumC4237MHm.CREATE;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final EnumC4245MHu A01(MJ9 mj9) throws 0Up {
        if (mj9 instanceof C3987M7k) {
            return AbstractC5295Mlp.A00(((C3987M7k) mj9).A00);
        }
        if (mj9 instanceof C3988M7l) {
            return AbstractC4963MeX.A00(((C3988M7l) mj9).A00);
        }
        if (mj9 instanceof C3989M7m) {
            switch (AbstractC1601L6u.A06(((C3989M7m) mj9).A00)) {
                case 0:
                    return EnumC4245MHu.A0b;
                case TonePalette.NEUTRAL /* 1 */:
                    return EnumC4245MHu.A0g;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    return EnumC4245MHu.A0l;
                case 3:
                case 6:
                    return EnumC4245MHu.A0B;
                case 4:
                    return EnumC4245MHu.A0H;
                case 5:
                    return EnumC4245MHu.A0O;
                case 7:
                    return EnumC4245MHu.A02;
                case 8:
                    return EnumC4245MHu.A0t;
                default:
                    throw 18k.A1A();
            }
        }
        if (mj9 instanceof C3986M7j) {
            int iA09 = AbstractC1600L6t.A09(((C3986M7j) mj9).A00);
            if (iA09 != 0) {
                if (iA09 != 1) {
                    throw 18k.A1A();
                }
            }
            return EnumC4245MHu.A0b;
        }
        if (mj9 instanceof C3985M7i) {
            if (AbstractC1600L6t.A09(((C3985M7i) mj9).A00) != 0) {
                throw 18k.A1A();
            }
        } else if (!(mj9 instanceof C3991M7o)) {
            if (!csz.areEqual(mj9, C3990M7n.A00)) {
                throw 18k.A1A();
            }
            return EnumC4245MHu.A0B;
        }
        return EnumC4245MHu.A0r;
    }
}
