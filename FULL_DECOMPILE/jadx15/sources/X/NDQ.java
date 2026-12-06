package X;

import android.content.Context;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDQ implements InterfaceC6720NSo {
    public static final Integer A00 = 0Rv.A0B;

    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        18n.A19(context, interfaceC6707NSb);
        csz.A0q(interfaceC6721NSp, 2);
        csz.A0q(c5309Mm7, 3);
        if (!(interfaceC6721NSp instanceof iei)) {
            return null;
        }
        iei ieiVar = (iei) interfaceC6721NSp;
        C4837McT c4837McT2 = null;
        if (c4837McT != null) {
            c4837McT2 = c4837McT;
        }
        C6177N5h c6177N5h = ieiVar.A00;
        String str = c6177N5h.A02;
        if (str != null) {
            if (18j.A00(76).equals(c6177N5h.A05)) {
                try {
                    UTI.A00(context, interfaceC6707NSb, c6177N5h.A03, c6177N5h.A01, c6177N5h.A04, str);
                } catch (Exception e) {
                    AoM aoMA04 = AoL.A04(A00, 0Rv.A0N, e);
                    AbstractC4953MeN.A01(aoMA04, "bloks_cache_write");
                    AbstractC4953MeN.A00(aoMA04, c4837McT2 != null ? c4837McT2.A02 : 0);
                    aoMA04.A09("bloks_type", c6177N5h.A03);
                    aoMA04.A09("bloks_uuid", c6177N5h.A04);
                    aoMA04.A05(c4837McT2 != null ? c4837McT2.A03 : null);
                    aoMA04.A03();
                }
            }
        }
        Iterator itA0i = Fv9.A0i(YMP.class, c5309Mm7);
        while (itA0i.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA0i);
            5wd r0 = Fv3.A15(entryA1A);
            Object value = entryA1A.getValue();
            if (Fv4.A1b(YMP.class, r0)) {
                if (!(value instanceof YMP)) {
                    value = null;
                }
                YMP ymp = (YMP) value;
                if (ymp == null || (mapA0N = ymp.A00(c6177N5h.A03)) == null) {
                    break;
                }
                02y r3 = 02y.A00("type", c6177N5h.A03);
                String str2 = c6177N5h.A04;
                java.util.Map mapA0q = ANT.A0q("data", c6177N5h.A01, r3, 02y.A00("uuid", str2));
                C6567NMp c6567NMpA08 = C6567NMp.A08(127);
                Tk5 tk5 = new Tk5();
                tk5.A01 = "{\"layout\":{\"bloks_payload\":{\"data\":[],\"error_attribution\":{\"logging_id\":\"{\\\"callsite\\\":\\\"{\\\\\\\"product\\\\\\\":\\\\\\\"unified_response\\\\\\\",\\\\\\\"feature\\\\\\\":\\\\\\\"unified_response_loader\\\\\\\",\\\\\\\"oncall\\\\\\\":\\\\\\\"product_elements\\\\\\\"}\\\",\\\"push_phase\\\":\\\"sandcastle\\\",\\\"version\\\":1,\\\"request_id\\\":\\\"A3mdow255sQ42PEqcfke0C1\\\",\\\"www_revision\\\":1035118642}\",\"source_map_id\":\"4V_SZL6N26UrioRCcBeiiw\"},\"tree\":{\"㐈\":{\" \":[{\"㐈\":{\" \":[{\"㐈\":{\",\":\"center\",\"$\":\"center\",\" \":[{\"㕢\":{}}],\"\u0084\":{\"㐸\":{\"D\":\"100%\"}}}}],\"!\":\"40jl90:1\"}}],\"\u0085\":[{\"㾶\":{\"#\":\"\\t(e1w (e24 (e2f (e2a (e56 \\\"failed\\\" (e25 1)) (e1w (e24 1) (e25 0)) null) (e2a (e2a (e56 \\\"resolved_sync\\\" (e25 1)) true (e56 \\\"resolved_async\\\" (e25 1))) (e1w (e24 1) (e25 0)) null))) (e25 0) (e25 2))\",\"\u0087\":[\")\",\"\\t(e2a (e56 (dnt \\\"query_info_8lt3lfs00\\\") null) null (f4g (igq (dnt \\\"query_info_8lt3lfs00\\\")) \\\"resolution_type\\\"))\"]}},{\"㙚\":{\")\":\"\\t(dn1 \\\"com.bloks.www.async.components.BloksURComponentAsyncComponentQuery\\\" (f4i (dkc \\\"type\\\" \\\"data\\\" \\\"uuid\\\") (dkc (dng \\\"type\\\") (dng \\\"data\\\") (dng \\\"uuid\\\"))) (eud 604800) (fom 16376 36 \\\"fetch\\\" 38 \\\"8lt3lfs00\\\" 40 true 41 false 43 (dkc \\\"type\\\" \\\"data\\\" \\\"uuid\\\")))\"}}]}},\"component_queries\":[{\"id\":\"8lt3lfs00\",\"targets\":{\"component\":\"40jl90:1\"},\"app_id_expr\":\"\\t(e2f, \\\"com.bloks.www.async.components.BloksURComponentAsyncComponentQuery\\\")\",\"params\":\"\\t(f4i (dkc \\\"type\\\" \\\"data\\\" \\\"uuid\\\") (dkc (dng \\\"type\\\") (dng \\\"data\\\") (dng \\\"uuid\\\")))\",\"client_params\":\"\\t(f4i (dkc \\\"__ref_store\\\" \\\"__infra_component_did_render\\\") (dkc (f6m 6) null))\",\"cache_ttl_expr\":\"\\t(eud 604800)\",\"is_scoped\":true}]}}}\n";
                tk5.A00 = interfaceC6707NSb;
                tk5.A06 = c6567NMpA08;
                tk5.A05 = mapA0q;
                tk5.A04 = mapA0N;
                tk5.A03 = str2;
                tk5.A02 = "RESPONSE_CARD";
                tk5.A07 = null;
                tk5.A08 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tk5;
            }
        }
        java.util.Map mapA0N = 4NS.A0N();
        02y r4 = 02y.A00("type", c6177N5h.A03);
        String str3 = c6177N5h.A04;
        java.util.Map mapA0q2 = ANT.A0q("data", c6177N5h.A01, r4, 02y.A00("uuid", str3));
        C6567NMp c6567NMpA09 = C6567NMp.A08(127);
        Tk5 tk6 = new Tk5();
        tk6.A01 = "{\"layout\":{\"bloks_payload\":{\"data\":[],\"error_attribution\":{\"logging_id\":\"{\\\"callsite\\\":\\\"{\\\\\\\"product\\\\\\\":\\\\\\\"unified_response\\\\\\\",\\\\\\\"feature\\\\\\\":\\\\\\\"unified_response_loader\\\\\\\",\\\\\\\"oncall\\\\\\\":\\\\\\\"product_elements\\\\\\\"}\\\",\\\"push_phase\\\":\\\"sandcastle\\\",\\\"version\\\":1,\\\"request_id\\\":\\\"A3mdow255sQ42PEqcfke0C1\\\",\\\"www_revision\\\":1035118642}\",\"source_map_id\":\"4V_SZL6N26UrioRCcBeiiw\"},\"tree\":{\"㐈\":{\" \":[{\"㐈\":{\" \":[{\"㐈\":{\",\":\"center\",\"$\":\"center\",\" \":[{\"㕢\":{}}],\"\u0084\":{\"㐸\":{\"D\":\"100%\"}}}}],\"!\":\"40jl90:1\"}}],\"\u0085\":[{\"㾶\":{\"#\":\"\\t(e1w (e24 (e2f (e2a (e56 \\\"failed\\\" (e25 1)) (e1w (e24 1) (e25 0)) null) (e2a (e2a (e56 \\\"resolved_sync\\\" (e25 1)) true (e56 \\\"resolved_async\\\" (e25 1))) (e1w (e24 1) (e25 0)) null))) (e25 0) (e25 2))\",\"\u0087\":[\")\",\"\\t(e2a (e56 (dnt \\\"query_info_8lt3lfs00\\\") null) null (f4g (igq (dnt \\\"query_info_8lt3lfs00\\\")) \\\"resolution_type\\\"))\"]}},{\"㙚\":{\")\":\"\\t(dn1 \\\"com.bloks.www.async.components.BloksURComponentAsyncComponentQuery\\\" (f4i (dkc \\\"type\\\" \\\"data\\\" \\\"uuid\\\") (dkc (dng \\\"type\\\") (dng \\\"data\\\") (dng \\\"uuid\\\"))) (eud 604800) (fom 16376 36 \\\"fetch\\\" 38 \\\"8lt3lfs00\\\" 40 true 41 false 43 (dkc \\\"type\\\" \\\"data\\\" \\\"uuid\\\")))\"}}]}},\"component_queries\":[{\"id\":\"8lt3lfs00\",\"targets\":{\"component\":\"40jl90:1\"},\"app_id_expr\":\"\\t(e2f, \\\"com.bloks.www.async.components.BloksURComponentAsyncComponentQuery\\\")\",\"params\":\"\\t(f4i (dkc \\\"type\\\" \\\"data\\\" \\\"uuid\\\") (dkc (dng \\\"type\\\") (dng \\\"data\\\") (dng \\\"uuid\\\")))\",\"client_params\":\"\\t(f4i (dkc \\\"__ref_store\\\" \\\"__infra_component_did_render\\\") (dkc (f6m 6) null))\",\"cache_ttl_expr\":\"\\t(eud 604800)\",\"is_scoped\":true}]}}}\n";
        tk6.A00 = interfaceC6707NSb;
        tk6.A06 = c6567NMpA09;
        tk6.A05 = mapA0q2;
        tk6.A04 = mapA0N;
        tk6.A03 = str3;
        tk6.A02 = "RESPONSE_CARD";
        tk6.A07 = null;
        tk6.A08 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tk6;
    }
}
