package X;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.facepile.FDSFacepile;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lqn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3297Lqn extends 1NX {
    public static final CallerContext A03 = CallerContext.A0A("ThreadsSocialProofComponent");
    public FbUserSession A00;
    public XWI A01;
    public String A02;

    public 1Jx render(2Gk r39) {
        InterfaceC6958Nan interfaceC6958NanAFG;
        int iDKn;
        int i;
        Integer num;
        NVP nvp;
        NVP nvp2;
        csz.A0q(r39, 0);
        r39.A09(-1683779472, 0);
        try {
            2Vu r3 = L7B.A02(r39, 135);
            r39.A09(-1683779471, 0);
            2Vw.A00(r39, C6571NMt.A02(r39, r3, this, 68), new Object[]{Unit.INSTANCE});
            NVQ nvq = (NVQ) Fv4.A0i(r39, r3);
            if (nvq == null || (iDKn = (interfaceC6958NanAFG = nvq.AFG()).DKn()) == 0) {
                return AbstractC1600L6t.A0P();
            }
            ImmutableList immutableListCTB = interfaceC6958NanAFG.CTB();
            String strBnA = (immutableListCTB == null || (nvp2 = (NVP) QJb.A13(immutableListCTB, 0)) == null) ? null : nvp2.AFH().BnA();
            ImmutableList immutableListCTB2 = interfaceC6958NanAFG.CTB();
            String strBnA2 = (immutableListCTB2 == null || (nvp = (NVP) QJb.A13(immutableListCTB2, 1)) == null) ? null : nvp.AFH().BnA();
            String strD4r = interfaceC6958NanAFG.D4r();
            if (strD4r == null || strD4r.length() == 0) {
                if (strBnA == null || strBnA.length() == 0) {
                    strD4r = "";
                } else {
                    if (iDKn == 1) {
                        i = 2132038120;
                    } else if (iDKn == 2 || strBnA2 == null) {
                        i = 2132038122;
                    } else {
                        strD4r = Fv5.A0y(r39, strBnA, strBnA2, 2132038118);
                    }
                    strD4r = 2ZT.A0J(r39, strBnA, i);
                }
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            ImmutableList immutableListCTB3 = interfaceC6958NanAFG.CTB();
            if (immutableListCTB3 == null) {
                immutableListCTB3 = ImmutableList.of();
            }
            DPY dpyA0V = 18l.A0V(immutableListCTB3);
            while (dpyA0V.hasNext()) {
                String strCj3 = ((NVP) dpyA0V.next()).AFH().Cj3();
                if (strCj3 == null) {
                    strCj3 = "";
                }
                builder.add(new MWM(strCj3));
            }
            int iA09 = 18k.A09(1B2.A06(), 72621020735078855L);
            int iA010 = 18k.A09(1B2.A06(), 72621020735930828L);
            int i2 = iDKn;
            if (iDKn > iA010) {
                i2 = iA010;
            }
            2JS r32 = 2JS.A04;
            1Rt r28 = 2H1.A02(2H1.A0W(1Rt.A02, Fv5.A0l()));
            ArrayList arrayListA0z = 001.A0z();
            if (iA09 != 32) {
                num = iA09 != 40 ? 0Rv.A0C : 0Rv.A0Y;
            } else {
                num = 0Rv.A0N;
            }
            ImmutableList immutableListA00 = 393.A00(builder);
            Integer num2 = 0Rv.A00;
            CallerContext callerContext = A03;
            SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(strD4r);
            String str = strBnA;
            if (strBnA == null) {
                str = "";
            }
            int iA0V = QJX.A0V(strD4r, str, 0, false);
            if (iA0V != -1) {
                StyleSpan styleSpanA0J = AbstractC1600L6t.A0J(1);
                if (strBnA == null) {
                    strBnA = "";
                }
                spannableStringBuilderA0A.setSpan(styleSpanA0J, iA0V, strBnA.length() + iA0V, -16777216);
            }
            String str2 = strBnA2;
            if (strBnA2 == null) {
                str2 = "";
            }
            int iA0V2 = QJX.A0V(strD4r, str2, 0, false);
            if (iA0V2 != -1) {
                StyleSpan styleSpanA0J2 = AbstractC1600L6t.A0J(1);
                if (strBnA2 == null) {
                    strBnA2 = "";
                }
                spannableStringBuilderA0A.setSpan(styleSpanA0J2, iA0V2, strBnA2.length() + iA0V2, -16777216);
            }
            C5072MgU c5072MgU = new C5072MgU(spannableStringBuilderA0A, null);
            C4742Mau c4742Mau = new C4742Mau(strD4r, C6615NOm.A04(interfaceC6958NanAFG, this, 6));
            1js r0 = 1js.A2N;
            C5600MsW c5600MsW = new C5600MsW();
            c5600MsW.A00 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(FDSFacepile.A03(callerContext, null, c5600MsW, c4742Mau, c5072MgU, num, num2, num2, num2, immutableListA00, i2, iDKn));
            return new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, r32, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r39.A07();
            throw th;
        }
    }
}
