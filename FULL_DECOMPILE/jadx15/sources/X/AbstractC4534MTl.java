package X;

import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import com.meta.foa.cds.CdsOpenScreenConfig;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MTl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4534MTl {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Deprecated(message = "Use createMetaAiThemedBottomSheetConfig instead to get MetaAI Theming")
    public static final NSY A00(T1k t1k, ColorData colorData, ColorData colorData2, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, CdsBottomSheetTopSpan cdsBottomSheetTopSpan, U9p u9p, CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins, T0l t0l, T1n t1n, U9o u9o, Vkp vkp, Hmu hmu, MEJ mej, NR6 nr6, UpZ upZ, Float f, Float f2, Float f3, Float f4, Integer num, Integer num2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) throws 0Up {
        U8V u8v;
        Object c6058N0g;
        3Ut m3k;
        Object obj;
        Integer numA00 = num2;
        CdsOpenScreenCallerDismissCallback cdsOpenScreenCallerDismissCallback = hmu != null ? new CdsOpenScreenCallerDismissCallback(new HZs(hmu, 4)) : null;
        if (num2 == null) {
            numA00 = num != null ? UsJ.A00(num.intValue()) : 0Rv.A00;
        }
        Vkp szl = (f3 == null || f3.floatValue() <= 0.0f) ? vkp : new Szl(f3, true, false);
        if (szl.Bn7()) {
            u8v = U8V.A05;
        } else {
            u8v = z3 ? U8V.A03 : U8V.A02;
        }
        SyJ syJ = new SyJ((T1k) null, t1k, (ColorData) null, (ColorData) null, colorData, colorData2, u8v, cdsBottomSheetDimmingBehaviour, cdsBottomSheetTopSpan, u9p, bottomSheetMargins, t0l, t1n, u9o, cdsOpenScreenCallerDismissCallback, szl, mej, (Boolean) null, f, f2, f4, numA00, (String) null, (Function1) null, false, false, false, false, false, false, z, z2, z3, z4, z6, false, false);
        if (z5) {
            if (vkp instanceof T0C) {
                LinkedHashMap linkedHashMapA13 = 18k.A13();
                linkedHashMapA13.put(C4747Maz.class, C6563NMl.A03(cdsOpenScreenCallerDismissCallback, 111));
                java.util.Map mapA0I = 4NS.A0I(linkedHashMapA13);
                C6057N0f c6057N0f = new C6057N0f();
                c6057N0f.A00 = mapA0I;
                obj = c6057N0f;
            } else {
                if (vkp instanceof VNK) {
                    m3k = 3Ut.A00;
                } else {
                    if (vkp instanceof Vue) {
                        if (((Vue) vkp).Brz() == 1.0f) {
                            C6567NMp c6567NMpA08 = C6567NMp.A08(30);
                            m3k = new M3j();
                            m3k.A00 = c6567NMpA08;
                        }
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else if (!(vkp instanceof Szl)) {
                        throw 18k.A1A();
                    }
                    m3k = new M3k();
                    m3k.A00 = true;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                LinkedHashMap linkedHashMapA14 = 18k.A13();
                linkedHashMapA14.put(3ke.class, new 3FF(m3k, cdsOpenScreenCallerDismissCallback, 43));
                java.util.Map mapA0I2 = 4NS.A0I(linkedHashMapA14);
                C6056N0e c6056N0e = new C6056N0e();
                c6056N0e.A00 = mapA0I2;
                obj = c6056N0e;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6058N0g = obj;
        } else {
            c6058N0g = new C6058N0g(syJ, nr6, upZ, Fv2.A00(13));
        }
        return (NSY) c6058N0g;
    }
}
