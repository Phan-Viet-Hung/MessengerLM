package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.threading.model.MetaAiThreadingChat;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.meta.metaai.shared.socialentity.data.SocialEntityProfileRemoteDataSource;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KfF extends Vuz implements 1X3 {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfF(int i, 5Bx r3) {
        super(4, r3);
        this.$t = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        5Bx r6 = (5Bx) obj4;
        switch (this.$t) {
            case 0:
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i = 1;
                break;
            default:
                i = 2;
                break;
        }
        KfF kfF = new KfF(i, r6);
        kfF.A01 = obj;
        kfF.A02 = obj2;
        kfF.A03 = obj3;
        return kfF.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    public final Object invokeSuspend(Object obj) {
        TcP tcO;
        boolean z;
        switch (this.$t) {
            case 0:
                04J r2 = (04J) this.A01;
                Set set = (Set) this.A02;
                java.util.Map map = (java.util.Map) this.A03;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                if (r2 == null) {
                    return J08.A00;
                }
                Object obj2 = r2.value;
                if (obj2 instanceof 04K) {
                    return J07.A00;
                }
                QJa qJa = (List) obj2;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                ArrayList<MetaAiThreadingChat.MetaAiThreadingChatItem> arrayListA0z = 001.A0z();
                for (Object obj3 : qJa) {
                    Dhi.A1C(((MetaAiThreadingChat.MetaAiThreadingChatItem) obj3).A03, obj3, arrayListA0z, set);
                }
                List listA1V = arrayListA0z;
                if (!map.isEmpty()) {
                    ArrayList arrayListA02 = 39B.A02(arrayListA0z);
                    for (MetaAiThreadingChat.MetaAiThreadingChatItem metaAiThreadingChatItem : arrayListA0z) {
                        String str = metaAiThreadingChatItem.A03;
                        Boolean bool = (Boolean) map.get(str);
                        if (bool != null) {
                            boolean zBooleanValue = bool.booleanValue();
                            String str2 = metaAiThreadingChatItem.A05;
                            String str3 = metaAiThreadingChatItem.A04;
                            String str4 = metaAiThreadingChatItem.A02;
                            long j = metaAiThreadingChatItem.A00;
                            ThreadKey threadKey = metaAiThreadingChatItem.A01;
                            boolean z2 = metaAiThreadingChatItem.A07;
                            HqD.A1P(str2, str3, str4, str);
                            csz.A0j(threadKey);
                            metaAiThreadingChatItem = new MetaAiThreadingChat.MetaAiThreadingChatItem(threadKey, str2, str3, str4, str, j, zBooleanValue, z2);
                        }
                        arrayListA02.add(metaAiThreadingChatItem);
                    }
                    listA1V = QJb.A1V(arrayListA02, new Kd8(5, new Kd7(7)));
                }
                csz.A0n(listA1V);
                J06 j06 = new J06();
                j06.A00 = listA1V;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j06;
            case TonePalette.NEUTRAL /* 1 */:
                com.facebook.messaging.encryptedbackups.utils.lce.Lce.Content content = (com.facebook.messaging.encryptedbackups.utils.lce.Lce) this.A01;
                UserAction userAction = (UserAction) this.A02;
                com.facebook.messaging.encryptedbackups.utils.lce.Lce lce = (com.facebook.messaging.encryptedbackups.utils.lce.Lce) this.A03;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                if (userAction != null) {
                    if (content instanceof com.facebook.messaging.encryptedbackups.utils.lce.Lce.Content) {
                        z = ((List) content.A00).size() > 1;
                    }
                    csz.A0o(lce);
                    tcO = new TcP();
                    tcO.A00 = userAction;
                    tcO.A01 = lce;
                    tcO.A02 = z;
                } else {
                    csz.A0n(content);
                    tcO = new TcO();
                    ((TcO) tcO).A00 = content;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tcO;
            default:
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A01;
                String str5 = (String) this.A02;
                MGZ mgz = (MGZ) this.A03;
                1HI r3 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(obj);
                    return obj;
                }
                04M.A01(obj);
                csz.A0n(interfaceC6707NSb);
                5tF r4 = 1dJ.A00(interfaceC6707NSb);
                this.A01 = null;
                this.A02 = null;
                this.A03 = null;
                this.A00 = 1;
                Object objA02 = 2qk.A02(this, new c7o(34p.A02(r4, SocialEntityProfileRemoteDataSource.A00(mgz, str5), 1Ip.A01), 6));
                return objA02 == r3 ? r3 : objA02;
        }
    }
}
