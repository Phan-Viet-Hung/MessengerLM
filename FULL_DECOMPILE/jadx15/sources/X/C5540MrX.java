package X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MrX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5540MrX implements Frd {
    public static final CallerContext A06 = CallerContext.A0A("ReaderModeInstantFeedbackHelper");
    public int A00;
    public int A01;
    public FtQ A02;
    public Dr0 A03;
    public MMk A04;
    public 1PS A05;

    public /* synthetic */ void EzO(boolean z) {
    }

    public void EzP(boolean z) {
        if (!z || !this.A03.A0D) {
            MMk mMk = this.A04;
            if (mMk != null) {
                mMk.A00();
            }
            this.A04 = null;
            return;
        }
        1PS r7 = this.A05;
        Context context = r7.A0B;
        String string = context.getString(this.A01);
        C1822LGo c1822LGo = new C1822LGo(r7);
        c1822LGo.A04.A02 = context.getString(this.A00);
        C1845LHy c1845LHy = new C1845LHy(r7);
        c1845LHy.A00 = EnumC4114MCj.A02;
        c1845LHy.A0X(ady.AJw);
        c1822LGo.A02 = C5210Mjm.A01(c1845LHy);
        LGD lgd = new LGD(r7);
        lgd.A05 = string;
        lgd.A0W(string);
        AbstractC5347Mmr.A0Y(lgd, c1822LGo, new 2LP((1PS) null, (Function0) null, new FfY(this, 77)));
        MXK mxk = MXK.A01;
        Integer num = 0Rv.A0u;
        MMk mMkA00 = AbstractC4862Mct.A00(A06, mxk, c1822LGo, new C5624Msu(this, 0), null, r7, num);
        this.A04 = mMkA00;
        mMkA00.A01();
        gbW gbw = gbW.A1U;
        FtQ ftQ = this.A02;
        if (ftQ != null) {
            ftQ.EB0(gbw, 0Rv.A01);
        }
    }
}
