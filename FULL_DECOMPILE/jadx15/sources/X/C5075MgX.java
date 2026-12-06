package X;

import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MgX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5075MgX {
    public final HashMap A00;
    public final Function0 A01;

    public C5075MgX(Function0 function0) {
        this.A01 = function0;
        this.A00 = 001.A12();
    }

    public final boolean A00(String str) {
        long jA06 = 18n.A06(this.A01);
        HashMap map = this.A00;
        Number number = (Number) map.get(str);
        if (number != null && jA06 - number.longValue() < 1500) {
            return false;
        }
        map.put(str, Long.valueOf(jA06));
        return true;
    }

    public C5075MgX() {
        this(NIW.A00);
    }
}
