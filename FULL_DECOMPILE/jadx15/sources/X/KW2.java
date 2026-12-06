package X;

import android.content.DialogInterface;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiThreadsDataRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KW2 implements InterfaceC0708KoL {
    public 21i A00;
    public String A01;
    public WeakReference A02;
    public final 19I A05 = 19H.A00(65605);
    public final 0V3 A07 = Hsm.A02(0Rv.A0C, this, 117);
    public final 19I A06 = 19h.A00(164170);
    public final Yoq A08 = Dhg.A11(1fX.A01);
    public final 19I A04 = 1DJ.A01((InterfaceC6707NSb) this.A07.getValue(), 115647);
    public final 19I A03 = 19h.A00(247375);

    public KW2(38y r3) {
        this.A02 = 18k.A10(r3);
    }

    public static final 38y A00(KW2 kw2) {
        38y r0;
        WeakReference weakReference = kw2.A02;
        if (weakReference == null || (r0 = (38y) weakReference.get()) == null) {
            throw 001.A0Q("Host fragment not attached");
        }
        return r0;
    }

    public static 22b A01(MetaAiThreadsDataRepository metaAiThreadsDataRepository) {
        return (22b) ((KW2) metaAiThreadsDataRepository.A03).A08.getValue();
    }

    public static void A02(KW2 kw2) {
        kw2.A08.Fpa((Object) null);
        kw2.A00 = null;
    }

    @Override // X.InterfaceC0708KoL
    public void FL0(ThreadKey threadKey, boolean z) {
        csz.A0q(threadKey, 0);
        38y r1 = A00(this);
        K3E k3e = (K3E) 19I.A0F(this.A04);
        if (z) {
            K3E.A01(r1.requireContext(), (DialogInterface.OnClickListener) null, threadKey, k3e, 22K.A0H, (Long) null, false);
        } else {
            r1.requireContext();
            K3E.A02(threadKey, k3e, 22K.A0H, (Long) null, false);
        }
    }
}
