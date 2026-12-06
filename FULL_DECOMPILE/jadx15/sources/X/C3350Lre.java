package X;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: X.Lre, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3350Lre extends 1NX {
    public FbUserSession A00;
    public 2Vu A01;
    public WDG A02;
    public Xc7 A03;
    public boolean A04;

    private final 0Li A03(YYM yym) {
        int iValueOf;
        int i;
        int iValueOf2;
        int i2;
        int i3;
        int i4;
        if (yym instanceof Wbq) {
            iValueOf = 2132018916;
            iValueOf2 = 2132026588;
            i2 = 2132033618;
        } else if (yym instanceof Ynr) {
            int iOrdinal = ((Ynr) yym).Bdv().ordinal();
            if (iOrdinal != 4) {
                if (iOrdinal == 2) {
                    i4 = 2132023367;
                } else if (iOrdinal != 5) {
                    i4 = 2132023360;
                } else {
                    iValueOf = 2132023366;
                    i3 = 2132023365;
                }
                iValueOf = Integer.valueOf(i4);
                i3 = 2132023359;
            } else {
                iValueOf = 2132023370;
                i3 = 2132023369;
            }
            iValueOf2 = Integer.valueOf(i3);
            i2 = 2132036540;
        } else {
            if (yym instanceof Ynn) {
                iValueOf = 2132018916;
                i = 2132035398;
                if (this.A01 == null) {
                    iValueOf2 = 2132035398;
                    i2 = 2132026575;
                }
            } else {
                iValueOf = 2132018916;
                i = 2132026589;
                if (yym instanceof Wbg) {
                    i = 2132022658;
                }
            }
            iValueOf2 = Integer.valueOf(i);
            i2 = 2132020255;
        }
        return new 0Li(iValueOf, iValueOf2, Integer.valueOf(i2));
    }

    public 1Jx render(2Gk r53) {
        Wbg wbg;
        csz.A0q(r53, 0);
        r53.A09(2070513519, 0);
        try {
            2Vw.A00(r53, new Vuq(this, 52), new Object[]{Unit.INSTANCE});
            r53.A07();
            LiveData liveData = this.A02.A07;
            r53.A09(2070513520, 0);
            Ynn ynn = (YYM) K22.A00(liveData, r53);
            r53.A07();
            r53.A09(2070513521, 0);
            2Vu r15 = AbstractC1602L6v.A0X(r53, L7G.A03(ynn, 46));
            1PS r0 = r53.A0D;
            20X r5 = 1Rt.A02;
            1js r19 = 1js.A2N;
            1Rt r42 = 20Y.A08(new L7W(10), 20Y.A0d(AbstractC5343Mmn.A0F(r19, r0, r5), true), 2J6.A0H());
            boolean z = ynn instanceof Ynn;
            XJU xju = z ? new XJU(r0.A0B, ynn) : null;
            2JS r45 = 2JS.A04;
            2JR r47 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            String strA0I = 2ZT.A0I(r53, 001.A00(A03(ynn).first));
            Integer num = 0Rv.A00;
            C5078Mgb c5078MgbA00 = C5078Mgb.A00(strA0I, null, num);
            2Vu r8 = this.A01;
            C5072MgU c5072MgU = new C5072MgU((r8 == null && z && xju != null) ? Fv5.A0y(r53, xju.A01, xju.A00, 2132021411) : 2ZT.A0I(r53, 001.A00(A03(ynn).second)), null);
            Integer num2 = 0Rv.A01;
            String strA0V = 0SF.A0V("res:/", 2132541578);
            Drawable drawableA0F = 2ZT.A0F(r53, 2132541578);
            EnumC4057MAc enumC4057MAc = EnumC4057MAc.NON_ACTOR;
            MI2 mi2 = MI2.SIZE_40;
            String strA0I2 = 2ZT.A0I(r53, 2132018916);
            CallerContext callerContextA0A = CallerContext.A0A("ThreadsMiniDownloaderComponent");
            MLS mls = new MLS();
            mls.A05 = strA0V;
            mls.A02 = mi2;
            arrayListA0z.add(new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, C2527LeB.A00(drawableA0F, callerContextA0A, enumC4057MAc, mls, strA0I2), new C2528LeC(MDy.A03, (r8 == null && z) ? MEC.A02 : MEC.A06, EnumC4139MDi.A03, 2ZT.A0I(r53, 001.A00(A03(ynn).third)), new YUc(25, r0, ynn, this)), r19, null, c5072MgU, c5078MgbA00, null, null, null, num2, num, num, num, num, null, null, true));
            if ((ynn instanceof Wbg) && (wbg = (Wbg) ynn) != null) {
                AbstractC1600L6t.A1U(r15, wbg.A00());
            }
            if (ynn instanceof Wbq) {
                r15.A02(7Bs.A0d());
            }
            if (this.A01 != null || !z) {
                C1669L9l c1669L9lA04 = C1670L9m.A04(r0);
                C1670L9m c1670L9m = c1669L9lA04.A00;
                c1670L9m.A01 = 8;
                c1670L9m.A06 = new int[]{Fv5.A01(1js.A1l, r0)};
                c1670L9m.A02 = Fv5.A01(1js.A1n, r0);
                c1669L9lA04.A25(Fv7.A02(r15));
                c1669L9lA04.A0j(10.0f);
                c1669L9lA04.A0g(93.0f);
                c1670L9m.A05 = true;
                c1669L9lA04.A1o("android.widget.ProgressBar");
                arrayListA0z.add(c1669L9lA04.A22());
            }
            return new 2IP(r42, (1S9) null, (1S9) null, r45, r45, r47, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r53.A07();
            throw th;
        }
    }
}
