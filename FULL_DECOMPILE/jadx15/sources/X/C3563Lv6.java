package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.status.common.bubble.StatusBubbleAudioPlaybackComponent$render$3;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lv6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3563Lv6 extends 1NX {
    public static final long[] A0A = {2000, 3000, 5000, 8000, 12000};
    public FbUserSession A00;
    public C4356MMg A01;
    public StatusElementModel$StatusAudioElementModel A02;
    public C5326MmW A03;
    public Long A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public boolean A08;
    public boolean A09;

    public static final boolean A03(Long l) {
        if (l == null || l.longValue() <= 0) {
            return false;
        }
        int iOrdinal = ((0ry) AbstractC1600L6t.A0y()).ordinal();
        if (iOrdinal != 1) {
            return iOrdinal == 0;
        }
        return 190.A01(16895).isPresent();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x0216  */
    /* JADX WARN: Code duplicated, block: B:63:0x021e  */
    public 1Jx render(2Gk r34) {
        boolean z;
        boolean z2;
        boolean z3;
        csz.A0q(r34, 0);
        r34.A09(-1270546982, 0);
        try {
            FbUserSession fbUserSession = this.A00;
            StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = this.A02;
            C5292Mlm c5292Mlm = (C5292Mlm) 2Gp.A00(r34, C6559NMh.A02(this, 56), new Object[]{fbUserSession, statusElementModel$StatusAudioElementModel.A02, Boolean.valueOf(this.A08)});
            r34.A07();
            r34.A09(-1270546981, 0);
            Long l = this.A04;
            C1664L9f.A04(r34, c5292Mlm, this, new Object[]{c5292Mlm, l}, 33);
            r34.A07();
            r34.A09(-1270546980, 0);
            C1664L9f.A04(r34, c5292Mlm, this, new Object[]{c5292Mlm, statusElementModel$StatusAudioElementModel}, 34);
            r34.A07();
            Context context = r34.A0D.A0B;
            r34.A09(-1270546979, 0);
            2nS.A00(r34, new StatusBubbleAudioPlaybackComponent$render$3(context, this, c5292Mlm, null), new Object[]{c5292Mlm, l});
            r34.A07();
            r34.A09(-1270546978, 0);
            int iA00 = 001.A00(4a9.A01(r34, c5292Mlm.A0P));
            r34.A07();
            r34.A09(-1270546977, 0);
            2nS.A00(r34, new NHg(context, this, c5292Mlm, (5Bx) null, iA00), new Object[]{c5292Mlm, Integer.valueOf(iA00), l});
            r34.A07();
            r34.A09(-1270546976, 0);
            int iA01 = 001.A00(4a9.A01(r34, c5292Mlm.A0N));
            r34.A07();
            String strA0I = 2ZT.A0I(r34, 2132038507);
            r34.A09(-1270546975, 0);
            2Vw.A00(r34, new NMP(context, this, c5292Mlm, strA0I, iA01, 2), new Object[]{Integer.valueOf(iA01)});
            r34.A07();
            r34.A09(-1270546974, 0);
            EnumC4095MBp enumC4095MBp = (EnumC4095MBp) 4a9.A01(r34, c5292Mlm.A0Q);
            r34.A07();
            r34.A09(-1270546973, 0);
            boolean zA1b = AbstractC1603L6w.A1b(r34, c5292Mlm.A0M);
            r34.A09(-732250699, 0);
            StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel2 = (StatusElementModel$StatusAudioElementModel) 4a9.A01(r34, c5292Mlm.A0K);
            r34.A07();
            r34.A09(-732250698, 0);
            boolean zA1b2 = AbstractC1603L6w.A1b(r34, c5292Mlm.A0L);
            r34.A09(-732250697, 0);
            float fA02 = 18k.A02(4a9.A01(r34, c5292Mlm.A0O));
            r34.A07();
            r34.A09(-732250696, 0);
            C1664L9f.A04(r34, enumC4095MBp, this, new Object[]{enumC4095MBp, this.A03}, 35);
            r34.A07();
            r34.A09(-732250695, 0);
            2nS.A00(r34, new NIC(enumC4095MBp, (5Bx) null, c5292Mlm, 28), new Object[]{c5292Mlm, enumC4095MBp});
            r34.A07();
            r34.A09(-732250694, 0);
            2Vw.A00(r34, C6559NMh.A02(c5292Mlm, 52), new Object[]{c5292Mlm});
            r34.A07();
            r34.A09(-732250693, 0);
            2Vw.A00(r34, C6559NMh.A02(c5292Mlm, 53), new Object[]{c5292Mlm, enumC4095MBp});
            r34.A07();
            r34.A09(-732250692, 0);
            Boolean bool = (Boolean) 4a9.A00(r34, C6559NMh.A02(this, 54), new C6438NGg(this, null, 5), new Object[]{this.A01});
            boolean zBooleanValue = bool.booleanValue();
            r34.A07();
            r34.A09(-732250691, 0);
            C6565NMn.A01(r34, c5292Mlm, new Object[]{c5292Mlm, bool}, 21, zBooleanValue);
            r34.A07();
            r34.A09(-732250690, 0);
            Function1 function1A0r = Fv4.A0r(r34, C6611NOi.A03(c5292Mlm, 18));
            r34.A09(-732250668, 0);
            02y r4 = c5292Mlm.A0C;
            AZb aZb = (AZb) 2Gp.A00(r34, C6559NMh.A02(c5292Mlm, 55), new Object[]{c5292Mlm, r4 != null ? (String) r4.first : null});
            r34.A07();
            EnumC4095MBp enumC4095MBp2 = EnumC4095MBp.LOADING;
            if (enumC4095MBp != enumC4095MBp2) {
                z = enumC4095MBp == EnumC4095MBp.PLAYING;
            }
            r34.A09(-732250667, 0);
            Function0 function0A11 = Fv3.A11(r34, new C6524NKy(9, c5292Mlm, this, z));
            2JS r17 = 2JS.A04;
            1Rt r12 = 2QR.A06(1Rt.A02, function1A0r, Dhh.A01(this.A09 ? 1 : 0), 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            if (!z) {
                z2 = zA1b2;
            }
            if (enumC4095MBp != enumC4095MBp2) {
                z3 = zA1b2;
            }
            Function0 function0 = null;
            if (zA1b) {
                function0 = function0A11;
            }
            arrayListA0z.add(new C3530LuZ(statusElementModel$StatusAudioElementModel2, function0, fA02, z2, z3, false));
            if (z && aZb != null) {
                arrayListA0z.add(new Tk1(7tU.A09, (7tW) null, c5292Mlm.A07, aZb, c5292Mlm.A08, false, true));
            }
            return new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r17, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
