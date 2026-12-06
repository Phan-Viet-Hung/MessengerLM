package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZv {
    public final 5tF A00;
    public final 5tF A01;
    public final List A02;
    public final String[] A03;

    public MZv(Context context, InterfaceC6707NSb interfaceC6707NSb) {
        C3916M4g c3916M4g = C3916M4g.A00;
        this.A00 = 1dJ.A00(interfaceC6707NSb);
        this.A01 = 1dJ.A00(interfaceC6707NSb);
        String[] stringArray = context.getResources().getStringArray(2130903091);
        csz.A0a(stringArray);
        this.A03 = stringArray;
        ArrayList arrayListA10 = 001.A10(stringArray.length);
        for (String str : stringArray) {
            arrayListA10.add(new 19A(0SF.A0o("^.*(\\b", str, "\\b).*$"), 197.A03));
        }
        this.A02 = arrayListA10;
    }

    public final 5tF A00(String str) {
        csz.A0n(str);
        List list = this.A02;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((19A) it.next()).A0A(str)) {
                    return this.A01;
                }
            }
        }
        return this.A00;
    }
}
