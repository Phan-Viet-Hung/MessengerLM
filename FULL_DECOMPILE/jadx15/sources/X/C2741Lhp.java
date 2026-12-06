package X;

import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lhp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2741Lhp extends 1NX {
    public Handler A00;
    public 09m A01;
    public FtS A02;

    public 1Jx render(2Gk r40) {
        csz.A0q(r40, 0);
        r40.A09(2053925662, 0);
        try {
            Function1 function1A02 = C6610NOh.A02(r40, this, 69);
            9A6 r9 = Fv3.A0Z();
            1PS r8 = r40.A0D;
            1js r14 = 1js.A0M;
            AbstractC5343Mmn.A0H(r9, r14, r8);
            AbstractC1601L6u.A1F(r9, 4MF.A01(r8), 4MH.A0l, r8);
            20X r0 = 1Rt.A02;
            long jA0T = 2J6.A0T();
            1Rt r29 = 20Y.A0S(20Y.A02(r9, AbstractC1603L6w.A0M(Fv6.A0N(r0, jA0T), 2J6.A0U(), jA0T)), "north_star_overflow_menu_external_browser_item");
            ArrayList arrayListA0z = 001.A0z();
            Integer num = 0Rv.A00;
            C5078Mgb c5078MgbA00 = C5078Mgb.A00(this.A02.BXe(r8.A0B), null, num);
            C5593MsP c5593MsP = new C5593MsP(ady.ACQ, EnumC4250MHz.OUTLINE, EnumC4106MCa.A02);
            C6616NOn c6616NOnA02 = C6616NOn.A02(function1A02, this, 9);
            arrayListA0z.add(new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, c5593MsP, null, r14, null, null, c5078MgbA00, null, null, null, num, num, num, num, num, c6616NOnA02, null, true));
            return new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r40.A07();
            throw th;
        }
    }
}
