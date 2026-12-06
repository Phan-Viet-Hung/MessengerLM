package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.NDy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6400NDy implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        ArrayList arrayListA0z;
        Integer num;
        N6C n6c;
        ArrayList arrayListA0z2;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        num = null;
        Integer num2 = null;
        if ((abstractC4550MUb instanceof NQE) && (lm3 = ((NQE) abstractC4550MUb).A00) != null) {
            if (4HW.A01(lm3) == -402563367) {
                LJT ljt = new LJT(lm3.A00);
                String strA0F = ljt.A0F("title");
                String str = c5146Mhl.A02;
                boolean zA0G = ljt.A0G("is_in_progress");
                JSONObject jSONObject = ljt.A00;
                Double dValueOf = 4HW.A1Z("thought_duration_sec", jSONObject) ? Double.valueOf(ljt.A03("thought_duration_sec")) : null;
                ImmutableList immutableListA0B = ljt.A0B("meta_search_apps", EnumC4189MFh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (immutableListA0B != null) {
                    arrayListA0z = 001.A0z();
                    Iterator it = immutableListA0B.iterator();
                    while (it.hasNext()) {
                        EnumC4084MBe enumC4084MBeA00 = MT3.A00((EnumC4189MFh) it.next());
                        if (enumC4084MBeA00 != null) {
                            arrayListA0z.add(enumC4084MBeA00);
                        }
                    }
                } else {
                    arrayListA0z = null;
                }
                EnumC4195MFn enumC4195MFn = (EnumC4195MFn) ljt.A0D("icon", EnumC4195MFn.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumC4195MFn != null) {
                    int iOrdinal = enumC4195MFn.ordinal();
                    if (iOrdinal == 2) {
                        num = 0Rv.A00;
                    } else if (iOrdinal != 3) {
                        num = iOrdinal != 1 ? null : 0Rv.A0C;
                    } else {
                        num = 0Rv.A01;
                    }
                } else {
                    num = null;
                }
                n6c = new N6C(dValueOf, num, 4HW.A1Z("min_display_duration_ms", jSONObject) ? Long.valueOf(jSONObject.optInt("min_display_duration_ms")) : null, strA0F, str, arrayListA0z, c5146Mhl.A05, zA0G, false);
            } else if (4HW.A01(lm3) == 635221238) {
                LJU lju = new LJU(lm3.A00);
                String strA0F2 = lju.A0F("title");
                String str2 = c5146Mhl.A02;
                boolean zA0G2 = lju.A0G("is_in_progress");
                Double dValueOf2 = 4HW.A1Z("thought_duration_sec", lju.A00) ? Double.valueOf(lju.A03("thought_duration_sec")) : null;
                ImmutableList immutableListA0B2 = lju.A0B("meta_search_apps", EnumC4189MFh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (immutableListA0B2 != null) {
                    arrayListA0z2 = 001.A0z();
                    Iterator it2 = immutableListA0B2.iterator();
                    while (it2.hasNext()) {
                        EnumC4084MBe enumC4084MBeA01 = MT3.A00((EnumC4189MFh) it2.next());
                        if (enumC4084MBeA01 != null) {
                            arrayListA0z2.add(enumC4084MBeA01);
                        }
                    }
                } else {
                    arrayListA0z2 = null;
                }
                EnumC4195MFn enumC4195MFn2 = (EnumC4195MFn) lju.A0D("icon", EnumC4195MFn.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumC4195MFn2 != null) {
                    int iOrdinal2 = enumC4195MFn2.ordinal();
                    if (iOrdinal2 == 2) {
                        num2 = 0Rv.A00;
                    } else if (iOrdinal2 == 3) {
                        num2 = 0Rv.A01;
                    } else if (iOrdinal2 == 1) {
                        num2 = 0Rv.A0C;
                    }
                }
                n6c = new N6C(dValueOf2, num2, null, strA0F2, str2, arrayListA0z2, c5146Mhl.A05, zA0G2, true);
            }
            return C5307Mm5.A02(n6c);
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof N6C) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N6C) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
