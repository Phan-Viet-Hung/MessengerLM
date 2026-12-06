package X;

import android.graphics.RuntimeShader;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MgQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5069MgQ {
    public static final C5069MgQ A00;
    public static final List A01;
    public static final java.util.Map A02;
    public static final Set A03;
    public static final 0V3 A04;
    public static final 0V3 A05;
    public static final 19A A06;
    public static final 19A A07;
    public static final 19A A08;
    public static final 19A A09;
    public static final 19A A0A;

    static {
        C5069MgQ c5069MgQ = new C5069MgQ();
        A00 = c5069MgQ;
        List listAsList = Arrays.asList(new C4771MbO("inputImage", "uniform shader inputImage;\n", NPT.A01(0)), new C4771MbO("passIndex", "uniform int passIndex;\n", new NKM(c5069MgQ, 0)), new C4771MbO("bkResolution", "uniform float2 bkResolution;\n", NPT.A01(1)), new C4771MbO("bkRenderMargin", "uniform float4 bkRenderMargin;\n", NPT.A01(2)));
        A01 = listAsList;
        LinkedHashSet linkedHashSetA18 = 4HW.A18();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            linkedHashSetA18.add(((C4771MbO) it.next()).A01);
        }
        A03 = linkedHashSetA18;
        Integer num = 0Rv.A01;
        A05 = 0Uz.A00(num, C6566NMo.A07(1));
        A04 = 0Uz.A00(num, C6566NMo.A07(0));
        A0A = Dhg.A0x("\\bpassIndex\\b");
        A07 = Dhg.A0x("\\bbkResolution\\b");
        A06 = Dhg.A0x("\\bbkRenderMargin\\b");
        A08 = Dhg.A0x("/\\*[\\s\\S]*?\\*/");
        A09 = Dhg.A0x("//[^\\r\\n]*");
        LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(linkedHashSetA18));
        for (Object obj : linkedHashSetA18) {
            String strQuote = Pattern.quote(ANR.A0u(obj));
            csz.A0a(strQuote);
            linkedHashMapA0m.put(obj, Dhg.A0x(0SF.A0o("\\buniform\\b[^;]*?\\b", strQuote, "\\b[^;]*;")));
        }
        A02 = linkedHashMapA0m;
    }

    public final ArrayList A00(9Ae r13, String str, int i) {
        String strA0o;
        MN5 mn5 = new MN5();
        mn5.A01 = str;
        mn5.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        0V3 r11 = A04;
        if (((LruCache) r11.getValue()).get(mn5) != null) {
            return null;
        }
        0V3 r9 = A05;
        String str2 = (String) ((LruCache) r9.getValue()).get(mn5);
        if (str2 == null) {
            String strA03 = A09.A03(A08.A03(str, ""), "");
            StringBuilder sbA0q = 001.A0q();
            for (C4771MbO c4771MbO : A01) {
                if (001.A1V(c4771MbO.A02.invoke(Integer.valueOf(i), strA03))) {
                    String str3 = c4771MbO.A01;
                    19A r0 = (19A) A02.get(str3);
                    if (r0 == null) {
                        String strQuote = Pattern.quote(str3);
                        csz.A0a(strQuote);
                        r0 = Dhg.A0x(0SF.A0o("\\buniform\\b[^;]*?\\b", strQuote, "\\b[^;]*;"));
                    }
                    if (!r0.A09(strA03)) {
                        sbA0q.append(c4771MbO.A00);
                    }
                }
            }
            strA0o = 0SF.A0o(sbA0q.toString(), "\n", str);
        } else {
            strA0o = str2;
        }
        ArrayList arrayListA10 = 001.A10(i);
        for (int i2 = 0; i2 < i; i2++) {
            try {
                arrayListA10.add(new RuntimeShader(strA0o));
            } catch (IllegalArgumentException e) {
                ((LruCache) r11.getValue()).put(mn5, Unit.INSTANCE);
                Sti.A01(r13, "BkShaderEffect", "AGSL compile failed; falling back to unmodified capture", e);
                return null;
            }
        }
        if (str2 == null) {
            ((LruCache) r9.getValue()).put(mn5, strA0o);
        }
        return arrayListA10;
    }
}
