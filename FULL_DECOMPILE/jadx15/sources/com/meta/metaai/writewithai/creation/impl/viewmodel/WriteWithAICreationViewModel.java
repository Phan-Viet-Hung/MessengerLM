package com.meta.metaai.writewithai.creation.impl.viewmodel;

import X.001;
import X.04M;
import X.0K2;
import X.0Rv;
import X.0S4;
import X.0dB;
import X.18k;
import X.18l;
import X.1G9;
import X.1HI;
import X.1Rt;
import X.2Or;
import X.39B;
import X.3Bc;
import X.4HW;
import X.5Bx;
import X.6Ca;
import X.7Bs;
import X.7HS;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC1604L6x;
import X.AbstractC4348MLt;
import X.C3916M4g;
import X.C4405MOg;
import X.C4437MPm;
import X.C4722Maa;
import X.C4768MbL;
import X.C4788Mbf;
import X.C4803Mbu;
import X.C4838McU;
import X.C4846Mcd;
import X.C5113MhD;
import X.C5114MhE;
import X.C5133MhX;
import X.C5163Mi2;
import X.C5231MkA;
import X.C5324MmT;
import X.C5341Mml;
import X.C6224N7c;
import X.C6225N7d;
import X.C6226N7e;
import X.C6230N7i;
import X.C6358NCh;
import X.C6437NGf;
import X.EnumC4225MHa;
import X.Fuk;
import X.Fv2;
import X.InterfaceC6707NSb;
import X.InterfaceC6719NSn;
import X.MAD;
import X.MAE;
import X.MBD;
import X.MEJ;
import X.MGT;
import X.MGV;
import X.MGX;
import X.MGY;
import X.MHV;
import X.MO2;
import X.NGa;
import X.NHT;
import X.NI3;
import X.NIJ;
import X.NPS;
import X.QJX;
import X.QJa;
import X.QJb;
import X.Yoq;
import X.csz;
import X.iNB;
import X.iOW;
import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class WriteWithAICreationViewModel extends ViewModel {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5231MkA A02;
    public C5324MmT A03;
    public WriteSuggestionsRepository A04;
    public C4768MbL A05;
    public C4846Mcd A06;
    public String A07;
    public Yoq A08;
    public Yoq A09;
    public Yoq A0A;
    public Fuk A0B;
    public Fuk A0C;
    public Fuk A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    public static C4437MPm A00(C4437MPm c4437MPm, String str) {
        String str2 = c4437MPm.A04;
        String str3 = c4437MPm.A05;
        String str4 = c4437MPm.A03;
        MO2 mo2 = c4437MPm.A01;
        MBD mbd = c4437MPm.A00;
        csz.A0h(mo2);
        csz.A0i(mbd);
        C4437MPm c4437MPm2 = new C4437MPm();
        c4437MPm2.A02 = str;
        c4437MPm2.A04 = str2;
        c4437MPm2.A05 = str3;
        c4437MPm2.A03 = str4;
        c4437MPm2.A01 = mo2;
        c4437MPm2.A00 = mbd;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4437MPm2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x013b  */
    public static final Object A01(MAE mae, WriteWithAICreationViewModel writeWithAICreationViewModel, InterfaceC6719NSn interfaceC6719NSn, String str, 5Bx r34) {
        C6437NGf c6437NGfA00;
        C4768MbL c4768MbL;
        List list;
        String str2;
        MAE mae2 = mae;
        InterfaceC6719NSn interfaceC6719NSn2 = interfaceC6719NSn;
        if (r34 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r34;
            if (c6437NGfA00.$t == 38) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(writeWithAICreationViewModel, r34, 38);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(writeWithAICreationViewModel, r34, 38);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(writeWithAICreationViewModel, r34, 38);
        }
        Object objA02 = c6437NGfA00.A04;
        1HI r14 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA02);
            WriteSuggestionsRepository writeSuggestionsRepository = writeWithAICreationViewModel.A04;
            C4846Mcd c4846Mcd = writeWithAICreationViewModel.A06;
            C4437MPm c4437MPm = c4846Mcd.A02;
            Yoq yoq = writeWithAICreationViewModel.A0A;
            C4437MPm c4437MPmA00 = A00(c4437MPm, AbstractC1600L6t.A0s(yoq).A06);
            String str3 = c4846Mcd.A0A;
            String str4 = c4846Mcd.A06;
            int i3 = c4846Mcd.A00;
            Integer num = c4846Mcd.A05;
            String str5 = c4846Mcd.A0B;
            boolean z = c4846Mcd.A0J;
            C4788Mbf c4788Mbf = c4846Mcd.A04;
            boolean z2 = c4846Mcd.A0H;
            String str6 = c4846Mcd.A07;
            MetaAILoggingParams metaAILoggingParams = c4846Mcd.A01;
            boolean z3 = c4846Mcd.A0D;
            boolean z4 = c4846Mcd.A0E;
            boolean z5 = c4846Mcd.A0G;
            boolean z6 = c4846Mcd.A0F;
            boolean z7 = c4846Mcd.A0L;
            C4722Maa c4722Maa = c4846Mcd.A03;
            List list2 = c4846Mcd.A0C;
            String str7 = c4846Mcd.A08;
            boolean z8 = c4846Mcd.A0I;
            boolean z9 = c4846Mcd.A0K;
            String str8 = c4846Mcd.A09;
            csz.A0n(str3);
            csz.A0g(num);
            csz.A0k(c4788Mbf);
            csz.A0m(str6);
            csz.A0d(metaAILoggingParams);
            csz.A0q(c4722Maa, 16);
            csz.A0q(list2, 17);
            C4846Mcd c4846Mcd2 = new C4846Mcd();
            c4846Mcd2.A0A = str3;
            c4846Mcd2.A06 = str4;
            c4846Mcd2.A00 = i3;
            c4846Mcd2.A05 = num;
            c4846Mcd2.A0B = str5;
            c4846Mcd2.A02 = c4437MPmA00;
            c4846Mcd2.A0J = z;
            c4846Mcd2.A04 = c4788Mbf;
            c4846Mcd2.A0H = z2;
            c4846Mcd2.A07 = str6;
            c4846Mcd2.A01 = metaAILoggingParams;
            c4846Mcd2.A0D = z3;
            c4846Mcd2.A0E = z4;
            c4846Mcd2.A0G = z5;
            c4846Mcd2.A0F = z6;
            c4846Mcd2.A0L = z7;
            c4846Mcd2.A03 = c4722Maa;
            c4846Mcd2.A0C = list2;
            c4846Mcd2.A08 = str7;
            c4846Mcd2.A0I = z8;
            c4846Mcd2.A0K = z9;
            c4846Mcd2.A09 = str8;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            yoq.getValue();
            c6437NGfA00.A01 = null;
            c6437NGfA00.A02 = interfaceC6719NSn2;
            c6437NGfA00.A03 = mae2;
            c6437NGfA00.A00 = 1;
            objA02 = writeSuggestionsRepository.A02(interfaceC6719NSn2, c4846Mcd2, str, c6437NGfA00);
            if (objA02 == r14) {
                return r14;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            mae2 = (MAE) c6437NGfA00.A03;
            interfaceC6719NSn2 = (InterfaceC6719NSn) c6437NGfA00.A02;
            04M.A01(objA02);
        }
        C4803Mbu c4803Mbu = (C4803Mbu) objA02;
        List list3 = c4803Mbu.A04;
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list3) {
            if (!QJX.A19(((C4768MbL) obj).A01)) {
                arrayListA0z.add(obj);
            }
        }
        C4846Mcd c4846Mcd3 = writeWithAICreationViewModel.A06;
        String str9 = null;
        int iA0B = 0;
        List listA1S = QJb.A1S(arrayListA0z, c4846Mcd3.A00);
        if (listA1S.isEmpty()) {
            C5114MhE c5114MhE = c4803Mbu.A00;
            A04(writeWithAICreationViewModel, c5114MhE);
            if (mae2 != null) {
                list = mae2.A03;
                str2 = mae2.A00;
                str9 = mae2.A01;
            } else {
                list = null;
                str2 = null;
            }
            A05(writeWithAICreationViewModel, c5114MhE, interfaceC6719NSn2, str2, str9, null, null, list, false);
        } else {
            ArrayList arrayListA02 = 39B.A02(listA1S);
            for (Object obj2 : listA1S) {
                int i4 = iA0B + 1;
                if (iA0B < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C4768MbL c4768MbL2 = (C4768MbL) obj2;
                csz.A0q(c4768MbL2, 1);
                C6225N7d c6225N7d = new C6225N7d();
                c6225N7d.A00 = iA0B;
                c6225N7d.A01 = c4768MbL2;
                iA0B = AbstractC1600L6t.A0B(c6225N7d, arrayListA02, i4);
            }
            A07(writeWithAICreationViewModel, interfaceC6719NSn2, c4803Mbu.A01, c4803Mbu.A02, c4803Mbu.A03, null, arrayListA02, false, false, false);
            Integer num2 = c4846Mcd3.A05;
            if ((num2 == 0Rv.A15 || num2 == 0Rv.A0I) && (c4768MbL = (C4768MbL) QJb.A0y(listA1S)) != null) {
                String str10 = c4768MbL.A01;
                Yoq yoq2 = writeWithAICreationViewModel.A0A;
                C5163Mi2.A01(yoq2.getValue(), str10, yoq2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0141  */
    public static final Object A02(MAE mae, WriteWithAICreationViewModel writeWithAICreationViewModel, InterfaceC6719NSn interfaceC6719NSn, String str, 5Bx r35) {
        NGa nGa;
        MAE mae2 = mae;
        InterfaceC6719NSn interfaceC6719NSn2 = interfaceC6719NSn;
        if (r35 instanceof NGa) {
            nGa = (NGa) r35;
            if (nGa.$t == 12) {
                int i = nGa.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    nGa.A00 = i - Integer.MIN_VALUE;
                } else {
                    nGa = new NGa(writeWithAICreationViewModel, r35, 12);
                }
            } else {
                nGa = new NGa(writeWithAICreationViewModel, r35, 12);
            }
        } else {
            nGa = new NGa(writeWithAICreationViewModel, r35, 12);
        }
        Object objA03 = nGa.A05;
        1HI r12 = 1HI.A02;
        int i2 = nGa.A00;
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2) {
                mae2 = (MAE) nGa.A03;
                interfaceC6719NSn2 = (InterfaceC6719NSn) nGa.A02;
                04M.A01(objA03);
            } else {
                if (i2 != 3) {
                    throw 18k.A0i();
                }
                04M.A01(objA03);
            }
            return Unit.INSTANCE;
        }
        04M.A01(objA03);
        C4846Mcd c4846Mcd = writeWithAICreationViewModel.A06;
        WriteSuggestionsRepository writeSuggestionsRepository = writeWithAICreationViewModel.A04;
        C4437MPm c4437MPm = c4846Mcd.A02;
        Yoq yoq = writeWithAICreationViewModel.A0A;
        C4437MPm c4437MPmA00 = A00(c4437MPm, AbstractC1600L6t.A0s(yoq).A06);
        String str2 = c4846Mcd.A0A;
        String str3 = c4846Mcd.A06;
        int i3 = c4846Mcd.A00;
        Integer num = c4846Mcd.A05;
        String str4 = c4846Mcd.A0B;
        boolean z = c4846Mcd.A0J;
        C4788Mbf c4788Mbf = c4846Mcd.A04;
        boolean z2 = c4846Mcd.A0H;
        String str5 = c4846Mcd.A07;
        MetaAILoggingParams metaAILoggingParams = c4846Mcd.A01;
        boolean z3 = c4846Mcd.A0D;
        boolean z4 = c4846Mcd.A0E;
        boolean z5 = c4846Mcd.A0G;
        boolean z6 = c4846Mcd.A0F;
        boolean z7 = c4846Mcd.A0L;
        C4722Maa c4722Maa = c4846Mcd.A03;
        List list = c4846Mcd.A0C;
        String str6 = c4846Mcd.A08;
        boolean z8 = c4846Mcd.A0I;
        boolean z9 = c4846Mcd.A0K;
        String str7 = c4846Mcd.A09;
        csz.A0n(str2);
        csz.A0q(num, 3);
        csz.A0k(c4788Mbf);
        csz.A0m(str5);
        csz.A0d(metaAILoggingParams);
        csz.A0q(c4722Maa, 16);
        csz.A0q(list, 17);
        C4846Mcd c4846Mcd2 = new C4846Mcd();
        c4846Mcd2.A0A = str2;
        c4846Mcd2.A06 = str3;
        c4846Mcd2.A00 = i3;
        c4846Mcd2.A05 = num;
        c4846Mcd2.A0B = str4;
        c4846Mcd2.A02 = c4437MPmA00;
        c4846Mcd2.A0J = z;
        c4846Mcd2.A04 = c4788Mbf;
        c4846Mcd2.A0H = z2;
        c4846Mcd2.A07 = str5;
        c4846Mcd2.A01 = metaAILoggingParams;
        c4846Mcd2.A0D = z3;
        c4846Mcd2.A0E = z4;
        c4846Mcd2.A0G = z5;
        c4846Mcd2.A0F = z6;
        c4846Mcd2.A0L = z7;
        c4846Mcd2.A03 = c4722Maa;
        c4846Mcd2.A0C = list;
        c4846Mcd2.A08 = str6;
        c4846Mcd2.A0I = z8;
        c4846Mcd2.A0K = z9;
        c4846Mcd2.A09 = str7;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        yoq.getValue();
        nGa.A01 = null;
        nGa.A02 = interfaceC6719NSn2;
        nGa.A03 = mae2;
        nGa.A00 = 2;
        objA03 = writeSuggestionsRepository.A03(interfaceC6719NSn2, c4846Mcd2, str, nGa);
        if (objA03 == r12) {
            return r12;
        }
        6Ca r2 = AbstractC1604L6x.A0P(new NIJ(mae2, writeWithAICreationViewModel, interfaceC6719NSn2, null), objA03);
        C6358NCh c6358NCh = new C6358NCh(interfaceC6719NSn2, writeWithAICreationViewModel, 27);
        NGa.A01(nGa, 3);
        if (r2.collect(c6358NCh, nGa) == r12) {
            return r12;
        }
        return Unit.INSTANCE;
    }

    public static final String A03(WriteWithAICreationViewModel writeWithAICreationViewModel) {
        String strA0f;
        if (writeWithAICreationViewModel.A07 != null || (strA0f = writeWithAICreationViewModel.A06.A02.A03) == null || strA0f.length() <= 0) {
            strA0f = 18l.A0f();
        }
        writeWithAICreationViewModel.A07 = strA0f;
        return strA0f;
    }

    public static final void A04(WriteWithAICreationViewModel writeWithAICreationViewModel, C5114MhE c5114MhE) {
        Yoq yoq = writeWithAICreationViewModel.A0A;
        C5163Mi2 c5163Mi2 = (C5163Mi2) yoq.getValue();
        InterfaceC6719NSn interfaceC6719NSn = c5163Mi2.A04;
        String str = c5163Mi2.A06;
        String str2 = c5163Mi2.A07;
        String str3 = c5163Mi2.A05;
        yoq.Fpa(C5163Mi2.A00(c5163Mi2.A00, c5163Mi2.A01, c5163Mi2.A02, c5114MhE, interfaceC6719NSn, str, str2, str3, c5163Mi2.A08, c5163Mi2.A09));
    }

    public static final void A05(WriteWithAICreationViewModel writeWithAICreationViewModel, C5114MhE c5114MhE, InterfaceC6719NSn interfaceC6719NSn, String str, String str2, String str3, String str4, List list, boolean z) {
        Yoq yoq;
        Object objA00;
        if (!z) {
            C5324MmT c5324MmT = writeWithAICreationViewModel.A03;
            C5324MmT.A04(c5324MmT, "error_message", "empty_response");
            C5324MmT.A05(c5324MmT, "error_message", "empty_response");
            C5324MmT.A00(c5324MmT);
            C5324MmT.A01(c5324MmT);
        }
        if (list == null || list.isEmpty()) {
            yoq = writeWithAICreationViewModel.A0A;
            C5163Mi2 c5163Mi2 = (C5163Mi2) yoq.getValue();
            csz.A0n(c5114MhE);
            MAD mad = new MAD();
            mad.A00 = c5114MhE;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C5133MhX c5133MhX = AbstractC1600L6t.A0s(yoq).A02;
            boolean z2 = !c5114MhE.A01;
            objA00 = C5163Mi2.A00(new C5113MhD(AbstractC1600L6t.A0s(yoq).A00.A01, z2), mad, new C5133MhX(c5133MhX.A00, c5133MhX.A03, c5133MhX.A02, z2), c5163Mi2.A03, interfaceC6719NSn, c5163Mi2.A06, c5163Mi2.A07, c5163Mi2.A05, c5163Mi2.A08, c5163Mi2.A09);
        } else {
            A07(writeWithAICreationViewModel, interfaceC6719NSn, str, str2, str3, str4, list, !c5114MhE.A01, false, false);
            yoq = writeWithAICreationViewModel.A08;
            C6226N7e c6226N7e = new C6226N7e();
            c6226N7e.A00 = c5114MhE;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA00 = c6226N7e;
        }
        yoq.Fpa(objA00);
    }

    public static final void A06(WriteWithAICreationViewModel writeWithAICreationViewModel, InterfaceC6719NSn interfaceC6719NSn, String str, String str2) {
        writeWithAICreationViewModel.A0G = false;
        writeWithAICreationViewModel.A0H = false;
        Yoq yoq = writeWithAICreationViewModel.A0A;
        AbstractC4348MLt abstractC4348MLt = AbstractC1600L6t.A0s(yoq).A01;
        if (!(abstractC4348MLt instanceof MAE)) {
            abstractC4348MLt = null;
        }
        AbstractC1600L6t.A0s(yoq).A04.equals(interfaceC6719NSn);
        Yoq yoq2 = writeWithAICreationViewModel.A0A;
        C5163Mi2 c5163Mi2 = (C5163Mi2) yoq2.getValue();
        C4846Mcd c4846Mcd = writeWithAICreationViewModel.A06;
        int i = c4846Mcd.A00;
        boolean z = c4846Mcd.A0J;
        ArrayList arrayListA10 = 001.A10(i);
        int iA05 = 0;
        while (iA05 < i) {
            C6224N7c c6224N7c = new C6224N7c();
            c6224N7c.A00 = iA05;
            iA05 = 7Bs.A05(c6224N7c, arrayListA10, iA05);
        }
        MAE mae = new MAE(null, null, null, arrayListA10, z);
        C5133MhX c5133MhX = AbstractC1600L6t.A0s(yoq2).A02;
        C5133MhX c5133MhX2 = new C5133MhX(c5133MhX.A00, c5133MhX.A03, c5133MhX.A02, true);
        yoq2.Fpa(C5163Mi2.A00(new C5113MhD(AbstractC1600L6t.A0s(yoq2).A00.A01, true), mae, c5133MhX2, c5163Mi2.A03, interfaceC6719NSn, c5163Mi2.A06, c5163Mi2.A07, c5163Mi2.A05, c5163Mi2.A08, c5163Mi2.A09));
        writeWithAICreationViewModel.A09.Fpa(writeWithAICreationViewModel.A08());
        if (str2 != null) {
            Yoq yoq3 = writeWithAICreationViewModel.A0A;
            C5163Mi2.A01(yoq3.getValue(), str2, yoq3);
            List list = writeWithAICreationViewModel.A06.A0C;
            if (!list.isEmpty() && ((C6230N7i) list.get(0)).A00 == MBD.SUGGESTED_CONTENT) {
                ArrayList arrayListA0z = 001.A0z();
                for (Object obj : list) {
                    AbstractC1602L6v.A1T(((C6230N7i) obj).A03, obj, str2, arrayListA0z);
                }
                C5163Mi2 c5163Mi2A0s = AbstractC1600L6t.A0s(yoq3);
                C5133MhX c5133MhX3 = AbstractC1600L6t.A0s(yoq3).A02;
                C5133MhX c5133MhX4 = new C5133MhX(arrayListA0z, c5133MhX3.A03, false, c5133MhX3.A01);
                InterfaceC6719NSn interfaceC6719NSn2 = c5163Mi2A0s.A04;
                String str3 = c5163Mi2A0s.A06;
                String str4 = c5163Mi2A0s.A07;
                String str5 = c5163Mi2A0s.A05;
                AbstractC4348MLt abstractC4348MLt2 = c5163Mi2A0s.A01;
                yoq3.Fpa(C5163Mi2.A00(c5163Mi2A0s.A00, abstractC4348MLt2, c5133MhX4, c5163Mi2A0s.A03, interfaceC6719NSn2, str3, str4, str5, c5163Mi2A0s.A08, c5163Mi2A0s.A09));
            }
        }
        1G9.A07(new NI3(writeWithAICreationViewModel, abstractC4348MLt, interfaceC6719NSn, str, null, 9), ViewModelKt.getViewModelScope(writeWithAICreationViewModel));
    }

    public static final void A07(WriteWithAICreationViewModel writeWithAICreationViewModel, InterfaceC6719NSn interfaceC6719NSn, String str, String str2, String str3, String str4, List list, boolean z, boolean z2, boolean z3) {
        List listA1D = list;
        if (z2) {
            int size = listA1D.size();
            int i = writeWithAICreationViewModel.A06.A00;
            if (size < i) {
                int size2 = i - listA1D.size();
                ArrayList arrayListA10 = 001.A10(size2);
                int iA05 = 0;
                while (iA05 < size2) {
                    int size3 = (listA1D.size() + iA05) - 1;
                    C6224N7c c6224N7c = new C6224N7c();
                    c6224N7c.A00 = size3;
                    iA05 = 7Bs.A05(c6224N7c, arrayListA10, iA05);
                }
                listA1D = QJb.A1D(arrayListA10, listA1D);
            }
        }
        MAE mae = new MAE(str, str2, str3, listA1D, writeWithAICreationViewModel.A06.A0J);
        Yoq yoq = writeWithAICreationViewModel.A0A;
        C5163Mi2 c5163Mi2 = (C5163Mi2) yoq.getValue();
        C5133MhX c5133MhX = AbstractC1600L6t.A0s(yoq).A02;
        yoq.Fpa(C5163Mi2.A00(new C5113MhD(AbstractC1600L6t.A0s(yoq).A00.A01, z), mae, new C5133MhX(c5133MhX.A00, c5133MhX.A03, c5133MhX.A02, z), c5163Mi2.A03, interfaceC6719NSn, c5163Mi2.A06, null, str4, c5163Mi2.A08, z3));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0051  */
    public final C5341Mml A08() {
        boolean z;
        QJa qJaSingletonList;
        csz.A0n(this.A01);
        C3916M4g c3916M4g = C3916M4g.A00;
        Application application = this.A00;
        String string = application.getString(2132029526);
        MEJ mej = MEJ.Default;
        Integer num = 0Rv.A00;
        MGV mgv = MGV.A0e;
        if (((C5163Mi2) this.A0D.getValue()).A00.A01) {
            qJaSingletonList = QJa.A00;
        } else {
            Yoq yoq = this.A0A;
            if (!AbstractC1600L6t.A0s(yoq).A01.A00()) {
                z = AbstractC1600L6t.A0s(yoq).A03.A01;
            }
            String string2 = application.getString(2132029971);
            7HS r2 = 7HS.A1o;
            NPS nps = new NPS(this, 34);
            qJaSingletonList = Collections.singletonList(new C4838McU(r2, z ? MGY.A2b : MGY.A1M, z ? MGY.A2U : MGY.A1M, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, null, num, string2, nps, z));
        }
        1Rt r14 = null;
        return new C5341Mml(r14, mej, r14, mgv, string, r14, qJaSingletonList, 1071636348, false);
    }

    public final void A09() {
        1G9.A07(new NHT(this, null, 18), ViewModelKt.getViewModelScope(this));
    }

    public final void A0A() {
        Object value;
        C5163Mi2 c5163Mi2;
        InterfaceC6719NSn interfaceC6719NSn;
        String str;
        String str2;
        String str3;
        Yoq yoq = this.A0A;
        do {
            value = yoq.getValue();
            c5163Mi2 = (C5163Mi2) this.A0D.getValue();
            interfaceC6719NSn = c5163Mi2.A04;
            str = c5163Mi2.A06;
            str2 = c5163Mi2.A07;
            str3 = c5163Mi2.A05;
        } while (!yoq.AYl(value, C5163Mi2.A00(c5163Mi2.A00, c5163Mi2.A01, c5163Mi2.A02, c5163Mi2.A03, interfaceC6719NSn, str, str2, str3, false, c5163Mi2.A09)));
    }

    public final void A0B(InterfaceC6719NSn interfaceC6719NSn) {
        csz.A0n(interfaceC6719NSn);
        String strA03 = A03(this);
        C5231MkA c5231MkA = this.A02;
        EnumC4225MHa enumC4225MHa = EnumC4225MHa.SUGGESTED_PROMPT;
        C5231MkA.A00(null, enumC4225MHa, c5231MkA, null, "retry_on_error_click", null, null, c5231MkA.A05.A02.A03);
        String strDFP = interfaceC6719NSn.DFP();
        String str = this.A07;
        MHV mhv = c5231MkA.A00;
        if (mhv == null) {
            mhv = MHV.SERVER_GENERATED;
        }
        C5231MkA.A01(mhv, enumC4225MHa, c5231MkA, strDFP, str);
        A06(this, interfaceC6719NSn, strA03, null);
    }

    public final void A0C(InterfaceC6719NSn interfaceC6719NSn, MBD mbd) {
        MHV mhv;
        csz.A0o(mbd);
        String strA03 = A03(this);
        C5231MkA c5231MkA = this.A02;
        String strDFP = interfaceC6719NSn.DFP();
        String str = this.A07;
        if (mbd == MBD.SUGGESTED_CONTENT) {
            mhv = MHV.SUGGESTED_CONTENT;
        } else {
            mhv = (strDFP == null || strDFP.length() == 0) ? MHV.SERVER_GENERATED : MHV.SUGGESTED;
        }
        C5231MkA.A01(mhv, EnumC4225MHa.BOTTOM_SHEET_OPEN, c5231MkA, strDFP, str);
        if (c5231MkA.A05.A05 == 0Rv.A0Y) {
            2Or r4 = new 2Or(c5231MkA.A01.A5Z("messaging_ai_agent_bot_response"), 172);
            0K2 r2 = ((0dB) r4).A00;
            if (r2.isSampled()) {
                4HW.A1L(r2, "action_type", 10);
                ((0dB) r4).A00.A8A("view_name", 54);
                r4.A0F("agent_id", Fv2.A00(160));
                r4.A0F("thread_session_id", (String) null);
                r4.A0F("creation_session_id", (String) null);
                r4.EAs();
            }
        }
        A06(this, interfaceC6719NSn, strA03, null);
    }

    public final void A0D(InterfaceC6719NSn interfaceC6719NSn, Boolean bool, String str) {
        MHV mhv;
        EnumC4225MHa enumC4225MHa;
        csz.A0n(interfaceC6719NSn);
        String strA03 = A03(this);
        C5231MkA c5231MkA = this.A02;
        String strDFP = interfaceC6719NSn.DFP();
        String str2 = this.A07;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        if (strDFP != null && strDFP.length() != 0) {
            if (zBooleanValue || c5231MkA.A05.A0D) {
                MHV mhv2 = c5231MkA.A00;
                mhv = MHV.SUGGESTED;
                if (mhv2 == mhv) {
                }
                C5231MkA.A01(mhv, enumC4225MHa, c5231MkA, strDFP, str2);
                A06(this, interfaceC6719NSn, strA03, str);
            }
            mhv = MHV.USER_GENERATED;
            enumC4225MHa = EnumC4225MHa.NEW_PROMPT_INPUT;
            C5231MkA.A01(mhv, enumC4225MHa, c5231MkA, strDFP, str2);
            A06(this, interfaceC6719NSn, strA03, str);
        }
        mhv = MHV.SERVER_GENERATED;
        enumC4225MHa = EnumC4225MHa.REGENERATE_BUTTON;
        C5231MkA.A01(mhv, enumC4225MHa, c5231MkA, strDFP, str2);
        A06(this, interfaceC6719NSn, strA03, str);
    }

    public final void A0E(Function1 function1, Function0 function0) {
        String str;
        String str2;
        MAE mae;
        AbstractC4348MLt abstractC4348MLt = AbstractC1600L6t.A0s(this.A0A).A01;
        String str3 = null;
        if (!(abstractC4348MLt instanceof MAE) || (mae = (MAE) abstractC4348MLt) == null) {
            str = null;
            str2 = null;
        } else {
            str = mae.A00;
            str2 = mae.A01;
            str3 = mae.A02;
        }
        C4768MbL c4768MbL = this.A05;
        if (c4768MbL == null) {
            function0.invoke();
            return;
        }
        String string = c4768MbL.A01;
        if (this.A06.A0H) {
            StringBuilder sbA0v = 001.A0v(string);
            for (C4405MOg c4405MOg : QJb.A1M(iOW.A00(string))) {
                sbA0v.replace(c4405MOg.A01, c4405MOg.A00 + 1, c4405MOg.A02);
            }
            string = sbA0v.toString();
        }
        String str4 = this.A07;
        if (str4 == null) {
            str4 = "";
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        String str5 = this.A06.A07;
        String str6 = c4768MbL.A00;
        csz.A0n(string);
        csz.A0i(str5);
        iNB inb = new iNB();
        inb.A04 = string;
        inb.A02 = str4;
        inb.A01 = str;
        inb.A03 = str2;
        inb.A06 = str3;
        inb.A00 = str5;
        inb.A05 = str6;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(inb);
    }
}
