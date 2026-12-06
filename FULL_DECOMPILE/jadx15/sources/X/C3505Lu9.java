package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.meta.metaai.shared.consentnux.data.MAINuxPrivacyConfig;
import com.meta.metaai.shared.consentnux.data.MAITextWithEntitiesModel;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lu9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3505Lu9 extends 1NX {
    public InterfaceC6707NSb A00;
    public C4378MNf A01;
    public LDE A02;

    public static final 2JV A03(int i) {
        return new 2JV(2H1.A0N(1Rt.A02, Fv7.A0x(i)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
    }

    public static void A04(65P r0, 1Rz r1, MGX mgx) {
        r1.A00(A03((int) AbstractC5346Mmq.A03(r0, mgx)));
    }

    public 1Jx render(2Gk r57) {
        C3678Lwy c3678Lwy;
        C2642LgE c2642LgE;
        C2811Lix c2811Lix;
        csz.A0q(r57, 0);
        r57.A09(-101684917, 0);
        try {
            LDE lde = this.A02;
            MAINuxPrivacyConfig mAINuxPrivacyConfig = (MAINuxPrivacyConfig) C6563NMl.A00(r57, this, new Object[]{lde}, 109);
            r57.A07();
            r57.A09(-101684916, 0);
            C6563NMl c6563NMlA03 = C6563NMl.A03(this, 108);
            Fuk fuk = lde.A03;
            hrL hrl = new hrL(fuk, 16);
            csz.A0f(fuk);
            r57.A09(1606093257, 0);
            try {
                Object objA00 = 2nN.A00(r57, c6563NMlA03, new Die(hrl, (5Bx) null, 49, 42), new Object[]{fuk});
                r57.A07();
                boolean zA1V = 001.A1V(objA00);
                r57.A07();
                r57.A09(-101684915, 0);
                Drawable drawableA02 = AbstractC5189MiZ.A02(r57, C6570NMs.A00(r57, this, 158), new Object[]{this.A01.A00});
                r57.A07();
                r57.A09(-101684914, 0);
                String strA15 = AbstractC1602L6v.A15(r57, C6571NMt.A02(r57, mAINuxPrivacyConfig, this, 135), new Object[]{mAINuxPrivacyConfig});
                r57.A09(-101684913, 0);
                int iA03 = Fv8.A03(r57, C6563NMl.A03(r57, 107), new Object[]{Unit.INSTANCE});
                20X r5 = 1Rt.A02;
                1Rt r46 = 2H1.A0R(r5, ANT.A0U(iA03));
                1Rz r2 = Fv3.A0a();
                A04(r57, r2, MGX.A2U);
                if (drawableA02 != null) {
                    c3678Lwy = new C3678Lwy(drawableA02, ImageView.ScaleType.CENTER_CROP, 2H1.A0L(2QL.A04(2QL.A05(AbstractC5346Mmq.A0I(r57, r5, MGW.A2F))), Fv5.A0l()));
                } else {
                    c3678Lwy = null;
                }
                r2.A00(c3678Lwy);
                String str = this.A01.A01;
                MGV mgv = MGV.A0a;
                MGY mgy = MGY.A2d;
                1QN r15 = 1QN.A01;
                MGX mgx = MGX.A2W;
                r2.A00(new C3489Ltt(null, null, 2H1.A0U(r5, AbstractC5346Mmq.A0K(r57, mgx)), r15, null, 1RT.A03, mgy, mgv, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                A04(r57, r2, MGX.A2V);
                if (strA15 != null) {
                    MMy mMy = new MMy();
                    mMy.A00 = strA15;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2642LgE = new C2642LgE();
                    c2642LgE.A00 = mMy;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c2642LgE = null;
                }
                r2.A00(c2642LgE);
                A04(r57, r2, MGX.A2S);
                MAITextWithEntitiesModel mAITextWithEntitiesModel = mAINuxPrivacyConfig.A01;
                if (mAITextWithEntitiesModel != null) {
                    InterfaceC6707NSb interfaceC6707NSb = this.A00;
                    1Rt r4 = 2QR.A06(2QR.A07(2H1.A0m(r5, AbstractC5346Mmq.A0K(r57, mgx), Fv5.A0l()), C6612NOj.A03(this, 76), 0.0f, 0.0f), C6612NOj.A03(this, 77), 0.0f, 0.0f);
                    csz.A0q(interfaceC6707NSb, 1);
                    c2811Lix = new C2811Lix();
                    c2811Lix.A02 = mAITextWithEntitiesModel;
                    c2811Lix.A01 = interfaceC6707NSb;
                    c2811Lix.A00 = r4;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c2811Lix = null;
                }
                r2.A00(c2811Lix);
                A04(r57, r2, MGX.A2T);
                1Rt r36 = 2H1.A0H(r5, Fv5.A0l());
                1Rz r6 = Fv3.A0a();
                String strA0I = 2ZT.A0I(r57, 2132029639);
                Integer num = 0Rv.A01;
                Integer num2 = 0Rv.A0Y;
                boolean zA0P = AbstractC5346Mmq.A0P(r57, MGU.A1E);
                C6563NMl c6563NMlA04 = C6563NMl.A03(this, 105);
                Integer numA0w = AbstractC1600L6t.A0w();
                r6.A00(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I, num, num2, num, numA0w, numA0w, c6563NMlA04, zA1V, zA0P));
                if (!mAINuxPrivacyConfig.A07) {
                    r6.A00(A03(8));
                    r6.A00(new C3485Ltp(null, null, null, null, null, null, null, null, 2ZT.A0I(r57, 2132029637), num, 0Rv.A0N, num, numA0w, numA0w, C6563NMl.A03(this, 106), zA1V, false));
                }
                r2.A00(new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r6.A00, false));
                A04(r57, r2, MGX.A2R);
                return new 2IP(r46, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r2.A00, false);
            } catch (Throwable th) {
                r57.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r57.A07();
            throw th2;
        }
    }
}
