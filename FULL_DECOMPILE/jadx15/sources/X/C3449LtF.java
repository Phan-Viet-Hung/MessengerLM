package X;

import android.graphics.Color;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LtF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3449LtF extends 1NX {
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final CallerContext A0E = CallerContext.A0B("FomoStoryRingConfirmContent", "fomo_story_ring_confirm_overlay");
    public static final 2Qp A0F;
    public FbUserSession A00;
    public OH3 A01;
    public MigColorScheme A02;
    public Integer A03;
    public String A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public boolean A09;

    static {
        2Qr r3 = HqC.A0K();
        C2342LaR c2342LaR = new C2342LaR();
        c2342LaR.A01 = 3;
        c2342LaR.A00 = 12;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r3.A0R = c2342LaR;
        A0F = Fv3.A0I(r3);
        A0A = Color.argb(92, 0, 0, 0);
        A0C = Color.argb(128, 255, 255, 255);
        A0D = Color.argb(128, 0, 0, 0);
        A0B = Color.argb(204, 255, 255, 255);
    }

    public 1Jx render(2Gk r5) {
        csz.A0n(r5);
        return new 2IM(Fv7.A0W(1Rt.A02), (2JS) null, (2JR) null, C6614NOl.A03(this, 95));
    }
}
