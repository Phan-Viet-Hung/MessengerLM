package X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lkp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2927Lkp extends 1NX {
    public Function0 A00;
    public Function0 A01;
    public Function1 A02;
    public boolean A03;
    public boolean A04;

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        r29.A09(2030503309, 0);
        try {
            2Vu r5 = AbstractC1602L6v.A0X(r29, C1629L7w.A03(this, 140));
            1PS r2 = r29.A0D;
            Context context = r2.A0B;
            int iA01 = Fv5.A01(1js.A0E, r2);
            r29.A09(2030503310, 0);
            CharSequence charSequence = (CharSequence) 2Gp.A00(r29, new NMI(iA01, 11, context, this), new Object[]{Integer.valueOf(iA01)});
            r29.A07();
            Integer num = 0Rv.A00;
            C5078Mgb c5078MgbA00 = C5078Mgb.A00(2ZT.A0I(r29, 2132030380), null, num);
            C2454LcL c2454LcL = new C2454LcL(charSequence, 0Rv.A01);
            C5597MsT c5597MsT = C5597MsT.A00;
            Boolean bool = (Boolean) r5.getValue();
            boolean z = this.A04;
            C6616NOn c6616NOnA02 = z ? C6616NOn.A02(r5, this, 78) : C6616NOn.A02(r5, this, 79);
            Integer num2 = 0Rv.A0C;
            FDSListCell fDSListCell = new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, null, c5597MsT, 1js.A08, null, null, c5078MgbA00, c2454LcL, null, bool, num, num2, num, num, num, null, c6616NOnA02, true);
            return !z ? fDSListCell : new 2IP(20Y.A0C(1Rt.A02, 0.4f), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(fDSListCell), false);
        } catch (Throwable th) {
            r29.A07();
            throw th;
        }
    }
}
