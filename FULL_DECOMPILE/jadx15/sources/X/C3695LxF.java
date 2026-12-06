package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3695LxF extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A02;

    public C3695LxF() {
        super("DismissBannerBottomSheetHeaderComponent");
    }

    public 1Jx A0w(1PS r13) {
        String str = this.A02;
        String str2 = this.A01;
        2pS r4 = 2pQ.A00(r13, 0);
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r13);
        if (str == null) {
            ((AbstractC5347Mmr) c1826LGsA0I).A00 = true;
        }
        AbstractC5347Mmr.A0b(c1826LGsA0I, str);
        2JS r9 = 2JS.A04;
        c1826LGsA0I.AAd(r9);
        2J8 r6 = 2J8.A05;
        c1826LGsA0I.A0Y(r6, 24.0f);
        2J8 r5 = 2J8.A09;
        c1826LGsA0I.A0Y(r5, 16.0f);
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        MDF mdf = MDF.A02;
        AbstractC5347Mmr.A0a(c1826LGsA0I, c5174MiEA00, mdf);
        CallerContext callerContext = CallerContext.A08;
        AbstractC5347Mmr.A0O(callerContext, c1826LGsA0I, r4);
        C1826LGs c1826LGsA0I2 = AbstractC5347Mmr.A0I(r13);
        if (str2 == null) {
            ((AbstractC5347Mmr) c1826LGsA0I2).A00 = true;
        }
        c1826LGsA0I2.A06 = str2;
        c1826LGsA0I2.A03 = MEL.BODY2;
        c1826LGsA0I2.AAd(r9);
        c1826LGsA0I2.A0Y(r6, 24.0f);
        c1826LGsA0I2.A0Y(2J8.A0A, 10.0f);
        c1826LGsA0I2.A0Y(r5, 16.0f);
        c1826LGsA0I2.A0X(r5, 4.0f);
        C5174MiE c5174MiEA01 = C5174MiE.A00();
        c5174MiEA01.A03(mdf);
        AbstractC5347Mmr.A0W(1js.A1M, c1826LGsA0I2, c5174MiEA01);
        AbstractC5347Mmr.A0O(callerContext, c1826LGsA0I2, r4);
        2Ib r1 = 2IW.A00(r13);
        r1.A24(new LHT());
        r1.A1Y(r6, 20.0f);
        r1.A1Y(r5, 7.0f);
        r4.A27(r1.A23());
        return r4.A22();
    }

    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
