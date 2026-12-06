package X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MzC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6002MzC implements InterfaceC6731NSz {
    public FbUserSession A00;
    public MigColorScheme A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6731NSz
    public 1Jx Dr8(C5136Mhb c5136Mhb) throws 0Up {
        int i;
        1Rt r5 = 2Jv.A07(Fv4.A0S(Fv3.A0S(c5136Mhb, 0), c5136Mhb.A00), "").A00(c5136Mhb.A01);
        C4744Maw c4744Maw = c5136Mhb.A03;
        if (c4744Maw.equals(MWB.A05) && c5136Mhb.A04 == null) {
            MigColorScheme migColorScheme = this.A01;
            1i4 r3 = 1i4.A49;
            1zw r4 = 1zw.A07;
            5Dq r6 = AbstractC4925Mdv.A00(c5136Mhb.A02);
            Integer num = c5136Mhb.A05;
            Integer num2 = 0Rv.A00;
            if (num != num2) {
                num2 = 0Rv.A01;
            }
            return new 8zP(ImageView.ScaleType.CENTER_INSIDE, r3, r4, r5, r6, migColorScheme, num2);
        }
        int iIntValue = c5136Mhb.A05.intValue();
        if (iIntValue == 0) {
            i = c4744Maw.A01;
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            i = c4744Maw.A00;
        }
        Integer num3 = c5136Mhb.A04;
        int iIntValue2 = num3 != null ? num3.intValue() : this.A01.FZ9(AbstractC4925Mdv.A00(c5136Mhb.A02));
        C2763LiB c2763LiB = new C2763LiB();
        c2763LiB.A01 = i;
        c2763LiB.A00 = iIntValue2;
        c2763LiB.A02 = r5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2763LiB;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6731NSz
    public 1Jx E8D(C5147Mhm c5147Mhm) throws 0Up {
        CharSequence charSequence = c5147Mhm.A05;
        20V r13 = AbstractC4925Mdv.A01(c5147Mhm.A06);
        5Dq r11 = AbstractC4925Mdv.A00(c5147Mhm.A04);
        MigColorScheme migColorScheme = this.A01;
        2Qs r9 = c5147Mhm.A03;
        int i = c5147Mhm.A00;
        TextUtils.TruncateAt truncateAt = c5147Mhm.A01;
        if (truncateAt == null) {
            truncateAt = TextUtils.TruncateAt.END;
        }
        boolean z = c5147Mhm.A07;
        return new 2QO(Layout.Alignment.ALIGN_NORMAL, truncateAt, 1VA.A03, (5nA) null, c5147Mhm.A02, r9, 2QN.A04, r11, (5Dq) null, r13, migColorScheme, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, true, false, z, false, false, false, false);
    }
}
