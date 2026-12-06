package X;

import com.meta.metaai.promptsheet.creation.impl.data.ThreadPromptSheetAIRepository;
import java.util.concurrent.ConcurrentHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MfE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5005MfE {
    public static final ConcurrentHashMap A00 = 7Br.A1A();
    public static final 5zU A01;

    static {
        1Eg r1 = new 1Eg((5Jf) null);
        3CK r0 = 1GE.A00;
        A01 = Dhh.A10(r1, 7Mr.A01);
    }

    public static final void A00(InterfaceC6707NSb interfaceC6707NSb, M9B m9b, String str) {
        boolean zA1U = 18m.A1U(str, interfaceC6707NSb);
        ConcurrentHashMap concurrentHashMap = A00;
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        Integer num = 0Rv.A00;
        1tR r3 = 1wP.A02(num, 64, zA1U ? 1 : 0);
        ThreadPromptSheetAIRepository threadPromptSheetAIRepository = new ThreadPromptSheetAIRepository(interfaceC6707NSb);
        5zU r2 = A01;
        1Gc r0 = 1G9.A03(num, 1Eu.A00, new NID(threadPromptSheetAIRepository, m9b, (5Bx) null, (Fuj) r3), r2);
        C4373MNa c4373MNa = new C4373MNa();
        c4373MNa.A01 = r3;
        c4373MNa.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        concurrentHashMap.put(str, c4373MNa);
    }
}
