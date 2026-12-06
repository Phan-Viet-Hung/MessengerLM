package X;

import android.content.Context;
import android.graphics.Typeface;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: X.MgN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5067MgN {
    public static final C5067MgN A00 = new C5067MgN();
    public static final ConcurrentHashMap A01 = 7Br.A1A();

    public final Typeface A00(Context context, C4663MYl c4663MYl) {
        csz.A0n(context);
        csz.A0o(c4663MYl);
        EnumC4246MHv enumC4246MHv = (EnumC4246MHv) c4663MYl.A05;
        int i = c4663MYl.A02;
        ConcurrentHashMap concurrentHashMap = A01;
        02y r3 = 4HX.A0v(enumC4246MHv, i);
        Object objPutIfAbsent = concurrentHashMap.get(r3);
        if (objPutIfAbsent == null) {
            Typeface typefaceA02 = Vxg.A02(context.getApplicationContext(), L9F.A00(Dhg.A08(context), (enumC4246MHv != EnumC4246MHv.OPTIMISTIC_AI || i <= 700) ? enumC4246MHv.value : "Optimistic AI VF ExtraBold", 0), i, false);
            objPutIfAbsent = concurrentHashMap.putIfAbsent(r3, typefaceA02);
            if (objPutIfAbsent == null) {
                objPutIfAbsent = typefaceA02;
            }
        }
        csz.A0c(objPutIfAbsent);
        return (Typeface) objPutIfAbsent;
    }
}
