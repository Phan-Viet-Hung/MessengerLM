package X;

import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Ll4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2942Ll4 extends 1NX {
    public AudienceType A00;
    public MigColorScheme A01;
    public C2379Lb2 A02;
    public Function0 A03;
    public boolean A04;

    public 1Jx render(2Gk r15) {
        csz.A0q(r15, 0);
        r15.A09(-704094970, 0);
        try {
            C2379Lb2 c2379Lb2 = this.A02;
            RAV rav = (RAV) C1664L9f.A02(r15, this, new Object[]{c2379Lb2 != null ? c2379Lb2.A00 : null}, 53);
            r15.A07();
            MigColorScheme migColorScheme = this.A01;
            AudienceType audienceType = this.A00;
            String strA04 = RpZ.A04(r15, audienceType, c2379Lb2 != null ? c2379Lb2.A01 : null);
            1Jx r2 = RpZ.A00(r15, rav, audienceType, migColorScheme);
            8zP r3 = RpZ.A02(1i4.A1r, migColorScheme, 18);
            Function0 function0 = this.A03;
            boolean z = this.A04;
            1Rt r4 = 1Rt.A02;
            if (!z) {
                r4 = 2H1.A0B(r4, 2J6.A0d(150));
            }
            return new GZN(r2, r3, r4, 20V.A05, GqM.A03, migColorScheme, (CharSequence) null, 0Rv.A00, strA04, function0, 1, true);
        } catch (Throwable th) {
            r15.A07();
            throw th;
        }
    }
}
