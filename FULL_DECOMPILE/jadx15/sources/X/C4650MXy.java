package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MXy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4650MXy {
    public 5tF A00;
    public InterfaceC6707NSb A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final String A00(EnumC4082MBc enumC4082MBc) throws 0Up {
        switch (enumC4082MBc.ordinal()) {
            case 0:
                return "ASK_META_AI_PROMPTS";
            case TonePalette.NEUTRAL /* 1 */:
                return "CREATED_FOR_YOU_PROMPTS";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "CHAT_META_AI_PROMPTS";
            case 3:
                return "CHAT_SECTIONED_PROMPTS";
            case 4:
                return "Meta AI Poll";
            case 5:
                return "Meta AI";
            default:
                throw 18k.A1A();
        }
    }
}
