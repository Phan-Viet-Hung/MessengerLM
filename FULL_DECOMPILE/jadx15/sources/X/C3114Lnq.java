package X;

import androidx.lifecycle.MutableLiveData;
import com.fbpay.w3c.AuthorizationStrategy;
import com.fbpay.w3c.CardDetails;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lnq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3114Lnq extends 1NX {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public emx A03;
    public List A04;
    public Function0 A05;
    public Function0 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:105:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a1 A[PHI: r6 r15 r48
      0x00a1: PHI (r6v2 java.lang.Integer) = (r6v8 java.lang.Integer), (r6v9 java.lang.Integer) binds: [B:29:0x009f, B:27:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r15v0 boolean) = (r15v5 boolean), (r15v6 boolean) binds: [B:29:0x009f, B:27:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r48v1 com.fbpay.w3c.CardDetails) = (r48v5 com.fbpay.w3c.CardDetails), (r48v6 com.fbpay.w3c.CardDetails) binds: [B:29:0x009f, B:27:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af A[PHI: r6 r15 r48
      0x00af: PHI (r6v7 java.lang.Integer) = (r6v2 java.lang.Integer), (r6v2 java.lang.Integer), (r6v2 java.lang.Integer), (r6v8 java.lang.Integer) binds: [B:31:0x00a3, B:107:0x00af, B:35:0x00ad, B:29:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r15v4 boolean) = (r15v0 boolean), (r15v0 boolean), (r15v0 boolean), (r15v5 boolean) binds: [B:31:0x00a3, B:107:0x00af, B:35:0x00ad, B:29:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r48v4 com.fbpay.w3c.CardDetails) = 
      (r48v1 com.fbpay.w3c.CardDetails)
      (r48v1 com.fbpay.w3c.CardDetails)
      (r48v1 com.fbpay.w3c.CardDetails)
      (r48v5 com.fbpay.w3c.CardDetails)
     binds: [B:31:0x00a3, B:107:0x00af, B:35:0x00ad, B:29:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:77:0x013c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0154  */
    /* JADX WARN: Code duplicated, block: B:81:0x0158  */
    /* JADX WARN: Code duplicated, block: B:86:0x020a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0218  */
    /* JADX WARN: Code duplicated, block: B:92:0x0224 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x0281  */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x0154, please report this as an issue */
    public 1Jx render(2Gk r72) throws 0Up {
        Integer numA00;
        CardDetails cardDetails;
        boolean z;
        ImmutableList immutableList;
        int i;
        int i2;
        Iterator it;
        Object next;
        EnumC4215MGl enumC4215MGl;
        boolean z2;
        int iIntValue;
        boolean z3;
        String strName;
        String str;
        csz.A0q(r72, 0);
        r72.A09(1903006381, 0);
        try {
            int iA01 = 18n.A01(AbstractC1604L6x.A0d(this.A02, r72));
            r72.A09(1903006382, 0);
            boolean zA1V = 18m.A1V(AbstractC1604L6x.A0Y(this.A01, r72), true);
            r72.A09(1903006383, 0);
            String strA0f = AbstractC1604L6x.A0f(this.A00, r72);
            if (strA0f == null) {
                strA0f = "";
            }
            r72.A09(1903006384, 0);
            2Vu r12 = Fv5.A0H(r72, C6566NMo.A07(42));
            r72.A09(1903006385, 0);
            Function1 function1A02 = C6610NOh.A02(r72, r12, 38);
            r72.A09(1903006386, 0);
            Function1 function1A03 = C6610NOh.A02(r72, this, 39);
            r72.A09(1903006387, 0);
            1Pz r46 = C6566NMo.A01(r72, new Object[0], 41);
            r72.A09(1903006388, 0);
            Function1 function1A04 = C6610NOh.A02(r72, this, 37);
            List list = this.A04;
            CardDetails cardDetails2 = (CardDetails) QJb.A13(list, iA01);
            if (cardDetails2 != null) {
                numA00 = ejM.A00(this.A03, cardDetails2);
                if (numA00 == 0Rv.A00 && elX.A05(cardDetails2)) {
                    cardDetails = cardDetails2;
                    z = true;
                    if (emu.A0D(cardDetails2, strA0f)) {
                        immutableList = cardDetails2.A01;
                        if (immutableList != null || ((immutableList instanceof Collection) && immutableList.isEmpty())) {
                            i = 2132017220;
                        } else {
                            Iterator it2 = immutableList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    AuthorizationStrategy authorizationStrategy = (AuthorizationStrategy) it2.next();
                                    if ("TOKENIZE".equals(authorizationStrategy.A01)) {
                                        String str2 = authorizationStrategy.A00;
                                        if (Yor.A00(108).equals(str2) || "CVV".equals(str2)) {
                                            i = 2132017736;
                                        }
                                    }
                                } else {
                                    i = 2132017220;
                                }
                            }
                        }
                    }
                    if (numA00 == 0Rv.A00 || (!elX.A06(cardDetails2) && cardDetails == null)) {
                        i2 = 2132017773;
                    } else {
                        i2 = 2132017220;
                    }
                    it = EnumC4215MGl.A01.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        strName = ((EnumC4215MGl) next).name();
                        if (cardDetails2 != null) {
                            str = cardDetails2.A0C;
                        } else {
                            str = null;
                        }
                    } while (!strName.equalsIgnoreCase(str));
                    enumC4215MGl = (EnumC4215MGl) next;
                    if (enumC4215MGl == null) {
                        enumC4215MGl = EnumC4215MGl.VISA;
                    }
                    if (numA00 != null && (iIntValue = numA00.intValue()) != -1) {
                        if (iIntValue == 1) {
                            emx emxVar = this.A03;
                            int iA02 = enumC4215MGl.A01();
                            long jA04 = Fv3.A04(enumC4215MGl.consentTitleLogoWidthDp);
                            long jA05 = Fv3.A04(enumC4215MGl.consentTitleLogoHeightDp);
                            if (!list.isEmpty()) {
                                z3 = zA1V ? false : true;
                            }
                            long jA01 = 2J6.A01();
                            long jA07 = AbstractC1603L6w.A07();
                            2JS r26 = 2JS.A04;
                            20X r5 = 1Rt.A02;
                            1Rt r22 = 2H1.A0j(r5, Fv5.A0s(), 1S9.A06(2J6.A0M()));
                            ArrayList arrayListA0z = 001.A0z();
                            Fv4.A0v(2ZT.A0F(r72, 2132542923), Fv4.A0S(r5, d83.A0A), arrayListA0z);
                            return new C3494Lty(emxVar, null, null, new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, r26, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), 2Qs.A08, 1S9.A06(jA01), 1S9.A06(jA04), 1S9.A06(jA05), null, 2132017239, null, null, Integer.valueOf(iA02), null, null, C6557NMf.A02(this, 34), C6557NMf.A02(this, 35), new NNP(iA01, 1, this, r12, function1A03, function1A02), 2132017737, i, jA07, jA07, zA1V, z3, true, false, false, false, false);
                        }
                        if (iIntValue != 0) {
                            throw 18k.A1A();
                        }
                    }
                    emx emxVar2 = this.A03;
                    boolean z4 = this.A09;
                    int i3 = z4 ? 2132017760 : 2132017476;
                    Integer num = z4 ? 2132017759 : null;
                    long jA02 = 2J6.A01();
                    if (list.isEmpty() && !zA1V && (cardDetails == null || z)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    return new C3494Lty(emxVar2, null, null, null, 2Qs.A08, 1S9.A06(jA02), null, null, num, 2132017239, null, null, null, null, null, C6557NMf.A02(this, 36), C6557NMf.A02(this, 37), new C6593NNq(this, r72, r46, r12, cardDetails, strA0f, function1A03, function1A02, function1A04, iA01, zA1V), i3, i2, 2J6.A0H(), AbstractC1603L6w.A07(), zA1V, z2, true, false, false, false, false);
                }
                z = false;
                if (cardDetails2 != null) {
                    immutableList = cardDetails2.A01;
                    if (immutableList != null) {
                        i = 2132017220;
                    } else {
                        i = 2132017220;
                    }
                } else {
                    i = 2132017220;
                }
                if (numA00 == 0Rv.A00) {
                    i2 = 2132017773;
                } else {
                    i2 = 2132017773;
                }
                it = EnumC4215MGl.A01.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    strName = ((EnumC4215MGl) next).name();
                    if (cardDetails2 != null) {
                        str = cardDetails2.A0C;
                    } else {
                        str = null;
                    }
                } while (!strName.equalsIgnoreCase(str));
                enumC4215MGl = (EnumC4215MGl) next;
                if (enumC4215MGl == null) {
                    enumC4215MGl = EnumC4215MGl.VISA;
                }
                if (numA00 != null) {
                    if (iIntValue == 1) {
                        emx emxVar3 = this.A03;
                        int iA03 = enumC4215MGl.A01();
                        long jA06 = Fv3.A04(enumC4215MGl.consentTitleLogoWidthDp);
                        long jA08 = Fv3.A04(enumC4215MGl.consentTitleLogoHeightDp);
                        if (!list.isEmpty()) {
                            if (zA1V) {
                            }
                        }
                        long jA03 = 2J6.A01();
                        long jA09 = AbstractC1603L6w.A07();
                        2JS r27 = 2JS.A04;
                        20X r6 = 1Rt.A02;
                        1Rt r23 = 2H1.A0j(r6, Fv5.A0s(), 1S9.A06(2J6.A0M()));
                        ArrayList arrayListA0z2 = 001.A0z();
                        Fv4.A0v(2ZT.A0F(r72, 2132542923), Fv4.A0S(r6, d83.A0A), arrayListA0z2);
                        return new C3494Lty(emxVar3, null, null, new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r27, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), 2Qs.A08, 1S9.A06(jA03), 1S9.A06(jA06), 1S9.A06(jA08), null, 2132017239, null, null, Integer.valueOf(iA03), null, null, C6557NMf.A02(this, 34), C6557NMf.A02(this, 35), new NNP(iA01, 1, this, r12, function1A03, function1A02), 2132017737, i, jA09, jA09, zA1V, z3, true, false, false, false, false);
                    }
                    if (iIntValue != 0) {
                        throw 18k.A1A();
                    }
                }
                emx emxVar4 = this.A03;
                boolean z5 = this.A09;
                if (z5) {
                }
                if (z5) {
                }
                long jA010 = 2J6.A01();
                if (list.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new C3494Lty(emxVar4, null, null, null, 2Qs.A08, 1S9.A06(jA010), null, null, num, 2132017239, null, null, null, null, null, C6557NMf.A02(this, 36), C6557NMf.A02(this, 37), new C6593NNq(this, r72, r46, r12, cardDetails, strA0f, function1A03, function1A02, function1A04, iA01, zA1V), i3, i2, 2J6.A0H(), AbstractC1603L6w.A07(), zA1V, z2, true, false, false, false, false);
            }
            numA00 = null;
            cardDetails = null;
            z = false;
            if (cardDetails2 != null) {
                immutableList = cardDetails2.A01;
                if (immutableList != null) {
                    i = 2132017220;
                } else {
                    i = 2132017220;
                }
            } else {
                i = 2132017220;
            }
            if (numA00 == 0Rv.A00) {
                i2 = 2132017773;
            } else {
                i2 = 2132017773;
            }
            it = EnumC4215MGl.A01.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                strName = ((EnumC4215MGl) next).name();
                if (cardDetails2 != null) {
                    str = cardDetails2.A0C;
                } else {
                    str = null;
                }
            } while (!strName.equalsIgnoreCase(str));
            enumC4215MGl = (EnumC4215MGl) next;
            if (enumC4215MGl == null) {
                enumC4215MGl = EnumC4215MGl.VISA;
            }
            if (numA00 != null) {
                if (iIntValue == 1) {
                    emx emxVar5 = this.A03;
                    int iA04 = enumC4215MGl.A01();
                    long jA011 = Fv3.A04(enumC4215MGl.consentTitleLogoWidthDp);
                    long jA012 = Fv3.A04(enumC4215MGl.consentTitleLogoHeightDp);
                    if (!list.isEmpty()) {
                        if (zA1V) {
                        }
                    }
                    long jA013 = 2J6.A01();
                    long jA014 = AbstractC1603L6w.A07();
                    2JS r28 = 2JS.A04;
                    20X r7 = 1Rt.A02;
                    1Rt r24 = 2H1.A0j(r7, Fv5.A0s(), 1S9.A06(2J6.A0M()));
                    ArrayList arrayListA0z3 = 001.A0z();
                    Fv4.A0v(2ZT.A0F(r72, 2132542923), Fv4.A0S(r7, d83.A0A), arrayListA0z3);
                    return new C3494Lty(emxVar5, null, null, new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, r28, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), 2Qs.A08, 1S9.A06(jA013), 1S9.A06(jA011), 1S9.A06(jA012), null, 2132017239, null, null, Integer.valueOf(iA04), null, null, C6557NMf.A02(this, 34), C6557NMf.A02(this, 35), new NNP(iA01, 1, this, r12, function1A03, function1A02), 2132017737, i, jA014, jA014, zA1V, z3, true, false, false, false, false);
                }
                if (iIntValue != 0) {
                    throw 18k.A1A();
                }
            }
            emx emxVar6 = this.A03;
            boolean z6 = this.A09;
            if (z6) {
            }
            if (z6) {
            }
            long jA015 = 2J6.A01();
            if (list.isEmpty()) {
                z2 = false;
            } else {
                z2 = false;
            }
            return new C3494Lty(emxVar6, null, null, null, 2Qs.A08, 1S9.A06(jA015), null, null, num, 2132017239, null, null, null, null, null, C6557NMf.A02(this, 36), C6557NMf.A02(this, 37), new C6593NNq(this, r72, r46, r12, cardDetails, strA0f, function1A03, function1A02, function1A04, iA01, zA1V), i3, i2, 2J6.A0H(), AbstractC1603L6w.A07(), zA1V, z2, true, false, false, false, false);
        } catch (Throwable th) {
            r72.A07();
            throw th;
        }
    }
}
