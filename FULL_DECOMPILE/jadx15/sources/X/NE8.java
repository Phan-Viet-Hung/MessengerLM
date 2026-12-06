package X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NE8 implements NTJ {
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x011c  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        String strA12;
        String strA15;
        boolean z;
        String strA13;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        String str = null;
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -802395380) {
            return null;
        }
        LLX llx = new LLX(lm3.A00);
        String strA0E = llx.A0E("context_id");
        if (strA0E == null || (strA12 = 4HW.A12(strA0E)) == null || strA12.length() <= 0) {
            strA12 = null;
        }
        ImmutableList immutableListA0A = llx.A0A("items", LLW.class);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            LLV llv = new LLV(4HW.A1F(it));
            String strA0F = llv.A0F("id");
            if (!QJX.A19(strA0F)) {
                String strA0F2 = llv.A0F("label");
                if (!QJX.A19(strA0F2)) {
                    String strA0F3 = llv.A0F("content");
                    if (!QJX.A19(strA0F3)) {
                        String strA0E2 = llv.A0E("platform");
                        if (strA0E2 == null || (strA13 = 4HW.A12(strA0E2)) == null) {
                            strA15 = null;
                        } else {
                            strA15 = 4HW.A15(strA13);
                            if (!strA15.equals("instagram") && !strA15.equals("facebook")) {
                                strA15 = null;
                            }
                        }
                        MGH mgh = MGH.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                        QJa qJaA0B = llv.A0B("actions", mgh);
                        if (qJaA0B == null) {
                            qJaA0B = QJa.A00;
                        }
                        if (qJaA0B.contains(MGH.SEND) && strA12 != null) {
                            z = strA15 != null;
                        }
                        String strA0E3 = llv.A0E("secondary_label");
                        if (strA0E3 == null || QJX.A19(strA0E3)) {
                            strA0E3 = null;
                        }
                        String strA0E4 = llv.A0E("content_label");
                        if (strA0E4 == null || QJX.A19(strA0E4)) {
                            strA0E4 = null;
                        }
                        Uri uriA00 = MT6.A00(L76.A00(llv, LLU.class, "image"));
                        QJa qJaA0B2 = llv.A0B("actions", mgh);
                        if (qJaA0B2 == null) {
                            qJaA0B2 = QJa.A00;
                        }
                        boolean zContains = qJaA0B2.contains(MGH.COPY);
                        String str2 = null;
                        if (z) {
                            str2 = strA12;
                        }
                        MQ5 mq5 = new MQ5();
                        mq5.A05 = strA0F;
                        mq5.A06 = strA0F2;
                        mq5.A07 = strA0E3;
                        mq5.A04 = strA0E4;
                        mq5.A03 = strA0F3;
                        mq5.A00 = uriA00;
                        mq5.A08 = zContains;
                        mq5.A09 = z;
                        mq5.A02 = str2;
                        mq5.A01 = strA15;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(mq5);
                    }
                }
            }
        }
        if (arrayListA0z.isEmpty()) {
            return null;
        }
        String strA0E5 = llx.A0E("title");
        if (strA0E5 != null && !QJX.A19(strA0E5)) {
            str = strA0E5;
        }
        C6172N5c c6172N5c = new C6172N5c();
        c6172N5c.A01 = str;
        c6172N5c.A02 = arrayListA0z;
        c6172N5c.A00 = "selectable_text";
        ArrayList arrayListA0z2 = 001.A0z();
        Iterator it2 = arrayListA0z.iterator();
        while (it2.hasNext()) {
            Uri uri = ((MQ5) it2.next()).A00;
            if (uri != null) {
                arrayListA0z2.add(C5240MkM.A00(uri, 0Rv.A00, 0Rv.A01, "image/jpeg", null));
            }
        }
        c6172N5c.A03 = ANR.A1Y(arrayListA0z2);
        return C5307Mm5.A03(c6172N5c);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return interfaceC6732NTa instanceof C6172N5c ? 0 : null;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6172N5c) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
