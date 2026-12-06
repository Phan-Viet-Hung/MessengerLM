package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.facebook.messaging.aibot.sidechat.service.MetaAISidechatNullStateNetworkService;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHn extends Vuz implements fum {
    public final int $t = 1;
    public int A00;
    public int A01;
    public int A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public final Object A09;
    public final String A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHn(AiBotThreadNullStateCreator aiBotThreadNullStateCreator, String str, 5Bx r4, int i) {
        super(2, r4);
        this.A09 = aiBotThreadNullStateCreator;
        this.A01 = i;
        this.A0A = str;
    }

    public final 5Bx create(Object obj, 5Bx r14) {
        if (this.$t != 0) {
            SpannedString spannedString = (SpannedString) this.A06;
            MN3 mn3 = (MN3) this.A07;
            String str = this.A0A;
            return new NHn((Context) this.A04, spannedString, (RichResponseInlineEntityManagerImpl) this.A09, (C3984M7h) this.A05, str, r14, (4PK) this.A03, mn3);
        }
        NHn nHn = new NHn((AiBotThreadNullStateCreator) this.A09, this.A0A, r14, this.A01);
        nHn.A03 = obj;
        return nHn;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0325  */
    /* JADX WARN: Code duplicated, block: B:117:0x034a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:118:0x034b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00de  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb A[PHI: r6
      0x00fb: PHI (r6v1 X.LcD) = (r6v0 X.LcD), (r6v10 X.LcD) binds: [B:40:0x00f4, B:42:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x0102  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:53:0x0127  */
    /* JADX WARN: Code duplicated, block: B:58:0x0145  */
    /* JADX WARN: Code duplicated, block: B:63:0x0163  */
    /* JADX WARN: Code duplicated, block: B:68:0x0181  */
    /* JADX WARN: Code duplicated, block: B:73:0x019f  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x0253  */
    /* JADX WARN: Code duplicated, block: B:95:0x0270  */
    /* JADX WARN: Code duplicated, block: B:97:0x0281  */
    /* JADX WARN: Code duplicated, block: B:98:0x0284  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00f6, please report this as an issue */
    public final Object invokeSuspend(Object obj) {
        int i;
        Object obj2;
        Collection collection;
        Object obj3;
        XXG xxg;
        BBj bBj;
        String str;
        String str2;
        iCO ico;
        MIG mig;
        C3827LzP c3827LzP;
        boolean z;
        List listAsList;
        String strA01;
        String strA02;
        AiBotThreadNullStateCreator aiBotThreadNullStateCreator;
        String strA03;
        String strA04;
        String strA05;
        String strA06;
        String strA07;
        String strA08;
        String strA0e;
        String str3;
        String strA0e2;
        int spanStart;
        int spanEnd;
        SpannableStringBuilder spannableStringBuilder;
        Object objA03 = obj;
        if (this.$t != 0) {
            1HI r2 = 1HI.A02;
            int i2 = this.A00;
            try {
                if (i2 == 0) {
                    04M.A01(objA03);
                    spanStart = ((SpannedString) this.A06).getSpanStart(this.A07);
                    spanEnd = ((SpannedString) this.A06).getSpanEnd(this.A07);
                    spannableStringBuilder = new SpannableStringBuilder(this.A0A, spanStart, spanEnd);
                    NT5 nt5 = ((RichResponseInlineEntityManagerImpl) this.A09).A06;
                    Context context = (Context) this.A04;
                    AbstractC4347MLs abstractC4347MLs = (AbstractC4347MLs) this.A05;
                    int length = spannableStringBuilder.length();
                    this.A08 = spannableStringBuilder;
                    this.A01 = spanStart;
                    this.A02 = spanEnd;
                    this.A00 = 1;
                    if (nt5.Diw(context, spannableStringBuilder, abstractC4347MLs, this, 0, length, 17, -1, -1) == r2) {
                        return r2;
                    }
                } else if (i2 == 1) {
                    spanEnd = this.A02;
                    spanStart = this.A01;
                    spannableStringBuilder = (SpannableStringBuilder) this.A08;
                    04M.A01(objA03);
                } else {
                    if (i2 != 2) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA03);
                }
            } catch (IOException unused) {
                0sS.A0F("RichResponseInlineEntityManager", "Failed to load inline LaTeX image");
                spannableStringBuilder.clearSpans();
            } catch (CancellationException unused2) {
                1HX.A05(getContext());
                spannableStringBuilder.clearSpans();
            }
            5jS r3 = (5jS) this.A03;
            02y r1 = 02y.A00(this.A07, new SpannedString(spannableStringBuilder));
            this.A08 = null;
            this.A01 = spanStart;
            this.A02 = spanEnd;
            this.A00 = 2;
            if (r3.Fch(r1, this) == r2) {
                return r2;
            }
        } else {
            5zU r10 = (5zU) this.A03;
            1HI r4 = 1HI.A02;
            int i3 = this.A00;
            C2446LcD c2446LcD = null;
            if (i3 != 0) {
                if (i3 == 1) {
                    i = this.A02;
                    Object obj4 = this.A05;
                    04M.A01(objA03);
                    obj2 = obj4;
                } else if (i3 != 2) {
                    i = this.A02;
                    xxg = (XXG) this.A07;
                    collection = (Collection) this.A06;
                    04M.A01(objA03);
                } else {
                    i = this.A02;
                    collection = (Collection) this.A06;
                    Object obj5 = this.A05;
                    04M.A01(objA03);
                    obj3 = obj5;
                    xxg = (XXG) 195.A02(148536);
                    if (xxg.A01 && !xxg.A02) {
                        XXG.A00(xxg).markerPoint(814292124, xxg.A00, "suggested_prompt_network_start");
                    }
                    AiBotThreadNullStateCreator aiBotThreadNullStateCreator2 = (AiBotThreadNullStateCreator) this.A09;
                    bBj = (BBj) 18k.A0n(aiBotThreadNullStateCreator2.A0I);
                    str = this.A0A;
                    if (str == null) {
                        str2 = null;
                    } else {
                        str2 = (String) bBj.A04.getOrDefault(str, null);
                    }
                    NHe nHe = new NHe(obj3, aiBotThreadNullStateCreator2, str, str2, null, 2);
                    this.A03 = r10;
                    this.A04 = null;
                    this.A05 = null;
                    this.A06 = collection;
                    this.A07 = xxg;
                    this.A08 = null;
                    this.A02 = i;
                    this.A00 = 3;
                    objA03 = 7Hy.A00(this, nHe);
                    if (objA03 == r4) {
                        return r4;
                    }
                }
                ico = (iCO) objA03;
                if (xxg.A01 && !xxg.A02) {
                    XXG.A00(xxg).markerPoint(814292124, xxg.A00, "suggested_prompt_network_end");
                }
                if (ico != null) {
                    mig = ico.A01;
                } else {
                    mig = null;
                }
                if (mig instanceof C3827LzP) {
                    c3827LzP = (C3827LzP) mig;
                    if (c3827LzP != null) {
                        0sS.A0F("AiBotThreadNullStateCreator", 0SF.A0b("fetchNullState failed: ", c3827LzP.A00.getMessage()));
                    }
                } else {
                    c3827LzP = null;
                }
                if (ico != null) {
                    c2446LcD = ico.A00;
                    z = c3827LzP != null;
                }
                if (c2446LcD != null || (listAsList = c2446LcD.A01) == null) {
                    listAsList = QJa.A00;
                }
                if (z) {
                    aiBotThreadNullStateCreator = (AiBotThreadNullStateCreator) this.A09;
                    aiBotThreadNullStateCreator.A0C.DRE();
                    strA03 = MobileConfigUnsafeContext.A01(18l.A0N(aiBotThreadNullStateCreator.A04, 0), 1189805266410210811L);
                    if (strA03 != null || strA03.length() == 0) {
                        strA03 = aiBotThreadNullStateCreator.A01.getString(2132037936);
                    }
                    strA04 = MobileConfigUnsafeContext.A01(AiBotThreadNullStateCreator.A02(aiBotThreadNullStateCreator), 1189805266410276348L);
                    if (strA04 != null || strA04.length() == 0) {
                        strA04 = aiBotThreadNullStateCreator.A01.getString(2132037937);
                    }
                    strA05 = MobileConfigUnsafeContext.A01(AiBotThreadNullStateCreator.A02(aiBotThreadNullStateCreator), 1189805266410079737L);
                    if (strA05 != null || strA05.length() == 0) {
                        strA05 = aiBotThreadNullStateCreator.A01.getString(2132037934);
                    }
                    strA06 = MobileConfigUnsafeContext.A01(AiBotThreadNullStateCreator.A02(aiBotThreadNullStateCreator), 1189805266410145274L);
                    if (strA06 != null || strA06.length() == 0) {
                        strA06 = aiBotThreadNullStateCreator.A01.getString(2132037935);
                    }
                    strA07 = MobileConfigUnsafeContext.A01(AiBotThreadNullStateCreator.A02(aiBotThreadNullStateCreator), 1189805266410341885L);
                    if (strA07 != null || strA07.length() == 0) {
                        strA07 = aiBotThreadNullStateCreator.A01.getString(2132037938);
                    }
                    strA08 = MobileConfigUnsafeContext.A01(AiBotThreadNullStateCreator.A02(aiBotThreadNullStateCreator), 1189805266410407422L);
                    if (strA08 != null || strA08.length() == 0) {
                        strA08 = aiBotThreadNullStateCreator.A01.getString(2132037939);
                    }
                    strA0e = QJX.A0e(0SF.A0b(strA04, " "), strA03);
                    str3 = null;
                    if (!strA03.equals(strA0e)) {
                        str3 = strA0e;
                    }
                    C2482Lcq c2482Lcq = new C2482Lcq(null, "static_learn_more", "🔍", strA04, str3, strA03);
                    strA0e2 = QJX.A0e(0SF.A0b(strA06, " "), strA05);
                    if (strA05.equals(strA0e2)) {
                        strA0e2 = null;
                    }
                    listAsList = Arrays.asList(c2482Lcq, new C2482Lcq(null, "static_joke", "🤣", strA06, strA0e2, strA05), new C2482Lcq(null, "static_plan_event", "📅", strA08, AbstractC1604L6x.A0i(strA08, strA07), strA07));
                }
                List listA1S = QJb.A1S(QJb.A1D(listAsList, collection), i);
                AiBotThreadNullStateCreator aiBotThreadNullStateCreator3 = (AiBotThreadNullStateCreator) this.A09;
                aiBotThreadNullStateCreator3.A0C.DRE();
                strA01 = MobileConfigUnsafeContext.A01(18k.A0Z(aiBotThreadNullStateCreator3.A04), 1189805266409227764L);
                if (strA01 != null || strA01.length() == 0) {
                    strA01 = null;
                }
                aiBotThreadNullStateCreator3.A0C.DRE();
                strA02 = MobileConfigUnsafeContext.A01(18k.A0Z(aiBotThreadNullStateCreator3.A04), 1189805266409293301L);
                if (strA02 != null || strA02.length() == 0) {
                    strA02 = null;
                }
                1G9.A06(1EX.A01(), new NHe(listA1S, aiBotThreadNullStateCreator3, strA01, strA02, null, 1), r10);
            } else {
                04M.A01(objA03);
                AiBotThreadNullStateCreator aiBotThreadNullStateCreator4 = (AiBotThreadNullStateCreator) this.A09;
                5tF r0 = AbstractC1601L6u.A0N(aiBotThreadNullStateCreator4.A04);
                MetaAISidechatNullStateNetworkService metaAISidechatNullStateNetworkService = new MetaAISidechatNullStateNetworkService();
                metaAISidechatNullStateNetworkService.A00 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                i = this.A01;
                String str4 = this.A0A;
                this.A03 = r10;
                this.A04 = null;
                this.A05 = metaAISidechatNullStateNetworkService;
                this.A02 = i;
                this.A00 = 1;
                objA03 = AiBotThreadNullStateCreator.A03(aiBotThreadNullStateCreator4, str4, this);
                obj2 = metaAISidechatNullStateNetworkService;
                if (objA03 == r4) {
                    return r4;
                }
            }
            Collection collection2 = (Collection) objA03;
            3CK r5 = 1EX.A01();
            NHp nHp = new NHp(collection2, this.A09, null, i, 0);
            this.A03 = r10;
            this.A04 = null;
            this.A05 = obj2;
            this.A06 = collection2;
            this.A02 = i;
            this.A00 = 2;
            if (1G9.A00(this, r5, nHp) == r4) {
                return r4;
            }
            collection = collection2;
            obj3 = obj2;
            xxg = (XXG) 195.A02(148536);
            if (xxg.A01) {
                XXG.A00(xxg).markerPoint(814292124, xxg.A00, "suggested_prompt_network_start");
            }
            AiBotThreadNullStateCreator aiBotThreadNullStateCreator5 = (AiBotThreadNullStateCreator) this.A09;
            bBj = (BBj) 18k.A0n(aiBotThreadNullStateCreator5.A0I);
            str = this.A0A;
            if (str == null) {
                str2 = null;
            } else {
                str2 = (String) bBj.A04.getOrDefault(str, null);
            }
            NHe nHe2 = new NHe(obj3, aiBotThreadNullStateCreator5, str, str2, null, 2);
            this.A03 = r10;
            this.A04 = null;
            this.A05 = null;
            this.A06 = collection;
            this.A07 = xxg;
            this.A08 = null;
            this.A02 = i;
            this.A00 = 3;
            objA03 = 7Hy.A00(this, nHe2);
            if (objA03 == r4) {
                return r4;
            }
            ico = (iCO) objA03;
            if (xxg.A01) {
                XXG.A00(xxg).markerPoint(814292124, xxg.A00, "suggested_prompt_network_end");
            }
            if (ico != null) {
                mig = ico.A01;
            } else {
                mig = null;
            }
            if (mig instanceof C3827LzP) {
                c3827LzP = (C3827LzP) mig;
                if (c3827LzP != null) {
                    0sS.A0F("AiBotThreadNullStateCreator", 0SF.A0b("fetchNullState failed: ", c3827LzP.A00.getMessage()));
                }
            } else {
                c3827LzP = null;
            }
            if (ico != null) {
                c2446LcD = ico.A00;
                if (c3827LzP != null) {
                }
            }
            if (c2446LcD != null) {
                listAsList = QJa.A00;
            } else {
                listAsList = QJa.A00;
            }
            if (z) {
                aiBotThreadNullStateCreator = (AiBotThreadNullStateCreator) this.A09;
                aiBotThreadNullStateCreator.A0C.DRE();
                strA03 = MobileConfigUnsafeContext.A01(18l.A0N(aiBotThreadNullStateCreator.A04, 0), 1189805266410210811L);
                if (strA03 != null) {
                    strA03 = aiBotThreadNullStateCreator.A01.getString(2132037936);
                } else {
                    strA03 = aiBotThreadNullStateCreator.A01.getString(2132037936);
                }
                strA04 = MobileConfigUnsafeContext.A01(AiBotThreadNullStateCreator.A02(aiBotThreadNullStateCreator), 1189805266410276348L);
                if (strA04 != null) {
                    strA04 = aiBotThreadNullStateCreator.A01.getString(2132037937);
                } else {
                    strA04 = aiBotThreadNullStateCreator.A01.getString(2132037937);
                }
                strA05 = MobileConfigUnsafeContext.A01(AiBotThreadNullStateCreator.A02(aiBotThreadNullStateCreator), 1189805266410079737L);
                if (strA05 != null) {
                    strA05 = aiBotThreadNullStateCreator.A01.getString(2132037934);
                } else {
                    strA05 = aiBotThreadNullStateCreator.A01.getString(2132037934);
                }
                strA06 = MobileConfigUnsafeContext.A01(AiBotThreadNullStateCreator.A02(aiBotThreadNullStateCreator), 1189805266410145274L);
                if (strA06 != null) {
                    strA06 = aiBotThreadNullStateCreator.A01.getString(2132037935);
                } else {
                    strA06 = aiBotThreadNullStateCreator.A01.getString(2132037935);
                }
                strA07 = MobileConfigUnsafeContext.A01(AiBotThreadNullStateCreator.A02(aiBotThreadNullStateCreator), 1189805266410341885L);
                if (strA07 != null) {
                    strA07 = aiBotThreadNullStateCreator.A01.getString(2132037938);
                } else {
                    strA07 = aiBotThreadNullStateCreator.A01.getString(2132037938);
                }
                strA08 = MobileConfigUnsafeContext.A01(AiBotThreadNullStateCreator.A02(aiBotThreadNullStateCreator), 1189805266410407422L);
                if (strA08 != null) {
                    strA08 = aiBotThreadNullStateCreator.A01.getString(2132037939);
                } else {
                    strA08 = aiBotThreadNullStateCreator.A01.getString(2132037939);
                }
                strA0e = QJX.A0e(0SF.A0b(strA04, " "), strA03);
                str3 = null;
                if (!strA03.equals(strA0e)) {
                    str3 = strA0e;
                }
                C2482Lcq c2482Lcq2 = new C2482Lcq(null, "static_learn_more", "🔍", strA04, str3, strA03);
                strA0e2 = QJX.A0e(0SF.A0b(strA06, " "), strA05);
                if (strA05.equals(strA0e2)) {
                    strA0e2 = null;
                }
                listAsList = Arrays.asList(c2482Lcq2, new C2482Lcq(null, "static_joke", "🤣", strA06, strA0e2, strA05), new C2482Lcq(null, "static_plan_event", "📅", strA08, AbstractC1604L6x.A0i(strA08, strA07), strA07));
            }
            List listA1S2 = QJb.A1S(QJb.A1D(listAsList, collection), i);
            AiBotThreadNullStateCreator aiBotThreadNullStateCreator6 = (AiBotThreadNullStateCreator) this.A09;
            aiBotThreadNullStateCreator6.A0C.DRE();
            strA01 = MobileConfigUnsafeContext.A01(18k.A0Z(aiBotThreadNullStateCreator6.A04), 1189805266409227764L);
            if (strA01 != null) {
                strA01 = null;
            } else {
                strA01 = null;
            }
            aiBotThreadNullStateCreator6.A0C.DRE();
            strA02 = MobileConfigUnsafeContext.A01(18k.A0Z(aiBotThreadNullStateCreator6.A04), 1189805266409293301L);
            if (strA02 != null) {
                strA02 = null;
            } else {
                strA02 = null;
            }
            1G9.A06(1EX.A01(), new NHe(listA1S2, aiBotThreadNullStateCreator6, strA01, strA02, null, 1), r10);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHn(Context context, SpannedString spannedString, RichResponseInlineEntityManagerImpl richResponseInlineEntityManagerImpl, C3984M7h c3984M7h, String str, 5Bx r7, 4PK r8, MN3 mn3) {
        super(2, r7);
        this.A06 = spannedString;
        this.A07 = mn3;
        this.A0A = str;
        this.A09 = richResponseInlineEntityManagerImpl;
        this.A04 = context;
        this.A05 = c3984M7h;
        this.A03 = r8;
    }
}
