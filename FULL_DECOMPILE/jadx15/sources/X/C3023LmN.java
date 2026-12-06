package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LmN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3023LmN extends 1NX {
    public 1Rt A00;
    public ImagineVideoPromptPiece A01;
    public ImagineVideoViewModel A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:29:0x0150  */
    public 1Jx render(2Gk r63) throws 0Up {
        5dD r21;
        4Yc r24;
        Function0 function0;
        boolean z;
        csz.A0q(r63, 0);
        r63.A09(-1285890011, 0);
        try {
            C5339Mmj c5339Mmj = (C5339Mmj) 4a9.A01(r63, this.A02.A0R);
            r63.A07();
            r63.A09(-1285890010, 0);
            long jA00 = iSV.A00(r63, 0, 2J6.A0J());
            r63.A07();
            r63.A09(-1285890009, 0);
            G2i g2i = (G2i) 2Gp.A00(r63, C6563NMl.A03(r63, 4), new Object[0]);
            r63.A07();
            long jA0H = 2J6.A0H();
            2JR r47 = 2JR.A03;
            2JS r45 = 2JS.A04;
            1Rt r8 = this.A00;
            1Rt r52 = 2H1.A0R(r8, 1S9.A06(jA00));
            ArrayList arrayListA0z = 001.A0z();
            MGU mgu = MGU.A0v;
            boolean zA0P = AbstractC5346Mmq.A0P(r63, mgu);
            1Rt r12 = 1Rt.A02;
            1Rt r11 = 2H1.A02(r12);
            1Rt r7 = zA0P ? 2H1.A0L(r11, Fv5.A0m()) : Fv6.A0O(2H1.A0a(r11, 1S9.A06(2J6.A0D()), Fv5.A0m()), jA0H);
            1Rt r13 = 2QL.A07(AbstractC5346Mmq.A0P(r63, mgu) ? r12 : AbstractC1601L6u.A0R(g2i, r12), 1.7777778f);
            ImagineVideoPromptPiece imagineVideoPromptPiece = this.A01;
            String str = imagineVideoPromptPiece.A05;
            if (str == null || str.length() == 0) {
                r21 = null;
                r24 = null;
                arrayListA0z.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, AbstractC5346Mmq.A0P(r63, mgu) ? null : 8f6.A00(Fv3.A00(r63, jA0H)), 8f3.A04(imagineVideoPromptPiece.A03, (java.util.Map) null), (5Tr) null, r7.A00(r13), "PromptPieceLandscapeAssetPreviewComponent", 0, false, true, false, false));
            } else {
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(new TjU((Drawable) null, r13, (Integer) null, 0Rv.A0C, str, imagineVideoPromptPiece.A02, (Function1) null, 0L, true, true, false));
                r21 = null;
                r24 = null;
                arrayListA0z.add(new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            }
            1Rt r42 = Fv6.A0O(r8, jA0H);
            ArrayList arrayListA0z3 = 001.A0z();
            String str2 = imagineVideoPromptPiece.A01;
            MGV mgv = MGV.A0a;
            MGY mgy = MGY.A2d;
            long jA0E = 2J6.A0E();
            1Rt r22 = Fv6.A0S(r12, jA0E);
            1QN r23 = 1QN.A07;
            1RT r25 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z3.add(new C3489Ltt(null, r21, r22, r23, r24, r25, mgy, mgv, gqK, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            String str3 = imagineVideoPromptPiece.A00;
            MGV mgv2 = MGV.A1n;
            MGY mgy2 = MGY.A3o;
            1QN r26 = 1QN.A01;
            arrayListA0z3.add(new C3489Ltt(null, r21, Fv6.A0M(r12, jA0H), r26, r24, r25, mgy2, mgv2, gqK, str3, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            CharSequence charSequence = c5339Mmj.A07;
            int iIntValue = c5339Mmj.A0C.intValue();
            if (iIntValue == 2) {
                function0 = this.A04;
            } else if (iIntValue == 1) {
                function0 = this.A05;
            } else {
                if (iIntValue != 0) {
                    throw 18k.A1A();
                }
                function0 = this.A03;
            }
            1Rt r27 = Fv6.A0M(2H1.A02(r12), jA0E);
            if (c5339Mmj.A0O) {
                z = c5339Mmj.A0Q ? false : true;
            }
            arrayListA0z3.add(new iDN(r27, MGW.A2H, charSequence, function0, z));
            arrayListA0z3.add(new C3489Ltt(null, r21, 2H1.A0L(r12, Fv5.A0t()), r26, r24, r25, MGY.A2p, MGV.A0y, C4035M9g.A00(2J6.A08()), c5339Mmj.A08, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2IP(r42, (1S9) null, (1S9) null, r45, r45, r47, (5tT) null, (String) null, arrayListA0z3, false));
            if (AbstractC5346Mmq.A0P(r63, MGU.A0u)) {
                arrayListA0z.add(iOP.A00(r63, Fv8.A0T(2QL.A06(r12), ANS.A07()), this.A03));
            }
            return new 2IP(r52, (1S9) null, (1S9) null, r45, r45, r47, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r63.A07();
            throw th;
        }
    }
}
