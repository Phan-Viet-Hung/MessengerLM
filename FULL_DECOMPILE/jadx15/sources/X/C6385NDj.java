package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NDj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6385NDj implements NTJ {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) throws 0S4 {
        LM3 lm3;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if ((abstractC4550MUbA00 instanceof NQE) && (lm3 = ((NQE) abstractC4550MUbA00).A00) != null && 4HX.A04(lm3) == 1275133165) {
            LK1 lk1 = new LK1(lm3.A00);
            ArrayList arrayListA0z = 001.A0z();
            ArrayList arrayListA0z2 = 001.A0z();
            int i = 0;
            for (Object obj : lk1.A0A("columns", C1898LJz.class)) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C1896LJx c1896LJx = new C1896LJx(((L76) obj).A00);
                String strA0F = c1896LJx.A0F("product_id");
                String strA0F2 = c1896LJx.A0F("title");
                String strA0F3 = c1896LJx.A0F("product_url");
                String strA0E = c1896LJx.A0E("merchant");
                L76 l76A05 = c1896LJx.A05(C1895LJw.class, "image");
                String strA0E2 = l76A05 != null ? LMP.A02(l76A05).A0E("url") : null;
                String strA0E3 = c1896LJx.A0E("price");
                String strA0E4 = c1896LJx.A0E("original_price");
                L76 l76A06 = c1896LJx.A05(C1894LJv.class, "cta");
                String strA0F4 = l76A06 != null ? new C1893LJu(l76A06.A00).A0F("label") : null;
                L76 l76A07 = c1896LJx.A05(C1894LJv.class, "cta");
                String strA0F5 = l76A07 != null ? new C1893LJu(l76A07.A00).A0F("uri") : null;
                String strA0E5 = c1896LJx.A0E("ad_tracking_code");
                MQ4 mq4 = new MQ4();
                mq4.A07 = strA0F;
                mq4.A09 = strA0F2;
                mq4.A08 = strA0F3;
                mq4.A04 = strA0E;
                mq4.A03 = strA0E2;
                mq4.A06 = strA0E3;
                mq4.A05 = strA0E4;
                mq4.A01 = strA0F4;
                mq4.A02 = strA0F5;
                mq4.A00 = strA0E5;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(mq4);
                001.A1M(arrayListA0z2, i);
                i = i2;
            }
            if (!arrayListA0z.isEmpty()) {
                ImmutableList immutableListA0A = lk1.A0A("rows", LK0.class);
                ArrayList arrayListA0z3 = 001.A0z();
                Iterator it = immutableListA0A.iterator();
                while (it.hasNext()) {
                    C1897LJy c1897LJy = new C1897LJy(4HW.A1F(it));
                    String strA0F6 = c1897LJy.A0F("label");
                    if (strA0F6.length() > 0) {
                        ImmutableList immutableListA08 = c1897LJy.A08("cells");
                        if (immutableListA08 == null) {
                            immutableListA08 = ImmutableList.of();
                        }
                        ArrayList arrayListA02 = 39B.A02(arrayListA0z2);
                        Iterator it2 = arrayListA0z2.iterator();
                        while (it2.hasNext()) {
                            Object objA13 = QJb.A13(immutableListA08, 18m.A03(it2));
                            if (objA13 == null) {
                                objA13 = "";
                            }
                            arrayListA02.add(objA13);
                        }
                        MNM mnm = new MNM();
                        mnm.A00 = strA0F6;
                        mnm.A01 = arrayListA02;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z3.add(mnm);
                    }
                }
                int iOptInt = lk1.A00.optInt("label_column_index");
                boolean zA0G = lk1.A0G("pin_label_column");
                N5X n5x = new N5X();
                n5x.A01 = arrayListA0z;
                n5x.A02 = arrayListA0z3;
                n5x.A00 = iOptInt;
                n5x.A03 = zA0G;
                return C5307Mm5.A03(n5x);
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof N5X) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N5X) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
