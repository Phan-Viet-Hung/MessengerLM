package X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LsV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3403LsV extends 1NX {
    public static final long A07 = 2J6.A0E();
    public ContactEntryModel A00;
    public emx A01;
    public 1Rt A02;
    public Integer A03;
    public String A04;
    public String A05;
    public Function0 A06;

    public 1Jx render(2Gk r11) {
        emx emxVar = this.A01;
        String str = (String) MQZ.A00(this.A00.A00, emxVar).first;
        20X r2 = 1Rt.A02;
        1Rt r1 = C6610NOh.A00(r2, this, 52);
        String str2 = this.A04;
        return new C3526LuV(emxVar, r1.A00(str2 != null ? 20Y.A0R(r2, str2) : null).A00(this.A02), new C6516NKq(str, this, 0), true, true, true);
    }
}
