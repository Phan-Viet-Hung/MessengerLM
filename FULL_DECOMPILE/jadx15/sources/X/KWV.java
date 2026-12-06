package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.message.threadheader.event.OnThreadHeaderActionClicked;
import com.facebook.xapp.messaging.message.threadheader.event.OnThreadHeaderActionFirstImpression;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWV implements 1L3 {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final String A02;

    public KWV(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A02 = threadKey.A1b() ? 18m.A0j(threadKey) : null;
    }

    public String DKz() {
        return "GroupChatThreadHeaderLoggingEventHandler";
    }

    public void DtC(5JK r16, String str) {
        JHN jhn;
        JHN jhn2;
        csz.A0n(r16);
        csz.A0o(str);
        if (!str.equals(ANQ.A00(749))) {
            if (!str.equals(4HV.A00(1317))) {
                throw 18n.A0M(str);
            }
            int iOrdinal = ((OnThreadHeaderActionFirstImpression) r16).A00.ordinal();
            if (iOrdinal == 19) {
                jhn = JHN.A07;
            } else if (iOrdinal == 24) {
                jhn = JHN.A05;
            } else if (iOrdinal == 102) {
                jhn = JHN.A0Q;
            } else if (iOrdinal != 18) {
                return;
            } else {
                jhn = JHN.A03;
            }
            ((elp) 1DJ.A06(this.A00, 229688)).A0B(new dPS(jhn, JGx.A02, (JHD) null, JHG.A0B, (JHG) null, (Integer) null, (Integer) null, this.A02, (String) null, QJa.A00, 4NS.A0N()));
            return;
        }
        Avf avfAue = ((OnThreadHeaderActionClicked) r16).A00.Aue();
        if (avfAue == Avf.A03) {
            ((elp) 1DJ.A06(this.A00, 229688)).A09(JHG.A0B, this.A01, (String) null);
            return;
        }
        int iOrdinal2 = avfAue.ordinal();
        if (iOrdinal2 == 19) {
            jhn2 = JHN.A07;
        } else if (iOrdinal2 == 24) {
            jhn2 = JHN.A05;
        } else if (iOrdinal2 != 102) {
            return;
        } else {
            jhn2 = JHN.A0Q;
        }
        ((elp) 1DJ.A06(this.A00, 229688)).A0A(new dPT(jhn2, JGx.A03, (JHD) null, JHG.A0B, (JHG) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, this.A02, (String) null, QJa.A00, 4NS.A0N()));
    }
}
