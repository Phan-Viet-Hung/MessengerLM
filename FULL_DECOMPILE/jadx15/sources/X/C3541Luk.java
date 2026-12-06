package X;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Luk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3541Luk extends 1NX {
    public static final int A07 = Color.rgb(107, 122, 143);
    public final FbUserSession A00;
    public final Integer A01;
    public final String A02;
    public final Function0 A03;
    public final boolean A04;
    public final boolean A05;
    public final 1Rt A06;

    public C3541Luk(FbUserSession fbUserSession, 1Rt r2, Integer num, String str, Function0 function0, boolean z, boolean z2) {
        csz.A0n(fbUserSession);
        this.A00 = fbUserSession;
        this.A06 = r2;
        this.A03 = function0;
        this.A05 = z;
        this.A04 = z2;
        this.A02 = str;
        this.A01 = num;
    }

    public 1Jx render(2Gk r19) {
        CharSequence charSequence;
        csz.A0q(r19, 0);
        r19.A09(568124906, 0);
        try {
            1nS r1 = (1nS) L75.A02(r19, new Object[0], 117);
            r19.A07();
            r19.A09(568124907, 0);
            FbUserSession fbUserSession = this.A00;
            API api = (API) C6569NMr.A02(r19, this, new Object[]{fbUserSession}, 169);
            r19.A07();
            r19.A09(568124908, 0);
            1qo r7 = (1qo) L75.A02(r19, new Object[0], 116);
            r19.A07();
            r19.A09(568124909, 0);
            Boolean bool = (Boolean) 2Gp.A00(r19, C6569NMr.A03(r7, this, 167), new Object[]{fbUserSession});
            boolean zBooleanValue = bool.booleanValue();
            r19.A07();
            r19.A09(568124910, 0);
            Boolean bool2 = (Boolean) 2Gp.A00(r19, C6569NMr.A03(r7, this, 168), new Object[]{fbUserSession});
            boolean zBooleanValue2 = bool2.booleanValue();
            r19.A07();
            r19.A09(568124911, 0);
            boolean z = this.A05;
            Drawable drawableA07 = Fv6.A07(r19, new NLI(3, r19, this, api, zBooleanValue2, zBooleanValue), new Object[]{api, Boolean.valueOf(z), Boolean.valueOf(this.A04), this.A02, bool, this.A01, bool2});
            String strA0I = 2ZT.A0I(r19, r1.A07(fbUserSession, 18j.A00(664)) ? 2132019437 : 2132037544);
            r19.A09(568124912, 0);
            Function1 function1A02 = L8W.A02(r19, this, 66);
            1Rt r5 = 20Y.A02(drawableA07, this.A06);
            if (api == null || ((charSequence = api.A04) == null && (charSequence = api.A05) == null)) {
                charSequence = strA0I;
            }
            1Rt r2 = 2Jv.A07(r5, z ? charSequence : null);
            if (this.A03 != null) {
                r2 = 20Y.A0T(r2, function1A02);
            }
            return Fv8.A0a(r2, false);
        } catch (Throwable th) {
            r19.A07();
            throw th;
        }
    }
}
