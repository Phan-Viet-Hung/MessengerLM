package X;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.N9w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6295N9w implements Runnable {
    public static final String __redex_internal_original_name = "TranslationInstantFeedbackHelper$onTranslationEnabledChanged$1";
    public final /* synthetic */ C5541MrY A00;
    public final /* synthetic */ boolean A01;

    public RunnableC6295N9w(C5541MrY c5541MrY, boolean z) {
        this.A01 = z;
        this.A00 = c5541MrY;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A01) {
            C5541MrY c5541MrY = this.A00;
            d8D d8d = c5541MrY.A05;
            if (d8d.A0F) {
                1PS r9 = c5541MrY.A07;
                Context context = r9.A0B;
                String strA02 = EtD.A02(d8d.A08);
                String strA0x = strA02 != null ? 4HW.A0x(context, strA02, c5541MrY.A01) : context.getString(c5541MrY.A00);
                String string = context.getString(c5541MrY.A02);
                C1822LGo c1822LGoA0D = AbstractC5347Mmr.A0D(r9, strA0x);
                C1845LHy c1845LHy = new C1845LHy(r9);
                c1845LHy.A00 = EnumC4114MCj.A02;
                c1845LHy.A0X(ady.AB0);
                c1822LGoA0D.A02 = C5210Mjm.A01(c1845LHy);
                LGD lgd = new LGD(r9);
                lgd.A05 = string;
                lgd.A0W(string);
                AbstractC5347Mmr.A0Y(lgd, c1822LGoA0D, new 2LP((1PS) null, (Function0) null, C6610NOh.A03(c5541MrY, 75)));
                MMk mMkA00 = AbstractC4862Mct.A00(C5541MrY.A08, MXK.A01, c1822LGoA0D, new C5624Msu(c5541MrY, 1), null, r9, 0Rv.A0u);
                c5541MrY.A06 = mMkA00;
                mMkA00.A01();
                gbW gbw = gbW.A1x;
                FtQ ftQ = c5541MrY.A04;
                if (ftQ != null) {
                    ftQ.EB0(gbw, 0Rv.A01);
                    return;
                }
                return;
            }
        }
        C5541MrY c5541MrY2 = this.A00;
        MMk mMk = c5541MrY2.A06;
        if (mMk != null) {
            mMk.A00();
        }
        c5541MrY2.A06 = null;
    }
}
