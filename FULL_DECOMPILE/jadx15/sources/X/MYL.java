package X;

import com.meta.metaai.voicecard.conversationstarters.service.MetaAiConversationStartersNetworkService;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MYL {
    public int A00;
    public MetaAiConversationStartersNetworkService A01;
    public boolean A02;

    public static final MYL A00(InterfaceC6707NSb interfaceC6707NSb) {
        5tF r0 = AbstractC1601L6u.A0N(interfaceC6707NSb);
        MetaAiConversationStartersNetworkService metaAiConversationStartersNetworkService = new MetaAiConversationStartersNetworkService();
        metaAiConversationStartersNetworkService.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        19H.A02(98868);
        int iA09 = 18k.A09(1B2.A09(), 36598331180322948L);
        MYL myl = new MYL();
        myl.A01 = metaAiConversationStartersNetworkService;
        myl.A00 = iA09;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return myl;
    }
}
