package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MeQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4956MeQ {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final String A00(MCP mcp) throws 0Up {
        switch (4HW.A03(mcp)) {
            case 0:
                return "BOT_FEEDBACK_POSITIVE";
            case TonePalette.NEUTRAL /* 1 */:
                return "BOT_FEEDBACK_NEGATIVE";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "BOT_FEEDBACK_NEGATIVE_HELPFUL";
            case 3:
                return "BOT_FEEDBACK_NEGATIVE_ACCURATE";
            case 4:
                return "BOT_FEEDBACK_NEGATIVE_INTERESTING";
            case 5:
                return "BOT_FEEDBACK_NEGATIVE_SAFE";
            case 6:
                return "BOT_FEEDBACK_NEGATIVE_NOT_VISUALLY_APPEALING";
            case 7:
                return "BOT_FEEDBACK_NEGATIVE_IP_VIOLATION";
            case 8:
                return "BOT_FEEDBACK_NEGATIVE_OTHER";
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final String A01(MJ9 mj9) throws 0Up {
        csz.A0n(mj9);
        if (mj9 instanceof C3988M7l) {
            return "WRITE_WITH_AI";
        }
        if (mj9 instanceof C3987M7k) {
            return "IMAGINE";
        }
        if (mj9 instanceof C3989M7m) {
            return "META_AI_VOICE";
        }
        if ((mj9 instanceof C3985M7i) || (mj9 instanceof C3986M7j)) {
            return "CHAT_DEP_SHEET";
        }
        if (mj9 instanceof C3991M7o) {
            return "TRANSPARENCY_AND_CONTROL_SIGNAL_FEEDBACK";
        }
        if (mj9.equals(C3990M7n.A00)) {
            return "RESPONSE_CARD";
        }
        throw 18k.A1A();
    }
}
