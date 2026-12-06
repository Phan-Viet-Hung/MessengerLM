package X;

import android.net.Uri;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NDc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6378NDc implements NTJ {
    /* JADX WARN: Code duplicated, block: B:56:0x0121  */
    /* JADX WARN: Code duplicated, block: B:57:0x0123  */
    /* JADX WARN: Code duplicated, block: B:58:0x0126  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        InterfaceC6686NRg interfaceC6686NRg;
        Integer num;
        EnumC4084MBe enumC4084MBe;
        int iOrdinal;
        boolean z;
        Object obj;
        Object obj2;
        String strA0E;
        String strA0E2;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        if ((abstractC4550MUb instanceof NQE) && (lm3 = ((NQE) abstractC4550MUb).A00) != null && 4HX.A04(lm3) == 863148057) {
            C1883LJk c1883LJk = new C1883LJk(lm3.A00);
            Uri uriA00 = MT6.A00(L76.A00(c1883LJk, C1882LJj.class, "image"));
            if (!QJX.A19(c1883LJk.A0F("title")) || (((strA0E = c1883LJk.A0E("subtitle")) != null && !QJX.A19(strA0E)) || (((strA0E2 = c1883LJk.A0E("secondary_subtitle")) != null && !QJX.A19(strA0E2)) || uriA00 != null))) {
                String strA0F = c1883LJk.A0F("title");
                String strA0E3 = c1883LJk.A0E("subtitle");
                String strA0E4 = c1883LJk.A0E("secondary_subtitle");
                long jA04 = c1883LJk.A04("entity_id");
                String strA0E5 = c1883LJk.A0E("entity_url");
                MFL mfl = MFL.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                MFL mfl2 = (MFL) c1883LJk.A0D("entity_type", mfl);
                if (mfl2 != null) {
                    Enum enumA0D = c1883LJk.A0D("action_type", MGG.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    int iOrdinal2 = mfl2.ordinal();
                    if (iOrdinal2 == 4) {
                        z = enumA0D == MGG.UNFOLLOW;
                        N5J n5j = new N5J();
                        n5j.A00 = z;
                        obj = n5j;
                    } else if (iOrdinal2 == 2) {
                        z = enumA0D == MGG.LEAVE;
                        N5I n5i = new N5I();
                        n5i.A00 = z;
                        obj = n5i;
                    } else if (iOrdinal2 != 5) {
                        interfaceC6686NRg = null;
                    } else {
                        obj2 = N5K.A00;
                        interfaceC6686NRg = (InterfaceC6686NRg) obj2;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj2 = obj;
                    interfaceC6686NRg = (InterfaceC6686NRg) obj2;
                } else {
                    interfaceC6686NRg = null;
                }
                MFL mfl3 = (MFL) c1883LJk.A0D("entity_type", mfl);
                boolean zA1T = 001.A1T(uriA00);
                if (mfl3 == null || (iOrdinal = mfl3.ordinal()) == -1 || iOrdinal == 4) {
                    num = 0Rv.A00;
                } else if (iOrdinal == 2) {
                    num = 0Rv.A01;
                } else if (iOrdinal == 5 || iOrdinal == 3) {
                    num = 0Rv.A00;
                } else if (zA1T) {
                    num = 0Rv.A01;
                } else {
                    num = 0Rv.A0C;
                }
                boolean zA0G = c1883LJk.A0G("is_verified");
                MGG mgg = MGG.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                boolean zA1T2 = 001.A1T(c1883LJk.A0D("action_type", mgg));
                String strA0E6 = c1883LJk.A0E("entity_string_id");
                Enum enumA0D2 = c1883LJk.A0D("action_type", mgg);
                String string = enumA0D2 != null ? enumA0D2.toString() : null;
                String strA0E7 = c1883LJk.A0E("context_id");
                String strA0E8 = c1883LJk.A0E("description");
                MFL mfl4 = (MFL) c1883LJk.A0D("entity_type", mfl);
                if (mfl4 == null) {
                    enumC4084MBe = null;
                } else {
                    int iOrdinal3 = mfl4.ordinal();
                    if (iOrdinal3 == 4) {
                        enumC4084MBe = EnumC4084MBe.FACEBOOK;
                    } else if (iOrdinal3 == 3) {
                        enumC4084MBe = EnumC4084MBe.INSTAGRAM;
                    } else {
                        enumC4084MBe = null;
                    }
                }
                return C5307Mm5.A02(new N6J(uriA00, interfaceC6686NRg, enumC4084MBe, num, strA0F, strA0E3, strA0E4, strA0E5, strA0E6, string, strA0E7, strA0E8, null, null, jA04, zA0G, zA1T2, false));
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return !(interfaceC6732NTa instanceof N6J) ? null : 200;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N6J) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
