package X;

import android.content.Context;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUX {
    public static final VoiceCardFragment A00(Context context, N0X n0x, Function1 function1) {
        csz.A0n(context);
        InterfaceC6707NSb interfaceC6707NSb = n0x.A00;
        C1655L8w c1655L8wA01 = C1655L8w.A01(75);
        M7R m7r = new M7R();
        m7r.A00 = interfaceC6707NSb;
        m7r.A01 = c1655L8wA01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        VoiceCardFragment voiceCardFragment = new VoiceCardFragment();
        N0U n0u = new N0U();
        n0u.A00 = m7r;
        n0u.A02 = function1;
        n0u.A01 = n0x;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        voiceCardFragment.setArguments(AbstractC5257Mkj.A00(n0u, m7r, interfaceC6707NSb));
        return voiceCardFragment;
    }
}
