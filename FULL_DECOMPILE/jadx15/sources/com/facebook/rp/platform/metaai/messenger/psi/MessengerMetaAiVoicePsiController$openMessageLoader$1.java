package com.facebook.rp.platform.metaai.messenger.psi;

import X.04M;
import X.0ZN;
import X.18k;
import X.1HI;
import X.2qk;
import X.5Bx;
import X.C4719MaX;
import X.C5233MkC;
import X.C6436NGe;
import X.FZ9;
import X.Fuk;
import X.InterfaceC6713NSh;
import X.MSV;
import X.QJa;
import X.csz;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MessengerMetaAiVoicePsiController$openMessageLoader$1 implements InterfaceC6713NSh {
    public final /* synthetic */ C5233MkC A00;

    public MessengerMetaAiVoicePsiController$openMessageLoader$1(C5233MkC c5233MkC) {
        this.A00 = c5233MkC;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    @Override // X.InterfaceC6713NSh
    public Object EA0(String str, 5Bx r9) {
        C6436NGe c6436NGeA00;
        if (r9 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r9;
            if (c6436NGeA00.$t == 4) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r9, 4);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r9, 4);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r9, 4);
        }
        Object obj = c6436NGeA00.A02;
        1HI r5 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(obj);
            C4719MaX c4719MaX = this.A00.A06;
            if (!csz.areEqual(str, c4719MaX.A06)) {
                return QJa.A00;
            }
            Fuk fuk = c4719MaX.A0C;
            FZ9 fz9 = new FZ9(16, (5Bx) null);
            c6436NGeA00.A01 = null;
            c6436NGeA00.A00 = 1;
            if (2qk.A00(c6436NGeA00, fz9, fuk) == r5) {
                return r5;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return MSV.A00(0ZN.A00(), this.A00.A06.A0A);
    }
}
