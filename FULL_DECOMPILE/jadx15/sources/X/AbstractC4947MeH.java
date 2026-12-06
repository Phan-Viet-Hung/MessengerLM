package X;

import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MeH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4947MeH {
    public static final AbstractC4520MSx A00(5Ch r8, MetaAiVoiceState metaAiVoiceState) {
        int iIntValue;
        Integer num;
        csz.A0n(r8);
        if ((r8 instanceof 1xg) || (r8 instanceof 1xh)) {
            return C3910M4a.A00;
        }
        if (!(r8 instanceof C2549LeX)) {
            if (!(r8 instanceof 1xe)) {
                throw 18k.A1A();
            }
            if (metaAiVoiceState != null) {
                int i = metaAiVoiceState.state;
                if (i == 1) {
                    return C3911M4b.A00;
                }
                if (i == 2) {
                    return C3913M4d.A00;
                }
                if (i == 3) {
                    return C3912M4c.A00;
                }
            }
            return M4Z.A00;
        }
        C2549LeX c2549LeX = (C2549LeX) r8;
        Integer num2 = c2549LeX.A00;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            if (iIntValue2 == 38) {
                num = 0Rv.A0C;
            } else if (iIntValue2 == 15) {
                num = 0Rv.A0N;
            } else if (iIntValue2 == 31 || iIntValue2 == 6) {
                num = 0Rv.A0Y;
            }
            M4Y m4y = new M4Y();
            m4y.A00 = num;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return m4y;
        }
        boolean z = c2549LeX.A02;
        boolean z2 = !z;
        boolean z3 = num2 != null && num2.intValue() == 40;
        boolean z4 = true;
        if (num2 == null || ((iIntValue = num2.intValue()) != 3 && iIntValue != 7)) {
            z4 = false;
        }
        return new C3914M4e(c2549LeX.A01, z2, z3, z4, z);
    }

    public static final boolean A01(AbstractC4520MSx abstractC4520MSx) {
        csz.A0q(abstractC4520MSx, 0);
        return abstractC4520MSx.equals(M4Z.A00) || AbstractC4520MSx.A00(abstractC4520MSx) || abstractC4520MSx.equals(C3913M4d.A00) || abstractC4520MSx.equals(C3912M4c.A00);
    }
}
