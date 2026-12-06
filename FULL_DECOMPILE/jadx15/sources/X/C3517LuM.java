package X;

import android.graphics.Color;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.shapes.OvalShape;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.profilephoto.FDSProfilePhoto;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LuM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3517LuM extends 1NX {
    public FbUserSession A00;
    public String A01;
    public Function0 A02;
    public boolean A03;
    public static final CallerContext A07 = CallerContext.A0A("QuicksilverGamingProfileIcon");
    public static final AtomicLong A06 = new AtomicLong(0);
    public static final int A04 = Color.rgb(255, 239, 251);
    public static final int A05 = Color.rgb(255, 206, 248);

    public static final void A03(MHB mhb, C3517LuM c3517LuM) {
        FbUserSession fbUserSession = c3517LuM.A00;
        if (fbUserSession != null) {
            0K2 r3 = 1Nf.A00(fbUserSession).A5Z("gaming_profile");
            if (r3.isSampled()) {
                String strA0A = ((2HS) 1DJ.A06(fbUserSession, 65621)).A0A();
                r3.A7o(mhb, "event");
                r3.A9w(4HV.A00(407), "FBInstantGameGamingProfileButton");
                r3.A7o(EnumC4220MGv.IN_GAME_SURFACE, "host_view");
                r3.A9w(ANQ.A00(16), strA0A);
                r3.EAs();
            }
        }
    }

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        1S9.A01(r29.A0D.A0E, 2J6.A0K());
        PaintDrawable paintDrawable = new PaintDrawable();
        paintDrawable.setShape(new OvalShape());
        paintDrawable.setShaderFactory(new C1686LAc(1));
        1Rt r1 = 2QR.A04(20Y.A02(paintDrawable, 1Rt.A02), C6611NOi.A03(this, 134));
        if (this.A03) {
            r1 = C6611NOi.A01(r1, this, 135);
        }
        2JS r22 = 2JS.A04;
        2JR r23 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A01;
        if (str == null) {
            str = "";
        }
        EnumC4057MAc enumC4057MAc = EnumC4057MAc.ACTOR;
        arrayListA0z.add(new FDSProfilePhoto(null, A07, 1js.A2N, null, null, MI2.SIZE_32, enumC4057MAc, null, null, str, "Gaming profile", null, false));
        return new 2JV(r1, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r22, r23, (5tT) null, (String) null, arrayListA0z, false);
    }
}
