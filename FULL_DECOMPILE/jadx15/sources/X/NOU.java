package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import com.meta.metaai.shared.litho.ui.coreux.imagine.SharedVideoActionHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOU extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOU(Context context, C3139LoF c3139LoF, String str, Function1 function1) {
        super(1);
        this.$t = 3;
        this.A03 = str;
        this.A01 = function1;
        this.A00 = context;
        this.A02 = c3139LoF;
        this.A04 = "";
    }

    /* JADX WARN: Code duplicated, block: B:46:0x020b  */
    /* JADX WARN: Code duplicated, block: B:52:0x021c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0244 A[PHI: r10
      0x0244: PHI (r10v2 com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata) = 
      (r10v4 com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata)
      (r10v4 com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata)
      (r10v4 com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata)
      (r10v0 com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata)
      (r10v0 com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata)
      (r10v0 com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata)
     binds: [B:61:0x0238, B:63:0x023c, B:65:0x0242, B:55:0x0226, B:57:0x0230, B:59:0x0234] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x0258  */
    /* JADX WARN: Code duplicated, block: B:75:0x0291  */
    /* JADX WARN: Code duplicated, block: B:94:0x02c2  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C1697LAn c1697LAn;
        String str;
        C6553NMb c6553NMb;
        Function1 function1;
        String str2;
        C5127MhR c5127MhR;
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        String str3;
        C5127MhR c5127MhR2;
        ImagineGeneratedMedia imagineGeneratedMedia;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        String str4;
        C5127MhR c5127MhRA00;
        int i;
        int i2;
        switch (this.$t) {
            case 0:
                2J3 r0 = (2J3) obj;
                2JS r17 = Fv3.A0r(r0, 0);
                2JR r18 = 2JR.A03;
                20X r8 = 1Rt.A02;
                1Rt r13 = Fv5.A0Q(r8, 100.0f);
                WYj wYj = (WYj) this.A02;
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(Fv6.A0k(1i4.A6N, 1zw.A07, (1Rt) null, 2HT.A0K, wYj.A01));
                2IP r2 = new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, r17, r18, (5tT) null, (String) null, arrayListA0z, false);
                List list = r0.A01;
                Fv4.A1E(r2, r0, (String) null, list);
                String str5 = this.A03;
                if (str5 != null) {
                    2Qp r5 = (2Qp) this.A01;
                    8f2 r3 = 8f0.A05(r0.A00);
                    Fv4.A1B(r3, str5, (java.util.Map) null);
                    r3.A26(r5);
                    r3.A28(WYj.A06);
                    r3.A0g(100.0f);
                    r3.A0T(100.0f);
                    Fv4.A1E(Fv5.A0C(r3), r0, (String) null, list);
                    String str6 = this.A04;
                    if (str6 != null) {
                        1Rt r37 = 2H1.A0m(2Jv.A01(20Y.A02((Drawable) this.A00, 2H1.A05(Fv8.A0U(2QL.A06(r8), 2J6.A0E()), 90.0f))), Fv5.A0t(), Fv5.A0r());
                        ArrayList arrayListA0z2 = 001.A0z();
                        arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A04, wYj.A01, (4Yd) null, (4Yc) null, str6, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                        Fv4.A1E(new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), r0, (String) null, list);
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                int iA00 = 001.A00(obj);
                C1746LCy c1746LCy = (C1746LCy) this.A02;
                String str7 = this.A04;
                String str8 = this.A03;
                SuggestionsPromptMetadata suggestionsPromptMetadata = (SuggestionsPromptMetadata) this.A01;
                ImagineSuggestion imagineSuggestion = (ImagineSuggestion) this.A00;
                if (str7.length() != 0 && !QJX.A19(str7)) {
                    C1746LCy.A01(c1746LCy);
                    C4717MaU c4717MaU = c1746LCy.A09;
                    MOG mog = (MOG) c4717MaU.A04.getValue();
                    if (mog != null) {
                        c5127MhR = new C5127MhR(null, mog.A02, 0Rv.A01, str7);
                        if (C1746LCy.A0D(c1746LCy, str7)) {
                            c5127MhR = null;
                        }
                    } else {
                        c5127MhR = null;
                    }
                    c4717MaU.A00();
                    if (imagineSuggestion != null && (c5127MhRA00 = C1746LCy.A00(c1746LCy, imagineSuggestion)) != null) {
                        c5127MhR = c5127MhRA00;
                    }
                    List listA0E = 3Bc.A0E(c5127MhR);
                    C1746LCy.A05(c1746LCy, new C3941M5g(new C4792Mbj(str7, listA0E, iA00, false), str8, false, !C5340Mmk.A09(c1746LCy.A03)), false);
                    int size = iA00 - listA0E.size();
                    if (size > 0) {
                        boolean zEquals = "suggested".equals(c1746LCy.A0M);
                        C1746LCy.A01(c1746LCy);
                        ImagineGenerationImageRepository imagineGenerationImageRepository = c1746LCy.A08;
                        imagineGenerationImageRepository.A04.A00.evictAll();
                        imagineGenerationImageRepository.A0A();
                        String strA15 = 4HW.A15(str7);
                        if (strA15.length() > 0) {
                            strA15 = 0SF.A0P(strA15.substring(1), Character.toUpperCase(strA15.charAt(0)));
                        }
                        Fuk fuk = imagineGenerationImageRepository.A0D;
                        C4792Mbj c4792Mbj = (C4792Mbj) fuk.getValue();
                        SuggestionsPromptMetadata suggestionsPromptMetadata2 = null;
                        String str9 = c4792Mbj != null ? c4792Mbj.A01 : null;
                        C4792Mbj c4792Mbj2 = (C4792Mbj) fuk.getValue();
                        if (c4792Mbj2 != null) {
                            List list2 = c4792Mbj2.A02;
                            if ((list2 instanceof Collection) && list2.isEmpty()) {
                                z = false;
                            } else {
                                Iterator it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        C5127MhR c5127MhRA0g = AbstractC1600L6t.A0g(it);
                                        if (c5127MhRA0g.A00 != null || ((imagineGeneratedMedia2 = c5127MhRA0g.A01) != null && (str4 = imagineGeneratedMedia2.A0I) != null && !QJX.A19(str4))) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                        } else {
                            z = false;
                        }
                        boolean zAreEqual = csz.areEqual(strA15, str9);
                        ImagineCreateParams imagineCreateParams = c1746LCy.A0D;
                        if (imagineCreateParams.A0P && !zEquals) {
                            z2 = z ? false : true;
                        }
                        if (zAreEqual) {
                            C4792Mbj c4792Mbj3 = (C4792Mbj) fuk.getValue();
                            if (c4792Mbj3 != null && (c5127MhR2 = (C5127MhR) QJb.A10(c4792Mbj3.A02)) != null && (imagineGeneratedMedia = c5127MhR2.A01) != null) {
                                suggestionsPromptMetadata2 = imagineGeneratedMedia.A04;
                            }
                            boolean z4 = !z;
                            z3 = false;
                            if (c1746LCy.A0m && (num = c1746LCy.A0D.A0E) != 0Rv.A00) {
                                if (num == 0Rv.A0C) {
                                    z3 = c1746LCy.A0q;
                                } else if (num == 0Rv.A01 && !z4) {
                                    z3 = true;
                                }
                            }
                            c1746LCy.A0R = imagineGenerationImageRepository.A08(c5127MhR, suggestionsPromptMetadata2, strA15, str8, size, zEquals, z3, imagineCreateParams.A0W, C5340Mmk.A09(c1746LCy.A03), 18k.A1Y(AbstractC1600L6t.A0W(c1746LCy.A03), 36318887700936772L), 18k.A1Y(1B2.A09(), 36318887701592139L), z2);
                            c1746LCy.A0M = "user_generated";
                            c1746LCy.A04 = MBX.POST_GEN;
                        } else {
                            suggestionsPromptMetadata2 = suggestionsPromptMetadata;
                        }
                        boolean z5 = suggestionsPromptMetadata2 == null || (str3 = suggestionsPromptMetadata2.A01) == null || QJX.A19(str3);
                        boolean z6 = !z5;
                        z3 = false;
                        if (c1746LCy.A0m) {
                            if (num == 0Rv.A0C) {
                                z3 = c1746LCy.A0q;
                            } else if (num == 0Rv.A01) {
                                z3 = true;
                            }
                        }
                        c1746LCy.A0R = imagineGenerationImageRepository.A08(c5127MhR, suggestionsPromptMetadata2, strA15, str8, size, zEquals, z3, imagineCreateParams.A0W, C5340Mmk.A09(c1746LCy.A03), 18k.A1Y(AbstractC1600L6t.A0W(c1746LCy.A03), 36318887700936772L), 18k.A1Y(1B2.A09(), 36318887701592139L), z2);
                        c1746LCy.A0M = "user_generated";
                        c1746LCy.A04 = MBX.POST_GEN;
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                c1697LAn = (C1697LAn) obj;
                csz.A0n(c1697LAn);
                str = this.A03;
                c6553NMb = new C6553NMb(this.A00, this.A02, this.A04, 19);
                function1 = (Function1) this.A01;
                str2 = "android.widget.Button";
                AbstractC5254Mkg.A03(c1697LAn, str, str2, c6553NMb, function1);
                break;
            case 3:
                c1697LAn = (C1697LAn) obj;
                csz.A0n(c1697LAn);
                str = this.A03;
                c6553NMb = new C6553NMb(this.A00, this.A02, this.A04, 20);
                function1 = (Function1) this.A01;
                str2 = "Link";
                AbstractC5254Mkg.A03(c1697LAn, str, str2, c6553NMb, function1);
                break;
            default:
                SharedVideoActionHandler sharedVideoActionHandler = (InterfaceC7026Nbv) this.A01;
                Context contextA04 = Fv4.A04(this.A00);
                String str10 = this.A04;
                String str11 = this.A03;
                C3586LvT c3586LvT = (C3586LvT) this.A02;
                java.util.Map map = C3586LvT.A04;
                N6E n6e = c3586LvT.A00;
                String str12 = n6e.A07;
                if (str12 == null) {
                    str12 = "video/mp4";
                }
                N6F n6f = n6e.A01;
                if (n6f != null) {
                    C5152Mhr c5152Mhr = n6f.A06;
                    i = (int) c5152Mhr.A01;
                    i2 = (int) c5152Mhr.A00;
                } else {
                    i = 0;
                    i2 = 0;
                }
                long jA01 = HqB.A01(4HW.A04(n6e.A02, 0));
                SharedVideoActionHandler sharedVideoActionHandler2 = sharedVideoActionHandler;
                18n.A1B(contextA04, str10, str11, str12);
                1G9.A06(sharedVideoActionHandler2.A03, new SharedVideoActionHandler.playVideoFromUrl.1(contextA04, sharedVideoActionHandler2, str10, str12, str11, (5Bx) null, i, i2, jA01, 0L), sharedVideoActionHandler2.A05);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOU(Object obj, Object obj2, Object obj3, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.A03 = str;
        this.A01 = obj3;
        this.A00 = obj;
        this.A02 = obj2;
        this.A04 = str2;
    }
}
