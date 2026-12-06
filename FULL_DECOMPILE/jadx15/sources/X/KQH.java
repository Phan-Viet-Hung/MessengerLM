package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.presence.plugins.core.threadsettingssubtitledata.ThreadSettingsSubtitleData;
import com.facebook.messaging.presence.plugins.core.threadsubtitledata.ThreadSubtitleData;
import com.facebook.user.model.UserKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQH implements ADO {
    public final int $t;
    public final Object A00;

    public KQH(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public final void F7e(4Xh r8, UserKey userKey) {
        switch (this.$t) {
            case 0:
                I1K.A04((I1K) this.A00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0o(r8);
                ((ThreadSettingsSubtitleData) this.A00).A02.A01(r8, (String) null);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0o(r8);
                ThreadSubtitleData threadSubtitleData = (ThreadSubtitleData) this.A00;
                if (!threadSubtitleData.A00.equals(r8)) {
                    if (r8.A07) {
                        4Xh r3 = threadSubtitleData.A00;
                        Integer num = r3.A06;
                        Integer num2 = 0Rv.A00;
                        if (num != num2) {
                            ThreadKey threadKey = threadSubtitleData.A05;
                            if (!r3.A05.containsKey(threadKey) && (r8.A06 == num2 || r8.A05.containsKey(threadKey))) {
                                ((1ZV) 19I.A0F(threadSubtitleData.A02)).A08();
                            }
                        }
                    }
                    threadSubtitleData.A06.A02(threadSubtitleData.A00);
                    threadSubtitleData.A00 = r8;
                }
                break;
            default:
                boolean zA1S = 18m.A1S(userKey, r8);
                JuA juA = (JuA) this.A00;
                ThreadKey threadKey2 = juA.A00;
                if (threadKey2 != null) {
                    if (threadKey2.A1b() == zA1S || threadKey2.A1h() == zA1S) {
                        java.util.Map map = juA.A04;
                        4Xh r4 = (4Xh) map.get(userKey);
                        if (r4 != null && r4.A06 == r8.A06) {
                            long jAbs = Math.abs(r8.A03 - r4.A03);
                            19I.A0H(juA.A03);
                            if (jAbs <= 600000) {
                            }
                        }
                        map.put(userKey, r8);
                        ADO ado = juA.A01;
                        if (ado != null) {
                            ado.F7e(r8, userKey);
                        }
                    }
                }
                break;
        }
    }
}
