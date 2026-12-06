package X;

import android.graphics.drawable.GradientDrawable;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.profilephoto.FDSProfilePhoto;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lru, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3366Lru extends 1NX {
    public int A00;
    public 1Rt A01;
    public List A02;
    public Function0 A03;
    public boolean A04;
    public static final CallerContext A07 = CallerContext.A0A("QuicksilverVerticalFacepile");
    public static final long A05 = 2J6.A0d(-6);
    public static final long A06 = 2J6.A0d(28);

    public 1Jx render(2Gk r36) {
        csz.A0q(r36, 0);
        List list = this.A02;
        if (list.isEmpty()) {
            return null;
        }
        int iMin = Math.min(this.A00, list.size());
        boolean z = this.A04;
        20X r2 = this.A01;
        if (r2 == null) {
            r2 = 1Rt.A02;
        }
        if (z) {
            r2 = C6611NOi.A01(r2, this, 136);
        }
        2JS r29 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        1PS r3 = r36.A0D;
        int color = MaterialYouTheme.getColor(r3.A0B, 2132345574);
        long j = A06;
        int iA08 = AbstractC1600L6t.A08(r3.A0E, 1, j);
        GradientDrawable gradientDrawableA08 = Fv4.A08(1);
        gradientDrawableA08.setColor(color);
        gradientDrawableA08.setSize(iA08, iA08);
        int i = 0;
        while (i < iMin) {
            long jA07 = i > 0 ? A05 : ANS.A07();
            2JR r30 = 2JR.A03;
            1Rt r24 = 20Y.A02(gradientDrawableA08, 2H1.A0N(Fv4.A0S(1Rt.A02, j), 1S9.A06(jA07)));
            ArrayList arrayListA0z2 = 001.A0z();
            String str = (String) list.get(i);
            arrayListA0z2.add(new FDSProfilePhoto(null, A07, 1js.A2N, null, null, MI2.SIZE_24, EnumC4057MAc.ACTOR, null, null, str, "Friend's profile photo", null, false));
            arrayListA0z.add(new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r29, r30, (5tT) null, (String) null, arrayListA0z2, false));
            i++;
        }
        return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, r29, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
