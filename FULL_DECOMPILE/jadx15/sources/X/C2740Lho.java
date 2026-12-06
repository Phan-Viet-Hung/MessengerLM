package X;

import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lho, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2740Lho extends 1NX {
    public Handler A00;
    public 09m A01;
    public F7W A02;

    public 1Jx render(2Gk r27) {
        csz.A0q(r27, 0);
        r27.A09(641077052, 0);
        try {
            Function1 function1A02 = C6610NOh.A02(r27, this, 68);
            r27.A09(641077053, 0);
            2Vu r2 = Fv5.A0H(r27, C6557NMf.A02(this, 48));
            r27.A09(641077054, 0);
            F7W f7w = this.A02;
            C6569NMr.A04(r27, r2, this, new Object[]{f7w}, 8);
            if (((AYV) Fv4.A0i(r27, r2)).A00 != 0) {
                return null;
            }
            Integer num = 0Rv.A00;
            C5078Mgb c5078MgbA00 = C5078Mgb.A00(f7w.BXe(r27.A0D.A0B), null, num);
            C5593MsP c5593MsP = new C5593MsP(ady.ACA, EnumC4250MHz.OUTLINE, EnumC4106MCa.A02);
            C1836LHj c1836LHj = (C1836LHj) C1836LHj.A00.A0I("north_star_overflow_menu_more_info_item");
            C6616NOn c6616NOnA02 = C6616NOn.A02(function1A02, this, 8);
            return new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, c5593MsP, null, 1js.A2N, c1836LHj, null, c5078MgbA00, null, null, null, num, num, num, num, num, c6616NOnA02, null, true);
        } catch (Throwable th) {
            r27.A07();
            throw th;
        }
    }
}
